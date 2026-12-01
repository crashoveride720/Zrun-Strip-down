package com.baidu.navisdk.p159ui.routeguide.navicenter.impl;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.cmdrequest.C4526b;
import com.baidu.navisdk.comapi.commontool.C4550d;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.p159ui.routeguide.control.C6820p;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.icar.p140ui.fragment.RGICarFragmentAdapterComponent;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.j */
/* JADX INFO: loaded from: classes3.dex */
public class C7020j implements InterfaceC7030a {

    /* JADX INFO: renamed from: a */
    private final WeakReference<BNavigatorLogic> f34139a;

    public C7020j(BNavigatorLogic bNavigatorLogic) {
        this.f34139a = new WeakReference<>(bNavigatorLogic);
    }

    /* JADX INFO: renamed from: r */
    private void m37322r() {
        if (C6784b.m34169g0().m34182L()) {
            C4338e.m19198E().m19233a(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: a */
    public void mo37326a(int i10, int i11, int i12, Object obj) {
        RGRoutePlanFunc rGRoutePlanFunc;
        WeakReference<BNavigatorLogic> weakReference;
        WeakReference<BNavigatorLogic> weakReference2;
        if (2 == i10) {
            if (i12 == 0) {
                if (1 == i11) {
                    C6828x.m34987a().m35328n1();
                    return;
                } else {
                    if (i11 == 0) {
                        C6828x.m34987a().m35177L();
                        return;
                    }
                    return;
                }
            }
            if (1 == i11) {
                WeakReference<BNavigatorLogic> weakReference3 = this.f34139a;
                if (weakReference3 == null || weakReference3.get() == null || this.f34139a.get().m37117A() == null) {
                    return;
                }
                this.f34139a.get().m37117A().mo18908a(101, 4, ((Integer) obj).intValue(), this);
                return;
            }
            if (i11 != 0 || (weakReference2 = this.f34139a) == null || weakReference2.get() == null || this.f34139a.get().m37117A() == null) {
                return;
            }
            this.f34139a.get().m37117A().mo18908a(101, 5, ((Integer) obj).intValue(), this);
            return;
        }
        if (3 == i10) {
            WeakReference<BNavigatorLogic> weakReference4 = this.f34139a;
            if (weakReference4 == null || weakReference4.get() == null) {
                return;
            }
            this.f34139a.get().m37210w0();
            this.f34139a.get().m37138L().m37273a(i12 != 100, obj instanceof Bundle ? (Bundle) obj : null);
            return;
        }
        if (5 == i10) {
            if (i11 == 0) {
                C4666b.m20999a(3, (Object) 0);
                return;
            }
            if (1 == i11) {
                C6851a.m35113X1().m35152C1();
                BNRouteGuider.getInstance().calcOtherRoute(2, 1);
                return;
            }
            if (2 == i11) {
                mo37328a(false);
                C4666b.m20999a(5, (Object) 0);
                return;
            }
            if (3 == i11) {
                WeakReference<BNavigatorLogic> weakReference5 = this.f34139a;
                if (weakReference5 != null && weakReference5.get() != null) {
                    this.f34139a.get().m37179f(false);
                }
                Bundle bundle = new Bundle();
                bundle.putString("source", "7");
                C4666b.m20999a(18, (Object) bundle);
                return;
            }
            if (4 == i11) {
                WeakReference<BNavigatorLogic> weakReference6 = this.f34139a;
                if (weakReference6 != null && weakReference6.get() != null) {
                    this.f34139a.get().m37179f(false);
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("source", "7");
                C4666b.m20999a(7, (Object) bundle2);
                return;
            }
            return;
        }
        if (6 == i10) {
            if (i11 != 0 || (weakReference = this.f34139a) == null || weakReference.get() == null) {
                return;
            }
            this.f34139a.get().m37125E().mo21280a(i12);
            return;
        }
        if (9 != i10) {
            if (10 == i10) {
                C4550d.m20144c().m20149a((RoutePlanNode) obj);
                return;
            }
            return;
        }
        int iM37348a = C6784b.m34169g0().m34229f().m37348a();
        if (C6784b.m34169g0().m34229f().m37349a(iM37348a)) {
            C7411b.m39083r().m39087a("3.5.a", Integer.toString(iM37348a), "1", null);
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28226C();
            }
            C6823s.m34780f0().m34862a(false, false, false);
            return;
        }
        HashMap map = (HashMap) obj;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (map.size() == 1) {
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(entry.getKey());
                if (entry.getValue() != null && ((ArrayList) entry.getValue()).size() != 0) {
                    arrayList2 = (ArrayList) entry.getValue();
                }
            }
        }
        C6822r.m34746h().m34755a((ArrayList<String>) arrayList, (ArrayList<String>) arrayList2, 20, 0);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: b */
    public boolean mo37331b(boolean z10) {
        if (C7086h.m37839a()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RouteGuide", "onFullViewAction ForbidDaulClickUtils.isFastDoubleClick()");
            }
            return false;
        }
        WeakReference<BNavigatorLogic> weakReference = this.f34139a;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        this.f34139a.get().m37210w0();
        this.f34139a.get().m37138L().m37274c(z10);
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: c */
    public void mo37333c(boolean z10) {
        WeakReference<BNavigatorLogic> weakReference = this.f34139a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        WeakReference<BNavigatorLogic> weakReference2 = this.f34139a;
        if (z10) {
            weakReference2.get().m37125E().mo21284a(true);
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_open_roadcondition"));
        } else {
            weakReference2.get().m37125E().mo21284a(false);
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_close_roadcondition"));
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: d */
    public void mo37334d() {
        m37322r();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: e */
    public void mo37335e() {
        C6822r.m34746h().m34756b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: f */
    public boolean mo37336f() {
        if (!C6938i.m36542u().m36568l()) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "exitEnlargeMapState: ");
        }
        C6784b.m34169g0().m34249z();
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
        C6938i.m36542u().m36556b(0);
        C7411b.m39083r().m39089b("3.q.2");
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: g */
    public void mo37337g() {
        WeakReference<BNavigatorLogic> weakReference;
        if (C7086h.m37839a() || (weakReference = this.f34139a) == null || weakReference.get() == null) {
            return;
        }
        this.f34139a.get().m37197q();
        this.f34139a.get().m37125E().mo21298h();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: h */
    public boolean mo37338h() {
        RGRoutePlanFunc rGRoutePlanFunc;
        C6929b0.f33537E = 3;
        int iM37354d = C6784b.m34169g0().m34229f().m37354d();
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.m37974e("RouteGuide", "onPlateLimitChangeReCalcRoute() --> reCalcRoute():" + iM37354d);
        }
        C7411b.m39083r().m39087a("3.5.a", Integer.toString(iM37354d), "1", null);
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28226C();
        }
        C6823s.m34780f0().m34862a(false, false, false);
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: i */
    public boolean mo37339i() {
        return false;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: j */
    public boolean mo37340j() {
        return RGMultiMapStateService.f27926y.m28514a(C6784b.m34169g0().m34220c());
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: k */
    public void mo37341k() {
        LogUtil.m37974e("RouteGuide", "onCancelLoading");
        C4526b.m20057a().m20063a(1);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: l */
    public void mo37342l() {
        WeakReference<BNavigatorLogic> weakReference = this.f34139a;
        if (weakReference == null || weakReference.get() == null || this.f34139a.get().m37123D() == null) {
            return;
        }
        this.f34139a.get().m37179f(false);
        this.f34139a.get().m37123D().m21322c(RGICarFragmentAdapterComponent.f27328u.m27547d());
        m37322r();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: m */
    public void mo37343m() {
        WeakReference<BNavigatorLogic> weakReference = this.f34139a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        C7411b.m39083r().m39089b("1.9");
        this.f34139a.get().m37138L().m37280q();
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_zoom_in"));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: n */
    public void mo37344n() {
        if (C7086h.m37839a()) {
            return;
        }
        C7411b.m39083r().m39087a("1.5", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        C6784b.m34169g0().m34188R();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: o */
    public boolean mo37345o() {
        return false;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: p */
    public void mo37346p() {
        if (C7086h.m37839a()) {
            return;
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19956L();
        }
        WeakReference<BNavigatorLogic> weakReference = this.f34139a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f34139a.get().m37125E().mo21290c();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: q */
    public boolean mo37347q() {
        RGRoutePlanFunc rGRoutePlanFunc;
        m37322r();
        String strM37352c = C6784b.m34169g0().m34229f().m37352c();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "onPlateLimitChangeReCalcRoute: " + strM37352c);
        }
        if (TextUtils.isEmpty(strM37352c)) {
            return false;
        }
        C6929b0.f33537E = 3;
        int iM37354d = C6784b.m34169g0().m34229f().m37354d();
        if (enumC7268i.m38120d()) {
            LogUtil.m37974e("RouteGuide", "onPlateLimitChangeReCalcRoute() --> reCalcRoute():" + iM37354d);
        }
        C7411b.m39083r().m39087a("3.5.a", Integer.toString(iM37354d), "1", null);
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28226C();
        }
        C6823s.m34780f0().m34862a(false, false, false);
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: b */
    public void mo37329b() {
        C6822r.m34746h().m34759e();
        m37322r();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: b */
    public void mo37330b(int i10) {
        String str;
        if (i10 == 1) {
            str = "asr_e_c_main_route";
        } else if (i10 == 2) {
            str = "asr_e_c_slave_route";
        } else if (i10 == 4) {
            str = "asr_e_c_viaduck_route";
        } else {
            str = i10 == 8 ? "asr_e_c_ground_route" : null;
        }
        C4505a.m19873a().m19879a(new C4488b(str));
        C6820p.m34717b().m34719a(i10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: c */
    public void mo37332c() {
        if (C7086h.m37839a()) {
            return;
        }
        LogUtil.m37974e("RouteGuide", "onMultiRouteSwitchAction");
        C7411b.m39083r().m39087a("3.s.5", "", null, null);
        C6954y.m36851z().f33863r = 0;
        C6818n.m34704f().m34706a(C5256l.m25012f().f25702e);
        BNMapController.getInstance().updateLayer(10);
        BNMapController.getInstance().clearLayer(23);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: a */
    public void mo37327a(int i10, boolean z10) {
        C5978b c5978bMo28780f;
        C6784b.m34169g0().m34173C();
        BNavigatorLogic bNavigatorLogic = this.f34139a.get();
        if (bNavigatorLogic == null || (c5978bMo28780f = bNavigatorLogic.mo28780f()) == null) {
            return;
        }
        c5978bMo28780f.m20786j().m19141e("RGUgcGroupComponent").m19123a(10002).m19124a(Integer.valueOf(i10)).m19131b(Boolean.valueOf(z10)).m19126a();
        m37322r();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: a */
    public void mo37328a(boolean z10) {
        WeakReference<BNavigatorLogic> weakReference = this.f34139a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f34139a.get().m37125E().mo21293e();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: a */
    public void mo37323a() {
        WeakReference<BNavigatorLogic> weakReference = this.f34139a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        C7411b.m39083r().m39089b("1.a");
        this.f34139a.get().m37138L().m37281r();
        C4505a.m19873a().m19879a(new C4488b("asr_e_c_zoom_out"));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: a */
    public void mo37325a(int i10, int i11) {
        m37322r();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a
    /* JADX INFO: renamed from: a */
    public void mo37324a(int i10) {
        EnumC5850a enumC5850a;
        RGMultiMapStateService rGMultiMapStateService = (RGMultiMapStateService) C6784b.m34169g0().m34234k().m21970d("RGMultiMapStateService");
        if (rGMultiMapStateService != null) {
            if (i10 == 2) {
                enumC5850a = EnumC5850a.SPLIT;
            } else if (i10 != 3) {
                enumC5850a = EnumC5850a.D2;
            } else {
                enumC5850a = EnumC5850a.D3;
            }
            rGMultiMapStateService.m28510a(enumC5850a, (enumC5850a == EnumC5850a.SPLIT && RGFSMTable.FsmState.Fullview.equals(RouteGuideFSM.getInstance().getCurrentGlassState())) ? false : true);
            C7411b.m39083r().m39087a("11.0.7.1598", C6828x.m34987a().m35144A() + "", RGMultiMapStateService.f27926y.m28513a(enumC5850a), SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
    }
}
