package com.baidu.navisdk.routetab.view.item.vertical;

import android.content.Context;
import android.util.AttributeSet;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.yellowtipdata.model.C7489b;

/* JADX INFO: loaded from: classes2.dex */
public class TruckRouteTabVerticalItem extends SingleRouteTabVerticalItem {
    public TruckRouteTabVerticalItem(Context context) {
        super(context);
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public boolean mo31283a(C7489b.b bVar, Boolean bool) {
        return C7489b.f35884a.m39519a(bVar.m39529d(), 16);
    }

    @Override // com.baidu.navisdk.routetab.view.item.RouteTabItem
    public String getStaticVehicleType() {
        return "4";
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    public String getTAG() {
        return "TruckRouteTabVerticalItem";
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem
    public int getTabBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_tab_bg_default;
    }

    @Override // com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: m */
    public void mo31298m(C6414b.a aVar) {
    }

    public TruckRouteTabVerticalItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TruckRouteTabVerticalItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // com.baidu.navisdk.routetab.view.item.vertical.SingleRouteTabVerticalItem, com.baidu.navisdk.routetab.view.item.single.SingleRouteTabItem, com.baidu.navisdk.routetab.view.item.RouteTabItem
    /* JADX INFO: renamed from: a */
    public int mo31274a() {
        return C4662R.layout.nsdk_layout_truck_route_tab_vertical_item;
    }
}
