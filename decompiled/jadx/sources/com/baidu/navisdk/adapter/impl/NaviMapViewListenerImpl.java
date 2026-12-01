package com.baidu.navisdk.adapter.impl;

import com.baidu.navisdk.C6410r;
import com.baidu.navisdk.adapter.IBNMiniMapViewManager;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.NaviMapViewListener;

/* JADX INFO: loaded from: classes2.dex */
public class NaviMapViewListenerImpl implements NaviMapViewListener {
    private IBNMiniMapViewManager.IRouteClickedListener mRouteClickedListener;

    @Override // com.baidu.platform.comapi.map.NaviMapViewListener
    public void onAction(int i10, Object obj) {
    }

    @Override // com.baidu.platform.comapi.map.NaviMapViewListener
    public boolean onItemClick(String str, int i10, int i11) {
        return C6410r.m31239c().m31242a(str, i10, i11, this.mRouteClickedListener);
    }

    @Override // com.baidu.platform.comapi.map.NaviMapViewListener
    public void onMapAnimationFinish() {
    }

    @Override // com.baidu.platform.comapi.map.NaviMapViewListener
    public void onMapRenderModeChange(int i10) {
    }

    @Override // com.baidu.platform.comapi.map.NaviMapViewListener
    public Point onTapInterception(Point point) {
        return null;
    }

    @Override // com.baidu.platform.comapi.map.NaviMapViewListener
    public void resizeScreen(int i10, int i11) {
    }

    public void setRouteClickedListener(IBNMiniMapViewManager.IRouteClickedListener iRouteClickedListener) {
        this.mRouteClickedListener = iRouteClickedListener;
    }
}
