package com.baidu.navisdk.pronavi.base;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.datastruct.C4899e;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.module.viewbound.C5378a;
import com.baidu.navisdk.p159ui.adapter.C6632a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6808i;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.widget.RGRootViewFrameLayout;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.icar.p140ui.fixedbtn.RGICarBottomFixedBtnComponent;
import com.baidu.navisdk.pronavi.icar.p140ui.fragment.RGICarFragmentAdapterComponent;
import com.baidu.navisdk.pronavi.icar.p140ui.lane.RGICarLaneComponent;
import com.baidu.navisdk.pronavi.icar.p140ui.multimap.RGICar2D3DBtnComponent;
import com.baidu.navisdk.pronavi.icar.p140ui.naviplay.RGICarNaviPlayComponent;
import com.baidu.navisdk.pronavi.icar.p140ui.phonebind.RGPhoneCarBindComponent;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.service.carlogooffset.InterfaceC5805b;
import com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame;
import com.baidu.navisdk.pronavi.p154ui.devicestate.RGDeviceStateComponent;
import com.baidu.navisdk.pronavi.p154ui.dialog.RGDialogsComponent;
import com.baidu.navisdk.pronavi.p154ui.enlarge.RGEnlargeRoadMapComponent;
import com.baidu.navisdk.pronavi.p154ui.floatguide.RGFloatViewComponent;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanelICarComponent;
import com.baidu.navisdk.pronavi.p154ui.highway.component.RGHighwaySubscribeComponent;
import com.baidu.navisdk.pronavi.p154ui.hud.RGHUDComponent;
import com.baidu.navisdk.pronavi.p154ui.lane.RGEnlargeLaneLineComponent;
import com.baidu.navisdk.pronavi.p154ui.lane.RGNormalLaneLineComponent;
import com.baidu.navisdk.pronavi.p154ui.logo.RGScaleLogoComponent;
import com.baidu.navisdk.pronavi.p154ui.mapmode.RGMapModeComponent;
import com.baidu.navisdk.pronavi.p154ui.mock.RGMockGuideComponent;
import com.baidu.navisdk.pronavi.p154ui.nearbysearch.RGNearbySearchComponent;
import com.baidu.navisdk.pronavi.p154ui.other.RGCommonComponent;
import com.baidu.navisdk.pronavi.p154ui.sdk.RGSDKViewChangeComponent;
import com.baidu.navisdk.pronavi.p154ui.settingpage.RGSettingPageComponent;
import com.baidu.navisdk.pronavi.p154ui.share.RGShareComponent;
import com.baidu.navisdk.pronavi.p154ui.switchroute.RGSwitchRouteComponent;
import com.baidu.navisdk.pronavi.p154ui.ugc.RGGuideFollowComponent;
import com.baidu.navisdk.pronavi.p154ui.yaw.RGYawComponent;
import com.baidu.navisdk.pronavi.state.RGUiStateFrame;
import com.baidu.navisdk.pronavi.statemachine.C5947b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.uiframe.ModularUiFrame;
import com.baidu.navisdk.util.common.C7266h;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes2.dex */
public class RGDefaultBaseUiFrame<C extends C5978b> extends RGUiFrame<C> {

    /* JADX INFO: renamed from: w */
    private float f26462w;

    /* JADX INFO: renamed from: x */
    private final ViewTreeObserver.OnGlobalLayoutListener f26463x;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.base.RGDefaultBaseUiFrame$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC5425a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC5425a() {
        }

