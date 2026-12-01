package com.baidu.navisdk.routetab.view.tab.vertical;

import android.content.Context;
import android.util.AttributeSet;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.routetab.view.bar.AbsRRBottomBar;
import com.baidu.navisdk.routetab.view.bar.TruckRRBottomBar;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class TruckRouteTabVerticalView extends RouteTabVerticalView {

    /* JADX INFO: renamed from: s */
    private TruckRRBottomBar f29700s;

    public TruckRouteTabVerticalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: renamed from: b */
    private void m31356b(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f29698q, "updateMultiItemSelectLine --> curRouteIndex = " + i10);
        }
    }

    @Override // com.baidu.navisdk.routetab.view.tab.vertical.RouteTabVerticalView, com.baidu.navisdk.routetab.view.tab.RouteTabView
    public String getTAG() {
        return "TruckRouteTabVerticalView";
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void initView() {
        super.initView();
        TruckRRBottomBar truckRRBottomBar = (TruckRRBottomBar) findViewById(C4662R.id.bottom_bar);
        this.f29700s = truckRRBottomBar;
        truckRRBottomBar.m31271a();
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public int layoutId() {
        return C4662R.layout.nsdk_layout_truck_route_tab_vertical_view;
    }

    public void setBarBtnClickListener(AbsRRBottomBar.InterfaceC6417b interfaceC6417b) {
        TruckRRBottomBar truckRRBottomBar = this.f29700s;
        if (truckRRBottomBar != null) {
            truckRRBottomBar.setBtnClickListener(interfaceC6417b);
        }
    }

    @Override // com.baidu.navisdk.routetab.view.tab.vertical.RouteTabVerticalView, com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void setCurRouteIndex(int i10) {
        super.setCurRouteIndex(i10);
        m31356b(i10);
    }

    public void setStartChallengeModeBtnContainerVisibility(int i10) {
        TruckRRBottomBar truckRRBottomBar = this.f29700s;
        if (truckRRBottomBar != null) {
            truckRRBottomBar.setStartChallengeModeBtnContainerVisibility(i10);
        }
    }

    public TruckRouteTabVerticalView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
