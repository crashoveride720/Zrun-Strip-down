package com.baidu.navisdk.p159ui.routeguide.navicenter.impl;

import android.os.Bundle;
import android.view.ViewGroup;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.state.RGUiStateFrame;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7014d implements InterfaceC4733n {

    /* JADX INFO: renamed from: d */
    private static boolean f34118d = true;

    /* JADX INFO: renamed from: a */
    private final WeakReference<BNavigatorLogic> f34119a;

    /* JADX INFO: renamed from: b */
    private WeakReference<C5978b> f34120b;

    /* JADX INFO: renamed from: c */
    private final AbstractC7421f f34121c = new a("enterFullViewState3s", null);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.d$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (!BNavigatorLogic.f33983z0) {
                return null;
            }
            C7014d.this.m37277n();
            return null;
        }
    }

    public C7014d(BNavigatorLogic bNavigatorLogic) {
        this.f34119a = new WeakReference<>(bNavigatorLogic);
    }

    /* JADX INFO: renamed from: s */
    private void m37269s() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34121c, true);
    }

    /* JADX INFO: renamed from: t */
    private C5978b m37270t() {
        WeakReference<C5978b> weakReference = this.f34120b;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: a */
    public boolean m37273a(boolean z10, Bundle bundle) {
        C5256l.m25012f().f25699b = false;
        m37269s();
        if (C6813d.m34556K().m34633l() && !RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.IndoorPark)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNProNaviUIAction", "enterNaviState-> RGFSMTable.FsmEvent.ENTRY_INDOOR_PARK");
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.ENTRY_INDOOR_PARK);
        }
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.BrowseMap) || RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.IndoorParkBrowse)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNProNaviUIAction", "enterNaviState-> getTopState() == BrowseMap");
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BROWSER_STATE_EXIT, bundle);
            return true;
        }
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.NearbySearch)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNProNaviUIAction", "enterNaviState-> getTopState() == RGFSMTable.FsmState.NearbySearch");
            }
            C6822r.m34746h().m34758d();
            return true;
        }
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNProNaviUIAction", "enterNaviState-> getTopState() == RGFSMTable.FsmState.DynamicLayer");
            }
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
            return true;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNProNaviUIAction", "enterNaviState->:" + z10);
        }
        if (!z10) {
            return true;
        }
        RouteGuideFSM.getInstance().run(RouteGuideFSM.getInstance().getLastestMap2DOr3DStateFromLocal(), bundle);
        return true;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: b */
    public void mo21345b(boolean z10) {
        RGUiStateFrame<?> rGUiStateFrameM28781g;
        if (!C6854a.m35415c().m35423b() || z10) {
            return;
        }
        C6854a.m35415c().m35419a(false);
        if (this.f34119a.get() != null && (rGUiStateFrameM28781g = this.f34119a.get().m28781g()) != null) {
            rGUiStateFrameM28781g.m28910u();
        }
        C6828x.m34987a().m35304i1();
    }

    /* JADX INFO: renamed from: c */
    public void m37274c(boolean z10) {
        if (z10) {
            RouteGuideFSM.getInstance().setFullViewByUser(z10);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNProNaviUIAction", "enterFullViewState by user set");
            }
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.BTN_CLICK_FULL_VIEW);
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: d */
    public void mo21348d() {
        C5978b c5978bM37270t = m37270t();
        if (c5978bM37270t != null) {
            c5978bM37270t.m20786j().m19141e("RGShareComponent").m19123a(10003).m19126a();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: e */
    public boolean mo21349e() {
        return C6828x.m34987a().m35351t0();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: f */
    public void mo21350f() {
        C5978b c5978bM37270t = m37270t();
        if (c5978bM37270t != null) {
            c5978bM37270t.m20786j().m19141e("RGShareComponent").m19123a(10001).m19126a();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: g */
    public void mo21351g() {
        C6851a.m35113X1().m35200S1();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: h */
    public boolean mo21352h() {
        return f34118d;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: i */
    public void mo21353i() {
        C5978b c5978bM37270t = m37270t();
        if (c5978bM37270t != null) {
            c5978bM37270t.m20786j().m19141e("RGShareComponent").m19123a(10004).m19126a();
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: j */
    public boolean mo21354j() {
        return C6378a.f29433a.m31110k();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: k */
    public ViewGroup mo21355k() {
        return C6851a.m35113X1().m35368z();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: l */
    public void mo21356l() {
    }

    /* JADX INFO: renamed from: m */
    public boolean m37276m() {
        m37272a(0L);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m37277n() {
        Bundle bundle;
        if (C7050b.m37609q()) {
            bundle = new Bundle();
            bundle.putBoolean(RGFSMTable.FsmParamsKey.IS_NEED_EXECUTE_GLASS_FMS, false);
        } else {
            bundle = null;
        }
        return m37273a(true, bundle);
    }

    /* JADX INFO: renamed from: o */
    public boolean m37278o() {
        RouteGuideFSM.getInstance().setFullViewByUser(false);
        m37277n();
        return true;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    public void onDestroy() {
        m37269s();
    }

    /* JADX INFO: renamed from: p */
    public void m37279p() {
        LogUtil.m37974e("BNProNaviUIAction", "recoverNaviState -> isSetFullViewByUser= " + RouteGuideFSM.getInstance().isSetFullViewByUser());
        LogUtil.printCallStack();
        if (RouteGuideFSM.getInstance().isSetFullViewByUser()) {
            m37276m();
        } else {
            m37277n();
        }
    }

    /* JADX INFO: renamed from: q */
    public boolean m37280q() {
        if (C6803d.m34416j().m34426e() >= 21) {
            return false;
        }
        C6803d.m34416j().m34427f();
        C6828x.m34987a().m35227a(0L);
        return true;
    }

    /* JADX INFO: renamed from: r */
    public boolean m37281r() {
        if (C6803d.m34416j().m34426e() <= 4) {
            return false;
        }
        C6803d.m34416j().m34428g();
        C6828x.m34987a().m35227a(0L);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void m37275d(boolean z10) {
        f34118d = z10;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: c */
    public boolean mo21347c() {
        return C6828x.m34987a().m35175K0();
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: b */
    public boolean mo21346b() {
        return C6378a.f29433a.m31105g() != 2;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: a */
    public boolean mo21344a() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m37271a(C5978b c5978b) {
        this.f34120b = new WeakReference<>(c5978b);
    }

    /* JADX INFO: renamed from: a */
    public boolean m37272a(long j10) {
        if (j10 > 0) {
            m37274c(false);
            C7418c.m39119a().mo39124a(this.f34121c, new C7420e(2, 0), j10);
        } else {
            m37274c(true);
        }
        return true;
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: a */
    public void mo21343a(boolean z10) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n
    /* JADX INFO: renamed from: a */
    public void mo21342a(int i10, int i11, String str) {
        C6823s.m34780f0().m34834a(i10, i11, str);
    }
}
