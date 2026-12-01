package com.baidu.navisdk.routetab.view.tab;

import android.content.Context;
import android.util.AttributeSet;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.routetab.view.bar.AbsRRBottomBar;
import com.baidu.navisdk.routetab.view.bar.MotorRRBottomBar;

/* JADX INFO: loaded from: classes2.dex */
public class MotorRouteTabView extends RouteTabView {

    /* JADX INFO: renamed from: q */
    private MotorRRBottomBar f29665q;

    public MotorRouteTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public String getTAG() {
        return "MotorRouteTabView";
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void initView() {
        super.initView();
        MotorRRBottomBar motorRRBottomBar = (MotorRRBottomBar) findViewById(C4662R.id.bottom_bar);
        this.f29665q = motorRRBottomBar;
        motorRRBottomBar.m31266a();
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public int layoutId() {
        return C4662R.layout.nsdk_layout_motor_route_tab_view;
    }

    public void setBarBtnClickListener(AbsRRBottomBar.InterfaceC6417b interfaceC6417b) {
        MotorRRBottomBar motorRRBottomBar = this.f29665q;
        if (motorRRBottomBar != null) {
            motorRRBottomBar.setBtnClickListener(interfaceC6417b);
        }
    }

    public MotorRouteTabView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
