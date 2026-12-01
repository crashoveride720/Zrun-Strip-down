package com.baidu.mapapi.walknavi;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.baidu.entity.p068pb.WalkPlan;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.Polyline;
import com.baidu.mapapi.walknavi.adapter.IWAuthListener;
import com.baidu.mapapi.walknavi.adapter.IWEngineInitListener;
import com.baidu.mapapi.walknavi.adapter.IWMoreNPCModelOnClickListener;
import com.baidu.mapapi.walknavi.adapter.IWNPCLoadAndInitListener;
import com.baidu.mapapi.walknavi.adapter.IWNaviCalcRouteListener;
import com.baidu.mapapi.walknavi.adapter.IWNaviStatusListener;
import com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener;
import com.baidu.mapapi.walknavi.adapter.IWRoutePlanListener;
import com.baidu.mapapi.walknavi.adapter.IWTTSPlayer;
import com.baidu.mapapi.walknavi.adapter.IWalkNaviLocationListener;
import com.baidu.mapapi.walknavi.controllers.C3921a;
import com.baidu.mapapi.walknavi.controllers.WNavigatorWrapper;
import com.baidu.mapapi.walknavi.controllers.p081b.C3922a;
import com.baidu.mapapi.walknavi.model.BaseNpcModel;
import com.baidu.mapapi.walknavi.model.MultiRouteDisplayOption;
import com.baidu.mapapi.walknavi.model.WalkExtraNaviMode;
import com.baidu.mapapi.walknavi.model.WalkLightNaviManager;
import com.baidu.mapapi.walknavi.model.WalkNaviDisplayOption;
import com.baidu.mapapi.walknavi.model.WalkNaviLocationResult;
import com.baidu.mapapi.walknavi.model.WalkNaviRotateMode;
import com.baidu.mapapi.walknavi.model.WalkNormalNaviManager;
import com.baidu.mapapi.walknavi.model.WalkRoutePlanError;
import com.baidu.mapapi.walknavi.model.WalkRouteResult;
import com.baidu.mapapi.walknavi.params.AbstractC3927a;
import com.baidu.mapapi.walknavi.params.RouteNodeType;
import com.baidu.mapapi.walknavi.params.WalkNaviLaunchParam;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.WalkNaviModeSwitchListener;
import com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c;
import com.baidu.platform.comapi.wnplatform.ArSoDownLoader;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.model.OverLookingMode;
import com.baidu.platform.comapi.wnplatform.model.datastruct.WLocData;
import com.baidu.platform.comapi.wnplatform.option.EngineOptions;
import com.baidu.platform.comapi.wnplatform.p216j.C7823g;
import com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7821e;
import com.baidu.platform.comapi.wnplatform.p223p.C7856g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WalkNavigateHelper {

    /* JADX INFO: renamed from: a */
    private static WalkNavigateHelper f19773a;

    /* JADX INFO: renamed from: b */
    private boolean f19774b;

    /* JADX INFO: renamed from: f */
    private Activity f19778f;

    /* JADX INFO: renamed from: h */
    private InterfaceC7752c f19780h;

    /* JADX INFO: renamed from: j */
    private WalkLightNaviManager f19782j;

    /* JADX INFO: renamed from: k */
    private WalkNormalNaviManager f19783k;

    /* JADX INFO: renamed from: l */
    private InterfaceC7821e f19784l;

    /* JADX INFO: renamed from: c */
    private boolean f19775c = false;

    /* JADX INFO: renamed from: d */
    private boolean f19776d = false;

    /* JADX INFO: renamed from: e */
    private int f19777e = 0;

    /* JADX INFO: renamed from: g */
    private boolean f19779g = false;

    /* JADX INFO: renamed from: i */
    private boolean f19781i = false;
    public C3922a walkNaviManager = new C3922a();

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.WalkNavigateHelper$b */
    public class C3919b implements ArSoDownLoader.ISoDownLoadCallBack {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f19789a;

        public C3919b(Activity activity) {
            this.f19789a = activity;
        }

        @Override // com.baidu.platform.comapi.wnplatform.ArSoDownLoader.ISoDownLoadCallBack
        /* JADX INFO: renamed from: a */
        public void mo17198a() {
            WalkNavigateHelper.this.f19775c = C7699b.m41013m().m41072a(this.f19789a, (Bundle) null);
            if (WalkNavigateHelper.this.f19775c) {
                C7699b.m41013m().m41099f0();
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.ArSoDownLoader.ISoDownLoadCallBack
        /* JADX INFO: renamed from: b */
        public void mo17199b() {
        }
    }

    private WalkNavigateHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m17188a() {
        return PermissionUtils.getInstance().isIndoorNaviAuthorized();
    }

    /* JADX INFO: renamed from: b */
    private boolean m17192b() {
        return PermissionUtils.getInstance().isWalkARNaviAuthorized();
    }

    public static WalkNavigateHelper getInstance() {
        if (f19773a == null) {
            f19773a = new WalkNavigateHelper();
        }
        return f19773a;
    }

    public void addMoreNPCModelOnClickListener(IWMoreNPCModelOnClickListener iWMoreNPCModelOnClickListener) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17218a(iWMoreNPCModelOnClickListener);
        }
    }

    public void addNPCLoadAndInitListener(IWNPCLoadAndInitListener iWNPCLoadAndInitListener) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17219a(iWNPCLoadAndInitListener);
        }
    }

    public void closeBackgroundDrawNavi() {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a == null) {
            return;
        }
        c3922a.m17212a();
    }

    public List<Polyline> displayRoutePlanResult(MapView mapView, MultiRouteDisplayOption multiRouteDisplayOption) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            return c3922a.m17211a(mapView, multiRouteDisplayOption);
        }
        return null;
    }

    public AbsBackgroundDrawNaviLayer getBackgroundDrawNaviLayer() {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a == null) {
            return null;
        }
        return c3922a.m17233c();
    }

    public WalkLightNaviManager getLightNaviManager() {
        if (this.f19782j == null) {
            this.f19782j = new WalkLightNaviManager(this.walkNaviManager);
        }
        return this.f19782j;
    }

    public MapView getNaviMap() {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            return c3922a.m17238e();
        }
        return null;
    }

    public WalkNormalNaviManager getNormalNaviManager() {
        if (this.f19783k == null) {
            this.f19783k = new WalkNormalNaviManager(this.walkNaviManager);
        }
        return this.f19783k;
    }

    public WalkNaviLocationResult getWalkNaviLocationInfo() {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a == null) {
            return null;
        }
        return c3922a.m17240g();
    }

    public WalkRouteResult getWalkNaviRouteInfo() {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a == null) {
            return null;
        }
        return c3922a.m17241h();
    }

    public ArrayList<BaseNpcModel> getWalkNpcModelInfoList() {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            return c3922a.m17242i();
        }
        return null;
    }

    public List<WalkRouteResult> getWalkPlanRoute() {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a == null) {
            return null;
        }
        return c3922a.m17243j();
    }

    public boolean hasIndoorRoute() {
        return this.f19781i;
    }

    public void initNaviEngine(Context context, EngineOptions engineOptions, IWEngineInitListener iWEngineInitListener) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17216a(context, engineOptions, iWEngineInitListener);
            this.f19779g = true;
        }
    }

    public boolean isInit() {
        return this.f19774b;
    }

    public boolean isInitEngine() {
        return this.f19779g;
    }

    public void naviCalcRoute(int i10, IWNaviCalcRouteListener iWNaviCalcRouteListener) {
        C7699b.m41013m().m41107i(i10);
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17225a(this.f19780h, i10, iWNaviCalcRouteListener);
        }
    }

    public void naviToOverView() {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17244l();
        }
    }

    public View onCreate(Activity activity) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a == null) {
            return null;
        }
        this.f19778f = activity;
        return c3922a.m17231b(activity);
    }

    public void onDestroy(boolean z10) {
        if (z10) {
            if (this.f19784l != null) {
                C7699b.m41013m().m41080b(this.f19784l);
            }
            this.f19783k = null;
            this.f19782j = null;
            this.f19774b = false;
            this.f19780h = null;
            if (f19773a != null) {
                f19773a = null;
            }
        }
    }

    public boolean openBackgroundDrawNavi(Context context) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a == null) {
            return false;
        }
        return c3922a.m17230a(context);
    }

    public void pause() {
        C7699b.m41013m().m41034V();
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17246n();
        }
    }

    public void quit() {
        if (C7699b.m41013m().m41020G() != null) {
            C7699b.m41013m().m41020G().mo40271e();
        }
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null && this.f19774b) {
            c3922a.m17247o();
            this.walkNaviManager.m17248p();
        }
        C7699b.m41013m().m41085c();
        C7699b.m41013m().m41036X();
        C7699b.m41013m().m41108i0();
        C3922a c3922a2 = this.walkNaviManager;
        if (c3922a2 != null) {
            c3922a2.m17245m();
            this.walkNaviManager = null;
        }
        this.f19774b = false;
        this.f19778f = null;
        this.f19780h = null;
        if (f19773a != null) {
            f19773a = null;
        }
    }

    public void resume() {
        Activity activity = this.f19778f;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        C7699b.m41013m().m41083b0();
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17249q();
        }
    }

    public void routePlanWithParams(WalkNaviLaunchParam walkNaviLaunchParam, IWRoutePlanListener iWRoutePlanListener) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            if (!c3922a.m17239f()) {
                throw new C3921a("BDMapSDKException: naviengine init failed, please init naviengine first");
            }
            if (walkNaviLaunchParam == null || walkNaviLaunchParam.getStartPt() == null || walkNaviLaunchParam.getEndPt() == null) {
                throw new C3921a("BDMapSDKException: launch param or startPt or endPt cannot be null");
            }
            if (walkNaviLaunchParam.getExtraNaviMode() == 1 && !m17192b()) {
                if (iWRoutePlanListener != null) {
                    iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.INVAILD_PERMISSION);
                }
            } else if ((walkNaviLaunchParam.getStartNodeInfo().getBuildingID().isEmpty() && walkNaviLaunchParam.getEndNodeInfo().getBuildingID().isEmpty()) || m17188a()) {
                C7823g.m42104c().m42110a(walkNaviLaunchParam, iWRoutePlanListener, false);
            } else if (iWRoutePlanListener != null) {
                iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.INVAILD_PERMISSION);
            }
        }
    }

    public void routePlanWithRouteNode(WalkNaviLaunchParam walkNaviLaunchParam, IWRoutePlanListener iWRoutePlanListener) {
        if (walkNaviLaunchParam == null) {
            iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.PARAM_ERROR);
            return;
        }
        C3922a c3922a = this.walkNaviManager;
        if (c3922a == null) {
            iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.NAVI_STATUS_ERROR);
            return;
        }
        if (C7699b.m41013m().m41116r().m41974t()) {
            iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.NAVI_STATUS_ERROR);
            return;
        }
        if (!c3922a.m17239f()) {
            iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.ENGINE_STATUS_ERROR);
            return;
        }
        this.f19777e = walkNaviLaunchParam.getExtraNaviMode();
        if (walkNaviLaunchParam.getExtraNaviMode() == 1 && !m17192b()) {
            if (iWRoutePlanListener != null) {
                iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.INVAILD_PERMISSION);
                return;
            }
            return;
        }
        WalkNaviLaunchParam walkNaviLaunchParamCopy = walkNaviLaunchParam.copy();
        AbstractC3927a startNodeInfo = walkNaviLaunchParamCopy.getStartNodeInfo();
        AbstractC3927a endNodeInfo = walkNaviLaunchParamCopy.getEndNodeInfo();
        if (startNodeInfo == null || endNodeInfo == null) {
            iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.PARAM_ERROR);
            return;
        }
        RouteNodeType type = startNodeInfo.getType();
        if (type != endNodeInfo.getType()) {
            iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.PARAM_ERROR);
            return;
        }
        RouteNodeType routeNodeType = RouteNodeType.LOCATION;
        if (type != routeNodeType && type != RouteNodeType.KEYWORD) {
            iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.PARAM_ERROR);
            return;
        }
        if (type == routeNodeType) {
            if (endNodeInfo.getLocation() == null) {
                iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.PARAM_ERROR);
                return;
            } else if (startNodeInfo.getLocation() == null) {
                C7823g.m42104c().m42109a(walkNaviLaunchParamCopy, iWRoutePlanListener);
                return;
            } else {
                C7823g.m42104c().m42110a(walkNaviLaunchParamCopy, iWRoutePlanListener, true);
                return;
            }
        }
        String keyword = startNodeInfo.getKeyword();
        String keyword2 = endNodeInfo.getKeyword();
        if (keyword == null || keyword2 == null || keyword.isEmpty() || keyword2.isEmpty()) {
            iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.PARAM_ERROR);
            return;
        }
        if ((!walkNaviLaunchParamCopy.getStartNodeInfo().getBuildingID().isEmpty() || !walkNaviLaunchParamCopy.getEndNodeInfo().getBuildingID().isEmpty()) && !m17188a()) {
            if (iWRoutePlanListener != null) {
                iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.INVAILD_PERMISSION);
            }
        } else {
            WNavigatorWrapper.getWNavigator().m41043a(0, 0);
            if (this.f19784l == null) {
                this.f19784l = new C3918a(iWRoutePlanListener, walkNaviLaunchParamCopy);
            }
            C7699b.m41013m().m41065a(this.f19784l);
            C7699b.m41013m().m41014A().m42129a(walkNaviLaunchParamCopy);
        }
    }

    public void setAuthListener(IWAuthListener iWAuthListener) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17217a(iWAuthListener);
        }
    }

    public void setBrowseStatus(boolean z10) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17229a(z10);
        }
    }

    public void setExtraNaviMode(WalkExtraNaviMode walkExtraNaviMode) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17213a(walkExtraNaviMode.getValue());
        }
    }

    public void setIsSwitchNavi(boolean z10) {
        this.f19776d = z10;
    }

    public void setNaviLocationListener(IWalkNaviLocationListener iWalkNaviLocationListener) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a == null) {
            return;
        }
        c3922a.m17221a(iWalkNaviLocationListener);
    }

    public void setOriNaviOverlooking(OverLookingMode overLookingMode) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17226a(overLookingMode);
        }
    }

    public void setRotateMode(WalkNaviRotateMode walkNaviRotateMode) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17224a(walkNaviRotateMode);
        }
    }

    public void setRouteGuidanceListener(Activity activity, IWRouteGuidanceListener iWRouteGuidanceListener) {
        if (iWRouteGuidanceListener != null) {
            this.walkNaviManager.m17215a(activity, iWRouteGuidanceListener);
        }
    }

    public boolean setShowLight(boolean z10) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            return c3922a.m17232b(z10);
        }
        return false;
    }

    public void setTTsPlayer(IWTTSPlayer iWTTSPlayer) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17220a(iWTTSPlayer);
        }
    }

    public void setViewAllStatus(boolean z10) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17235c(z10);
        }
    }

    public void setWalkNaviDisplayOption(WalkNaviDisplayOption walkNaviDisplayOption) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17223a(walkNaviDisplayOption);
        }
    }

    public void setWalkNaviStatusListener(IWNaviStatusListener iWNaviStatusListener) {
        C7699b.m41013m().m41061a(iWNaviStatusListener);
    }

    public void setWalkNpcModelInfoList(ArrayList<BaseNpcModel> arrayList) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17228a(arrayList);
        }
    }

    public void startCameraAndSetMapView(Activity activity) {
        this.walkNaviManager.m17234c(activity);
    }

    public boolean startWalkNavi(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (this.f19777e != 1) {
            this.f19775c = C7699b.m41013m().m41072a(activity, (Bundle) null);
        } else {
            if (WorkModeConfig.m41893b().m41900d() && !PermissionUtils.getInstance().isWalkARNaviAuthorized()) {
                return false;
            }
            ArSoDownLoader.m41888a().m41892a(activity, new C3919b(activity));
        }
        if (!this.f19775c) {
            return false;
        }
        if (this.f19774b) {
            if (this.f19776d) {
                if (!C7699b.m41013m().m41099f0()) {
                    return false;
                }
                this.f19776d = false;
            }
        } else {
            if (!C7699b.m41013m().m41099f0()) {
                return false;
            }
            this.f19774b = true;
        }
        return true;
    }

    public void switchNPCModel(BaseNpcModel baseNpcModel) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17222a(baseNpcModel);
        }
    }

    public void switchWalkNaviMode(Activity activity, int i10, WalkNaviModeSwitchListener walkNaviModeSwitchListener) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17214a(activity, i10, walkNaviModeSwitchListener);
        }
    }

    public void triggerLocation(WLocData wLocData) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17227a(wLocData);
        }
    }

    public void unInitNaviEngine() {
        C7699b.m41013m().m41036X();
        C7699b.m41013m().m41108i0();
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            c3922a.m17245m();
            this.walkNaviManager = null;
        }
        this.f19774b = false;
        this.f19779g = false;
        this.f19778f = null;
        this.f19780h = null;
        if (f19773a != null) {
            f19773a = null;
        }
    }

    public List<Polyline> displayRoutePlanResult(MapView mapView, int i10, MultiRouteDisplayOption multiRouteDisplayOption) {
        C3922a c3922a = this.walkNaviManager;
        if (c3922a != null) {
            return c3922a.m17210a(mapView, i10, multiRouteDisplayOption);
        }
        return null;
    }

    public void initNaviEngine(Context context, IWEngineInitListener iWEngineInitListener) {
        initNaviEngine(context, null, iWEngineInitListener);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.WalkNavigateHelper$a */
    public class C3918a implements InterfaceC7821e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IWRoutePlanListener f19785a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ WalkNaviLaunchParam f19786b;

        /* JADX INFO: renamed from: com.baidu.mapapi.walknavi.WalkNavigateHelper$a$a */
        public class a implements IWNaviCalcRouteListener {
            public a() {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWNaviCalcRouteListener
            public void onNaviCalcRouteFail(WalkRoutePlanError walkRoutePlanError) {
                C3918a.this.f19785a.onRoutePlanFail(walkRoutePlanError);
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWNaviCalcRouteListener
            public void onNaviCalcRouteSuccess() {
                C3918a.this.f19785a.onRoutePlanSuccess();
            }
        }

        public C3918a(IWRoutePlanListener iWRoutePlanListener, WalkNaviLaunchParam walkNaviLaunchParam) {
            this.f19785a = iWRoutePlanListener;
            this.f19786b = walkNaviLaunchParam;
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7821e
        /* JADX INFO: renamed from: a */
        public void mo17196a(int i10) {
            if (i10 == 16777214) {
                this.f19785a.onRoutePlanFail(WalkRoutePlanError.FORWARD_AK_ERROR);
                return;
            }
            if (i10 == 16777216) {
                this.f19785a.onRoutePlanFail(WalkRoutePlanError.SERVER_UNUSUAL);
                return;
            }
            IWRoutePlanListener iWRoutePlanListener = this.f19785a;
            if (i10 != 805306368) {
                iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.PARSE_FAIL);
            } else {
                iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.NET_ERR);
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7821e
        /* JADX INFO: renamed from: b */
        public void mo17197b() {
            WalkPlan walkPlanM41026M = C7699b.m41013m().m41026M();
            if (walkPlanM41026M == null || !walkPlanM41026M.hasOption() || walkPlanM41026M.getOption() == null || !walkPlanM41026M.getOption().hasStart() || walkPlanM41026M.getOption().getStart() == null || walkPlanM41026M.getOption().getStart().getSptCount() != 2 || !walkPlanM41026M.getOption().getStart().hasWd() || walkPlanM41026M.getOption().getStart().getWd() == null) {
                this.f19785a.onRoutePlanFail(WalkRoutePlanError.PARSE_FAIL);
                return;
            }
            if (C7856g.m42328c()) {
                WalkNavigateHelper.this.f19781i = true;
            }
            if (!C7856g.m42330e()) {
                WorkModeConfig.m41893b().m41896a(false);
                if (C7856g.m42329d()) {
                    this.f19785a.onRoutePlanFail(WalkRoutePlanError.IS_NOT_SUPPORT_INDOOR_NAVI);
                    return;
                }
            } else {
                if (!WalkNavigateHelper.this.m17188a()) {
                    IWRoutePlanListener iWRoutePlanListener = this.f19785a;
                    if (iWRoutePlanListener != null) {
                        iWRoutePlanListener.onRoutePlanFail(WalkRoutePlanError.INVAILD_PERMISSION);
                        return;
                    }
                    return;
                }
                WorkModeConfig.m41893b().m41896a(true);
            }
            C7823g.m42104c().m42107a(walkPlanM41026M);
            WNavigatorWrapper.getWNavigator().m41097f(1);
            WNavigatorWrapper.getWNavigator().m41090d(this.f19786b.getExtraNaviMode());
            WalkNavigateHelper.this.f19780h = C7823g.m42104c().m42106a(walkPlanM41026M, this.f19786b);
            if (!C7823g.m42104c().m42111a(WalkNavigateHelper.this.f19780h)) {
                this.f19785a.onRoutePlanFail(WalkRoutePlanError.PARSE_FAIL);
                return;
            }
            RouteNodeType type = this.f19786b.getStartNodeInfo().getType();
            RouteNodeType routeNodeType = RouteNodeType.LOCATION;
            if (type == routeNodeType && this.f19786b.getEndNodeInfo().getType() == routeNodeType) {
                WalkNavigateHelper.getInstance().naviCalcRoute(0, new a());
            } else {
                this.f19785a.onRoutePlanSuccess();
            }
        }

        @Override // com.baidu.platform.comapi.wnplatform.p216j.InterfaceC7821e
        /* JADX INFO: renamed from: a */
        public void mo17195a() {
            this.f19785a.onRoutePlanStart();
        }
    }
}
