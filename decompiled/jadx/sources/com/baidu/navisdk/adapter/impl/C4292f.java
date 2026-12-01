package com.baidu.navisdk.adapter.impl;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.Toast;
import com.baidu.baidunavis.baseline.BNOuterMapViewManager;
import com.baidu.navisdk.C4815i;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.GpsRealTime;
import com.baidu.navisdk.adapter.BNLightNaviListener;
import com.baidu.navisdk.adapter.IBNLightNaviListener;
import com.baidu.navisdk.adapter.IBNLightNaviManager;
import com.baidu.navisdk.adapter.impl.base.BNaviAuthManager;
import com.baidu.navisdk.adapter.impl.base.EnumC4285a;
import com.baidu.navisdk.adapter.p122sl.orderstate.BNOrderStateManager;
import com.baidu.navisdk.adapter.struct.BNRoutePlanItem;
import com.baidu.navisdk.adapter.struct.BNaviInfo;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.mapcontrol.NavMapManager;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.trajectory.C4600d;
import com.baidu.navisdk.comapi.trajectory.EnumC4608l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.lightnavi.controller.C4834a;
import com.baidu.navisdk.lightnavi.controller.C4835b;
import com.baidu.navisdk.lightnavi.controller.C4837d;
import com.baidu.navisdk.lightnavi.listener.InterfaceC4847a;
import com.baidu.navisdk.lightnavi.model.C4849a;
import com.baidu.navisdk.lightnavi.utils.C4852c;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.naviresult.C5388a;
import com.baidu.navisdk.p159ui.routeguide.C6799c;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4292f implements IBNLightNaviManager {

    /* JADX INFO: renamed from: a */
    private C4837d f21126a;

    /* JADX INFO: renamed from: f */
    private IBNLightNaviListener f21131f;

    /* JADX INFO: renamed from: g */
    private IBNLightNaviManager.IRouteClickedListener f21132g;

    /* JADX INFO: renamed from: h */
    String f21133h;

    /* JADX INFO: renamed from: b */
    private Activity f21127b = null;

    /* JADX INFO: renamed from: c */
    private boolean f21128c = true;

    /* JADX INFO: renamed from: d */
    private boolean f21129d = true;

    /* JADX INFO: renamed from: e */
    private GpsRealTime f21130e = null;

    /* JADX INFO: renamed from: i */
    private boolean f21134i = false;

    /* JADX INFO: renamed from: j */
    private final BNMapObserver f21135j = new a();

    /* JADX INFO: renamed from: k */
    private final AbstractC7421f<String, String> f21136k = new b("LightNavi-AutoLoc", null);

    /* JADX INFO: renamed from: l */
    private final InterfaceC4847a f21137l = new c();

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.f$a */
    public class a implements BNMapObserver {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            if (2 == i10) {
                if (i11 == 513) {
                    BNRouteGuider.getInstance().setBrowseStatus(true);
                    C4292f.this.m18971j();
                } else if (i11 == 518) {
                    if (C6799c.m34298f().m34306e()) {
                        BNRouteGuider.getInstance().setBrowseStatus(true);
                    } else {
                        BNRouteGuider.getInstance().setBrowseStatus(true);
                    }
                    C4292f.this.m18971j();
                }
            }
            if (1 == i10 && i11 == 278) {
                C4292f.this.m18958a(obj);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.f$b */
    public class b extends AbstractC7421f<String, String> {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (C6799c.m34298f().m34306e()) {
                BNRouteGuider.getInstance().setBrowseStatus(false);
                C4292f.this.m18970i();
                return null;
            }
            BNRouteGuider.getInstance().setBrowseStatus(true);
            C4292f.this.backLocation();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.f$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private static final C4292f f21141a = new C4292f();
    }

    /* JADX INFO: renamed from: d */
    private void m18963d() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21136k, false);
    }

    /* JADX INFO: renamed from: e */
    private boolean m18964e() {
        if (C7086h.m37840a(1000L)) {
            LogUtil.out("BNSDKLightNaviManager", "fast double click, return false");
            C7411b.m39083r().m39087a("32.0.4.1565", "1", null, null);
            return false;
        }
        if (this.f21126a == null) {
            C7411b.m39083r().m39087a("32.0.4.1565", "4", null, null);
            return false;
        }
        if (!m18969h()) {
            C7411b.m39083r().m39089b("4.0.4.1");
            LogUtil.out("BNSDKLightNaviManager", "startProfessionalNavi --> data is not ready");
            return false;
        }
        if (!this.f21126a.m21792g()) {
            LogUtil.out("BNSDKLightNaviManager", "startProfessionalNavi --> retry route plan");
            C7411b.m39083r().m39086a("32.0.4.1565", "3", "0");
            return false;
        }
        C4835b.m21777c().m21779a(true);
        C4834a.getInstance().m21757a((InterfaceC4847a) null);
        LogUtil.out("BNSDKLightNaviManager", "startProfessionalNavi --> route plan ok, start switch to professional navi");
        return true;
    }

    /* JADX INFO: renamed from: f */
    private void m18966f() {
        String name;
        try {
            name = BNRoutePlaner.getInstance().m20498f().f21869b.getName();
        } catch (Exception e10) {
            e10.printStackTrace();
            name = "";
        }
        C4600d.m20641c().m20643a().m20664a("sdk-轻导航 " + name, EnumC4608l.TRAJECTORY_FROM_LIGHT);
    }

    /* JADX INFO: renamed from: g */
    public static C4292f m18968g() {
        return d.f21141a;
    }

    /* JADX INFO: renamed from: h */
    private boolean m18969h() {
        return JNIGuidanceControl.getInstance().judgeRouteInfoAllReady(JNIGuidanceControl.getInstance().getSelectRouteIdx());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m18970i() {
        LogUtil.out("BNSDKLightNaviManager", "judgeCarIconOffset()");
        if (!C6799c.m34298f().m34306e()) {
            LogUtil.out("BNSDKLightNaviManager", "judgeCarIconOffset() return for car freedom.");
            return;
        }
        C7504b mapStatus = BNMapController.getInstance().getMapStatus();
        if (mapStatus != null) {
            if (C6799c.m34298f().m34306e()) {
                mapStatus.f36064i = C6799c.m34298f().m34299a();
                mapStatus.f36065j = C6799c.m34298f().m34304c();
            } else {
                mapStatus.f36064i = 0L;
                mapStatus.f36065j = 0L;
            }
            BNMapController.getInstance().setMapStatus(mapStatus, ViewOnKeyListenerC7547l.b.eAnimationNone);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m18971j() {
        if (!this.f21129d) {
            LogUtil.out("BNSDKLightNaviManager", "scheduleAutoLocTask() return for 轻导航没在前台");
            return;
        }
        BNOrderStateManager bNOrderStateManager = BNOrderStateManager.INSTANCE;
        if (bNOrderStateManager.isWaitingStateNeedRoute() && bNOrderStateManager.getLastestOrderStateNum() == 3) {
            LogUtil.out("BNSDKLightNaviManager", "取消自动回车");
        } else {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f21136k, false);
            C7418c.m39119a().mo39124a(this.f21136k, new C7420e(2, 0), 10000L);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m18972k() {
        if (!C5098a.m23421a()) {
            LogUtil.out("BNSDKLightNaviManager", "setMapView --> init is failed.");
            return;
        }
        NavMapManager.getInstance().addNaviMapListener();
        BNOuterMapViewManager.getInstance().getGLSurfaceView().getController().setMapTheme(1, new Bundle());
        NavMapManager.getInstance().handleMapThemeAndScene(2);
        NavMapManager.getInstance().set3DGestureEnable(false);
        LogUtil.out("BNSDKLightNaviManager", "setMapView() isCarFreedom=" + C6799c.m34298f().m34306e());
        if (!C6799c.m34298f().m34306e()) {
            LogUtil.out("BNSDKLightNaviManager", "setMapView() isCarFreedom=false");
            BNRouteGuider.getInstance().setFullViewState(true);
            BNRouteGuider.getInstance().setBrowseStatus(true);
            showRoute(this.f21128c);
            m18970i();
            return;
        }
        LogUtil.out("BNSDKLightNaviManager", "setMapView() carfreedom");
        BNRouteGuider.getInstance().setFullViewState(false);
        if (C6799c.m34298f().m34306e()) {
            BNRouteGuider.getInstance().setBrowseStatus(true);
        } else {
            BNRouteGuider.getInstance().setBrowseStatus(false);
        }
        BNRouteGuider.getInstance().setRotateMode(1);
        m18976a(true);
        m18970i();
    }

    /* JADX INFO: renamed from: l */
    private void m18973l() {
        String name;
        try {
            name = BNRoutePlaner.getInstance().m20498f().f21868a.getName();
        } catch (Exception e10) {
            e10.printStackTrace();
            name = "";
        }
        C4600d.m20641c().m20643a().m20665a("", "sdk-轻导航" + name, EnumC4608l.TRAJECTORY_FROM_LIGHT, true);
        C4600d.m20641c().m20644b().m20629a(-1);
    }

    /* JADX INFO: renamed from: a */
    public BNRoutePlanItem m18974a(int i10, int i11, C4849a c4849a) {
        BNRoutePlanItem bNRoutePlanItem = new BNRoutePlanItem();
        if (i10 == i11) {
            bNRoutePlanItem.setLength(c4849a.m21912d());
            bNRoutePlanItem.setLights(c4849a.m21914f()[i10]);
            bNRoutePlanItem.setPassTime(c4849a.m21913e());
            bNRoutePlanItem.setPusLabelName("当前路线");
            return bNRoutePlanItem;
        }
        if (i10 == 0) {
            bNRoutePlanItem.setLength(c4849a.m21909b()[0]);
            bNRoutePlanItem.setPassTime(c4849a.m21911c()[0]);
            bNRoutePlanItem.setPusLabelName(c4849a.m21906a()[0]);
        } else if (i10 != 1) {
            if (i10 == 2) {
                bNRoutePlanItem.setLength(c4849a.m21909b()[1]);
                bNRoutePlanItem.setPassTime(c4849a.m21911c()[1]);
                bNRoutePlanItem.setPusLabelName(c4849a.m21906a()[1]);
            }
        } else if (i11 > 1) {
            bNRoutePlanItem.setLength(c4849a.m21909b()[1]);
            bNRoutePlanItem.setPassTime(c4849a.m21911c()[1]);
            bNRoutePlanItem.setPusLabelName(c4849a.m21906a()[1]);
        } else {
            bNRoutePlanItem.setLength(c4849a.m21909b()[0]);
            bNRoutePlanItem.setPassTime(c4849a.m21911c()[0]);
            bNRoutePlanItem.setPusLabelName(c4849a.m21906a()[0]);
        }
        bNRoutePlanItem.setLights(c4849a.m21914f()[i10]);
        return bNRoutePlanItem;
    }

    /* JADX INFO: renamed from: b */
    public void m18977b() {
        C6799c.m34298f().m34303b(true);
        BNRouteGuider.getInstance().removeRoute(2);
        NavMapManager.getInstance().set3DGestureEnable(false);
        if (!this.f21129d) {
            BNMapController.getInstance().showCarResultLayer(false);
            BNMapController.getInstance().showCarResultLayer(true);
            return;
        }
        BNMapController.getInstance().showCarResultLayer(false);
        m18976a(true);
        BNRouteGuider.getInstance().setFullViewState(false);
        BNRouteGuider.getInstance().setBrowseStatus(false);
        BNRouteGuider.getInstance().setRotateMode(1);
        LogUtil.out("BNSDKLightNaviManager", "enterCarIconFreedom() 地图");
        m18970i();
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void backLocation() {
        C4815i.m21698b().m21701a("backLocation");
        C4837d c4837d = this.f21126a;
        if (c4837d != null) {
            c4837d.m21784a();
        }
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<BNRoutePlanItem> m18978c() {
        Bundle bundle = new Bundle();
        C4834a.m21750a(bundle);
        C4849a c4849aM21902a = C4849a.m21902a(bundle);
        int selectRouteIndex = getSelectRouteIndex();
        ArrayList<BNRoutePlanItem> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < c4849aM21902a.m21915g(); i10++) {
            arrayList.add(m18974a(i10, selectRouteIndex, c4849aM21902a));
        }
        return arrayList;
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void fullView() {
        C4815i.m21698b().m21701a("fullView");
        if (!this.f21129d) {
            LogUtil.out("BNSDKLightNaviManager", "zoomToSlightNaviFullView() return for mIsOnStarted=" + this.f21129d);
            return;
        }
        BNRouteGuider.getInstance().setBrowseStatus(false);
        int[] lightNaviRouteMargin = BNSettingManager.getLightNaviRouteMargin();
        if (lightNaviRouteMargin == null || lightNaviRouteMargin.length != 4) {
            C4852c.m21925b();
        } else {
            C4852c.m21923a(lightNaviRouteMargin[0], lightNaviRouteMargin[1], lightNaviRouteMargin[2], lightNaviRouteMargin[3], BNMapController.getInstance().getScreenHeight(), BNMapController.getInstance().getScreenWidth());
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public List<BNRoutePlanItem> getRemainRouteInfo() {
        C4815i.m21698b().m21701a("getRemainRouteInfo");
        ArrayList<BNRoutePlanItem> arrayListM18978c = m18978c();
        if (BNRoutePlaner.getInstance().m20511m() == 3 && !BNaviAuthManager.getInstance().hasEtcPermission() && arrayListM18978c != null) {
            for (int i10 = 0; i10 < arrayListM18978c.size(); i10++) {
                arrayListM18978c.get(i10).setToll(0);
            }
        }
        return arrayListM18978c;
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public int getSelectRouteIndex() {
        C4815i.m21698b().m21701a("getSelectRouteIndex");
        if (!C5098a.m23421a()) {
            LogUtil.out("BNSDKLightNaviManager", "getSelectRouteIndex --> init is failed.");
            return 0;
        }
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        int iConvertToTabIndex = BNRouteGuider.getInstance().convertToTabIndex(selectRouteIdx);
        if (LogUtil.OUT_LOGGABLE) {
            LogUtil.out("BNSDKLightNaviManager", "getRouteIndex :index " + selectRouteIdx + " tabIndex:" + iConvertToTabIndex);
        }
        return iConvertToTabIndex;
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public boolean isIpoRoadCondOnOrOff() {
        C4815i.m21698b().m21701a("isIpoRoadCondOnOrOff");
        return isRoadConditionOpen();
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public boolean isRoadConditionOpen() {
        C4815i.m21698b().m21701a("isRoadConditionOpen");
        return BNSettingManager.isIpoRoadCondOnOrOff();
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public View onCreate(Activity activity) {
        C4815i.m21698b().m21701a("onCreate-l");
        if (!C5098a.m23421a()) {
            LogUtil.out("BNSDKLightNaviManager", "onCreate --> init is failed.");
            return null;
        }
        this.f21127b = activity;
        if (this.f21130e == null) {
            this.f21130e = new GpsRealTime();
        }
        this.f21126a = new C4837d();
        m18972k();
        C7411b.m39083r().m39087a("32.0.4.1553", null, null, null);
        return this.f21126a.m21783a(activity);
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void onDestroy(boolean z10) {
        C4815i.m21698b().m21701a("onDestroy-l");
        if (!C5098a.m23421a()) {
            LogUtil.out("BNSDKLightNaviManager", "onDestroy --> init is failed.");
            return;
        }
        C4837d c4837d = this.f21126a;
        if (c4837d != null) {
            c4837d.m21785a(z10);
        }
        if (!z10) {
            this.f21127b = null;
        }
        this.f21129d = true;
        C7411b.m39083r().mo21702a("32.0.4.1", BNOuterMapViewManager.getInstance().getMapViewParentHash());
        m18966f();
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void onPause() {
        C4815i.m21698b().m21701a("onPause-l");
        if (!C5098a.m23421a()) {
            LogUtil.out("BNSDKLightNaviManager", "onPause --> init is failed.");
            return;
        }
        C4837d c4837d = this.f21126a;
        if (c4837d != null) {
            c4837d.m21786b();
        }
        C7411b.m39083r().m39087a("32.0.4.1555", BNOuterMapViewManager.getInstance().getMapViewParentHash(), null, null);
        BNMapController.getInstance().deleteObserver(this.f21135j);
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void onResume() {
        C4815i.m21698b().m21701a("onResume-l");
        if (!C5098a.m23421a()) {
            LogUtil.out("BNSDKLightNaviManager", "onResume --> init is failed.");
            return;
        }
        C4837d c4837d = this.f21126a;
        if (c4837d != null) {
            c4837d.m21788c();
        }
        C7411b.m39083r().m39087a("32.0.4.2", BNOuterMapViewManager.getInstance().getMapViewParentHash(), null, null);
        BNMapController.getInstance().addObserver(this.f21135j);
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void onStart() {
        C4815i.m21698b().m21701a("onStart-l");
        if (!C5098a.m23421a()) {
            LogUtil.out("BNSDKLightNaviManager", "onStart --> init is failed.");
            return;
        }
        C4837d c4837d = this.f21126a;
        if (c4837d != null) {
            c4837d.m21789d();
        }
        m18975a();
        this.f21129d = true;
        showRoute(this.f21128c);
        GpsRealTime gpsRealTime = this.f21130e;
        if (gpsRealTime != null) {
            gpsRealTime.setInBackground(false);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void onStop() {
        C4815i.m21698b().m21701a("onStop-l");
        if (!C5098a.m23421a()) {
            LogUtil.out("BNSDKLightNaviManager", "onStop --> init is failed.");
            return;
        }
        C4837d c4837d = this.f21126a;
        if (c4837d != null) {
            c4837d.m21790e();
        }
        m18963d();
        this.f21129d = false;
        GpsRealTime gpsRealTime = this.f21130e;
        if (gpsRealTime != null) {
            gpsRealTime.setInBackground(true);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void selectRoute(int i10) {
        C4815i.m21698b().m21701a("selectRoute");
        if (i10 >= 3 || i10 < 0) {
            return;
        }
        BNRoutePlaner.getInstance().m20362n(BNRouteGuider.getInstance().convertToMapRouteIndex(i10));
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void setLightNaviListener(BNLightNaviListener bNLightNaviListener) {
        this.f21131f = bNLightNaviListener;
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void setRoadCondition(boolean z10) {
        C4815i.m21698b().m21701a("setRoadCondition");
        if (this.f21127b == null) {
            return;
        }
        C7411b.m39083r().m39089b("4.2");
        boolean zIsFirstItsOn = BNSettingManager.isFirstItsOn();
        if (!z10) {
            BNMapController.getInstance().showTrafficMap(false);
            BNSettingManager.setIpoRoadCondOnOff(false);
        } else if (C7269i0.m38129a(this.f21127b).m38137a(SettingParams.Key.NAVI_REAL_HISTORY_ITS, true)) {
            if (zIsFirstItsOn) {
                BNSettingManager.setFirstItsOn(false);
            }
            if (C7257c0.m38017d(this.f21127b)) {
                BNMapController.getInstance().showTrafficMap(true);
                BNSettingManager.setIpoRoadCondOnOff(true);
            }
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void setRouteClickedListener(IBNLightNaviManager.IRouteClickedListener iRouteClickedListener) {
        this.f21132g = iRouteClickedListener;
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void setViewSegmentStatus(boolean z10) {
        C4815i.m21698b().m21701a("setViewSegmentStatus");
        BNRouteGuider.getInstance().setViewSegmentStatus(z10);
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void showRoute(boolean z10) {
        C4815i.m21698b().m21701a("showRoute");
        this.f21128c = z10;
        m18976a(z10);
        BNMapController.getInstance().showLayer(27, z10);
        BNMapController.getInstance().showLayer(35, z10);
        try {
            if (z10) {
                C6851a.m35113X1().m35332o1();
            } else {
                C6851a.m35113X1().m35186O();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        BNMapController.getInstance().showLayer(8, z10);
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public boolean startLightNavi() {
        C4815i.m21698b().m21701a("startLightNavi");
        if (!C5098a.m23421a()) {
            LogUtil.out("BNSDKLightNaviManager", "startLightNavi --> init is failed.");
            return false;
        }
        if (!m18969h() && C4820j.m21712g()) {
            C7411b.m39083r().m39089b("4.0.4.1");
            LogUtil.out("BNSDKLightNaviManager", "startLightNavi --> data is not ready");
            return false;
        }
        LogUtil.out("BNSDKLightNaviManager", "startLightNavi");
        C4837d c4837d = this.f21126a;
        if (c4837d != null) {
            c4837d.m21791f();
        }
        m18972k();
        C4834a.getInstance().m21757a(this.f21137l);
        GpsRealTime gpsRealTime = this.f21130e;
        if (gpsRealTime != null) {
            gpsRealTime.start();
        }
        m18973l();
        C7411b.m39083r().mo21702a("19.0.20.1721", "0");
        return true;
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public boolean startProfessionalNavi() {
        C4815i.m21698b().m21701a("startProfessionalNavi");
        boolean zM18964e = m18964e();
        C7411b.m39083r().mo21702a("19.0.20.1720", zM18964e ? "0" : "1");
        return zM18964e;
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void stopLightNavi(boolean z10) {
        C4815i.m21698b().m21701a("stopLightNavi");
        if (!C5098a.m23421a()) {
            LogUtil.out("BNSDKLightNaviManager", "stopLightNavi --> init is failed.");
            return;
        }
        LogUtil.out("BNSDKLightNaviManager", "quitLightNav");
        C4834a.getInstance().m21757a((InterfaceC4847a) null);
        GpsRealTime gpsRealTime = this.f21130e;
        if (gpsRealTime != null) {
            gpsRealTime.stop();
        }
        C4837d c4837d = this.f21126a;
        if (c4837d != null) {
            c4837d.m21787b(z10);
        }
        m18966f();
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void switchIpoRoadCondition() {
        C4815i.m21698b().m21701a("switchIpoRoadCondition");
        if (this.f21127b != null) {
            C7411b.m39083r().m39089b("4.2");
            boolean zIsFirstItsOn = BNSettingManager.isFirstItsOn();
            if (BNSettingManager.isIpoRoadCondOnOrOff()) {
                BNMapController.getInstance().showTrafficMap(false);
                BNSettingManager.setIpoRoadCondOnOff(false);
            } else if (C7269i0.m38129a(this.f21127b).m38137a(SettingParams.Key.NAVI_REAL_HISTORY_ITS, true)) {
                if (zIsFirstItsOn) {
                    BNSettingManager.setFirstItsOn(false);
                }
                if (C7257c0.m38017d(this.f21127b)) {
                    BNMapController.getInstance().showTrafficMap(true);
                    BNSettingManager.setIpoRoadCondOnOff(true);
                }
            }
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void zoomInMap() {
        C4815i.m21698b().m21701a("zoomInMap");
        BNMapController.getInstance().zoomIn();
    }

    @Override // com.baidu.navisdk.adapter.IBNLightNaviManager
    public void zoomOutMap() {
        C4815i.m21698b().m21701a("zoomOutMap");
        BNMapController.getInstance().zoomOut();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.f$c */
    public class c implements InterfaceC4847a {
        public c() {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18983a(Message message) {
            if (C4292f.this.f21131f != null) {
                C4292f.this.f21131f.onArriveDest();
            }
            EnumC4285a.INSTANCE.m18867a(40, 0, 0, null);
            C4292f.this.m18977b();
            C7411b.m39083r().mo21702a("4.0.2.1764", "1");
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: b */
        public void mo18986b(int i10) {
            Bundle bundle = new Bundle();
            BNRoutePlaner.getInstance().m20357d(bundle);
            bundle.putInt("BNRouteChangeType", i10);
            EnumC4285a.INSTANCE.m18867a(35, 0, 0, bundle);
            if (C4292f.this.f21131f != null) {
                C4292f.this.f21131f.onMainRouteChanged();
            }
        }

        /* JADX WARN: Code duplicated, block: B:6:0x000b  */
        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: c */
        public void mo18991c(Message message) {
            Bundle bundle;
            if (message != null) {
                Object obj = message.obj;
                if (obj instanceof Bundle) {
                    bundle = (Bundle) obj;
                } else {
                    bundle = null;
                }
            } else {
                bundle = null;
            }
            if (bundle == null) {
                return;
            }
            String string = bundle.getString("road_name");
            int i10 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist);
            Drawable drawableM36426d = C6929b0.m36405D().m36426d(bundle.getString("icon_name"));
            String string2 = bundle.getString(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName);
            if (C4292f.this.f21131f != null) {
                if (!string2.equals(C4292f.this.f21133h)) {
                    C4292f.this.f21131f.onRoadNameUpdate(string2);
                    C4292f.this.f21133h = string2;
                }
                Bitmap bitmap = ((BitmapDrawable) drawableM36426d).getBitmap();
                BNaviInfo bNaviInfo = new BNaviInfo();
                bNaviInfo.roadName = string;
                bNaviInfo.distance = i10;
                bNaviInfo.turnIcon = bitmap;
                C4292f.this.f21131f.updateGuideInfo(bNaviInfo);
            }
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: d */
        public void mo18992d() {
            if (C4292f.this.f21134i) {
                C7411b.m39083r().m39086a("4.0.25.1748", "1", "3");
            }
            C4292f.this.f21134i = false;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: e */
        public void mo18995e(Message message) {
            C7411b.m39083r().m39089b("4.h");
            EnumC4285a.INSTANCE.m18867a(41, message.arg1, message.arg2, null);
            if (C4292f.this.f21131f != null) {
                C4292f.this.f21131f.onStartYawing();
            }
            C7411b.m39083r().m39086a("4.0.25.1748", "1", message.arg1 == 12 ? "0" : "1");
            C4292f.this.f21134i = true;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: f */
        public void mo18996f(Message message) {
            if (C4820j.m21710e()) {
                Toast.makeText(C4292f.this.f21127b, "偏航路线规划成功", 1).show();
            }
            EnumC4285a.INSTANCE.m18867a(39, message.arg1, message.arg2, null);
            LogUtil.out("BNSDKLightNaviManager", "lngo.onYawingRerouteSuccess. mIsOnStarted=" + C4292f.this.f21129d);
            if (C4292f.this.f21129d) {
                C4292f.this.fullView();
            }
            C4292f.this.f21134i = false;
            C7411b.m39083r().m39086a("4.0.25.1748", "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: g */
        public void mo18997g(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: h */
        public void mo18998h(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: i */
        public void mo18999i(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: j */
        public void mo19000j(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: k */
        public void mo19001k(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: l */
        public void mo19002l(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: m */
        public void mo19003m(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: n */
        public void mo19004n(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: o */
        public void mo19005o(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: p */
        public void mo19006p(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: q */
        public void mo19007q(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: r */
        public void mo19008r(Message message) {
            EnumC4285a.INSTANCE.m18867a(36, message.arg1, message.arg2, null);
            LogUtil.out("BNSDKLightNaviManager", "onRemainInfoUpdate=" + message.arg1 + message.arg2);
            if (C4292f.this.f21131f != null) {
                C4292f.this.f21131f.onRemainInfoUpdate(message.arg1, message.arg2);
            }
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: s */
        public void mo19009s(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: t */
        public void mo19010t(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: y */
        public void mo19011y(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: d */
        public void mo18993d(Message message) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18981a(int i10, int i11) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: b */
        public void mo18988b(boolean z10) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18982a(int i10, boolean z10, boolean z11) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: b */
        public void mo18987b(Message message) {
            EnumC4285a.INSTANCE.m18867a(37, message.arg1, message.arg2, null);
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18984a(boolean z10) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: b */
        public void mo18985b() {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18980a(int i10) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: a */
        public void mo18979a() {
            C4292f.this.fullView();
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: e */
        public void mo18994e() {
            C4292f.this.f21134i = false;
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: c */
        public void mo18990c(int i10) {
        }

        @Override // com.baidu.navisdk.lightnavi.listener.InterfaceC4847a
        /* JADX INFO: renamed from: c */
        public void mo18989c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18958a(Object obj) {
        MapItem mapItem = (MapItem) obj;
        int i10 = mapItem.mItemID;
        if (mapItem.mClickType == 1) {
            C7411b.m39083r().m39087a("4.8", "", null, null);
        } else {
            C7411b.m39083r().m39087a("4.8", null, "", null);
        }
        C5388a.m25907f().m25909a().f26367d++;
        if (i10 < 0 || i10 > 3) {
            return;
        }
        BNRoutePlaner.getInstance().m20362n(i10);
        if (this.f21132g != null) {
            this.f21132g.routeClicked(BNRouteGuider.getInstance().convertToTabIndex(i10));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18975a() {
        if (C7257c0.m38017d(this.f21127b) && isIpoRoadCondOnOrOff()) {
            BNMapController.getInstance().showTrafficMap(true);
            BNSettingManager.setIpoRoadCondOnOff(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18976a(boolean z10) {
        if (z10) {
            BNMapController.getInstance().showCarResultLayer(true);
            if (BNMapController.getInstance().getSDKMapController() != null) {
                BNMapController.getInstance().getSDKMapController().m40171a(false);
                return;
            }
            return;
        }
        BNMapController.getInstance().showCarResultLayer(true);
        if (BNMapController.getInstance().getSDKMapController() != null) {
            BNMapController.getInstance().getSDKMapController().m40171a(true);
        }
    }
}
