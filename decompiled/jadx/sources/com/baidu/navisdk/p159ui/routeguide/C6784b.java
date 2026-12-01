package com.baidu.navisdk.p159ui.routeguide;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4585b;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4718f;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4725j;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4728m;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4734o;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.C6829y;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7006a;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.routeguide.navicenter.impl.C7014d;
import com.baidu.navisdk.p159ui.routeguide.navidiff.C7021a;
import com.baidu.navisdk.p159ui.routeguide.pip.C7023b;
import com.baidu.navisdk.pronavi.base.RGDefaultBaseUiFrame;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.page.C5920c;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6784b {

    /* JADX INFO: renamed from: c */
    private static volatile C6784b f32145c;

    /* JADX INFO: renamed from: b */
    private FrameLayout f32147b = null;

    /* JADX INFO: renamed from: a */
    private BNavigatorLogic f32146a = new BNavigatorLogic();

    /* JADX INFO: renamed from: f0 */
    private void m34168f0() {
        EnumC7268i.PRO_NAV.m38104a("Bnavigator reset");
        FrameLayout frameLayout = this.f32147b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.f32147b = null;
        }
        this.f32146a.onDestroy();
        this.f32146a = null;
    }

    /* JADX INFO: renamed from: g0 */
    public static C6784b m34169g0() {
        if (f32145c == null) {
            synchronized (C6784b.class) {
                try {
                    if (f32145c == null) {
                        f32145c = new C6784b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f32145c;
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m34170h0() {
        return BNavigatorLogic.f33983z0;
    }

    /* JADX INFO: renamed from: A */
    public boolean m34171A() {
        return this.f32146a.m37143Q();
    }

    /* JADX INFO: renamed from: B */
    public boolean m34172B() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            return bNavigatorLogic.m37144R();
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public void m34173C() {
        this.f32146a.m37145S();
    }

    /* JADX INFO: renamed from: D */
    public boolean m34174D() {
        return this.f32146a.m37152Z();
    }

    /* JADX INFO: renamed from: E */
    public boolean m34175E() {
        return this.f32146a.m37169b0();
    }

    /* JADX INFO: renamed from: F */
    public boolean m34176F() {
        return this.f32146a.m37173c0();
    }

    /* JADX INFO: renamed from: G */
    public boolean m34177G() {
        return C6378a.f29433a.m31110k();
    }

    /* JADX INFO: renamed from: H */
    public boolean m34178H() {
        return this.f32146a.m37180f0();
    }

    @Deprecated
    /* JADX INFO: renamed from: I */
    public boolean m34179I() {
        return this.f32146a.m37182g0();
    }

    /* JADX INFO: renamed from: J */
    public boolean m34180J() {
        return this.f32146a.m37186i0();
    }

    /* JADX INFO: renamed from: K */
    public boolean m34181K() {
        return m34243t() == 7;
    }

    /* JADX INFO: renamed from: L */
    public boolean m34182L() {
        return this.f32146a.m37190l0();
    }

    /* JADX INFO: renamed from: M */
    public boolean m34183M() {
        InterfaceC4728m interfaceC4728mM37256l;
        if (m34236m() == null || (interfaceC4728mM37256l = m34236m().m37256l()) == null) {
            return false;
        }
        return interfaceC4728mM37256l.mo21333a();
    }

    /* JADX INFO: renamed from: N */
    public boolean m34184N() {
        return this.f32146a.m37191m0();
    }

    /* JADX INFO: renamed from: O */
    public boolean m34185O() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            return bNavigatorLogic.m37192n0();
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    public void m34186P() {
        this.f32146a.m37194o0();
    }

    /* JADX INFO: renamed from: Q */
    public void m34187Q() {
        this.f32146a.m37196p0();
    }

    /* JADX INFO: renamed from: R */
    public void m34188R() {
        this.f32146a.m37198q0();
    }

    /* JADX INFO: renamed from: S */
    public void m34189S() {
        this.f32146a.mo28783i();
    }

    /* JADX INFO: renamed from: T */
    public void m34190T() {
        this.f32146a.onBackground();
    }

    /* JADX INFO: renamed from: U */
    public void m34191U() {
        if (f32145c != null) {
            synchronized (C6784b.class) {
                try {
                    if (f32145c != null) {
                        f32145c.m34168f0();
                        f32145c = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public void m34192V() {
        this.f32146a.onForeground();
    }

    /* JADX INFO: renamed from: W */
    public void m34193W() {
        this.f32146a.mo28794l();
    }

    /* JADX INFO: renamed from: X */
    public void m34194X() {
        this.f32146a.onPause();
    }

    /* JADX INFO: renamed from: Y */
    public void m34195Y() {
        this.f32146a.onResume();
    }

    /* JADX INFO: renamed from: Z */
    public void m34196Z() {
        this.f32146a.onStart();
    }

    /* JADX INFO: renamed from: a */
    public void m34207a(C4585b c4585b, boolean z10) {
        if (C6828x.m34987a().m35154D0()) {
            EnumC7268i.PRO_NAV.m38104a("calcRoute isInterceptRecalRouteOnVdrGuide ");
            BNRoutePlaner.getInstance().m20486a(new C4587d(c4585b), 3, 5300);
            return;
        }
        if (C6929b0.m36405D().m36450s()) {
            EnumC7268i.PRO_NAV.m38104a("calcRoute isInterceptRecalRouteOnPreYawing ");
            BNRoutePlaner.getInstance().m20486a(new C4587d(c4585b), 3, 5301);
            return;
        }
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        RoutePlanNode routePlanNodeM22508g = c4927f.m22508g();
        RoutePlanNode routePlanNode = c4585b.f21869b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "calcRoute(), oldEndNode=" + routePlanNodeM22508g + ", newEndNode=" + routePlanNode);
        }
        if (routePlanNodeM22508g != null && routePlanNode != null && (routePlanNodeM22508g.mUID != routePlanNode.mUID || routePlanNodeM22508g.getLatitudeE6() != routePlanNode.getLatitudeE6() || routePlanNodeM22508g.getLongitudeE6() != routePlanNode.getLongitudeE6() || routePlanNodeM22508g.mName != routePlanNode.mName)) {
            c4927f.m22486a((String) null);
        }
        if (c4585b.f21885r == null) {
            c4585b.f21885r = new Bundle();
        }
        if (m34236m() != null) {
            InterfaceC4728m interfaceC4728mM37256l = m34236m().m37256l();
            interfaceC4728mM37256l.mo21331a(c4585b.f21885r, c4585b.f21873f);
            c4585b.f21873f = interfaceC4728mM37256l.mo21330a(c4585b.f21873f);
        } else if (enumC7268i.m38117c()) {
            enumC7268i.m38116c("RouteGuide", "calcRouteV2 getModuleControlManager == null");
        }
        c4585b.f21885r.putInt(BNaviCommonParams.RoutePlanKey.VEHICLE_TYPE, C5369b.m25766i().mo21370c());
        C5252h c5252hM34240q = m34169g0().m34240q();
        if (c5252hM34240q != null) {
            c4585b.f21885r.putInt("calc_route_sub_vehicle_type", c5252hM34240q.m24974f());
        }
        String strM22514i = c4927f.m22514i();
        if (!TextUtils.isEmpty(strM22514i)) {
            c4585b.f21885r.putString("permit_info_id", strM22514i);
        }
        BNRoutePlaner.getInstance().m20485a(c4585b, z10);
    }

    /* JADX INFO: renamed from: a0 */
    public void m34212a0() {
        this.f32146a.onStop();
    }

    /* JADX INFO: renamed from: b */
    public void m34214b(int i10) {
        m34233j().m20786j().m19141e("BNRoadConditionService").m19123a(2).m19124a(Integer.valueOf(i10)).m19126a();
    }

    /* JADX INFO: renamed from: b0 */
    public void m34219b0() {
        m34210a(false);
    }

    /* JADX INFO: renamed from: c */
    public Activity m34220c() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic == null) {
            return null;
        }
        return bNavigatorLogic.m28777c();
    }

    /* JADX INFO: renamed from: c0 */
    public void m34222c0() {
        this.f32146a.m37118A0();
    }

    /* JADX INFO: renamed from: d */
    public void m34224d(boolean z10) {
        this.f32146a.f34021j = z10;
    }

    /* JADX INFO: renamed from: d0 */
    public void m34225d0() {
        this.f32146a.m37120B0();
    }

    /* JADX INFO: renamed from: e */
    public Context m34226e() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic == null) {
            return null;
        }
        return bNavigatorLogic.m37209w();
    }

    /* JADX INFO: renamed from: e0 */
    public void m34228e0() {
        this.f32146a.m37136J0();
    }

    /* JADX INFO: renamed from: f */
    public C7021a m34229f() {
        return this.f32146a.m37211x();
    }

    /* JADX INFO: renamed from: g */
    public Handler m34230g() {
        return this.f32146a.m37213y();
    }

    /* JADX INFO: renamed from: h */
    public LifecycleOwner m34231h() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic == null) {
            return null;
        }
        return bNavigatorLogic.m37215z();
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC4734o m34232i() {
        return this.f32146a.m37117A();
    }

    /* JADX INFO: renamed from: j */
    public C5758a m34233j() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            return bNavigatorLogic.mo28778d();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public RGBaseLogicFrame m34234k() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            return bNavigatorLogic.m28779e();
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public C7006a m34235l() {
        return this.f32146a.m37119B();
    }

    /* JADX INFO: renamed from: m */
    public C7008c m34236m() {
        return this.f32146a.m37121C();
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC4725j m34237n() {
        return this.f32146a.m37123D();
    }

    /* JADX INFO: renamed from: o */
    public InterfaceC4724i m34238o() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            return bNavigatorLogic.m37125E();
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public InterfaceC4718f m34239p() {
        return this.f32146a.m37127F();
    }

    /* JADX INFO: renamed from: q */
    public C5252h m34240q() {
        return this.f32146a.m37129G();
    }

    /* JADX INFO: renamed from: r */
    public C7023b m34241r() {
        return this.f32146a.m37131H();
    }

    /* JADX INFO: renamed from: s */
    public boolean m34242s() {
        return this.f32146a.f34021j;
    }

    /* JADX INFO: renamed from: t */
    public int m34243t() {
        return this.f32146a.m37135J();
    }

    /* JADX INFO: renamed from: u */
    public C7014d m34244u() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            return bNavigatorLogic.m37138L();
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public C5978b m34245v() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            return bNavigatorLogic.mo28780f();
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public RGDefaultBaseUiFrame m34246w() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            return (RGDefaultBaseUiFrame) bNavigatorLogic.m28781g();
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public int m34247x() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        return bNavigatorLogic != null ? bNavigatorLogic.m37139M() : BNCommSettingManager.getInstance().getMapMode();
    }

    /* JADX INFO: renamed from: y */
    public C6829y m34248y() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        return bNavigatorLogic != null ? bNavigatorLogic.m37141O() : new C6829y();
    }

    /* JADX INFO: renamed from: z */
    public void m34249z() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            bNavigatorLogic.m37142P();
        }
    }

    /* JADX INFO: renamed from: d */
    public C5920c m34223d() {
        return this.f32146a;
    }

    /* JADX INFO: renamed from: c */
    public void m34221c(boolean z10) {
        this.f32146a.m37179f(z10);
    }

    /* JADX INFO: renamed from: e */
    public void m34227e(boolean z10) {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            bNavigatorLogic.m37187j(z10);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m34218b(Bundle bundle) {
        return this.f32146a.m37175d(bundle);
    }

    /* JADX INFO: renamed from: b */
    public void m34215b(int i10, boolean z10) {
        m34202a(i10, z10, (Bundle) null);
    }

    /* JADX INFO: renamed from: b */
    public void m34217b(boolean z10) {
        this.f32146a.m37174d(z10);
    }

    /* JADX INFO: renamed from: b */
    public void m34216b(String str, boolean z10, Bundle bundle) {
        this.f32146a.m37163a(str, z10, bundle);
    }

    /* JADX INFO: renamed from: b */
    public void m34213b() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            bNavigatorLogic.m37199r();
        }
    }

    /* JADX INFO: renamed from: a */
    public View m34197a(Activity activity, Bundle bundle, View view) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "onCreateView START");
        }
        if (activity == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "onCreateView START , activity == null!!!!, return!");
            }
            C3552j.m15396a("activity is a null object reference!");
            return null;
        }
        return this.f32146a.mo21220a(activity, bundle, view);
    }

    /* JADX INFO: renamed from: a */
    public void m34208a(InterfaceC4734o interfaceC4734o) {
        this.f32146a.m37159a(interfaceC4734o);
    }

    /* JADX INFO: renamed from: a */
    public void m34210a(boolean z10) {
        m34215b(3, z10);
    }

    /* JADX INFO: renamed from: a */
    public void m34202a(int i10, boolean z10, Bundle bundle) {
        this.f32146a.m37157a(i10, z10, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m34205a(Bundle bundle) {
        this.f32146a.mo28790a(bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m34204a(Configuration configuration) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "onConfigurationChanged onStart");
        }
        this.f32146a.onConfigurationChanged(configuration);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "onConfigurationChanged end");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34201a(int i10, boolean z10) {
        this.f32146a.m37156a(i10, z10);
    }

    /* JADX INFO: renamed from: a */
    public void m34200a(int i10, int i11, Intent intent) {
        this.f32146a.onActivityResult(i10, i11, intent);
    }

    /* JADX INFO: renamed from: a */
    public void m34209a(String str, boolean z10, Bundle bundle) {
        if (!EnumC4802b.FUNC_UGC_DETAILS.m21675b()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("showUgcDetailView: FUNC_UGC_DETAILS not enable");
                return;
            }
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!bundle.containsKey("source")) {
            bundle.putInt("source", 1);
        }
        if (!bundle.containsKey("page")) {
            bundle.putInt("page", 1);
        }
        this.f32146a.m37163a(str, z10, bundle);
    }

    /* JADX INFO: renamed from: a */
    public boolean m34211a(String str, ArrayList<String> arrayList) {
        return m34238o().mo21283a(str, arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m34206a(C1015a1 c1015a1, LifecycleOwner lifecycleOwner) {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            bNavigatorLogic.m37158a(c1015a1, lifecycleOwner);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34203a(Context context, Bundle bundle) {
        this.f32146a.mo21221a(context, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m34199a(int i10) {
        this.f32146a.m37154a(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m34198a() {
        BNavigatorLogic bNavigatorLogic = this.f32146a;
        if (bNavigatorLogic != null) {
            bNavigatorLogic.m37197q();
        }
    }
}
