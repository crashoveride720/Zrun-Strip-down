package com.baidu.navisdk.p159ui.routeguide.subview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.module.newguide.widgets.ServiceAreaBaseRelativeLayout;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes3.dex */
public class ServiceAreaRelativeLayout extends ServiceAreaBaseRelativeLayout {

    /* JADX INFO: renamed from: a */
    private int f34294a;

    /* JADX INFO: renamed from: b */
    private int f34295b;

    /* JADX INFO: renamed from: c */
    private boolean f34296c;

    public ServiceAreaRelativeLayout(Context context) {
        super(context);
        this.f34296c = false;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int childCount = getChildCount();
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() == 0) {
                childAt.getLayoutParams().width = -2;
                measureChild(childAt, i10, i11);
                int measuredWidth = childAt.getMeasuredWidth();
                if (LogUtil.LOGGABLE && this.f34296c) {
                    Log.e("ServiceAreaRelatLayout", "onMeasure-> view" + i13 + " width= " + measuredWidth);
                }
                if (measuredWidth > i12) {
                    i12 = measuredWidth;
                }
            }
        }
        int i14 = this.f34295b;
        if (i12 < i14 || i12 > (i14 = this.f34294a)) {
            i12 = i14;
        }
        if (LogUtil.LOGGABLE && this.f34296c) {
            Log.e("ServiceAreaRelatLayout", "onMeasure-> currentLineWidth= " + i12);
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = getChildAt(i15);
            if (childAt2.getVisibility() == 0) {
                ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                if (layoutParams.width != i12) {
                    layoutParams.width = i12;
                }
            }
        }
        super.onMeasure(i10, i11);
        if (LogUtil.LOGGABLE && this.f34296c) {
            Log.e("ServiceAreaRelatLayout", "测量完毕，width= " + getMeasuredWidth() + ", height= " + getMeasuredHeight());
            StringBuilder sb2 = new StringBuilder("onMeasure-> time= ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            Log.e("ServiceAreaRelatLayout", sb2.toString());
        }
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.ServiceAreaBaseRelativeLayout
    public void setMaxWidth(int i10) {
        this.f34294a = i10;
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.ServiceAreaBaseRelativeLayout
    public void setMinWidth(int i10) {
        this.f34295b = i10;
    }

    public ServiceAreaRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34296c = false;
    }

    public ServiceAreaRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34296c = false;
    }
}
