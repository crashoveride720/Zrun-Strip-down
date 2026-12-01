package com.baidu.baidunavis.maplayer;

import com.baidu.mapframework.common.mapview.BaseMapViewListener;
import com.baidu.mapframework.common.mapview.MapViewFactory;
import com.baidu.platform.comapi.map.PoiDynamicMapOverlay;

/* JADX INFO: renamed from: com.baidu.baidunavis.maplayer.c */
/* JADX INFO: loaded from: classes.dex */
class C3586c extends BaseMapViewListener {
    public C3586c() {
        C3584a.m15515h().m15524b().getOverlay(PoiDynamicMapOverlay.class);
        this.mMapController = MapViewFactory.getInstance().getMapView().getController();
        this.mMapView = MapViewFactory.getInstance().getMapView();
    }

    /* JADX INFO: renamed from: a */
    public void m15533a(InterfaceC3585b interfaceC3585b) {
    }
}
