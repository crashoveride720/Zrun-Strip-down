package com.baidu.navisdk.p159ui.routeguide.navicenter.impl;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.commontool.C4550d;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.InterfaceC4567f;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4585b;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4667c;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.abtest.model.C4943l;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.naviresult.C5388a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6805f;
import com.baidu.navisdk.p159ui.routeguide.control.C6807h;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.holder.C6848a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.C6863b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.C6864c;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6930c;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6939j;
import com.baidu.navisdk.p159ui.routeguide.model.C6941l;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.p159ui.routeguide.model.C6948s;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.InterfaceC5785a;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.ugc.interaction.C6524c;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7270j;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7019i implements InterfaceC4567f {

    /* JADX INFO: renamed from: a */
    private final BNavigatorLogic f34137a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5785a f34138b = new a(this);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.i$a */
    public class a implements InterfaceC5785a {
        public a(C7019i c7019i) {
        }

        @Override // com.baidu.navisdk.pronavi.logic.func.routeplan.InterfaceC5785a
        /* JADX INFO: renamed from: a */
        public boolean mo28263a(C4585b c4585b) {
            if (!C6929b0.m36405D().m36450s()) {
                return false;
            }
            EnumC7268i.PRO_NAV.m38104a("calcRoute isInterceptRecalRouteOnPreYawing ");
            BNRoutePlaner.getInstance().m20486a(new C4587d(c4585b), 3, 5301);
            return true;
        }
    }

    public C7019i(BNavigatorLogic bNavigatorLogic) {
        this.f34137a = bNavigatorLogic;
    }

    /* JADX INFO: renamed from: a */
    private void m37315a(Message message, boolean z10) {
        int i10 = message.arg2;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RGSubStatusListenerImpl", "onStartYawing naviSight=" + i10 + "，isFake" + z10);
        }
        boolean zM36453v = C6929b0.m36405D().m36453v();
        C6848a.m35100d().m35104b(false);
        C6929b0.m36405D().m36436g(true);
        C6941l.m36597f().m36603b(true);
        C6848a.m35100d().m35102a(false);
        C5256l.m25012f().f25699b = false;
        C6929b0.m36405D().m36416a(z10);
        C6828x.m34987a().m35302i(z10);
        if (zM36453v) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSubStatusListenerImpl", "onStartYawing: refreshGuidePanelMode");
            }
            C6828x.m34987a().m35270c1();
        }
        if (i10 == 7 || C6813d.m34556K().m34634m()) {
            if (z10) {
                return;
            }
            C6851a.m35113X1().m35266c(JarUtils.getResources().getString(C4662R.string.nsdk_string_indoor_nav_route_plan_yawing_text));
            C6813d.m34556K().m34646y();
            return;
        }
        if (!z10) {
            C4667c.m21096b().m21099a(11, 12);
        }
        C6929b0.m36405D().m36434f(false);
        C6828x.m34987a().m35310k();
        String topState = RouteGuideFSM.getInstance().getTopState();
        if (!RGFSMTable.FsmState.HUD.equals(topState) && !RGFSMTable.FsmState.HUDMirror.equals(topState)) {
            if (RouteGuideParams.NavState.NAV_STATE_OPERATE.equals(C6936g.m36525g().m36531b())) {
                C6784b.m34169g0().m34244u().m37277n();
            }
            C6942m.m36610w().m36618a(false);
            if (C6741d.m33915k().m33930f()) {
                C4338e.m19198E().m19233a(true);
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_YAWING_START);
            if (!z10 && RGFSMTable.FsmState.SimpleGuide.equals(RouteGuideFSM.getInstance().getCurrentState()) && !C6828x.m34987a().m35166H0()) {
                C6828x.m34987a().m35270c1();
            }
        }
        C5254j.m24998g().m25010e();
        C6942m.m36610w().m36642u();
        C6939j.m36577e().m36582d();
        C6930c.m36458a().m36460b(false);
        C6948s.m36764a().m36765a(false);
        C6828x.m34987a().m35165H();
        C6822r.m34746h().m34760f();
        C6784b.m34169g0().m34249z();
        C6823s.m34780f0().m34862a(false, false, false);
        C6828x.m34987a().m35268c(false);
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGHighwaySubscribeComponent").m19123a(2).m19126a();
            c5978bM34245v.m20786j().m19141e("RGScaleLogoComponent").m19123a(10004).m19124a((Object) 1).m19126a();
        }
        C6828x.m34987a().m35269c0();
        C6828x.m34987a().m35276d0();
        C6828x.m34987a().m35215Z();
        C6828x.m34987a().m35173J1();
        C6949t.m36781t().m36800f();
        C6828x.m34987a().m35213Y();
        C4929a.m22560i().m22578c();
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37245b().m34522f();
        }
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGSettingPageComponent").m19123a(10009).m19126a();
            c5978bM34245v.m29104a(false);
        }
        LogUtil.m37974e("XDVoice", "onRoutePlanYawing（） , XDPlan can't show");
        C6741d.m33915k().m33924b(false);
        if (!z10) {
            C6828x.m34987a().m35164G1();
            C6851a.m35113X1().m35266c(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_nav_route_plan_yawing_text));
        }
        C7411b.m39083r().m39086a("4.0.25.1748", "0", z10 ? "0" : "1");
    }

    /* JADX INFO: renamed from: c */
    private void m37317c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGSubStatusListenerImplVIA_ETA", "clearToolboxViaEta-> getUnpassedApproachPoiCount= " + EnumC5120b.INSTANCE.m23681f());
        }
        if (EnumC5120b.INSTANCE.m23681f() < 1) {
            C6828x.m34987a().m35318l0();
            C6929b0.m36405D().m36408B();
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m37318d() {
        Bundle destRecommendInfo = BNRouteGuider.getInstance().getDestRecommendInfo();
        C6864c c6864cM35584a = C6864c.m35584a(destRecommendInfo, BNCommSettingManager.getInstance().getPrefParkSearch());
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("dest model:" + c6864cM35584a + ",:" + destRecommendInfo);
        }
        if (!c6864cM35584a.m35585a()) {
            return false;
        }
        if (!C7259d0.m38033a(C6784b.m34169g0().m34226e())) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("RGSubStatusListenerImpl", "enterDestRecommend: is not Connect Network");
            }
            return false;
        }
        BNRoutePlaner.getInstance().m20363o();
        C6828x.m34987a().m35269c0();
        BNRouteGuider.getInstance().stopRouteGuide();
        C6741d.m33915k().m33933i();
        C5231f.m24805o().mo24789h();
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.Voice)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.VOICE_STATE_EXIT);
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENTER_ARRIVE_DEST);
        C6828x.m34987a().m35216Z0();
        C6524c.m32484a().m32504a(2);
        BNRoutePlaner.getInstance().m20368q(10);
        C6815k.m34664g().m34667a(new C6863b(C6784b.m34169g0().m34226e(), c6864cM35584a, C6784b.m34169g0().m34177G()));
        return true;
    }

    /* JADX INFO: renamed from: e */
    private void m37319e() {
        C4550d.m20144c().m20147a(C4665a.m20958c().m20959a(), C4550d.f21792e);
        SDKDebugFileUtil.get(SDKDebugFileUtil.END_GUIDE_FILENAME).add("onArriveDest: will quit routeguide!!!");
        C7411b.m39083r().m39087a("1.5", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        C7411b.m39083r().m39087a("3.v.a", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, C6813d.m34556K().m34634m() ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1", null);
        C5388a.m25907f().m25909a().m25923b(true);
        C4943l.m22634x().m22643g(false);
        this.f34137a.m37172c(false);
        this.f34137a.m37126E0();
        C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410343", "410343");
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4567f
    /* JADX INFO: renamed from: b */
    public void mo20298b(Message message) {
        int i10 = message.arg2;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGSubStatusListenerImpl", "onReRouteComplete-> naviSight=" + i10);
        }
        C6929b0.m36405D().m36425c(false);
        m37321g();
        C6929b0.f33535C = false;
        C6929b0.m36405D().m36436g(false);
        C6929b0.m36405D().m36416a(false);
        C6941l.m36597f().m36603b(false);
        C6941l.m36596d(false);
        C6942m.m36610w().m36642u();
        C6939j.m36577e().m36582d();
        C6741d.m33915k().m33924b(true);
        C7411b.m39083r().m39086a("3.v.6", "99", i10 + "");
        if (i10 == 7 || C6813d.m34556K().m34636o()) {
            C6828x.m34987a().m35335p0();
            C6828x.m34987a().m35269c0();
            C6828x.m34987a().m35276d0();
            C6828x.m34987a().m35270c1();
            C6813d.m34556K().m34647z();
            return;
        }
        C6828x.m34987a().m35270c1();
        C6828x.m34987a().m35293g0();
        if (C6784b.m34169g0().m34241r() != null) {
            C6784b.m34169g0().m34241r().m37408i();
        }
        C6828x.m34987a().m35165H();
        C6828x.m34987a().m35335p0();
        C6828x.m34987a().m35269c0();
        C6828x.m34987a().m35276d0();
        C6784b.m34169g0().m34249z();
        C6851a.m35113X1().m35307j(false);
        String topState = RouteGuideFSM.getInstance().getTopState();
        if (!RGFSMTable.FsmState.HUD.equals(topState) && !RGFSMTable.FsmState.HUDMirror.equals(topState)) {
            if (C6741d.m33915k().m33930f()) {
                C4338e.m19198E().m19233a(false);
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_YAWING_REROUTED);
        }
        if (this.f34137a.m37117A() != null) {
            this.f34137a.m37117A().mo18912c();
        }
        m37317c();
        Bundle bundle = new Bundle();
        LogUtil.m37974e("RGSubStatusListenerImpl", "OfflineToOnline getRoutePlanSubResult subResult " + BNRoutePlaner.getInstance().m20338a((ArrayList<Bundle>) null, bundle));
        if (C5232a.f25532j != 2 && BNRoutePlaner.getInstance().m20332B()) {
            C6828x.m34987a().m35338q(true);
        }
        if (bundle.containsKey("enPlanNetMode")) {
            BNRoutePlaner.getInstance().m20370r(bundle.getInt("enPlanNetMode"));
        }
        LogUtil.m37974e("XDVoice", "onReRouteComplete（） , XDPlan setEnable(true)");
        C6823s.m34780f0().m34810D();
        C6823s.m34780f0().m34812F();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4567f
    /* JADX INFO: renamed from: f */
    public void mo20302f(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("onRoutePlanFakeYawing");
        }
        C7411b.m39083r().mo21702a("3.6.4", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        C4943l.m22634x().m22644s();
        if (!C5044f.m23195c().f24119c.f24300k0) {
            m37315a(message, true);
        } else {
            C6929b0.m36405D().m36425c(true);
            m37320f();
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4567f
    /* JADX INFO: renamed from: g */
    public void mo20303g(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("onYawingLoading");
        }
        if (C5044f.m23195c().f24119c.f24300k0) {
            C6929b0.m36405D().m36425c(false);
            m37321g();
            m37315a(message, false);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4567f
    /* JADX INFO: renamed from: h */
    public void mo20304h(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RGSubStatusListenerImpl", "onRoutePlanYawing");
        }
        C7411b.m39083r().mo21702a("3.6.4", "1");
        ProNaviStatItem.m38884L().m38922p();
        C5388a.m25907f().m25909a().m25932i();
        C4943l.m22634x().m22644s();
        if (C6784b.m34169g0().m34237n() != null) {
            C6784b.m34169g0().m34237n().m21317a();
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19993d(BNRouteGuider.getInstance().getTruckSDKYawStamp());
        }
        if (!C5044f.m23195c().f24119c.f24300k0) {
            m37315a(message, false);
        } else {
            C6929b0.m36405D().m36425c(true);
            m37320f();
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4567f
    /* JADX INFO: renamed from: i */
    public void mo20305i(Message message) {
        if (message.arg2 == 5) {
            C6851a.m35113X1().m35334p(message.arg1 != 11);
        } else {
            C6851a.m35113X1().m35334p(false);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m37321g() {
        RGRoutePlanFunc rGRoutePlanFunc;
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
            return;
        }
        rGRoutePlanFunc.m28251b(this.f34138b);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4567f
    /* JADX INFO: renamed from: c */
    public void mo20299c(Message message) {
        int i10 = message.arg2;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGSubStatusListenerImpl", "onArriveDestNear-> naviSight=" + i10);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m37320f() {
        RGRoutePlanFunc rGRoutePlanFunc;
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
            return;
        }
        rGRoutePlanFunc.m28229a(this.f34138b);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4567f
    /* JADX INFO: renamed from: e */
    public void mo20301e(Message message) {
        if (RouteGuideFSM.getInstance().getTopState() == RGFSMTable.FsmState.ArriveDest) {
            LogUtil.m37974e("RGSubStatusListenerImpl", "onReRouteCarFree - getCurrentState is ArriveDest, return!");
            return;
        }
        if (C6813d.m34556K().m34634m()) {
            LogUtil.m37974e("RGSubStatusListenerImpl", "onReRouteCarFree - isIndoorParkState, return!");
            return;
        }
        LogUtil.m37974e("RGSubStatusListenerImpl", "onReRouteCarFree");
        C6929b0.m36405D().m36438h(true);
        C6929b0.m36405D().m36436g(false);
        C6941l.m36597f().m36603b(false);
        C6828x.m34987a().m35165H();
        C6741d.m33915k().m33933i();
        C6828x.m34987a().m35146A1();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4567f
    /* JADX INFO: renamed from: d */
    public void mo20300d(Message message) {
        int i10 = message.arg2;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RGSubStatusListenerImpl", "onRoutePlanBegin-> naviSight=" + i10);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m37316b() {
        m37319e();
        C6813d.m34556K().m34641t();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4567f
    /* JADX INFO: renamed from: a */
    public void mo20297a(Message message) {
        int i10 = message.arg2;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGSubStatusListenerImpl", "onArriveDest-> naviSight=" + i10);
        }
        this.f34137a.m37185i(true);
        C6805f c6805f = C6805f.f32242a;
        if (c6805f.m34440d()) {
            C7411b.m39083r().m39087a("38.0.21.1473", null, null, null);
        }
        if (c6805f.m34436a()) {
            return;
        }
        if (i10 != 7 && !C6813d.m34556K().m34636o()) {
            m37314a();
        } else {
            m37316b();
        }
        if (this.f34137a.m37117A() != null) {
            this.f34137a.m37117A().mo18908a(0, -1, -1, null);
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo19954H();
            }
        }
        C7411b.m39083r().mo21702a("4.0.2.1764", "0");
    }

    /* JADX INFO: renamed from: a */
    private void m37314a() {
        m37319e();
        if (!C4820j.m21710e()) {
            if (BNSettingManager.isAutoQuitWhenArrived()) {
                C6784b.m34169g0().m34219b0();
                return;
            }
            return;
        }
        if (C5232a.f25532j == 2) {
            C6784b.m34169g0().m34219b0();
            return;
        }
        if (C6784b.m34169g0().m34229f().m37357f()) {
            C6807h.m34492i().m34495a();
            if (C6784b.m34169g0().m34236m() != null) {
                C6784b.m34169g0().m34236m().m37245b().m34525i();
                return;
            }
            return;
        }
        if (C6784b.m34169g0().m34229f().m37358g()) {
            C6784b.m34169g0().m34219b0();
            return;
        }
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        boolean z10 = false;
        if (c4927f != null && c4927f.m22508g() != null) {
            int parkType = c4927f.m22508g().getParkType();
            z10 = C7270j.m38150c(parkType) || C7270j.m38151d(parkType);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSubStatusListenerImpl", "arriveCarDest parkType: " + parkType);
            }
        }
        if (LogUtil.LOGGABLE) {
            Bundle bundle = new Bundle();
            BNRouteGuider.getInstance().getRouteInfoInUniform(24, bundle);
            LogUtil.m37974e("RGSubStatusListenerImpl", "onArriveDest->getDestNodeInfo=" + bundle + ", isIndoorScene=" + z10);
        }
        if (z10 && C6813d.m34556K().m34629h()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGSubStatusListenerImpl", "handleArriveCarDest=true!");
            }
        } else {
            if (m37318d()) {
                return;
            }
            C6784b.m34169g0().m34219b0();
        }
    }
}
