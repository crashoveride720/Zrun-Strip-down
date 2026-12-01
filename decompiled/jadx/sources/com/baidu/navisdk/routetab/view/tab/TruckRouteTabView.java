package com.baidu.navisdk.routetab.view.tab;

import android.content.Context;
import android.util.AttributeSet;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.routetab.view.bar.AbsRRBottomBar;
import com.baidu.navisdk.routetab.view.bar.TruckRRBottomBar;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class TruckRouteTabView extends RouteTabView {

    /* JADX INFO: renamed from: q */
    private TruckRRBottomBar f29690q;

    public TruckRouteTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: renamed from: b */
    private void m31350b(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f29666a, "updateMultiItemSelectLine --> curRouteIndex = " + i10);
        }
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public String getTAG() {
        return "TruckRouteTabView";
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void initView() {
        super.initView();
        TruckRRBottomBar truckRRBottomBar = (TruckRRBottomBar) findViewById(C4662R.id.bottom_bar);
        this.f29690q = truckRRBottomBar;
        truckRRBottomBar.m31271a();
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public int layoutId() {
        return C4662R.layout.nsdk_layout_truck_route_tab_view;
    }

    public void setBarBtnClickListener(AbsRRBottomBar.InterfaceC6417b interfaceC6417b) {
        TruckRRBottomBar truckRRBottomBar = this.f29690q;
        if (truckRRBottomBar != null) {
            truckRRBottomBar.setBtnClickListener(interfaceC6417b);
        }
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void setCurRouteIndex(int i10) {
        super.setCurRouteIndex(i10);
        m31350b(i10);
    }

    public void setStartChallengeModeBtnContainerVisibility(int i10) {
        TruckRRBottomBar truckRRBottomBar = this.f29690q;
        if (truckRRBottomBar != null) {
            truckRRBottomBar.setStartChallengeModeBtnContainerVisibility(i10);
        }
    }

    public TruckRouteTabView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
