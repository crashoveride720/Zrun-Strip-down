package com.kongzue.dialogx.util.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.kongzue.dialogx.C11401R;

/* JADX INFO: loaded from: classes2.dex */
public class MaxLinearLayout extends LinearLayout {
    private int maxHeight;
    private int maxWidth;
    private int minHeight;
    private int minWidth;
    private int preWidth;

    public MaxLinearLayout(Context context) {
        super(context);
        this.preWidth = -1;
        init(context, null);
    }

    private View findViewWithoutTag(String str) {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            if (!str.equals(getChildAt(i10).getTag())) {
                return getChildAt(i10);
            }
        }
        return null;
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11401R.styleable.DialogXMaxLayout);
            this.maxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11401R.styleable.DialogXMaxLayout_maxLayoutWidth, 0);
            this.maxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11401R.styleable.DialogXMaxLayout_maxLayoutHeight, 0);
            this.minWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11401R.styleable.DialogXMaxLayout_minLayoutWidth, 0);
            this.minHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11401R.styleable.DialogXMaxLayout_minLayoutHeight, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        int minimumWidth = this.minWidth;
        if (minimumWidth == 0) {
            minimumWidth = getMinimumWidth();
        }
        this.minWidth = minimumWidth;
        int minimumHeight = this.minHeight;
        if (minimumHeight == 0) {
            minimumHeight = getMinimumHeight();
        }
        this.minHeight = minimumHeight;
    }

    public int dip2px(float f10) {
        return (int) ((f10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i10);
        if (this.preWidth == -1 && size2 != 0) {
            this.preWidth = size2;
        }
        int i12 = this.maxHeight;
        if (size > i12 && i12 != 0) {
            size = i12;
        }
        int i13 = this.maxWidth;
        if (size2 > i13 && i13 != 0) {
            size2 = i13;
        }
        View viewFindViewWithTag = findViewWithTag("blurView");
        View viewFindViewWithoutTag = findViewWithoutTag("blurView");
        if (viewFindViewWithoutTag != null && viewFindViewWithTag != null) {
            int measuredWidth = viewFindViewWithoutTag.getMeasuredWidth() == 0 ? getMeasuredWidth() : viewFindViewWithoutTag.getMeasuredWidth();
            int measuredHeight = viewFindViewWithoutTag.getMeasuredHeight() == 0 ? getMeasuredHeight() : viewFindViewWithoutTag.getMeasuredHeight();
            int i14 = this.minWidth;
            if (measuredWidth < i14) {
                measuredWidth = i14;
            }
            int i15 = this.minHeight;
            if (measuredHeight < i15) {
                measuredHeight = i15;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewWithTag.getLayoutParams();
            layoutParams.addRule(13);
            layoutParams.width = measuredWidth;
            layoutParams.height = measuredHeight;
            viewFindViewWithTag.setLayoutParams(layoutParams);
        } else if (viewFindViewWithTag != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewWithTag.getLayoutParams();
            layoutParams2.width = getMeasuredWidth();
            layoutParams2.height = getMeasuredHeight();
            viewFindViewWithTag.setLayoutParams(layoutParams2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, mode2), View.MeasureSpec.makeMeasureSpec(size, mode));
    }

    public MaxLinearLayout setMaxHeight(int i10) {
        this.maxHeight = i10;
        return this;
    }

    public MaxLinearLayout setMaxWidth(int i10) {
        this.maxWidth = i10;
        return this;
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        this.minHeight = i10;
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        this.minWidth = i10;
        super.setMinimumWidth(i10);
    }

    public MaxLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.preWidth = -1;
        init(context, attributeSet);
    }

    public MaxLinearLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.preWidth = -1;
        init(context, attributeSet);
    }
}
