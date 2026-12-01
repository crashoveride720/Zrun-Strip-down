package com.baidu.navisdk.ugc.eventdetails.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class FeelChildEventView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private InterfaceC6506h f30213a;

    public FeelChildEventView(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        InterfaceC6506h interfaceC6506h = this.f30213a;
        if (interfaceC6506h == null || !interfaceC6506h.mo32128a(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public void setOnInterceptCallback(InterfaceC6506h interfaceC6506h) {
        this.f30213a = interfaceC6506h;
    }

    public FeelChildEventView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FeelChildEventView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
