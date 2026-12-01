package com.baidu.navisdk.p159ui.routeguide.navicenter.impl;

import android.os.Bundle;
import android.os.Looper;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.event.C4489c;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.asr.busi.C4971e;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.naviresult.C5388a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.asr.instruction.EnumC6746e;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6820p;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.holder.C6848a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6939j;
import com.baidu.navisdk.p159ui.routeguide.model.C6941l;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.p159ui.routeguide.model.C6955z;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7271j0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.h */
/* JADX INFO: loaded from: classes3.dex */
public class C7018h extends AbstractC4584a {

    /* JADX INFO: renamed from: a */
    private final BNavigatorLogic f34136a;

    public C7018h(BNavigatorLogic bNavigatorLogic) {
        this.f34136a = bNavigatorLogic;
    }

    /* JADX INFO: renamed from: a */
    private void m37309a(int i10) {
        if (C4678c.m21147p().m21158h().mo21228u0()) {
            LogUtil.m37974e("RouteGuide", "handleMainSlaveViaductResultMsg ,lightNavi ing");
            return;
        }
        LogUtil.m37974e("RouteGuide", "handleMainSlaveViaductResultMsg source:" + i10);
        if (i10 == 3) {
            C6820p.m34717b().m34721b(2);
            if (C5388a.m25907f().m25909a().m25924c() == 0 || C5388a.m25907f().m25909a().m25924c() == 1) {
                C5388a.m25907f().m25909a().m25922b(1);
            } else {
                C5388a.m25907f().m25909a().m25922b(3);
            }
            C4505a.m19873a().m19879a(new C4489c("asr_e_s_slave_route_callback"));
            return;
        }
        if (i10 == 4) {
            C6820p.m34717b().m34721b(1);
            if (C5388a.m25907f().m25909a().m25924c() == 0 || C5388a.m25907f().m25909a().m25924c() == 1) {
                C5388a.m25907f().m25909a().m25922b(1);
            } else {
                C5388a.m25907f().m25909a().m25922b(3);
            }
            C4505a.m19873a().m19879a(new C4489c("asr_e_s_main_route_callback"));
            return;
        }
        if (i10 == 5) {
            C6820p.m34717b().m34721b(3);
            if (C5388a.m25907f().m25909a().m25924c() == 0 || C5388a.m25907f().m25909a().m25924c() == 2) {
                C5388a.m25907f().m25909a().m25922b(2);
            } else {
                C5388a.m25907f().m25909a().m25922b(3);
            }
            C4505a.m19873a().m19879a(new C4489c("asr_e_s_viaduck_route_callback"));
            return;
        }
        if (i10 != 6) {
            if (i10 == 7) {
                LogUtil.m37974e("RouteGuide", "handleMainSlaveViaductResultMsg UNKNOWN_ROUTE_PLAN_RESULT");
                C6820p.m34717b().m34718a();
                return;
            }
            return;
        }
        C6820p.m34717b().m34721b(4);
        if (C5388a.m25907f().m25909a().m25924c() == 0 || C5388a.m25907f().m25909a().m25924c() == 2) {
            C5388a.m25907f().m25909a().m25922b(2);
        } else {
            C5388a.m25907f().m25909a().m25922b(3);
        }
        C4505a.m19873a().m19879a(new C4489c("asr_e_s_ground_route_callback"));
    }

