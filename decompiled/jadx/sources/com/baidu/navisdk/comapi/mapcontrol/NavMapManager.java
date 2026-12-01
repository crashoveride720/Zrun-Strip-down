package com.baidu.navisdk.comapi.mapcontrol;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import com.baidu.baidunavis.maplayer.C3584a;
import com.baidu.mapframework.common.mapview.BaseMapViewListener;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.page.C5201a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.map.C7527a;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.CaptureMapListener;
import com.baidu.platform.comapi.map.InnerOverlay;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapViewListener;
import com.baidu.platform.comapi.map.NaviMapGestureAdapter;
import com.baidu.platform.comapi.map.NaviMapViewListener;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class NavMapManager {
    private static final int SlideBarConstant_NORMAL_MODE = 1;
    private static final int SlideBarConstant_SALLATE_MODE = 2;
    private static final String TAG = "NavMapManager";
    private boolean mBaseMapListenerModified;
    private MapViewListener mBaseMapViewListener;
    private boolean mInited;
    private MapController mMapController;
    private int[] mMapOverlays2BClosedInNavi;
    private int[] mMapOverlays2BClosedInRoute;
    private SparseArray<Boolean> mMapOverlaysChangeLog;
    private MapSurfaceView mMapView;
    private NaviMapViewListener mNaviMapViewListener;
    private Object mSyncObj;
    private NaviMapGestureAdapter naviMapGestureAdapter;

    public static class Holder {
        private static NavMapManager sInstance = new NavMapManager();
    }

    private NavMapManager() {
        this.mSyncObj = new Object();
        this.mMapView = null;
        this.mMapController = null;
        this.mBaseMapViewListener = null;
        this.mInited = false;
        this.mBaseMapListenerModified = false;
        this.mMapOverlays2BClosedInNavi = new int[]{7, 20, 12};
        this.mMapOverlays2BClosedInRoute = new int[]{20};
        this.mMapOverlaysChangeLog = new SparseArray<>();
        this.mNaviMapViewListener = new NaviMapViewListener() { // from class: com.baidu.navisdk.comapi.mapcontrol.NavMapManager.1
            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public void onAction(int i10, Object obj) {
                C7527a.m39924c().m39927a(i10, obj);
            }

            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public boolean onItemClick(String str, int i10, int i11) {
                EnumC7268i enumC7268i = EnumC7268i.MAP;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(NavMapManager.TAG, "onItemClick: mapObjJson --> " + str);
                }
                return C7527a.m39924c().m39930a(str, i10, i11);
            }

            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public void onMapAnimationFinish() {
                C7527a.m39924c().m39926a();
            }

            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public void onMapRenderModeChange(int i10) {
            }

            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public Point onTapInterception(Point point) {
                if (point == null) {
                    return null;
                }
                C7505c c7505cM39925a = C7527a.m39924c().m39925a(new C7505c(point.getIntX(), point.getIntY()));
                if (c7505cM39925a != null) {
                    point.setIntX(c7505cM39925a.m39801c());
                    point.setIntY(c7505cM39925a.m39802d());
                }
                return point;
            }

            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public void resizeScreen(int i10, int i11) {
                BNMapController.getInstance().resizeScreen(i10, i11);
            }
        };
        this.naviMapGestureAdapter = null;
    }

    public static NavMapManager getInstance() {
        return Holder.sInstance;
    }

    private InnerOverlay getMapOverlay(int i10) {
        try {
            return (InnerOverlay) C3584a.m15515h().m15524b().getOverlay(i10);
        } catch (Exception e10) {
            if (!LogUtil.LOGGABLE) {
                return null;
            }
            LogUtil.printException(TAG, e10);
            return null;
        }
    }

    private int getNaviMapMode(int i10) {
        if (i10 == 30) {
            return 3;
        }
        switch (i10) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
            case 6:
                return 100;
            default:
                return 0;
        }
    }

    private void logChangeLog() {
        if (LogUtil.LOGGABLE) {
            for (int i10 = 0; i10 < this.mMapOverlaysChangeLog.size(); i10++) {
                int iKeyAt = this.mMapOverlaysChangeLog.keyAt(i10);
                LogUtil.m37974e(TAG, "logChangeLog: --> key: " + iKeyAt + ", value: " + this.mMapOverlaysChangeLog.get(iKeyAt).booleanValue());
            }
        }
    }

    public void addMapObserver(BNMapObserver bNMapObserver) {
        if (bNMapObserver != null) {
            C7527a.m39924c().m39929a(bNMapObserver);
        }
    }

    public void addNaviMapListener() {
        LogUtil.m37974e(TAG, "addNaviMapListener: --> ");
        init();
        MapController mapController = this.mMapController;
        if (mapController == null || this.mMapView == null) {
            return;
        }
        mapController.setNaviMapViewListener(this.mNaviMapViewListener);
        NaviMapGestureAdapter naviMapGestureAdapter = this.naviMapGestureAdapter;
        if (naviMapGestureAdapter != null) {
            this.mMapView.removeSimpleOnGestureListener(naviMapGestureAdapter);
        } else {
            NaviMapGestureAdapter naviMapGestureAdapter2 = new NaviMapGestureAdapter();
            this.naviMapGestureAdapter = naviMapGestureAdapter2;
            naviMapGestureAdapter2.setMapController(this.mMapController);
        }
        this.mMapView.addSimpleOnGestureListener(this.naviMapGestureAdapter);
    }

    public void clearLocationIcon() {
        LogUtil.m37974e(TAG, "NMM.clearLocationIcon()");
        if (C3584a.m15515h().m15524b() != null) {
            C3584a.m15515h().m15524b().clearDefaultLocationLayerData(new Bundle());
        }
    }

    @Deprecated
    public void closeBlackLayer() {
    }

    public void deleteMapObserver(BNMapObserver bNMapObserver) {
        if (bNMapObserver != null) {
            C7527a.m39924c().m39932b(bNMapObserver);
        }
    }

    public void fullviewForCarResult(int i10, int i11, int i12, int i13) {
        BNMapController.getInstance().resetRouteDetailIndex();
    }

    public MapController getBaseMapController() {
        return this.mMapController;
    }

    public void getMapScreenshot(final String str, final Handler handler, final int i10) {
        MapController mapController = this.mMapController;
        if (mapController == null || str == null || handler == null) {
            return;
        }
        try {
            mapController.setCaptureMapListener(new CaptureMapListener() { // from class: com.baidu.navisdk.comapi.mapcontrol.NavMapManager.2
                @Override // com.baidu.platform.comapi.map.CaptureMapListener
                public void onGetCaptureMap(boolean z10) {
                    LogUtil.m37974e(NavMapManager.TAG, "onGetCaptureMap: isCapOk --> " + z10);
                    Message messageObtainMessage = handler.obtainMessage(i10);
                    if (z10) {
                        messageObtainMessage.obj = BitmapFactory.decodeFile(str);
                    } else {
                        messageObtainMessage.obj = null;
                    }
                    messageObtainMessage.sendToTarget();
                }
            });
            this.mMapController.saveScreenToLocal(str);
        } catch (Exception unused) {
        }
    }

    public void handleMapOverlays(int i10) {
        LogUtil.m37974e(TAG, "handleMapOverlays: naviMapMode --> " + i10);
        if (i10 == 0) {
            resetMapOverlays();
            return;
        }
        if (i10 == 100) {
            for (int i11 : this.mMapOverlays2BClosedInRoute) {
                if (isOverlayShowing(i11)) {
                    this.mMapOverlaysChangeLog.put(i11, Boolean.TRUE);
                    setMapOverlayShow(i11, false);
                }
            }
            logChangeLog();
            return;
        }
        for (int i12 : this.mMapOverlays2BClosedInNavi) {
            if (isOverlayShowing(i12)) {
                this.mMapOverlaysChangeLog.put(i12, Boolean.TRUE);
                setMapOverlayShow(i12, false);
            }
        }
        logChangeLog();
    }

    public void handleMapThemeAndScene(int i10) {
        int naviMapMode = getNaviMapMode(i10);
        if (naviMapMode == 1 || naviMapMode == 2 || naviMapMode == 3) {
            closeBlackLayer();
        } else {
            resetBlackLayer();
        }
        boolean z10 = naviMapMode == 1 || naviMapMode == 2 || naviMapMode == 3 || naviMapMode == 4 || naviMapMode == 5 || naviMapMode == 30;
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        enumC7268i.m38104a("handleMapThemeAndScene:" + i10 + ", mapMode:" + naviMapMode + ", mapToNav:" + z10);
        if (z10) {
            if (!NavMapModeManager.getInstance().keyHasCached(NavMapModeManager.CACHE_COMMON_NAVI_PAGE)) {
                NavMapModeManager.getInstance().cacheMapMode(NavMapModeManager.CACHE_COMMON_NAVI_PAGE);
            }
            handleMapOverlays(naviMapMode);
            setNaviMapMode(naviMapMode);
            return;
        }
        setNaviMapMode(naviMapMode);
        NavMapModeManager.getInstance().restoreMapMode(NavMapModeManager.CACHE_COMMON_NAVI_PAGE);
        handleMapOverlays(naviMapMode);
        int iM24612a = C5201a.m24611b().m24612a();
        if (enumC7268i.m38123e()) {
            enumC7268i.m38127g("handleMapThemeAndScene: lastPageType --> " + iM24612a);
        }
        if (iM24612a == 1 || iM24612a == 4) {
            syncMapTraffic();
        }
    }

    public void handleRoadCondition(int i10) {
        if (i10 == 0 || i10 >= 100) {
            BNRoutePlaner.getInstance().m20482a(false);
        } else {
            BNRoutePlaner.getInstance().m20482a(true);
        }
    }

    public void init() {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a(TAG, "init,mInited:" + this.mInited);
        }
        if (this.mInited) {
            return;
        }
        try {
            synchronized (this.mSyncObj) {
                try {
                    if (enumC7268i.m38111a()) {
                        enumC7268i.m38105a(TAG, "init,synchronized,mInited:" + this.mInited);
                    }
                    if (this.mInited) {
                        return;
                    }
                    if (this.mMapView == null) {
                        this.mMapView = C3584a.m15515h().m15524b();
                    }
                    this.mMapController = this.mMapView.getController();
                    Bundle bundle = new Bundle();
                    bundle.putInt(BNMapController.BNMapConfigParams.KEY_SCREEN_WIDTH, this.mMapView.getWidth());
                    bundle.putInt(BNMapController.BNMapConfigParams.KEY_SCREEN_HEIGHT, this.mMapView.getHeight());
                    C7527a.m39924c().m39928a(C4665a.m20958c().m20959a(), bundle);
                    BNMapController.getInstance().showLayer(9, false);
                    C4547a.getInstance().m20138c(BNCommSettingManager.getInstance().getNaviDayAndNightMode());
                    if (!this.mMapController.getMapClickEnable()) {
                        this.mMapController.setMapClickEnable(true);
                    }
                    this.mInited = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.mInited = false;
            EnumC7268i enumC7268i2 = EnumC7268i.MAP;
            if (enumC7268i2.m38111a()) {
                enumC7268i2.m38105a(TAG, "NavMapManager init crash :" + th3.getCause());
                enumC7268i2.m38105a(TAG, "NavMapManager init crash :" + th3.getMessage());
            }
        }
    }

    public boolean isMapConfigTrafficOn() {
        MapSurfaceView mapSurfaceView = this.mMapView;
        if (mapSurfaceView != null) {
            return mapSurfaceView.isTraffic();
        }
        return false;
    }

    public boolean isOverlayShowing(int i10) {
        InnerOverlay mapOverlay = getMapOverlay(i10);
        if (mapOverlay == null) {
            if (!LogUtil.LOGGABLE) {
                return false;
            }
            LogUtil.m37974e(TAG, "isOverlayShowing: --> showing: false, mapOverlayId: " + i10);
            return false;
        }
        boolean zIsOverlayShow = mapOverlay.IsOverlayShow();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "isOverlayShowing: --> showing: " + zIsOverlayShow + ", overlay: " + mapOverlay);
        }
        return zIsOverlayShow;
    }

    public void removeNaviMapListener() {
        LogUtil.m37974e(TAG, "removeNaviMapListener: --> ");
        MapController mapController = this.mMapController;
        if (mapController == null || this.mMapView == null) {
            return;
        }
        mapController.setNaviMapViewListener(null);
        NaviMapGestureAdapter naviMapGestureAdapter = this.naviMapGestureAdapter;
        if (naviMapGestureAdapter != null) {
            this.mMapView.removeSimpleOnGestureListener(naviMapGestureAdapter);
        }
    }

    public void resetBaseMapViewListener() {
        if (this.mMapController == null || !this.mBaseMapListenerModified) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "resetBaseMapViewListener,mBaseMapViewListener:" + this.mBaseMapViewListener);
        }
        this.mBaseMapListenerModified = false;
        this.mMapController.setMapViewListener(this.mBaseMapViewListener);
    }

    @Deprecated
    public void resetBlackLayer() {
    }

    public void resetMapOverlays() {
        MapStatus mapStatus;
        LogUtil.m37974e(TAG, "resetMapOverlays: --> ");
        for (int i10 : this.mMapOverlays2BClosedInNavi) {
            SparseArray<Boolean> sparseArray = this.mMapOverlaysChangeLog;
            Boolean bool = Boolean.FALSE;
            if (sparseArray.get(i10, bool).booleanValue()) {
                this.mMapOverlaysChangeLog.put(i10, bool);
                setMapOverlayShow(i10, true);
            }
        }
        MapSurfaceView mapSurfaceView = this.mMapView;
        if (mapSurfaceView != null && (mapStatus = mapSurfaceView.getMapStatus()) != null) {
            mapStatus.overlooking = 0.0d;
            mapStatus.rotation = 0;
            mapStatus.xOffset = LlmConfig.TEMPERATURE_MIN;
            mapStatus.yOffset = LlmConfig.TEMPERATURE_MIN;
            this.mMapView.setMapStatus(mapStatus);
        }
        logChangeLog();
        LogUtil.m37974e(TAG, "resetMapOverlays: --> end");
    }

    @Deprecated
    public void restoreMapLayer() {
    }

    public void set3DGestureEnable(boolean z10) {
        if (this.mMapController != null) {
            LogUtil.m37974e(TAG, "set3DGestureEnable: enable --> " + z10);
            this.mMapController.set3DGestureEnable(z10);
        }
    }

    public void setBaseMapViewListener(BaseMapViewListener baseMapViewListener) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setBaseMapViewListener,baseMapViewListener:" + baseMapViewListener);
        }
        MapController mapController = this.mMapController;
        if (mapController != null) {
            this.mBaseMapListenerModified = true;
            this.mBaseMapViewListener = mapController.getMapViewListener();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "setBaseMapViewListener,mBaseMapViewListener:" + this.mBaseMapViewListener);
            }
            this.mMapController.setMapViewListener(baseMapViewListener);
        }
    }

    public void setMapOverlayShow(int i10, boolean z10) {
        InnerOverlay mapOverlay = getMapOverlay(i10);
        if (mapOverlay != null) {
            mapOverlay.SetOverlayShow(z10);
            mapOverlay.UpdateOverlay();
        }
    }

    public void setNaviMapMode(int i10) {
        LogUtil.m37974e(TAG, "setNaviMapMode: naviMapMode --> " + i10);
        if (i10 >= 100) {
            BNMapController.getInstance().setNaviMapMode(0);
        } else {
            BNMapController.getInstance().setNaviMapMode(i10);
        }
    }

    public boolean setOverlookGestureEnable(boolean z10) {
        MapController mapController = this.mMapController;
        if (mapController == null) {
            return false;
        }
        mapController.setOverlookGestureEnable(z10);
        return true;
    }

    @Deprecated
    public void setScreenShow(int i10, int i11, int i12, int i13) {
        LogUtil.m37974e(TAG, "setScreenShow " + i10 + SystemInfoUtil.COMMA + i11 + SystemInfoUtil.COMMA + i13 + SystemInfoUtil.COMMA + i12);
        BNMapController.getInstance().setMapShowScreenRect(ScreenUtil.getInstance().dip2px(i12), ScreenUtil.getInstance().dip2px(i10), ScreenUtil.getInstance().getWidthPixels() - ScreenUtil.getInstance().dip2px(i13), ScreenUtil.getInstance().getHeightPixels() - ScreenUtil.getInstance().dip2px(i11));
    }

    public void syncMapTraffic() {
        if (this.mMapView != null) {
            boolean zIsMapConfigTrafficOn = isMapConfigTrafficOn();
            LogUtil.m37974e(TAG, "syncMapTraffic: isMapConfigTrafficOn --> " + zIsMapConfigTrafficOn);
            this.mMapView.forceSetTraffic(zIsMapConfigTrafficOn);
        }
    }

    public void unInit() {
        try {
            synchronized (this.mSyncObj) {
                try {
                    LogUtil.m37974e(TAG, "unInit: --> ");
                    C7527a.m39924c().m39931b();
                    if (this.mMapController != null) {
                        this.mMapController.setMapThemeScene(1, isMapConfigTrafficOn() ? 5 : 0, new Bundle());
                        this.mMapController.setOverlookGestureEnable(true);
                    }
                    set3DGestureEnable(C4666b.m21019a0());
                    resetMapOverlays();
                    this.mInited = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.mInited = false;
            LogUtil.m37974e(TAG, "unInit: Exception --> " + th3.getMessage());
        }
    }
}
