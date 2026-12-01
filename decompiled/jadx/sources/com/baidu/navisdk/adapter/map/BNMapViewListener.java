package com.baidu.navisdk.adapter.map;

import android.os.Bundle;
import com.baidu.baidunavis.baseline.BNOuterMapViewManager;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.navisdk.C4664f;
import com.baidu.navisdk.adapter.impl.BNRouteResultManager;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.C5294d;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comjni.tools.JNITools;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.ItemizedOverlay;
import com.baidu.platform.comapi.map.ItsMapObj;
import com.baidu.platform.comapi.map.MapObj;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapViewListener;
import com.baidu.platform.comapi.map.Overlay;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BNMapViewListener implements MapViewListener {
    private static final String TAG = "BNMapViewListener";

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickPolymericMapObj(List<MapObj> list) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickSdkMapObj(int i10, JSONObject jSONObject) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickStreetArrow(MapObj mapObj) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickStreetSurface(MapObj mapObj) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedBackground(int i10, int i11) {
        C7505c c7505cM15548a = C3588e.m15545k().m15548a(i10, i11);
        if (c7505cM15548a == null) {
            return;
        }
        Bundle bundleBd09mcToGcj02 = JNITools.Bd09mcToGcj02(c7505cM15548a.m39801c(), c7505cM15548a.m39802d());
        C4664f.m20956a().onMapClicked(bundleBd09mcToGcj02.getDouble("LLy"), bundleBd09mcToGcj02.getDouble("LLx"));
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedItem(int i10, GeoPoint geoPoint, long j10) {
        if (EnumC7268i.f34756h0) {
            EnumC7268i.OPEN_SDK.m38126f(TAG, "onClickedItem");
        }
        MapSurfaceView gLSurfaceView = BNOuterMapViewManager.getInstance().getGLSurfaceView();
        ArrayList<Overlay> arrayList = new ArrayList(gLSurfaceView.getOverlays());
        if (arrayList.isEmpty()) {
            if (EnumC7268i.f34756h0) {
                EnumC7268i.OPEN_SDK.m38126f(TAG, "overlays.isEmpty");
                return;
            }
            return;
        }
        if (EnumC7268i.f34756h0) {
            EnumC7268i.OPEN_SDK.m38126f(TAG, "overlays" + arrayList.size());
        }
        for (Overlay overlay : arrayList) {
            if (overlay.mType != 27) {
                if (EnumC7268i.f34756h0) {
                    EnumC7268i.OPEN_SDK.m38126f(TAG, "overlays != EMAP_ITEM");
                }
            } else if (geoPoint != null && (overlay instanceof ItemizedOverlay)) {
                ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
                boolean zOnTap = itemizedOverlay.onTap(geoPoint, gLSurfaceView);
                if (EnumC7268i.f34756h0) {
                    EnumC7268i.OPEN_SDK.m38126f(TAG, "overlays flag" + zOnTap);
                }
                if (!zOnTap && i10 != -1 && j10 == overlay.mLayerID) {
                    if (EnumC7268i.f34756h0) {
                        EnumC7268i.OPEN_SDK.m38126f(TAG, "onTap：" + i10);
                    }
                    itemizedOverlay.onTap(i10);
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedItsMapObj(List<ItsMapObj> list) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedMapObj(List<MapObj> list) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedOPPoiEventMapObj(MapObj mapObj) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedParticleEventMapObj(List<MapObj> list) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedPoiObj(List<MapObj> list) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedPopup(int i10) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedRouteLabelObj(List<MapObj> list) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedRouteObj(List<MapObj> list) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedStreetIndoorPoi(MapObj mapObj) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedStreetPopup(String str) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedTrafficUgcEventMapObj(MapObj mapObj, boolean z10) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedUniversalLayerPoiEventMapObj(List<MapObj> list) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onMapAnimationFinish() {
        C5294d c5294dM18805b = BNRouteResultManager.m18796f().m18805b();
        if (c5294dM18805b != null) {
            c5294dM18805b.m25201b(BNRouteResultManager.m18796f().m18801a());
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewListener
    public void onClickedItem(int i10, int i11, GeoPoint geoPoint, long j10) {
        if (EnumC7268i.f34756h0) {
            EnumC7268i.OPEN_SDK.m38126f(TAG, "onClickedItem" + geoPoint);
        }
        MapSurfaceView gLSurfaceView = BNOuterMapViewManager.getInstance().getGLSurfaceView();
        ArrayList<Overlay> arrayList = new ArrayList(gLSurfaceView.getOverlays());
        if (arrayList.isEmpty()) {
            return;
        }
        for (Overlay overlay : arrayList) {
            if (overlay.mType == 27 && geoPoint != null && (overlay instanceof ItemizedOverlay)) {
                ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
                if (!itemizedOverlay.onTap(geoPoint, gLSurfaceView) && i10 != -1 && i11 != -1 && j10 == overlay.mLayerID) {
                    if (EnumC7268i.f34756h0) {
                        EnumC7268i.OPEN_SDK.m38126f(TAG, "onTap：geoPoint = " + geoPoint);
                    }
                    itemizedOverlay.onTap(i10, i11, geoPoint);
                }
            }
        }
    }
}
