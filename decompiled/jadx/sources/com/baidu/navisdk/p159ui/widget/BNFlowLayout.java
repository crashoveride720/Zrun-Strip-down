package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class BNFlowLayout extends ViewGroup {
    public static final String SPLIT_LINE = "split_line";
    private int maxRows;

    public BNFlowLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.maxRows = Integer.MAX_VALUE;
        initAttrs(context, attributeSet);
    }

    private Map<String, Integer> compute(int i10) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        boolean z10 = true;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        int iMax = 0;
        while (i13 < getChildCount()) {
            View childAt = getChildAt(i13);
            View childAt2 = i13 == 0 ? null : getChildAt(i13 - 1);
            if (i12 > this.maxRows) {
                childAt.setVisibility(8);
            } else {
                childAt.setVisibility(i11);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int i14 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + measuredWidth;
                int i15 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + measuredHeight;
                iMax = Math.max(iMax, i15);
                if (paddingLeft + i14 + getPaddingRight() <= i10) {
                    paddingLeft += i14;
                    childAt.setTag(C4662R.id.id_flow_layout_child_rect, new Rect((paddingLeft - i14) + marginLayoutParams.leftMargin, marginLayoutParams.topMargin + paddingTop, paddingLeft - marginLayoutParams.rightMargin, (i15 + paddingTop) - marginLayoutParams.bottomMargin));
                } else {
                    int i16 = i12 + 1;
                    if (i16 <= this.maxRows) {
                        if (isViewSplitLine(childAt2)) {
                            childAt2.setVisibility(8);
                        }
                        if (isViewSplitLine(childAt)) {
                            childAt.setVisibility(8);
                        } else {
                            int paddingLeft2 = (i10 - getPaddingLeft()) - getPaddingRight();
                            if (i14 <= paddingLeft2 || isReduceWidthToShow(childAt)) {
                                paddingLeft = getPaddingLeft();
                                paddingTop += iMax;
                                if (i14 > paddingLeft2) {
                                    marginLayoutParams.width = ((i10 - getPaddingRight()) - paddingLeft) - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                                    childAt.setLayoutParams(marginLayoutParams);
                                }
                                iMax = i15;
                                i12 = i16;
                                z10 = false;
                                paddingLeft += i14;
                                childAt.setTag(C4662R.id.id_flow_layout_child_rect, new Rect((paddingLeft - i14) + marginLayoutParams.leftMargin, marginLayoutParams.topMargin + paddingTop, paddingLeft - marginLayoutParams.rightMargin, (i15 + paddingTop) - marginLayoutParams.bottomMargin));
                            } else {
                                childAt.setVisibility(8);
                            }
                        }
                    } else if (!isReduceWidthToShow(childAt) || isViewSplitLine(childAt)) {
                        childAt.setVisibility(8);
                        if (isViewSplitLine(childAt2)) {
                            childAt2.setVisibility(8);
                        }
                        i12 = i16;
                    } else {
                        marginLayoutParams.width = ((i10 - getPaddingRight()) - paddingLeft) - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                        childAt.setLayoutParams(marginLayoutParams);
                        i12 = i16;
                        paddingLeft += i14;
                        childAt.setTag(C4662R.id.id_flow_layout_child_rect, new Rect((paddingLeft - i14) + marginLayoutParams.leftMargin, marginLayoutParams.topMargin + paddingTop, paddingLeft - marginLayoutParams.rightMargin, (i15 + paddingTop) - marginLayoutParams.bottomMargin));
                    }
                }
            }
            i13++;
            i11 = 0;
        }
        HashMap map = new HashMap();
        if (z10) {
            map.put("allChildWidth", Integer.valueOf(paddingLeft));
        } else {
            map.put("allChildWidth", Integer.valueOf(i10));
        }
        map.put("allChildHeight", Integer.valueOf(paddingTop + iMax + getPaddingBottom()));
        return map;
    }

    private void initAttrs(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNFlowLayout);
        this.maxRows = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNFlowLayout_maxRows, Integer.MAX_VALUE);
        typedArrayObtainStyledAttributes.recycle();
    }

    private boolean isReduceWidthToShow(View view) {
        if (view == null) {
            return false;
        }
        Object tag = view.getTag(C4662R.id.id_flow_layout_is_reduce_width_to_show);
        if (tag instanceof Boolean) {
            return ((Boolean) tag).booleanValue();
        }
        return false;
    }

    private boolean isViewSplitLine(View view) {
        if (view == null) {
            return false;
        }
        Object tag = view.getTag(C4662R.id.id_flow_layout_split_line);
        if (tag instanceof String) {
            return TextUtils.equals((String) tag, SPLIT_LINE);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            Object tag = childAt.getTag(C4662R.id.id_flow_layout_child_rect);
            if (tag instanceof Rect) {
                Rect rect = (Rect) tag;
                childAt.layout(rect.left, rect.top, rect.right, rect.bottom);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        measureChildren(i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        Map<String, Integer> mapCompute = compute(size);
        if (mode != 1073741824) {
            size = mode == Integer.MIN_VALUE ? mapCompute.get("allChildWidth").intValue() : 0;
        }
        if (mode2 != 1073741824) {
            size2 = mode2 == Integer.MIN_VALUE ? mapCompute.get("allChildHeight").intValue() : 0;
        }
        setMeasuredDimension(size, size2);
    }

    public BNFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNFlowLayout(Context context) {
        this(context, null);
    }
}
