package com.baidu.baidunavis.baseline;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.baidunavis.maplayer.C3584a;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.adapter.IBNMapManager;
import com.baidu.navisdk.adapter.map.BNMapViewListener;
import com.baidu.navisdk.adapter.struct.BNLocationData;
import com.baidu.navisdk.adapter.struct.BNMapStatus;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.NavMapManager;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7359a;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.platform.comapi.longlink.BNLongLink;
import com.baidu.platform.comapi.longlink.BNLongLinkInitCallBack;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comjni.engine.NAEngine;

/* JADX INFO: loaded from: classes.dex */
public class BNOuterMapViewManager implements IBNMapManager {
    private static final String TAG = "BNOuterMapViewManager";
    private static boolean isInitialized = false;
    private static MapView mapView;
    private static BNOuterMapViewManager sInstance;
    private BNLongLinkInitCallBack mLongLinkInitCallBack = new BNLongLinkInitCallBack() { // from class: com.baidu.baidunavis.baseline.BNOuterMapViewManager.1
        @Override // com.baidu.platform.comapi.longlink.BNLongLinkInitCallBack
        public void onLongLinkInit() {
            C7418c.m39119a().mo39126c(new AbstractC7421f<String, String>("SDK-onLongLinkInit", null) { // from class: com.baidu.baidunavis.baseline.BNOuterMapViewManager.1.1
                @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
                public String execute() {
                    NAEngine.initLongLinkClient();
                    return null;
                }
            }, new C7420e(2, 1));
        }
    };

