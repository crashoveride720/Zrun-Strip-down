package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.artillery.ctc.uitls.MemoryConstants;

/* JADX INFO: loaded from: classes3.dex */
public class BNEqualLayout extends FrameLayout {
    public BNEqualLayout(Context context) {
        this(context, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), MemoryConstants.f12967GB);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    public BNEqualLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public BNEqualLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
