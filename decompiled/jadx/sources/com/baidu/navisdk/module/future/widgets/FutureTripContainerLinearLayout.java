package com.baidu.navisdk.module.future.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public class FutureTripContainerLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private InterfaceC5086a f24544a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.widgets.FutureTripContainerLinearLayout$a */
    public interface InterfaceC5086a {
        /* JADX INFO: renamed from: a */
        boolean m23393a(MotionEvent motionEvent);
    }

    public FutureTripContainerLinearLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f24544a != null && isShown()) {
            this.f24544a.m23393a(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setOnTouchCallBack(InterfaceC5086a interfaceC5086a) {
        this.f24544a = interfaceC5086a;
    }

    public FutureTripContainerLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FutureTripContainerLinearLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