    /* JADX INFO: renamed from: b */
    private void m37310b() {
        C5978b c5978bMo28780f = this.f34136a.mo28780f();
        if (c5978bMo28780f != null) {
            c5978bMo28780f.m20786j().m19141e("RGDialogsComponent").m19123a(10012).m19126a();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m37311c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", "enterFullViewStateIfNeeded-> mCalcRouteType= " + C6929b0.f33537E + ", isSetFullViewByUser= " + RouteGuideFSM.getInstance().isSetFullViewByUser());
            LogUtil.printCallStack();
        }
        int i10 = C6929b0.f33537E;
        if (i10 == 1) {
            if (C5415a.m26041k().m26056f() != 1) {
                C6784b.m34169g0().m34244u().m37279p();
                return;
            } else {
                if (RGFSMTable.FsmState.North2D.equals(RouteGuideFSM.getInstance().getCurrentGlassState()) || RGFSMTable.FsmState.Car3D.equals(RouteGuideFSM.getInstance().getCurrentGlassState())) {
                    this.f34136a.m37138L().m37272a(5000L);
                    return;
                }
                return;
            }
        }
        if (i10 != 5 && i10 != 10 && i10 != 7 && i10 != 8) {
            switch (i10) {
                case 13:
                case 14:
                    break;
                case 15:
                    break;
                default:
                    C6784b.m34169g0().m34244u().m37279p();
                    break;
            }
            return;
        }
        boolean zIsSetFullViewByUser = RouteGuideFSM.getInstance().isSetFullViewByUser();
        BNavigatorLogic bNavigatorLogic = this.f34136a;
        if (zIsSetFullViewByUser) {
            bNavigatorLogic.m37138L().m37276m();
        } else {
            bNavigatorLogic.m37138L().m37272a(5000L);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m37312d() {
        boolean z10;
        C6929b0.f33535C = false;
        C6823s.m34780f0().m34901d(109);
        C6828x.m34987a().m35165H();
        C6784b.m34169g0().m34249z();
        C6851a.m35113X1().m35307j(false);
        C5256l.m25012f().f25699b = false;
        m37308a();
        C6828x.m34987a().m35269c0();
        C6828x.m34987a().m35335p0();
        C5254j.m24998g().m25004b(false);
        C7054f.f34366a.m37679a(this.f34136a.mo28778d(), "RGRouteGuideService", 600003);
        C5254j.m24998g().m25008d(false);
        C6828x.m34987a().m35293g0();
        C5256l.m25012f().f25699b = false;
        String topState = RouteGuideFSM.getInstance().getTopState();
        if (C6929b0.f33537E != 15) {
            if (RGFSMTable.FsmState.EnlargeRoadmap.equals(topState)) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_BACK);
            } else if (RGFSMTable.FsmState.BrowseMap.equals(topState)) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
            } else if (RGFSMTable.FsmState.NearbySearch.equals(topState)) {
                C6822r.m34746h().m34758d();
            } else if (RGFSMTable.FsmState.DynamicLayer.equals(topState)) {
                RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            } else {
                z10 = true;
            }
            z10 = false;
        } else {
            z10 = false;
        }
        C6942m.m36610w().m36618a(false);
        C6848a.m35100d().m35104b(false);
        C6828x.m34987a().m35270c1();
        C6941l.m36596d(false);
        C6942m.m36610w().m36642u();
        C6939j.m36577e().m36582d();
        C6822r.m34746h().m34760f();
        if (z10) {
            this.f34136a.m37138L().m37279p();
        }
        if (C6784b.m34169g0().m34241r() != null) {
            C6784b.m34169g0().m34241r().m37408i();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m37313e() {
        int i10 = C6929b0.f33537E;
        if (i10 == 1) {
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_route_search"));
        } else {
            if (i10 != 2) {
                return;
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_route_preference"));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
    public String getName() {
        return "Naving";
    }

    @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
    public boolean isPersist() {
        return true;
    }

    @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
    public boolean mustOnMainThread() {
        return true;
    }

    @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
    public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
        C5978b c5978bMo28780f;
        RGRoutePlanFunc rGRoutePlanFunc;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuide", " onRoutePlan=====resultType:" + i10);
        }
        if (i10 == 1) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteGuide", " rpListenerV2=====  RP_BEFORE_START:" + i11);
                LogUtil.m37974e("RouteGuide", " rpListenerV2=====  RGSimpleGuideModel.mCalcRouteType:" + C6929b0.f33537E);
                LogUtil.m37974e("RouteGuide", " rpListenerV2=====  RP_BEFORE_START:" + C6784b.m34169g0().m34171A());
            }
            this.f34136a.m37183h(true);
            if (!C6784b.m34169g0().m34171A()) {
                C6828x.m34987a().m35355u1();
                return;
            }
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo20020n0() != null) {
                interfaceC4704lM21161k.mo20020n0().onStart();
            }
            switch (C6929b0.f33537E) {
                case 1:
                    C6851a.m35113X1().m35274d(C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_loading_text));
                    break;
                case 2:
                case 3:
                case 4:
                case 7:
                case 16:
                default:
                    C6851a.m35113X1().m35274d(C7080b.m37807g(C4662R.string.nsdk_string_rg_change_prefer_loading_text));
                    break;
                case 5:
                case 10:
                case 13:
                case 14:
                    C6851a.m35113X1().m35274d(C7080b.m37807g(C4662R.string.nsdk_string_rg_voice_change_route_loading_text));
                    break;
                case 6:
                    C6851a.m35113X1().m35274d(C7080b.m37807g(C4662R.string.nsdk_string_rg_del_via_loading_text));
                    break;
                case 8:
                    C6851a.m35113X1().m35274d(C7080b.m37807g(C4662R.string.nsdk_string_rg_add_via_loading_text));
                    break;
                case 9:
                    C6851a.m35113X1().m35274d(C7080b.m37807g(C4662R.string.nsdk_string_rg_add_restore_dest_loading_text));
                    break;
                case 11:
                    C6851a.m35113X1().m35274d(C7080b.m37807g(C4662R.string.nsdk_road_cond_refresh_ing));
                    break;
                case 12:
                    C6851a.m35113X1().m35274d(C7080b.m37807g(C4662R.string.nsdk_string_rg_add_dest_loading_text));
                    break;
                case 15:
                    C6851a.m35113X1().m35274d("我正在帮你找寻新的路线");
                    break;
                case 17:
                case 18:
                case 19:
                    break;
            }
        }
        if (i10 == 2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", " rpListenerV2=====  RP_SUCCESS_NORMAL:" + this.f34136a.m37143Q());
            }
            C6741d.m33915k().m33924b(true);
            if (!this.f34136a.m37143Q() && !C6815k.m34664g().m34672c(1008)) {
                C7271j0.m38152d().m38200a(502);
                C7271j0.m38152d().m38205b(502);
                return;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", " rpListenerV2=====  RP_SUCCESS_NORMAL hasCallRerouted:" + this.f34136a.m37178e0());
            }
            if (this.f34136a.m37178e0()) {
                this.f34136a.m37183h(false);
                C5978b c5978bMo28780f2 = this.f34136a.mo28780f();
                if (c5978bMo28780f2 != null) {
                    c5978bMo28780f2.m20786j().m19141e("RGSaveParkComponent").m19123a(10002).m19126a();
                }
                if (this.f34136a.m37123D() != null) {
                    this.f34136a.m37123D().m21321c();
                }
                C7050b.m37615w();
                C6828x.m34987a().m35343r0();
                C5254j.m24998g().m25010e();
                if (i11 == 2) {
                    C6828x.m34987a().m35338q(false);
                    C6823s.m34780f0().m34854a(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_offline_to_online_succeed_tips), true);
                }
                if (BNavigatorLogic.f33983z0) {
                    this.f34136a.m37203t();
                }
                m37312d();
                C4666b.m21072i0();
                C6955z.m36896d();
                this.f34136a.m37164a(true, i11);
                C6828x.m34987a().m35338q(C5232a.f25532j != 2 && BNRoutePlaner.getInstance().m20496e() == 2);
                this.f34136a.m37197q();
                m37311c();
                m37313e();
                C6949t.m36781t().m36812r();
                Bundle bundle2 = new Bundle();
                JNIGuidanceControl.getInstance().getNotificationYBarMsg(bundle2, new ArrayList<>());
                C6823s.m34780f0().m34912e(bundle2);
                C6929b0.f33537E = 0;
                this.f34136a.m37187j(false);
                return;
            }
            return;
        }
        if (i10 == 3 || i10 == 4) {
            LogUtil.m37974e("RouteGuide", " rpListenerV2=====  RP_FAIL_NORMAL:" + i11);
            this.f34136a.m37170c(i11);
            return;
        }
        if (i10 == 5) {
            LogUtil.m37974e("RouteGuide", "rpListenerV2.peng cancleCalcRouteRequest before jump");
            if (!C6784b.m34170h0()) {
                LogUtil.m37974e("RouteGuide", "rpListenerV2.peng cancleCalcRouteRequest return isNaviquit");
                return;
            } else if (Looper.myLooper() != Looper.getMainLooper()) {
                LogUtil.m37974e("RouteGuide", "rpListenerV2.peng cancleCalcRouteRequest return is not mainThread");
                return;
            } else {
                C6784b.m34169g0().m34186P();
                LogUtil.m37974e("RouteGuide", "rpListenerV2.peng cancleCalcRouteRequest after jump");
                return;
            }
        }
        if (i10 == 33) {
            LogUtil.m37974e("RouteGuide", " rpListenerV2=====  RP_FAIL_BUILD_AUTO");
            m37310b();
            return;
        }
        if (i10 == 81) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteGuide", "rpListenerV2=====  RC_UPDATE_SUCCESS");
            }
            if (C5044f.t.m23245b()) {
                C6949t.m36781t().m36812r();
                return;
            }
            return;
        }
        if (i10 == 145) {
            LogUtil.m37974e("RouteGuide", " rpListenerV2=====  SYNC_OPERATION:" + i11);
            C7271j0.m38152d().m38205b(504);
            if (i11 != 3 || this.f34136a.m37189k0() || this.f34136a.m37143Q()) {
                return;
            }
            boolean zJudgeRouteInfoAllReady = JNIGuidanceControl.getInstance().judgeRouteInfoAllReady(JNIGuidanceControl.getInstance().getSelectRouteIdx());
            LogUtil.m37974e("RouteGuide", "RP_SUCCESS_SELECT_ROUTE judgeRouteInfoAllReady isReady:" + zJudgeRouteInfoAllReady);
            if (zJudgeRouteInfoAllReady) {
                C7271j0.m38152d().m38200a(502);
                C7271j0.m38152d().m38205b(502);
                return;
            }
            return;
        }
        if (i10 == 4111) {
            m37309a(i11);
            return;
        }
        if (i10 == 177) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteGuide", " rpListenerV2=====  RC_WEATHER_UPDATE_SUCCESS");
            }
            C6949t.m36781t().m36812r();
            C6949t.m36781t().m36809o();
            C6949t.m36781t().m36794a(false);
            return;
        }
        if (i10 == 178) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteGuide", " rpListenerV2=====  RC_WEATHER_UPDATE_FAILED");
            }
            boolean zM36804j = C6949t.m36781t().m36804j();
            C6949t.m36781t().m36800f();
            C6949t.m36781t().m36794a(false);
            if (!zM36804j || (c5978bMo28780f = this.f34136a.mo28780f()) == null) {
                return;
            }
            c5978bMo28780f.m20786j().m19141e("RGBucketGroupComponent").m19123a(2018).m19126a();
            return;
        }
        switch (i10) {
            case 17:
                LogUtil.m37974e("RouteGuide", " rpListenerV2=====  RP_START_BUILD:" + this.f34136a.m37144R());
                this.f34136a.m37177e(true);
                C5978b c5978bMo28780f3 = this.f34136a.mo28780f();
                if (c5978bMo28780f3 != null) {
                    c5978bMo28780f3.m20786j().m19141e("RGDialogsComponent").m19123a(10011).m19124a((Object) C7080b.m37807g(C4662R.string.nsdk_string_rg_rp_start_build)).m19126a();
                }
                if (C6938i.m36542u().m36568l()) {
                    C6828x.m34987a().m35305j();
                }
                C6851a.m35113X1().m35307j(false);
                C6741d.m33915k().m33926c(true);
                break;
            case 18:
                LogUtil.m37974e("RouteGuide", " rpListenerV2===RP_SUCCESS_BUILD:" + this.f34136a.m37144R() + ", subType:" + i11);
                if (!this.f34136a.m37143Q()) {
                    C7271j0.m38152d().m38200a(502);
                    C7271j0.m38152d().m38205b(502);
                } else if (this.f34136a.m37144R()) {
                    this.f34136a.m37177e(false);
                    m37310b();
                    BNMapController.getInstance().recoveryHighLightRoute();
                    m37312d();
                    C5388a.m25907f().m25909a().m25931h();
                }
                break;
            case 19:
                LogUtil.m37974e("RouteGuide", " rpListenerV2=====  RP_FAIL_BUILD");
                this.f34136a.m37177e(false);
                if (!this.f34136a.m37143Q()) {
                    LogUtil.m37974e("RouteGuide", " reCalcRoute");
                    RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
                    if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                        rGRoutePlanFunc.m28254d(C6813d.m34556K().m34634m());
                    }
                    C6823s.m34780f0().m34862a(false, false, false);
                } else {
                    m37310b();
                    BNMapController.getInstance().recoveryHighLightRoute();
                    C6828x.m34987a().m35293g0();
                    if (!C6954y.m36851z().f33846a) {
                        C6784b.m34169g0().m34244u().m37279p();
                        if (RGFSMTable.FsmState.BrowseMap.equals(RouteGuideFSM.getInstance().getTopState())) {
                            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT);
                        }
                    }
                    String strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_rp_build_fail);
                    if (C6954y.m36851z().m36886w()) {
                        TTSPlayerControl.playXDTTSText(strM37807g, 1);
                    } else {
                        TTSPlayerControl.playTTS(strM37807g, 1);
                    }
                    C4971e.m22769c().m22772a(false);
                    C6823s.m34780f0().m34884b0();
                    EnumC6746e enumC6746e = EnumC6746e.INSTANCE;
                    if (enumC6746e.m33961b()) {
                        C7411b.m39083r().m39087a("3.c.j.7.5", enumC6746e.m33957a(), SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
                        enumC6746e.m33960a(false);
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m37308a() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteGuideVIA_ETA", "clearToolboxViaEta-> getUnpassedApproachPoiCount= " + EnumC5120b.INSTANCE.m23681f());
        }
        if (EnumC5120b.INSTANCE.m23681f() < 1) {
            C6828x.m34987a().m35318l0();
            C6929b0.m36405D().m36408B();
        }
    }
}
