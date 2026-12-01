package com.baidu.mapapi.bikenavi;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.mapapi.bikenavi.adapter.IBAuthListener;
import com.baidu.mapapi.bikenavi.adapter.IBEngineInitListener;
import com.baidu.mapapi.bikenavi.adapter.IBNaviCalcRouteListener;
import com.baidu.mapapi.bikenavi.adapter.IBNaviStatusListener;
import com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener;
import com.baidu.mapapi.bikenavi.adapter.IBRoutePlanListener;
import com.baidu.mapapi.bikenavi.adapter.IBTTSPlayer;
import com.baidu.mapapi.bikenavi.adapter.IBikeNaviLocationListener;
import com.baidu.mapapi.bikenavi.controllers.BNavigatorWrapper;
import com.baidu.mapapi.bikenavi.controllers.UnsupportedBikeNaviException;
import com.baidu.mapapi.bikenavi.controllers.p079a.C3764a;
import com.baidu.mapapi.bikenavi.model.BikeExtraNaviMode;
import com.baidu.mapapi.bikenavi.model.BikeLightNaviManager;
import com.baidu.mapapi.bikenavi.model.BikeNaviDisplayOption;
import com.baidu.mapapi.bikenavi.model.BikeNaviLocationResult;
import com.baidu.mapapi.bikenavi.model.BikeNaviRotateMode;
import com.baidu.mapapi.bikenavi.model.BikeNormalNaviManager;
import com.baidu.mapapi.bikenavi.model.BikeRoutePlanError;
import com.baidu.mapapi.bikenavi.model.BikeRouteResult;
import com.baidu.mapapi.bikenavi.model.MultiRouteDisplayOption;
import com.baidu.mapapi.bikenavi.params.BikeNaviLaunchParam;
import com.baidu.mapapi.bikenavi.params.BikeRouteNodeInfo;
import com.baidu.mapapi.bikenavi.params.BikeRouteNodeType;
import com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.Polyline;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.model.OverLookingMode;
import com.baidu.platform.comapi.wnplatform.model.datastruct.WLocData;
import com.baidu.platform.comapi.wnplatform.option.EngineOptions;
import com.baidu.platform.comapi.wnplatform.p216j.C7819c;
import com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7818b;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BikeNavigateHelper {

    /* JADX INFO: renamed from: a */
    private static BikeNavigateHelper f17960a;

    /* JADX INFO: renamed from: d */
    boolean f17963d;

    /* JADX INFO: renamed from: e */
    Activity f17964e;

    /* JADX INFO: renamed from: f */
    Activity f17965f;

    /* JADX INFO: renamed from: h */
    private InterfaceC7750a f17967h;

    /* JADX INFO: renamed from: i */
    private BikeLightNaviManager f17968i;

    /* JADX INFO: renamed from: j */
    private BikeNormalNaviManager f17969j;

    /* JADX INFO: renamed from: k */
    private InterfaceC7818b f17970k;

    /* JADX INFO: renamed from: c */
    private boolean f17962c = false;

    /* JADX INFO: renamed from: g */
    private boolean f17966g = false;

    /* JADX INFO: renamed from: b */
    private C3764a f17961b = new C3764a();

    private BikeNavigateHelper() {
    }

    public static BikeNavigateHelper getInstance() {
        if (f17960a == null) {
            f17960a = new BikeNavigateHelper();
        }
        return f17960a;
    }

    public void closeBackgroundDrawNavi() {
        C3764a c3764a = this.f17961b;
        if (c3764a == null) {
            return;
        }
        c3764a.m16520a();
    }

    public List<Polyline> displayRoutePlanResult(MapView mapView, MultiRouteDisplayOption multiRouteDisplayOption) {
        C3764a c3764a = this.f17961b;
        if (c3764a == null) {
            return null;
        }
        return c3764a.m16519a(mapView, multiRouteDisplayOption);
    }

    public AbsBackgroundDrawNaviLayer getBackgroundDrawNaviLayer() {
        C3764a c3764a = this.f17961b;
        if (c3764a == null) {
            return null;
        }
        return c3764a.m16536c();
    }

    public BikeNaviLocationResult getBikeNaviLocationInfo() {
        C3764a c3764a = this.f17961b;
        if (c3764a == null) {
            return null;
        }
        return c3764a.m16538d();
    }

    public BikeRouteResult getBikeNaviRouteInfo() {
        C3764a c3764a = this.f17961b;
        if (c3764a == null) {
            return null;
        }
        return c3764a.m16540e();
    }

    public List<BikeRouteResult> getBikePlanRoute() {
        C3764a c3764a = this.f17961b;
        if (c3764a == null) {
            return null;
        }
        return c3764a.m16541f();
    }

    public BikeLightNaviManager getLightNaviManager() {
        if (this.f17968i == null) {
            this.f17968i = new BikeLightNaviManager(this.f17961b);
        }
        return this.f17968i;
    }

    public MapView getNaviMap() {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            return c3764a.m16543h();
        }
        return null;
    }

    public BikeNormalNaviManager getNormalNaviManager() {
        if (this.f17969j == null) {
            this.f17969j = new BikeNormalNaviManager(this.f17961b);
        }
        return this.f17969j;
    }

    public void initNaviEngine(Context context, EngineOptions engineOptions, IBEngineInitListener iBEngineInitListener) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16523a(context, engineOptions, iBEngineInitListener);
            this.f17962c = true;
        }
    }

    public boolean isInitEngine() {
        return this.f17962c;
    }

    public void naviCalcRoute(int i10, IBNaviCalcRouteListener iBNaviCalcRouteListener) {
        if (this.f17961b == null) {
            return;
        }
        C7699b.m41013m().m41107i(i10);
        this.f17961b.m16529a(this.f17967h, i10, iBNaviCalcRouteListener);
    }

    public void naviToOverView() {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16545j();
        }
    }

    public View onCreate(Activity activity) {
        C3764a c3764a = this.f17961b;
        if (c3764a == null) {
            return null;
        }
        this.f17964e = activity;
        return c3764a.m16517a(activity);
    }

    public void onDestroy(boolean z10) {
        if (z10) {
            if (this.f17970k != null) {
                C7699b.m41013m().m41079b(this.f17970k);
            }
            this.f17968i = null;
            this.f17969j = null;
            this.f17963d = false;
            this.f17967h = null;
            if (f17960a != null) {
                f17960a = null;
            }
        }
    }

    public boolean openBackgroundDrawNavi(Context context) {
        C3764a c3764a = this.f17961b;
        if (c3764a == null) {
            return false;
        }
        return c3764a.m16534a(context);
    }

    public void pause() {
        C7699b.m41013m().m41034V();
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16547l();
        }
    }

    public void quit() {
        if (C7699b.m41013m().m41020G() != null) {
            C7699b.m41013m().m41020G().mo40271e();
        }
        C7699b.m41013m().m41085c();
        C7699b.m41013m().m41036X();
        C7699b.m41013m().m41108i0();
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16546k();
            this.f17961b = null;
        }
        this.f17963d = false;
        this.f17964e = null;
        this.f17967h = null;
        if (f17960a != null) {
            f17960a = null;
        }
    }

    public void resume() {
        Activity activity = this.f17964e;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        C7699b.m41013m().m41083b0();
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16548m();
        }
    }

    public void routePlanWithParams(BikeNaviLaunchParam bikeNaviLaunchParam, IBRoutePlanListener iBRoutePlanListener) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            if (!c3764a.m16544i()) {
                throw new UnsupportedBikeNaviException("BDMapSDKException: naviengine init failed, please init naviengine first");
            }
            if (bikeNaviLaunchParam == null || bikeNaviLaunchParam.getStartPt() == null || bikeNaviLaunchParam.getEndPt() == null) {
                throw new UnsupportedBikeNaviException("BDMapSDKException: launch param or startPt or endPt cannot be null");
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(bikeNaviLaunchParam.getStartPt());
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(bikeNaviLaunchParam.getEndPt());
            InterfaceC7750a interfaceC7750aCreate = BikeNaviLaunchParam.create();
            if (bikeNaviLaunchParam.getVehicle() == 1) {
                interfaceC7750aCreate.mo41453c(bikeNaviLaunchParam.getVehicle());
            }
            interfaceC7750aCreate.mo41447a(1);
            BNavigatorWrapper.getWNavigator().m41097f(1);
            BNavigatorWrapper.getWNavigator().m41090d(bikeNaviLaunchParam.getExtraNaviMode());
            C7699b.m41013m().m41078b(bikeNaviLaunchParam.getStartPt());
            C7699b.m41013m().m41057a(bikeNaviLaunchParam.getEndPt());
            interfaceC7750aCreate.mo41448a((int) geoPointLl2mc.getLongitudeE6(), (int) geoPointLl2mc.getLatitudeE6(), 131, "");
            interfaceC7750aCreate.mo41451b(0);
            interfaceC7750aCreate.mo41449a(new int[]{(int) geoPointLl2mc2.getLongitudeE6()}, new int[]{(int) geoPointLl2mc2.getLatitudeE6()}, new int[]{131}, (String[]) null);
            C7819c.m42086c().m42095b(interfaceC7750aCreate, iBRoutePlanListener);
        }
    }

    public void routePlanWithRouteNode(BikeNaviLaunchParam bikeNaviLaunchParam, IBRoutePlanListener iBRoutePlanListener) {
        if (bikeNaviLaunchParam == null) {
            iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.PARAM_ERROR);
            return;
        }
        C3764a c3764a = this.f17961b;
        if (c3764a == null) {
            iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.NAVI_STATUS_ERROR);
            return;
        }
        if (C7699b.m41013m().m41116r().m41974t()) {
            iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.NAVI_STATUS_ERROR);
            return;
        }
        if (!c3764a.m16544i()) {
            iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.ENGINE_STATUS_ERROR);
            return;
        }
        BikeNaviLaunchParam bikeNaviLaunchParamCopy = bikeNaviLaunchParam.copy();
        BikeRouteNodeInfo startNodeInfo = bikeNaviLaunchParamCopy.getStartNodeInfo();
        BikeRouteNodeInfo endNodeInfo = bikeNaviLaunchParamCopy.getEndNodeInfo();
        if (startNodeInfo == null || endNodeInfo == null) {
            iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.PARAM_ERROR);
            return;
        }
        BikeRouteNodeType type = startNodeInfo.getType();
        if (type != endNodeInfo.getType()) {
            iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.PARAM_ERROR);
            return;
        }
        BikeRouteNodeType bikeRouteNodeType = BikeRouteNodeType.LOCATION;
        if (type != bikeRouteNodeType && type != BikeRouteNodeType.KEYWORD) {
            iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.PARAM_ERROR);
            return;
        }
        BNavigatorWrapper.getWNavigator().m41090d(bikeNaviLaunchParamCopy.getExtraNaviMode());
        if (C7699b.j.LIGHT.m41133a() == bikeNaviLaunchParamCopy.getExtraNaviMode()) {
            WorkModeConfig.m41893b().m41895a(16);
        } else {
            WorkModeConfig.m41893b().m41895a(1);
        }
        if (type == bikeRouteNodeType) {
            if (endNodeInfo.getLocation() == null) {
                iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.PARAM_ERROR);
                return;
            } else if (startNodeInfo.getLocation() == null) {
                C7819c.m42086c().m42094b(bikeNaviLaunchParamCopy, iBRoutePlanListener);
                return;
            } else {
                C7819c.m42086c().m42091a(bikeNaviLaunchParamCopy, iBRoutePlanListener);
                return;
            }
        }
        String keyword = startNodeInfo.getKeyword();
        String keyword2 = endNodeInfo.getKeyword();
        if (keyword == null || keyword2 == null || keyword.isEmpty() || keyword2.isEmpty()) {
            iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.PARAM_ERROR);
            return;
        }
        int vehicle = bikeNaviLaunchParamCopy.getVehicle();
        if (vehicle == 0) {
            BNavigatorWrapper.getWNavigator().m41043a(1, 1);
        } else if (vehicle == 1) {
            BNavigatorWrapper.getWNavigator().m41043a(2, 1);
        }
        if (this.f17970k == null) {
            this.f17970k = new C3762a(iBRoutePlanListener, bikeNaviLaunchParamCopy);
        }
        C7699b.m41013m().m41064a(this.f17970k);
        C7699b.m41013m().m41014A().m42128a(bikeNaviLaunchParamCopy);
    }

    public void setAuthListener(IBAuthListener iBAuthListener) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16524a(iBAuthListener);
        }
    }

    public void setBikeNaviDisplayOption(BikeNaviDisplayOption bikeNaviDisplayOption) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16527a(bikeNaviDisplayOption);
        }
    }

    public void setBikeNaviStatusListener(IBNaviStatusListener iBNaviStatusListener) {
        C7699b.m41013m().m41055a(iBNaviStatusListener);
    }

    public void setBrowseStatus(boolean z10) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16533a(z10);
        }
    }

    public void setExtraNaviMode(BikeExtraNaviMode bikeExtraNaviMode) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16521a(bikeExtraNaviMode.getValue());
        }
    }

    public void setIsSwitchNavi(boolean z10) {
        this.f17966g = z10;
    }

    public void setNaviLocationListener(IBikeNaviLocationListener iBikeNaviLocationListener) {
        C3764a c3764a = this.f17961b;
        if (c3764a == null) {
            return;
        }
        c3764a.m16526a(iBikeNaviLocationListener);
    }

    public boolean setNaviMapUp() {
        MapView mapViewM16543h = this.f17961b.m16543h();
        if (mapViewM16543h == null) {
            return false;
        }
        mapViewM16543h.setZOrderMediaOverlay(true);
        return true;
    }

    public void setOriNaviOverlooking(OverLookingMode overLookingMode) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16530a(overLookingMode);
        }
    }

    public void setRotateMode(BikeNaviRotateMode bikeNaviRotateMode) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16528a(bikeNaviRotateMode);
        }
    }

    public void setRouteGuidanceListener(Activity activity, IBRouteGuidanceListener iBRouteGuidanceListener) {
        if (iBRouteGuidanceListener != null) {
            this.f17961b.m16522a(activity, iBRouteGuidanceListener);
        }
    }

    public boolean setShowLight(boolean z10) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            return c3764a.m16535b(z10);
        }
        return false;
    }

    public void setTTsPlayer(IBTTSPlayer iBTTSPlayer) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16525a(iBTTSPlayer);
        }
    }

    public void setViewAllStatus(boolean z10) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16537c(z10);
        }
    }

    public void showUIDebuggable(String str) {
        this.f17961b.m16532a(str);
    }

    public boolean startBikeNavi(Activity activity) {
        if (!C7699b.m41013m().m41072a(activity, (Bundle) null)) {
            return false;
        }
        if (this.f17963d) {
            if (this.f17966g) {
                if (!C7699b.m41013m().m41099f0()) {
                    return false;
                }
                this.f17966g = false;
            }
        } else {
            if (!C7699b.m41013m().m41099f0()) {
                return false;
            }
            this.f17963d = true;
        }
        return true;
    }

    public void triggerLocation(WLocData wLocData) {
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16531a(wLocData);
        }
    }

    public void unInitNaviEngine() {
        C7699b.m41013m().m41036X();
        C7699b.m41013m().m41108i0();
        C3764a c3764a = this.f17961b;
        if (c3764a != null) {
            c3764a.m16546k();
            this.f17961b = null;
        }
        this.f17963d = false;
        this.f17962c = false;
        this.f17964e = null;
        this.f17965f = null;
        this.f17967h = null;
        if (f17960a != null) {
            f17960a = null;
        }
    }

    public List<Polyline> displayRoutePlanResult(MapView mapView, int i10, MultiRouteDisplayOption multiRouteDisplayOption) {
        C3764a c3764a = this.f17961b;
        if (c3764a == null) {
            return null;
        }
        return c3764a.m16518a(mapView, i10, multiRouteDisplayOption);
    }

    public void initNaviEngine(Context context, IBEngineInitListener iBEngineInitListener) {
        initNaviEngine(context, null, iBEngineInitListener);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.bikenavi.BikeNavigateHelper$a */
    public class C3762a implements InterfaceC7818b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IBRoutePlanListener f17971a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BikeNaviLaunchParam f17972b;

        public C3762a(IBRoutePlanListener iBRoutePlanListener, BikeNaviLaunchParam bikeNaviLaunchParam) {
            this.f17971a = iBRoutePlanListener;
            this.f17972b = bikeNaviLaunchParam;
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7818b
        /* JADX INFO: renamed from: a */
        public void mo16510a(int i10) {
            if (i10 == 16777214) {
                this.f17971a.onRoutePlanFail(BikeRoutePlanError.FORWARD_AK_ERROR);
                return;
            }
            if (i10 == 16777216) {
                this.f17971a.onRoutePlanFail(BikeRoutePlanError.SERVER_UNUSUAL);
                return;
            }
            IBRoutePlanListener iBRoutePlanListener = this.f17971a;
            if (i10 != 805306368) {
                iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.PARSE_FAIL);
            } else {
                iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.NET_ERR);
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7818b
        /* JADX INFO: renamed from: b */
        public void mo16511b() {
            WalkPlan walkPlanM41026M = C7699b.m41013m().m41026M();
            if (walkPlanM41026M == null || !walkPlanM41026M.hasOption() || walkPlanM41026M.getOption() == null || !walkPlanM41026M.getOption().hasStart() || walkPlanM41026M.getOption().getStart() == null || walkPlanM41026M.getOption().getStart().getSptCount() != 2 || !walkPlanM41026M.getOption().getStart().hasWd() || walkPlanM41026M.getOption().getStart().getWd() == null) {
                this.f17971a.onRoutePlanFail(BikeRoutePlanError.PARSE_FAIL);
                return;
            }
            WorkModeConfig.m41893b().m41896a(false);
            C7819c.m42086c().m42089a(walkPlanM41026M);
            BNavigatorWrapper.getWNavigator().m41090d(this.f17972b.getExtraNaviMode());
            BNavigatorWrapper.getWNavigator().m41097f(1);
            BikeNavigateHelper.this.f17967h = C7819c.m42086c().m42088a(walkPlanM41026M, this.f17972b);
            boolean zM42092a = C7819c.m42086c().m42092a(BikeNavigateHelper.this.f17967h);
            IBRoutePlanListener iBRoutePlanListener = this.f17971a;
            if (zM42092a) {
                iBRoutePlanListener.onRoutePlanSuccess();
            } else {
                iBRoutePlanListener.onRoutePlanFail(BikeRoutePlanError.PARSE_FAIL);
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7818b
        /* JADX INFO: renamed from: a */
        public void mo16509a() {
            this.f17971a.onRoutePlanStart();
        }
    }
}
