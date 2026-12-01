package com.baidu.navisdk.pronavi.p154ui.base;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.data.C4668a;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.pageframe.store.data.C5404c;
import com.baidu.navisdk.pageframe.store.p134i.InterfaceC5406b;
import com.baidu.navisdk.poisearch.model.C5416b;
import com.baidu.navisdk.pronavi.base.C5428c;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.data.model.C5468k;
import com.baidu.navisdk.pronavi.data.p138vm.C5522f;
import com.baidu.navisdk.pronavi.data.p138vm.C5568o;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.base.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5978b extends C5428c {

    /* JADX INFO: renamed from: z */
    private final WeakReference<ViewGroup> f28208z;

    public C5978b(Activity activity, C4668a c4668a, C5252h c5252h, InterfaceC7030a interfaceC7030a, InterfaceC5406b interfaceC5406b, ViewGroup viewGroup, RGBaseLogicFrame rGBaseLogicFrame) {
        super(activity, "RGUiContext", c4668a, interfaceC5406b, rGBaseLogicFrame, c5252h, interfaceC7030a);
        this.f28208z = new WeakReference<>(viewGroup);
    }

    /* JADX INFO: renamed from: M */
    public String m29091M() {
        RoutePlanNode routePlanNodeM22508g = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
        return (routePlanNodeM22508g == null || routePlanNodeM22508g.getUID() == null) ? "" : routePlanNodeM22508g.getUID();
    }

    /* JADX INFO: renamed from: N */
    public LifecycleOwner m29092N() {
        return C6784b.m34169g0().m34231h();
    }

    /* JADX INFO: renamed from: O */
    public int m29093O() {
        C5612w c5612w = (C5612w) mo25969c(C5612w.class);
        return c5612w != null ? c5612w.m27363f() : BNCommSettingManager.getInstance().getIsShowMapSwitch();
    }

    /* JADX INFO: renamed from: P */
    public ViewGroup m29094P() {
        WeakReference<ViewGroup> weakReference = this.f28208z;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: Q */
    public int m29095Q() {
        return C6378a.f29433a.m31089a();
    }

    /* JADX INFO: renamed from: R */
    public int m29096R() {
        return C6378a.f29433a.m31095b();
    }

    /* JADX INFO: renamed from: S */
    public ViewGroup m29097S() {
        return C6828x.m34987a().m35159F();
    }

    /* JADX INFO: renamed from: T */
    public void m29098T() {
        m20786j().m19141e("RGDialogsComponent").m19123a(10016).m19126a();
    }

    /* JADX INFO: renamed from: U */
    public boolean m29099U() {
        C5568o c5568o = (C5568o) mo25969c(C5568o.class);
        return c5568o != null && c5568o.m27128f();
    }

    /* JADX INFO: renamed from: V */
    public boolean m29100V() {
        if (EnumC7268i.PRO_NAV.m38120d() && C4820j.m21709d()) {
            return false;
        }
        return C5032a.m23099b().m23110b("talos_switch_cs_list", false);
    }

    /* JADX INFO: renamed from: W */
    public boolean m29101W() {
        C4330h c4330hM19126a = m20786j().m19141e("RGHighwaySubscribeComponent").m19123a(3).m19126a();
        return c4330hM19126a != null && c4330hM19126a.m19162a("resultA", false);
    }

    /* JADX INFO: renamed from: X */
    public boolean m29102X() {
        C4330h c4330hM19126a = m20786j().m19141e("RGDialogsComponent").m19123a(10017).m19126a();
        return c4330hM19126a != null && c4330hM19126a.m19165b("resultA");
    }

    /* JADX INFO: renamed from: Y */
    public boolean mo28629Y() {
        return false;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m29103Z() {
        if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getCurrentState())) {
            return C5416b.m26061p().m26087l();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m29105a(String str, int i10) {
        C4330h c4330hM19126a = m20786j().m19141e(str).m19123a(i10).m19126a();
        return c4330hM19126a != null && c4330hM19126a.m19162a("resultA", false);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m29106a0() {
        C5522f c5522f = (C5522f) mo25969c(C5522f.class);
        return c5522f != null && c5522f.m26871d();
    }

    /* JADX INFO: renamed from: b */
    public int m29107b(String str, int i10) {
        C4330h c4330hM19126a = m20786j().m19141e(str).m19123a(i10).m19126a();
        if (c4330hM19126a != null) {
            return c4330hM19126a.m19166c("resultA");
        }
        return 0;
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m29109b0() {
        C5468k c5468k = (C5468k) m25968b(C5468k.class);
        if (c5468k != null) {
            return c5468k.m26505c().get();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m29111c(int i10) {
        m20786j().m19141e("RGDialogsComponent").m19123a(10015).m19124a(Integer.valueOf(i10)).m19126a();
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m29112c0() {
        C4330h c4330hM19126a = m20786j().m19141e("RGParkingLotListComponent").m19123a(3).m19126a();
        boolean z10 = c4330hM19126a != null && c4330hM19126a.m19165b("resultA");
        C4330h c4330hM19126a2 = m20786j().m19141e("RGSaveParkComponent").m19123a(10003).m19126a();
        return z10 || (c4330hM19126a2 != null && c4330hM19126a2.m19165b("resultA"));
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m29113d0() {
        C4330h c4330hM19126a;
        return RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getCurrentState()) && (c4330hM19126a = m20786j().m19141e("RGParkingLotListComponent").m19123a(3).m19126a()) != null && c4330hM19126a.m19165b("resultA");
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m29114e0() {
        C4330h c4330hM19126a = m20786j().m19141e("RGShareComponent").m19123a(10005).m19126a();
        return c4330hM19126a != null && c4330hM19126a.m19165b("resultA");
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m29115f0() {
        return C6741d.m33915k().m33928d();
    }

    /* JADX INFO: renamed from: g */
    public boolean mo28891g(String str) {
        return this.f26486v.run(str);
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m29116g0() {
        C4330h c4330hM19126a = m20786j().m19141e("RGUgcComponent").m19123a(10007).m19126a();
        return c4330hM19126a != null && c4330hM19126a.m19162a("resultA", false);
    }

    /* JADX INFO: renamed from: h0 */
    public void m29117h0() {
        m20786j().m19141e("RGUgcGroupComponent").m19123a(10008).m19126a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m29108b(int i10) {
        C5588d c5588d = (C5588d) mo25969c(C5588d.class);
        return (c5588d != null ? c5588d.m27260d() : 1) == i10;
    }

    @Override // com.baidu.navisdk.pageframe.p135ui.C5407a
    /* JADX INFO: renamed from: c */
    public <T extends C5404c> T mo25969c(Class<T> cls) {
        return (T) super.mo25969c(m26195d(cls));
    }

    /* JADX INFO: renamed from: c */
    public C4330h m29110c(String str, int i10) {
        return m20786j().m19141e(str).m19123a(i10).m19126a();
    }

    /* JADX INFO: renamed from: a */
    public void m29104a(boolean z10) {
        m20786j().m19141e("RGSettingPageComponent").m19123a(10006).m19124a(Boolean.valueOf(z10)).m19126a();
    }
}
