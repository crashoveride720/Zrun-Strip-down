package com.baidu.navisdk.routetab.view.tab.vertical;

import android.content.Context;
import android.util.AttributeSet;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class NewEngCarRouteTabVerticalView extends RouteTabVerticalView {
    public NewEngCarRouteTabVerticalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: renamed from: b */
    private void m31355b(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f29698q, "updateMultiItemSelectLine --> curRouteIndex = " + i10);
        }
    }

    @Override // com.baidu.navisdk.routetab.view.tab.vertical.RouteTabVerticalView, com.baidu.navisdk.routetab.view.tab.RouteTabView
    public String getTAG() {
        return "NewEngCarRouteTabVerticalView";
    }

    @Override // com.baidu.navisdk.routetab.view.tab.RouteTabView
    public int layoutId() {
        return C4662R.layout.nsdk_layout_neweng_car_route_tab_vertical_view;
    }

    @Override // com.baidu.navisdk.routetab.view.tab.vertical.RouteTabVerticalView, com.baidu.navisdk.routetab.view.tab.RouteTabView
    public void setCurRouteIndex(int i10) {
        super.setCurRouteIndex(i10);
        m31355b(i10);
    }

    public NewEngCarRouteTabVerticalView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
