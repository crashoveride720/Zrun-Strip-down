package com.baidu.navisdk.lightnavi.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.baidu.navisdk.p159ui.widget.BNUIBoundRelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class LightNaviContainerRelativeLayout extends BNUIBoundRelativeLayout {

    /* JADX INFO: renamed from: a */
    private InterfaceC4855a f22881a;

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.widget.LightNaviContainerRelativeLayout$a */
    public interface InterfaceC4855a {
        /* JADX INFO: renamed from: a */
        boolean m21941a(MotionEvent motionEvent);
    }

    public LightNaviContainerRelativeLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f22881a != null && isShown()) {
            this.f22881a.m21941a(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setOnTouchCallBack(InterfaceC4855a interfaceC4855a) {
        this.f22881a = interfaceC4855a;
    }

    public LightNaviContainerRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LightNaviContainerRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
