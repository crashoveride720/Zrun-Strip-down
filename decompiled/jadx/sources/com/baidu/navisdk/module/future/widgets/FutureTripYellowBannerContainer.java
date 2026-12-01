package com.baidu.navisdk.module.future.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class FutureTripYellowBannerContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private InterfaceC5095a f24570a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.widgets.FutureTripYellowBannerContainer$a */
    public interface InterfaceC5095a {
        /* JADX INFO: renamed from: a */
        boolean m23420a();
    }

    public FutureTripYellowBannerContainer(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        InterfaceC5095a interfaceC5095a = this.f24570a;
        if (interfaceC5095a == null || !interfaceC5095a.m23420a()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public void setInterceptListener(InterfaceC5095a interfaceC5095a) {
        this.f24570a = interfaceC5095a;
    }

    public FutureTripYellowBannerContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FutureTripYellowBannerContainer(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