    public static BNOuterMapViewManager getInstance() {
        if (sInstance == null) {
            synchronized (BNOuterMapViewManager.class) {
                sInstance = new BNOuterMapViewManager();
            }
        }
        return sInstance;
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void attach(ViewGroup viewGroup) {
        if (viewGroup == null) {
            C7411b.m39083r().m39086a("32.0.4.1561", getMapViewParentHash(), (String) null);
            LogUtil.out(TAG, "attach params is null");
            return;
        }
        C7411b.m39083r().m39086a("32.0.4.1561", getMapViewParentHash(), viewGroup.hashCode() + "");
        LogUtil.out(TAG, "attach parent = " + getMapViewParentHash() + ", params = " + viewGroup.hashCode());
        MapView mapView2 = getMapView();
        if (mapView2 == null) {
            return;
        }
        if (mapView2.getParent() == null) {
            viewGroup.addView(mapView2);
        } else {
            if (mapView2.getParent() == null || mapView2.getParent() == viewGroup) {
                return;
            }
            ((ViewGroup) mapView2.getParent()).removeView(mapView2);
            viewGroup.addView(mapView2);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void clearRouteLayer() {
        BNRouteGuider.getInstance().removeRoute(0);
        BNMapController.getInstance().showCarResultLayer(false);
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void detach(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (viewGroup == null) {
            C7411b.m39083r().m39086a("32.0.4.1562", getMapViewParentHash(), (String) null);
            LogUtil.out(TAG, "detach params is null");
            return;
        }
        C7411b.m39083r().m39086a("32.0.4.1562", getMapViewParentHash(), viewGroup.hashCode() + "");
        LogUtil.out(TAG, "detach parent = " + getMapViewParentHash() + ", params = " + viewGroup.hashCode());
        MapView mapView2 = getMapView();
        if (mapView2 == null || mapView2.getParent() == null || viewGroup != (viewGroup2 = (ViewGroup) mapView2.getParent())) {
            return;
        }
        viewGroup2.removeView(mapView2);
    }

    public MapSurfaceView getGLSurfaceView() {
        return getMapView().getMap().getGLMapView();
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public BNMapStatus getMapStatus() {
        C7504b mapStatus = BNMapController.getInstance().getMapStatus();
        BNMapStatus bNMapStatus = new BNMapStatus();
        bNMapStatus.setLevel(mapStatus.f36056a);
        Bundle bundleM38255a = C7286r.m38255a((int) mapStatus.f36059d, (int) mapStatus.f36060e);
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            bNMapStatus.setLongitude(bundleM38255a.getDouble("LLx"));
            bNMapStatus.setLatitude(bundleM38255a.getDouble("LLy"));
            return bNMapStatus;
        }
        LatLng latLngGcjToBaidu = CoordTrans.gcjToBaidu(new LatLng(bundleM38255a.getDouble("LLy"), bundleM38255a.getDouble("LLx")));
        bNMapStatus.setLongitude(latLngGcjToBaidu.longitude);
        bNMapStatus.setLatitude(latLngGcjToBaidu.latitude);
        return bNMapStatus;
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public MapView getMapView() {
        MapView mapView2;
        LogUtil.out(TAG, "BNOuterMapViewManager --> getMapView");
        if (isInitialized && (mapView2 = mapView) != null) {
            return mapView2;
        }
        MapView mapView3 = new MapView(C4665a.m20958c().m20959a());
        mapView = mapView3;
        mapView3.showZoomControls(false);
        mapView.getMap().getGLMapView().getController().setMapViewListener(new BNMapViewListener());
        C3584a.m15515h().m15522a(mapView.getMap().getGLMapView());
        isInitialized = true;
        return mapView;
    }

    public String getMapViewParentHash() {
        MapView mapView2 = mapView;
        if (mapView2 == null || mapView2.getParent() == null) {
            return null;
        }
        return mapView.getParent().hashCode() + "";
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public float getMaxZoomLevel() {
        return C6803d.m34416j().m34424c();
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public float getMinZoomLevel() {
        return C6803d.m34416j().m34425d();
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public int getZoomLevel() {
        return C6803d.m34416j().m34426e();
    }

    public void hideInfoWindow() {
        getMapView().getMap().hideInfoWindow();
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void onPause() {
        LogUtil.out(TAG, "BNOuterMapViewManager --> onPause");
        MapView mapView2 = mapView;
        if (mapView2 != null) {
            mapView2.onPause();
            getGLSurfaceView().onBackground();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void onResume() {
        LogUtil.out(TAG, "BNOuterMapViewManager --> onResume");
        MapView mapView2 = mapView;
        if (mapView2 != null) {
            mapView2.onResume();
            getGLSurfaceView().onForeground();
        }
    }

    public void preInitMapView() {
        BNLongLink.registerLongLinkInitCallBack(this.mLongLinkInitCallBack);
        getMapView();
    }

    public void setBaiduMapLogoVisible(boolean z10) {
        MapView mapView2 = mapView;
        if (mapView2 == null) {
            return;
        }
        int childCount = mapView2.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = mapView.getChildAt(i10);
            if (childAt instanceof ImageView) {
                childAt.setVisibility(z10 ? 0 : 8);
                break;
            }
        }
        mapView.showScaleControl(z10);
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void setCarLogoVisible(boolean z10) {
        BNMapController.getInstance().setMapElementShow(4, z10);
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void setDpiScale(float f10) {
        BNMapController.getInstance().setDpiScale(f10);
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void setMapStatus(BNMapStatus bNMapStatus) {
        Bundle bundleM38260b;
        if (bNMapStatus == null) {
            return;
        }
        if (SDKInitializer.getCoordType() == CoordType.BD09LL) {
            LatLng latLngBaiduToGcj = CoordTrans.baiduToGcj(new LatLng(bNMapStatus.getLatitude(), bNMapStatus.getLongitude()));
            bundleM38260b = C7286r.m38260b(latLngBaiduToGcj.longitude, latLngBaiduToGcj.latitude);
        } else {
            bundleM38260b = C7286r.m38260b(bNMapStatus.getLongitude(), bNMapStatus.getLatitude());
        }
        C7504b mapStatus = BNMapController.getInstance().getMapStatus();
        if (mapStatus != null) {
            mapStatus.f36059d = bundleM38260b.getInt("MCx");
            mapStatus.f36060e = bundleM38260b.getInt("MCy");
            mapStatus.f36058c = 0;
            mapStatus.f36056a = bNMapStatus.getLevel();
            BNMapController.getInstance().setMapStatus(mapStatus, ViewOnKeyListenerC7547l.b.eAnimationNone);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void setMyLocationData(BNLocationData bNLocationData) {
        if (!C4820j.m21714i()) {
            LogUtil.out("location", "not use extra loc");
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setMyLocationData: " + bNLocationData.toString());
        }
        C4906l c4906l = new C4906l();
        double d10 = bNLocationData.latitude;
        c4906l.f23358a = d10;
        double d11 = bNLocationData.longitude;
        c4906l.f23359b = d11;
        c4906l.f23363f = bNLocationData.accuracy;
        c4906l.f23360c = bNLocationData.speed;
        c4906l.f23362e = bNLocationData.direction;
        c4906l.f23365h = bNLocationData.altitude;
        c4906l.f23364g = bNLocationData.satellitesNum;
        c4906l.f23367j = bNLocationData.time;
        c4906l.f23368k = 1;
        GeoPoint geoPointM38266e = C7286r.m38266e(d11, d10);
        C4906l c4906l2 = new C4906l();
        c4906l2.f23358a = ((double) geoPointM38266e.getLatitudeE6()) / 100000.0d;
        c4906l2.f23359b = ((double) geoPointM38266e.getLongitudeE6()) / 100000.0d;
        c4906l2.f23363f = bNLocationData.accuracy;
        c4906l2.f23360c = bNLocationData.speed;
        c4906l2.f23362e = bNLocationData.direction;
        c4906l2.f23365h = bNLocationData.altitude;
        c4906l2.f23364g = bNLocationData.satellitesNum;
        c4906l2.f23367j = bNLocationData.time;
        c4906l2.f23368k = 1;
        C7359a.m38638j().m38640b(c4906l, c4906l2);
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void setNaviMapMode(IBNMapManager.MapTypeEnum mapTypeEnum) {
        if (mapTypeEnum == null) {
            return;
        }
        NavMapManager.getInstance().setNaviMapMode(mapTypeEnum.getType());
    }

    public void showInfoWindow(InfoWindow infoWindow) {
        getMapView().getMap().showInfoWindow(infoWindow);
    }

    public void unRegisterLongLink() {
        BNLongLink.unRegisterLongLinkInitCallBack(this.mLongLinkInitCallBack);
        this.mLongLinkInitCallBack = null;
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void zoomIn() {
        C6803d.m34416j().m34427f();
    }

    @Override // com.baidu.navisdk.adapter.IBNMapManager
    public void zoomOut() {
        C6803d.m34416j().m34428g();
    }
}
