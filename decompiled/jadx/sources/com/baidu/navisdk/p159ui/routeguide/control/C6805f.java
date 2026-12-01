package com.baidu.navisdk.p159ui.routeguide.control;

import android.text.TextUtils;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.park.C5203a;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.ViewOnClickListenerC6899m;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.ugc.interaction.C6524c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C6805f {

    /* JADX INFO: renamed from: a */
    public static final C6805f f32242a = new C6805f();

    /* JADX INFO: renamed from: b */
    private static boolean f32243b;

    /* JADX INFO: renamed from: c */
    private static boolean f32244c;

    /* JADX INFO: renamed from: d */
    private static volatile boolean f32245d;

    /* JADX INFO: renamed from: e */
    private static C5203a f32246e;

    private C6805f() {
    }

    /* JADX INFO: renamed from: i */
    private final C5203a m34431i() {
        C5203a c5203aM24616c = C5203a.m24616c(C4666b.m21091v());
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("getSaveParkData-->saveParkListData:");
            sb2.append(c5203aM24616c != null ? c5203aM24616c.toString() : null);
            enumC7268i.m38122e("RGAceParkController", sb2.toString());
        }
        return c5203aM24616c;
    }

    /* JADX INFO: renamed from: j */
    private final void m34432j() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAceParkController", "hideRecommendPoi---");
        }
        BNMapController.getDynamicOverlay().hideAll(BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE);
    }

    /* JADX INFO: renamed from: k */
    private final boolean m34433k() {
        int iM34243t = C6784b.m34169g0().m34243t();
        boolean zMo21373f = C5369b.m25766i().mo21373f();
        boolean zM34175E = C6784b.m34169g0().m34175E();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAceParkController", "sceneType -> " + iM34243t + ", isCar = " + zMo21373f + ", isFromCarLink = " + zM34175E);
        }
        return zMo21373f && !zM34175E;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m34436a() {
        if (!m34433k()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGAceParkController", "canShowDestRecommendCard: isSupportedCarType is false");
            }
            return false;
        }
        RoutePlanNode routePlanNodeM34439c = m34439c();
        boolean zM21082m0 = C4666b.m21082m0();
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            StringBuilder sb2 = new StringBuilder("canShowDestRecommendCard: isAcePark = ");
            sb2.append(f32243b);
            sb2.append(" , hasStallRecord = ");
            sb2.append(f32244c);
            sb2.append(" , endNode = ");
            sb2.append(routePlanNodeM34439c != null ? routePlanNodeM34439c.toString() : null);
            sb2.append(", userIsLogin = ");
            sb2.append(zM21082m0);
            enumC7268i2.m38122e("RGAceParkController", sb2.toString());
        }
        if (!f32243b || (routePlanNodeM34439c == null && !(f32244c && zM21082m0))) {
            return false;
        }
        m34437b(null);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0047 A[PHI: r2
      0x0047: PHI (r2v14 com.baidu.navisdk.module.park.a) = (r2v4 com.baidu.navisdk.module.park.a), (r2v2 com.baidu.navisdk.module.park.a) binds: [B:29:0x005e, B:20:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    public final void m34437b(C5203a c5203a) {
        if (!m34433k()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGAceParkController", "showDestRecommendCard: isSupportedCarType is false");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        C5203a c5203a2 = null;
        if (enumC7268i2.m38120d()) {
            StringBuilder sb2 = new StringBuilder("showDestRecommendCard-->saveParkListData:");
            sb2.append(c5203a != null ? c5203a.toString() : null);
            enumC7268i2.m38122e("RGAceParkController", sb2.toString());
        }
        C5203a c5203aM34431i = c5203a == null ? f32246e : c5203a;
        if (c5203aM34431i == null || !c5203aM34431i.m24633n()) {
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGAceParkController", "showDestRecommendCard-->定位数据无效，需要重新获取定位数据");
            }
            c5203aM34431i = m34431i();
            if (c5203aM34431i != null && c5203aM34431i.m24633n()) {
                c5203a2 = c5203aM34431i;
            } else if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGAceParkController", "showDestRecommendCard-->再次获取的定位数据依然无效");
            }
        } else {
            c5203a2 = c5203aM34431i;
        }
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGAceParkController", "showDestRecommendCard : finalParkData: " + c5203a2);
        }
        boolean zM37582a = C7050b.m37582a("intelligentDestPage", false);
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGAceParkController", "showDestRecommendCard : exitHDNavi: " + zM37582a);
        }
        BNRoutePlaner.getInstance().m20363o();
        C6828x.m34987a().m35269c0();
        BNRouteGuider.getInstance().stopRouteGuide();
        C6741d.m33915k().m33933i();
        C5231f.m24805o().mo24789h();
        if (C15526s.m79938b(RouteGuideFSM.getInstance().getTopState(), RGFSMTable.FsmState.Voice)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.VOICE_STATE_EXIT);
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENTER_ARRIVE_DEST);
        C6828x.m34987a().m35216Z0();
        C6524c.m32484a().m32504a(2);
        BNRoutePlaner.getInstance().m20368q(10);
        m34442f();
        C6815k.m34664g().m34667a(new ViewOnClickListenerC6899m(c5203a2, c5203a == null));
    }

    /* JADX INFO: renamed from: c */
    public final RoutePlanNode m34439c() {
        C5758a c5758aM34233j = C6784b.m34169g0().m34233j();
        RoutePlanNode routePlanNodeM28078l = c5758aM34233j != null ? c5758aM34233j.m28078l() : null;
        RoutePlanNode routePlanNodeM24965a = C6784b.m34169g0().m34240q().m24965a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAceParkController", "getOriginalEndNode-->destMainNode = " + routePlanNodeM28078l + ", lastTimeCalcEndNode = " + routePlanNodeM24965a);
        }
        if (TextUtils.equals(routePlanNodeM28078l != null ? routePlanNodeM28078l.getUID() : null, routePlanNodeM24965a != null ? routePlanNodeM24965a.getUID() : null)) {
            return routePlanNodeM24965a;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m34440d() {
        return f32243b;
    }

    /* JADX INFO: renamed from: e */
    public final void m34441e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAceParkController", "onEnterCarParkGuide---");
        }
        C7411b.m39083r().m39087a("38.0.21.1470", null, null, null);
        f32243b = true;
        f32245d = false;
        BNMapController.getInstance().setACEParkViewMode(1);
        C3588e.m15545k().m15560b(true);
    }

    /* JADX INFO: renamed from: f */
    public final void m34442f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAceParkController", "onEnterIntelligentDest---");
        }
        f32245d = true;
        m34432j();
        BNMapController.getInstance().setACEParkViewMode(0);
        BNMapController.getInstance().setMap2DLook(true);
        C3588e.m15545k().m15560b(true);
    }

    /* JADX INFO: renamed from: g */
    public final void m34443g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAceParkController", "onExitCarParkGuide---");
        }
        f32243b = false;
        f32244c = false;
        f32246e = null;
        f32245d = false;
        BNMapController.getInstance().setACEParkViewMode(0);
        C3588e.m15545k().m15560b(false);
        BNMapController.getInstance().showLayer(8, true);
    }

    /* JADX INFO: renamed from: h */
    public final void m34444h() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAceParkController", "onQuitNavi---");
        }
        f32243b = false;
        f32244c = false;
        f32246e = null;
        f32245d = false;
        BNMapController.getInstance().setACEParkViewMode(0);
        C3588e.m15545k().m15560b(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m34434a(C5203a c5203a) {
        f32246e = c5203a;
    }

    /* JADX INFO: renamed from: a */
    public final void m34435a(boolean z10) {
        f32244c = z10;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m34438b() {
        return f32245d;
    }
}
