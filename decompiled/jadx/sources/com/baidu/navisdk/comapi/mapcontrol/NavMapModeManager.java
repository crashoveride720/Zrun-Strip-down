package com.baidu.navisdk.comapi.mapcontrol;

import android.os.Bundle;
import com.baidu.baidunavis.maplayer.C3584a;
import com.baidu.mapframework.common.mapview.MapViewFactory;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.C7405r;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.MapSurfaceView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class NavMapModeManager {
    public static final String CACHE_COMMON_NAVI_PAGE = "cache_common_navi_page";
    public static final boolean NAV_THEME_SCENE_BYSELF = false;
    private static final String TAG = "NavMapModeManager";
    private static NavMapModeManager self;
    private int cacheMapTheme = -99;
    private int cacheMapScene = -99;
    private boolean cacheIsOverlookGestureEnable = true;
    private final HashMap<String, CacheMode> cacheModes = new HashMap<>();

    public static class CacheMode {
        public int cacheMapTheme = -99;
        public int cacheMapScene = -99;
        public boolean cacheIsOverlookGestureEnable = true;
    }

    private NavMapModeManager() {
    }

    private boolean checkCacheOK() {
        int i10;
        int i11 = this.cacheMapTheme;
        return i11 >= 0 && i11 != 9 && (i10 = this.cacheMapScene) >= 0 && i10 != 2;
    }

    public static void destroy() {
        NavMapModeManager navMapModeManager = self;
        if (navMapModeManager != null) {
            navMapModeManager.reset();
        }
    }

    public static NavMapModeManager getInstance() {
        if (self == null) {
            self = new NavMapModeManager();
        }
        return self;
    }

    private int getTheme() {
        int i10 = this.cacheMapTheme;
        if (i10 == 1 || i10 == 3) {
            return i10;
        }
        return 1;
    }

    private void restoreMapMode(boolean z10) {
        int i10;
        EnumC7268i.MAP.m38104a("restoreMapMode " + z10);
        MapSurfaceView mapSurfaceViewM15524b = C3584a.m15515h().m15524b();
        C4666b.m21062g(true);
        int i11 = this.cacheMapTheme;
        int i12 = 0;
        if (i11 < 0 || (i10 = this.cacheMapScene) < 0) {
            if (z10 && i11 >= 0 && mapSurfaceViewM15524b != null) {
                setMapTheme(i11);
            }
            int i13 = this.cacheMapScene;
            if (i13 >= 0) {
                if (z10) {
                    if (i13 == 0 || i13 == 5) {
                        setMapSceneForce(MapViewFactory.getInstance().getMapView().isTraffic() ? 5 : 0);
                    } else {
                        setMapSceneForce(i13);
                    }
                }
                if (mapSurfaceViewM15524b != null) {
                    mapSurfaceViewM15524b.getController().setOverlookGestureEnable(this.cacheIsOverlookGestureEnable);
                }
            }
        } else if (mapSurfaceViewM15524b != null) {
            if (i10 != 0 && i10 != 5) {
                i12 = i10;
            } else if (C3584a.m15515h().m15524b().isTraffic()) {
                i12 = 5;
            }
            if (z10) {
                setMapThemeScene(this.cacheMapTheme, i12);
            }
            mapSurfaceViewM15524b.getController().setOverlookGestureEnable(this.cacheIsOverlookGestureEnable);
            LogUtil.m37974e(TAG, "restoreMapMode() theme=" + this.cacheMapTheme + ", scene=" + i12 + ", over=" + this.cacheIsOverlookGestureEnable);
        }
        NavMapManager.getInstance().resetBlackLayer();
    }

    public void cacheMapMode(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        CacheMode cacheMode = new CacheMode();
        MapSurfaceView mapSurfaceViewM15524b = C3584a.m15515h().m15524b();
        if (mapSurfaceViewM15524b != null) {
            cacheMode.cacheMapTheme = mapSurfaceViewM15524b.getController().getMapTheme();
            cacheMode.cacheMapScene = 0;
            cacheMode.cacheIsOverlookGestureEnable = mapSurfaceViewM15524b.getController().isOverlookGestureEnable();
            if (cacheMode.cacheMapTheme == 9) {
                cacheMode.cacheMapTheme = 1;
            }
            int i10 = cacheMode.cacheMapScene;
            if (i10 == 2 || isNaviScene(i10)) {
                cacheMode.cacheMapScene = 0;
            }
        } else {
            cacheMode.cacheMapScene = -99;
            cacheMode.cacheIsOverlookGestureEnable = true;
        }
        LogUtil.m37974e(TAG, "cacheMapMode: --> cacheKey: " + str + ", theme: " + cacheMode.cacheMapTheme + ", scene: " + cacheMode.cacheMapScene);
        this.cacheModes.put(str, cacheMode);
    }

    public void changeMapObserver(BNMapObserver bNMapObserver, boolean z10) {
        if (z10) {
            NavMapManager.getInstance().deleteMapObserver(bNMapObserver);
        } else {
            NavMapManager.getInstance().addMapObserver(bNMapObserver);
        }
    }

    public void changeMode(boolean z10, BNMapObserver bNMapObserver, boolean z11) {
        boolean zIsMapConfigTrafficOn;
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        boolean z12 = abstractC4714bM21157g != null && abstractC4714bM21157g.mo21251y0();
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        enumC7268i.m38104a("changeMode f " + z10 + ",nav" + z12);
        if (z12) {
            return;
        }
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(TAG, "changeMode cacheMapTheme=" + this.cacheMapTheme + ", isDrawRouteByMap:" + z11);
        }
        MapSurfaceView mapSurfaceViewM15524b = C3584a.m15515h().m15524b();
        if (!z11 || z10) {
            if (C4820j.m21710e() && this.cacheMapScene != 5 && C4820j.m21710e() && (zIsMapConfigTrafficOn = NavMapManager.getInstance().isMapConfigTrafficOn())) {
                MapViewFactory.getInstance().getMapView().setTraffic(zIsMapConfigTrafficOn);
            }
            C4666b.m21062g(false);
            NavMapManager.getInstance().addNaviMapListener();
            NavMapManager.getInstance().handleMapOverlays(5);
            NavMapManager.getInstance().setNaviMapMode(5);
            NavMapManager.getInstance().handleRoadCondition(5);
            NavMapManager.getInstance().addMapObserver(bNMapObserver);
        } else {
            NavMapManager.getInstance().removeNaviMapListener();
            NavMapManager.getInstance().handleRoadCondition(0);
            NavMapManager.getInstance().setNaviMapMode(0);
            NavMapManager.getInstance().handleMapOverlays(0);
            NavMapManager.getInstance().deleteMapObserver(bNMapObserver);
            if (BNRoutePlaner.getInstance().m20504i() == 2 || BNRoutePlaner.getInstance().m20504i() == 3) {
                mapSurfaceViewM15524b.getController().setOverlookGestureEnable(this.cacheIsOverlookGestureEnable);
            } else {
                restoreMapMode(true);
            }
        }
        BNRouteGuider.getInstance().setBrowseStatus(true);
        if (mapSurfaceViewM15524b != null) {
            mapSurfaceViewM15524b.getController().setOverlookGestureEnable(false);
            MapStatus mapStatus = mapSurfaceViewM15524b.getMapStatus();
            if (mapStatus != null) {
                mapStatus.overlooking = 0.0d;
                mapStatus.rotation = 0;
                mapSurfaceViewM15524b.setMapStatus(mapStatus);
            }
        }
        if (LogUtil.LOGGABLE) {
            String str = TAG;
            StringBuilder sb2 = new StringBuilder("changeMode() theme=");
            int i10 = this.cacheMapTheme;
            sb2.append(i10 >= 0 ? i10 : 1);
            sb2.append(", scene=2, over=");
            sb2.append(this.cacheIsOverlookGestureEnable);
            LogUtil.m37974e(str, sb2.toString());
            LogUtil.printCallStack();
        }
    }

    public int getCurrentMapTheme() {
        MapSurfaceView mapSurfaceViewM15524b = C3584a.m15515h().m15524b();
        if (mapSurfaceViewM15524b != null) {
            return mapSurfaceViewM15524b.getController().getMapTheme();
        }
        return 1;
    }

    public boolean isNaviScene(int i10) {
        return i10 >= 8 && i10 <= 19;
    }

    public void justChangeThemeScene(boolean z10) {
        C3584a.m15515h().m15524b();
        if (z10) {
            NavMapManager.getInstance().setNaviMapMode(0);
        } else {
            NavMapManager.getInstance().setNaviMapMode(5);
        }
        String str = TAG;
        StringBuilder sb2 = new StringBuilder("justChangeThemeScene() theme=");
        int i10 = this.cacheMapTheme;
        if (i10 < 0) {
            i10 = 1;
        }
        sb2.append(i10);
        sb2.append(", scene=2, over=");
        sb2.append(this.cacheIsOverlookGestureEnable);
        LogUtil.m37974e(str, sb2.toString());
    }

    public boolean keyHasCached(String str) {
        if (str != null && str.length() != 0 && this.cacheModes.containsKey(str)) {
            LogUtil.m37974e(TAG, "keyHasCached: true --> key: ".concat(str));
            return true;
        }
        LogUtil.m37974e(TAG, "keyHasCached: false --> key: " + str);
        return false;
    }

    public void reset() {
        this.cacheMapTheme = -99;
        this.cacheMapScene = -99;
        this.cacheIsOverlookGestureEnable = true;
        this.cacheModes.clear();
    }

    public void setMapScene(int i10) {
        LogUtil.m37974e(TAG, "setMapScene.scene=" + i10);
        if (C3584a.m15515h().m15524b() != null) {
            C3584a.m15515h().m15524b().getController().setMapScene(i10);
        }
    }

    public void setMapSceneByJNI(int i10) {
        LogUtil.m37974e(TAG, "setMapSceneByJNI.scene=" + i10);
        if (MapViewFactory.getInstance().getMapView() != null) {
            MapViewFactory.getInstance().getMapView().getController().setMapScene(i10);
        }
    }

    public void setMapSceneForce(int i10) {
        LogUtil.m37974e(TAG, "setMapSceneForce.scene=" + i10);
        if (C3584a.m15515h().m15524b() != null) {
            C3584a.m15515h().m15524b().getController().forceSetMapScene(i10);
        }
    }

    public void setMapTheme(int i10) {
        LogUtil.m37974e(TAG, "setMapTheme.theme=" + i10);
        if (C3584a.m15515h().m15524b() != null) {
            C3584a.m15515h().m15524b().getController().setMapTheme(i10, new Bundle());
        }
    }

    public void setMapThemeByJNI(int i10) {
        LogUtil.m37974e(TAG, "setMapThemeByJNI.theme=" + i10);
        if (C3584a.m15515h().m15524b() != null) {
            C3584a.m15515h().m15524b().getController().setMapTheme(i10, new Bundle());
        }
    }

    public void setMapThemeScene(int i10, int i11) {
        LogUtil.m37974e(TAG, "setMapThemeScene.theme=" + i10 + ", scene=" + i11);
        if (C3584a.m15515h().m15524b() != null) {
            C3584a.m15515h().m15524b().getController().setMapThemeScene(i10, i11, new Bundle());
        }
    }

    public void setMapThemeSceneByJNI(int i10, int i11) {
        LogUtil.m37974e(TAG, "setMapThemeSceneByJNI.theme=" + i10 + ", scene=" + i11 + ", self=false");
        if (MapViewFactory.getInstance().getMapView() != null) {
            C3584a.m15515h().m15524b().getController().setMapThemeScene(i10, i11, new Bundle());
        }
    }

    public void setMapThemeSceneForce(int i10, int i11) {
        LogUtil.m37974e(TAG, "setMapThemeSceneForce.theme=" + i10 + ", scene=" + i11);
        if (C3584a.m15515h().m15524b() != null) {
            C3584a.m15515h().m15524b().getController().forceSetMapThemeScene(i10, i11, new Bundle());
        }
    }

    public boolean setPreRoutePlanStatus(boolean z10) {
        return BNMapController.getInstance().setPreRoutePlanStatus(z10);
    }

    public void changeMapObserver(BNMapObserver bNMapObserver) {
        changeMapObserver(bNMapObserver, false);
    }

    public void justChangeThemeScene() {
        justChangeThemeScene(false);
    }

    public void cacheMapMode() {
        if (checkCacheOK()) {
            return;
        }
        MapSurfaceView mapSurfaceViewM15524b = C3584a.m15515h().m15524b();
        if (mapSurfaceViewM15524b != null) {
            this.cacheMapTheme = mapSurfaceViewM15524b.getController().getMapTheme();
            this.cacheMapScene = 0;
            this.cacheIsOverlookGestureEnable = mapSurfaceViewM15524b.getController().isOverlookGestureEnable();
            if (this.cacheMapTheme == 9) {
                this.cacheMapTheme = 1;
            }
            if (this.cacheMapTheme == 0) {
                this.cacheMapTheme = 1;
            }
            int i10 = this.cacheMapScene;
            if (i10 == 2 || isNaviScene(i10)) {
                this.cacheMapScene = 0;
                return;
            }
            return;
        }
        this.cacheMapScene = -99;
        this.cacheIsOverlookGestureEnable = true;
    }

    public void restoreMapMode() {
        restoreMapMode(false);
    }

    public void restoreMapMode(String str) {
        CacheMode cacheMode;
        int i10;
        if (str == null || str.length() == 0 || !this.cacheModes.containsKey(str) || (cacheMode = this.cacheModes.get(str)) == null) {
            return;
        }
        C7405r.m39028a(0, "map_setmpamode_start", System.currentTimeMillis());
        MapSurfaceView mapSurfaceViewM15524b = C3584a.m15515h().m15524b();
        if (cacheMode.cacheMapTheme < 0 || (i10 = cacheMode.cacheMapScene) < 0) {
            if (cacheMode.cacheMapScene >= 0 && mapSurfaceViewM15524b != null) {
                mapSurfaceViewM15524b.getController().setOverlookGestureEnable(cacheMode.cacheIsOverlookGestureEnable);
            }
        } else if (mapSurfaceViewM15524b != null) {
            if (i10 == 0 || i10 == 5) {
                C3584a.m15515h().m15524b().isTraffic();
            }
            mapSurfaceViewM15524b.getController().setOverlookGestureEnable(cacheMode.cacheIsOverlookGestureEnable);
        }
        this.cacheModes.remove(str);
    }

    public void changeMode(boolean z10, BNMapObserver bNMapObserver) {
        changeMode(z10, bNMapObserver, false);
    }
}