        /* JADX WARN: Code duplicated, block: B:18:0x007e  */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int i10;
            int i11;
            if (((RGUiStateFrame) RGDefaultBaseUiFrame.this).f28132u == null) {
                C5378a.m25801e().m25812d();
                return;
            }
            String currentState = ((C5978b) ((ModularUiFrame) RGDefaultBaseUiFrame.this).f34623f).m26200p().getCurrentState();
            if (RGFSMTable.FsmState.BrowseMap.equals(currentState)) {
                C5378a.m25801e().m25808a();
                return;
            }
            if (!((C5978b) ((ModularUiFrame) RGDefaultBaseUiFrame.this).f34623f).m26186K()) {
                Rect rect = new Rect();
                ((RGUiStateFrame) RGDefaultBaseUiFrame.this).f28132u.getGlobalVisibleRect(rect);
                if (rect.left > 0) {
                    i11 = -ScreenUtil.getInstance().getNaviBarHeight();
                    i10 = 0;
                } else {
                    i11 = 0;
                    i10 = 0;
                }
            } else if (C6784b.m34169g0().m34244u().mo21352h()) {
                i11 = 0;
                i10 = 0;
            } else {
                i10 = -ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
                i11 = 0;
            }
            C5378a.m25801e().m25806a(i11, i10).m25807a(C6851a.m35113X1().m35317l()).m25807a(C6823s.m34780f0().m34923i()).m25807a(RGDefaultBaseUiFrame.this.m29085D());
            C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
            C6808i c6808iM37245b = c7008cM34236m != null ? c7008cM34236m.m37245b() : null;
            if (c6808iM37245b != null) {
                C5378a.m25801e().m25807a(c6808iM37245b.m34517b());
            }
            C5378a.m25801e().m25809a(500L);
            if (RGFSMTable.FsmState.SimpleGuide.equals(currentState)) {
                RGDefaultBaseUiFrame.this.m26118N();
            }
        }
    }

    public RGDefaultBaseUiFrame(C c10, View view) {
        super("RGUI", c10, view, true);
        this.f26462w = LlmConfig.TEMPERATURE_MIN;
        this.f26463x = new ViewTreeObserverOnGlobalLayoutListenerC5425a();
        m26115K();
    }

    /* JADX INFO: renamed from: K */
    private void m26115K() {
        mo26128H();
        if (mo26138d().m26182G()) {
            mo26129I();
        } else {
            mo26130J();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    private void m26116L() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "onEnterFlipOuterScreen: ");
        }
        C4666b.m21058f0();
        ((C5978b) this.f34623f).m20786j().m19141e("RGDialogsComponent").m19123a(10001).m19126a();
        EnumC4802b.FUNC_INDOOR_PACK.m21673a(false);
        EnumC4802b.FUNC_ENLARGE.m21673a(false);
        C6936g.m36525g().m36532b(false);
        if (C6784b.m34169g0().m34245v() != null) {
            C6784b.m34169g0().m34245v().m20786j().m19141e("RGHighwaySubscribeComponent").m19123a(2).m19126a();
        }
        C5758a c5758a = (C5758a) ((C5978b) this.f34623f).m25973l().m21129l();
        if (c5758a != null) {
            c5758a.m20786j().m19141e("RGMultiMapStateService").m19123a(524289).m19124a((Object) "flipOuterScreen").m19131b(Boolean.FALSE).m19126a();
        }
        if (C6813d.m34556K().m34634m()) {
            C6813d.m34556K().m34609a(0);
            return;
        }
        boolean zM26194c = ((C5978b) this.f34623f).m26194c(RGFSMTable.FsmState.HUD, RGFSMTable.FsmState.HUDMirror);
        C c10 = this.f34623f;
        if (zM26194c) {
            ((C5978b) c10).m26200p().run(RGFSMTable.FsmEvent.CONTINUE_NAVI);
            return;
        }
        boolean zM26194c2 = ((C5978b) c10).m26194c(RGFSMTable.FsmState.EnlargeRoadmap);
        C c11 = this.f34623f;
        if (zM26194c2) {
            ((C5978b) c11).m26210z().mo37336f();
            return;
        }
        boolean zM26194c3 = ((C5978b) c11).m26194c(RGFSMTable.FsmState.SimpleGuide);
        C c12 = this.f34623f;
        if (zM26194c3) {
            if (((C5978b) c12).m26196d(RGFSMTable.FsmState.Fullview)) {
                ((C5978b) this.f34623f).m26200p().setFullViewByUser(false);
                ((C5978b) this.f34623f).m26210z().mo37326a(3, 0, 0, null);
                return;
            }
            return;
        }
        ((C5978b) c12).m26210z().mo37326a(3, 0, 0, null);
        if (((C5978b) this.f34623f).m26196d(RGFSMTable.FsmState.Fullview)) {
            ((C5978b) this.f34623f).m26200p().setFullViewByUser(false);
            ((C5978b) this.f34623f).m26210z().mo37326a(3, 0, 0, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    private void m26117M() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "onExitFlipOuterScreen: ");
        }
        EnumC4802b.FUNC_INDOOR_PACK.m21673a(true);
        EnumC4802b.FUNC_ENLARGE.m21673a(true);
        C5758a c5758a = (C5758a) ((C5978b) this.f34623f).m25973l().m21129l();
        if (c5758a != null) {
            c5758a.m20786j().m19141e("RGMultiMapStateService").m19123a(524291).m19124a((Object) "flipOuterScreen").m19133b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public void m26118N() {
        InterfaceC5805b interfaceC5805b;
        C c10 = this.f34623f;
        if (c10 == 0 || (interfaceC5805b = (InterfaceC5805b) ((C5978b) c10).m25971e("BNCarLogoOffsetRegionService")) == null) {
            return;
        }
        interfaceC5805b.mo28316a(m26126F(), m26127G(), this.f34626i);
    }

    /* JADX INFO: renamed from: b */
    private void m26121b(int i10) {
        C5588d c5588d = (C5588d) ((C5978b) this.f34623f).mo25969c(C5588d.class);
        if (c5588d != null) {
            c5588d.m27259a(i10);
        }
    }

    /* JADX INFO: renamed from: E */
    public void m26125E() {
        m37929a(new C5947b(this));
        m37933b(m37935c("RGDefaultState"));
    }

    /* JADX INFO: renamed from: F */
    public InterfaceC4673a0 m26126F() {
        return (InterfaceC4673a0) m37910b("RGLeftBucketComponent");
    }

    /* JADX INFO: renamed from: G */
    public InterfaceC4673a0 m26127G() {
        return (InterfaceC4673a0) m37910b("RGRightBucketComponent");
    }

    /* JADX INFO: renamed from: H */
    public void mo26128H() {
        m37906a(new RGGuideFollowComponent((C5978b) this.f34623f));
        m37906a(new RGDialogsComponent((C5978b) this.f34623f));
        m37906a(new RGHighwaySubscribeComponent((C5978b) this.f34623f));
        m37906a(new RGCommonComponent((C5978b) this.f34623f));
        m37906a(new RGYawComponent((C5978b) this.f34623f));
        m37906a(new RGSwitchRouteComponent((C5978b) this.f34623f));
        m37906a(new RGMapModeComponent((C5978b) this.f34623f));
        m37906a(new RGFloatViewComponent((C5978b) this.f34623f));
        m37906a(new RGDeviceStateComponent((C5978b) this.f34623f));
        m37906a(new RGHUDComponent((C5978b) this.f34623f));
        m37906a(new RGMockGuideComponent((C5978b) this.f34623f));
        m37906a(new RGNearbySearchComponent((C5978b) this.f34623f));
        m37906a(new RGShareComponent((C5978b) this.f34623f));
        m37906a(new RGNormalLaneLineComponent((C5978b) this.f34623f));
        m37906a(new RGEnlargeLaneLineComponent((C5978b) this.f34623f));
        m37906a(new RGSettingPageComponent((C5978b) this.f34623f));
        m37906a(new RGScaleLogoComponent((C5978b) this.f34623f));
        m37906a(new RGEnlargeRoadMapComponent((C5978b) this.f34623f));
        m37906a(new RGSDKViewChangeComponent((C5978b) this.f34623f));
    }

    /* JADX INFO: renamed from: I */
    public void mo26129I() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "initOnlyICarModule: ");
        }
        m37906a(new RGICarFragmentAdapterComponent((C5978b) this.f34623f));
        RGGuidePanelICarComponent rGGuidePanelICarComponent = new RGGuidePanelICarComponent((C5978b) this.f34623f);
        m37906a(rGGuidePanelICarComponent);
        m37907a(new RGICarLaneComponent((C5978b) this.f34623f), rGGuidePanelICarComponent);
        m37906a(new RGICarBottomFixedBtnComponent((C5978b) this.f34623f));
        m37906a(new RGICarNaviPlayComponent((C5978b) this.f34623f));
        m37906a(new RGICar2D3DBtnComponent((C5978b) this.f34623f));
        m37906a(new RGPhoneCarBindComponent((C5978b) this.f34623f));
    }

    /* JADX INFO: renamed from: J */
    public void mo26130J() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "initOnlyPhoneModule: ");
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: a */
    public ViewGroup mo26133a(Context context, int i10) {
        super.mo26133a(context, i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "loadUiFrameRootView:" + i10);
        }
        try {
            RGRootViewFrameLayout rGRootViewFrameLayout = this.f28132u;
            if (rGRootViewFrameLayout != null) {
                C7266h.m38094a(rGRootViewFrameLayout);
                this.f28132u.removeAllViews();
                this.f28132u = null;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        RGRootViewFrameLayout rGRootViewFrameLayout2 = (RGRootViewFrameLayout) JarUtils.preloadInflate(context, m26131a(i10), null, false);
        this.f28132u = rGRootViewFrameLayout2;
        if (rGRootViewFrameLayout2 != null) {
            rGRootViewFrameLayout2.addOnGlobalLayoutListener(this.f26463x);
        }
        return this.f28132u;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: c */
    public void mo26137c(BaseUiFrame<?> baseUiFrame) {
        super.mo26137c(baseUiFrame);
        this.f26462w = ((C5978b) this.f34623f).m26205u().mo39990a();
        if (baseUiFrame != null && "RGSmallScreenUi".equals(baseUiFrame.m29073o())) {
            m26116L();
        }
        C6851a.m35113X1().m35185N1();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: d */
    public void mo26139d(BaseUiFrame<?> baseUiFrame) {
        super.mo26139d(baseUiFrame);
        ((C5978b) this.f34623f).m26209y().init(((C5978b) this.f34623f).mo20781e(), ((C5978b) this.f34623f).mo26199o());
        RGRootViewFrameLayout rGRootViewFrameLayout = this.f28132u;
        if (rGRootViewFrameLayout != null) {
            rGRootViewFrameLayout.setVisibility(0);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: e */
    public void mo26140e(BaseUiFrame<?> baseUiFrame) {
        super.mo26140e(baseUiFrame);
        this.f26462w = LlmConfig.TEMPERATURE_MIN;
        ((C5978b) this.f34623f).m26200p().run(RGFSMTable.FsmEvent.CONTINUE_NAVI);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: f */
    public void mo26141f(BaseUiFrame<?> baseUiFrame) {
        super.mo26141f(baseUiFrame);
        if (baseUiFrame != null && "RGSmallScreenUi".equals(baseUiFrame.m29073o())) {
            m26117M();
        }
        C6851a.m35113X1().m35289f1();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame, com.baidu.navisdk.pronavi.state.RGUiStateFrame, com.baidu.navisdk.uiframe.state.UiStateFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: h */
    public void mo26143h() {
        super.mo26143h();
        m37905a(C5255k.f25691a, "onCreate", "normal");
        m26121b(this.f34626i);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame, com.baidu.navisdk.pronavi.state.RGUiStateFrame, com.baidu.navisdk.uiframe.state.UiStateFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: i */
    public void mo26144i() {
        super.mo26144i();
        if (this.f26462w != LlmConfig.TEMPERATURE_MIN) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f34618a, "onDestroy setDpiScale: " + this.f26462w);
            }
            ((C5978b) this.f34623f).m26205u().setDpiScale(this.f26462w);
            this.f26462w = LlmConfig.TEMPERATURE_MIN;
        }
        try {
            RGRootViewFrameLayout rGRootViewFrameLayout = this.f28132u;
            if (rGRootViewFrameLayout != null) {
                C7266h.m38094a(rGRootViewFrameLayout);
                this.f28132u.removeAllViews();
                this.f28132u = null;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: n */
    public HashMap<String, Object> mo26145n() {
        HashMap<String, Object> map = new HashMap<>(4, 1.0f);
        map.put("compass", Boolean.valueOf(BNCommSettingManager.getInstance().isShowCarDirCompass()));
        map.put("dpiscale", Float.valueOf(this.f26462w));
        map.put("map_2d_look", Boolean.FALSE);
        Boolean bool = Boolean.TRUE;
        map.put("3dcarlogo", bool);
        map.put("clickRouteSwitch", bool);
        map.put("xiaoDu", bool);
        map.put("xiaoDuSceneaid", bool);
        map.put("ugcDetail", bool);
        map.put("isSimpleGuideModel", Boolean.valueOf(!C7050b.m37611s()));
        map.put("isShowServiceAreaList", bool);
        return map;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateFrame
    /* JADX INFO: renamed from: s */
    public void mo26146s() {
        Float fValueOf = Float.valueOf(1.0f);
        super.mo26146s();
        RouteGuideFSM.getInstance().addUiStateListener(this);
        HashMap<String, C4899e> mapM23147a = C5044f.m23195c().f24146p0.m23147a("default");
        boolean zM23149b = C5044f.m23195c().f24146p0.m23149b("default");
        if (mo26138d().m26182G()) {
            mapM23147a = C6632a.f31348a.m33332a(mapM23147a);
        }
        C5978b c5978b = (C5978b) this.f34623f;
        c5978b.m26190a(C5427b.f26470c.m26175a(c5978b, c5978b.mo26199o(), false, zM23149b, mapM23147a, new C20232n<>(fValueOf, fValueOf)), RouteGuideFSM.getInstance(), BNMapController.getInstance().getMapController(), null, ScreenUtil.getInstance());
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: f */
    public boolean mo26142f() {
        return true;
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: d */
    public C mo26138d() {
        return (C) super.mo26138d();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: c */
    public void mo26136c(Configuration configuration) {
        super.mo26136c(configuration);
        m37913c();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame, com.baidu.navisdk.uiframe.ModularUiFrame, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        if (c4323a.m19143f() == 10002) {
            String str = (String) c4323a.m19127a(C11807bt.f67097e);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            m37908a(str);
            return null;
        }
        return super.mo19154a(c4323a);
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: a */
    public Configuration mo26132a(Configuration configuration) {
        return C6378a.f29433a.m31093a(configuration, ((C5978b) this.f34623f).mo20781e());
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: a */
    public void mo26134a(Configuration configuration, View view) {
        super.mo26134a(configuration, view);
        m26121b(configuration.orientation);
    }

    /* JADX INFO: renamed from: a */
    public int m26131a(int i10) {
        if (2 == i10) {
            if (((C5978b) this.f34623f).m26182G()) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f34618a, "obtainUiLayoutId: is icar");
                }
                return C4662R.layout.nsdk_layout_icar_mapmode_main_land;
            }
            return C4662R.layout.nsdk_layout_rg_mapmode_main_land_new_v2;
        }
        return C4662R.layout.nsdk_layout_rg_mapmode_main_new_v2;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: a */
    public void mo26135a(BaseUiFrame<?> baseUiFrame) {
        super.mo26135a(baseUiFrame);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "onHideBefore4SwitchUiFrame mMapDpiScale: " + this.f26462w);
        }
        RGRootViewFrameLayout rGRootViewFrameLayout = this.f28132u;
        if (rGRootViewFrameLayout != null) {
            rGRootViewFrameLayout.setVisibility(8);
        }
    }
}
