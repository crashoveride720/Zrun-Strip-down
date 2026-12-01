package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class AutoWrapLineLayout extends ViewGroup {
    private int mHorizontalSpace;
    private int mMaxLineNum;
    private int mVerticalSpace;

    public AutoWrapLineLayout(Context context) {
        super(context);
        this.mVerticalSpace = 0;
        this.mHorizontalSpace = 0;
        this.mMaxLineNum = 2;
        initParams();
    }

    private int getDesiredHeight(int i10) {
        int paddingLeft = (i10 - getPaddingLeft()) - getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int i11 = 1;
        int i12 = paddingLeft;
        int iMax = 0;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt != null && childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (i12 < measuredWidth) {
                    i11++;
                    if (i11 > this.mMaxLineNum) {
                        return paddingTop;
                    }
                    paddingTop = paddingTop + iMax + this.mVerticalSpace;
                    i12 = paddingLeft;
                    iMax = 0;
                }
                i12 = (i12 - measuredWidth) - this.mHorizontalSpace;
                iMax = Math.max(measuredHeight, iMax);
            }
        }
        return paddingTop + iMax;
    }

    private void initParams() {
        this.mVerticalSpace = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_8dp);
        this.mHorizontalSpace = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_4dp);
    }

    private void layoutHorizontal() {
        int childCount = getChildCount();
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        int i10 = 1;
        int i11 = measuredWidth;
        int iMax = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if ((i11 == measuredWidth && i11 < measuredWidth2) || (i11 != measuredWidth && i11 < this.mHorizontalSpace + measuredWidth2)) {
                    i10++;
                    if (i10 > this.mMaxLineNum) {
                        break;
                    }
                    paddingTop = paddingTop + iMax + this.mVerticalSpace;
                    paddingLeft = getPaddingLeft();
                    i11 = measuredWidth;
                    iMax = 0;
                }
                int i13 = paddingTop;
                if (i11 != measuredWidth) {
                    paddingLeft += this.mHorizontalSpace;
                }
                int i14 = paddingLeft;
                setChildFrame(childAt, i14, i13, measuredWidth2, measuredHeight);
                i11 = (i11 - measuredWidth2) - this.mHorizontalSpace;
                iMax = Math.max(iMax, measuredHeight);
                paddingLeft = i14 + measuredWidth2;
                paddingTop = i13;
            }
        }
    }

    private void setChildFrame(View view, int i10, int i11, int i12, int i13) {
        view.layout(i10, i11, i12 + i10, i13 + i11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        layoutHorizontal();
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            measureChild(getChildAt(i12), i10, i11);
        }
        if (mode == Integer.MIN_VALUE || mode == 0) {
            super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getDesiredHeight(View.MeasureSpec.getSize(i10)), MemoryConstants.f12967GB));
        } else {
            super.onMeasure(i10, i11);
        }
    }

    public void setHorizontalSpace(int i10) {
        this.mHorizontalSpace = i10;
    }

    public void setMaxLineNum(int i10) {
        this.mMaxLineNum = i10;
    }

    public void setVerticalSpace(int i10) {
        this.mVerticalSpace = i10;
    }

    public AutoWrapLineLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mVerticalSpace = 0;
        this.mHorizontalSpace = 0;
        this.mMaxLineNum = 2;
        initParams();
    }

    public AutoWrapLineLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mVerticalSpace = 0;
        this.mHorizontalSpace = 0;
        this.mMaxLineNum = 2;
        initParams();
    }
}
