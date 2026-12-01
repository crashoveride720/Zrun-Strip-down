package com.baidu.navisdk.p159ui.routeguide.subview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes3.dex */
public class ServiceAreaExitLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private boolean f34293a;

    public ServiceAreaExitLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34293a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        long jCurrentTimeMillis = this.f34293a ? System.currentTimeMillis() : 0L;
        int childCount = getChildCount();
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof ViewGroup) {
                int i14 = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    if (i14 >= viewGroup.getChildCount()) {
                        break;
                    }
                    View childAt2 = viewGroup.getChildAt(i14);
                    if (childAt2 instanceof TextView) {
                        childAt2.getLayoutParams().width = -2;
                        measureChild(childAt2, i10, i11);
                    }
                    i14++;
                }
            }
            childAt.getLayoutParams().width = -2;
            measureChild(childAt, i10, i11);
            int measuredWidth = childAt.getMeasuredWidth();
            if (this.f34293a) {
                LogUtil.m37974e("ServiceAreaExitLayout", "onMeasure-> view" + i13 + " width= " + measuredWidth);
            }
            if (measuredWidth > i12) {
                i12 = measuredWidth;
            }
        }
        if (this.f34293a) {
            LogUtil.m37974e("ServiceAreaExitLayout", "onMeasure-> currentLineWidth= " + i12);
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            ViewGroup.LayoutParams layoutParams = getChildAt(i15).getLayoutParams();
            if (layoutParams.width < i12) {
                layoutParams.width = -1;
            }
        }
        super.onMeasure(i10, i11);
        if (this.f34293a) {
            LogUtil.m37974e("ServiceAreaExitLayout", "测量完毕，width= " + getMeasuredWidth() + ", height= " + getMeasuredHeight());
            StringBuilder sb2 = new StringBuilder("onMeasure-> time= ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            LogUtil.m37974e("ServiceAreaExitLayout", sb2.toString());
        }
    }

    public ServiceAreaExitLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34293a = false;
    }
}
