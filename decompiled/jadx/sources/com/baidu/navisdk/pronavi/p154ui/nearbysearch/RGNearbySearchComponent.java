package com.baidu.navisdk.pronavi.p154ui.nearbysearch;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.pronavi.InterfaceC5235c;
import com.baidu.navisdk.module.routepreference.C5264c;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6771d;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6908r;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6924y;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.poisearch.C5414e;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.pronavi.data.p138vm.C5571p;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNearbySearchComponent extends RGUiComponent<C5978b> implements InterfaceC4673a0 {

    /* JADX INFO: renamed from: s */
    private C6924y f29049s;

    /* JADX INFO: renamed from: t */
    private C6908r f29050t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNearbySearchComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m30520K() {
        C4323a c4323aM19141e;
        C4323a c4323aM19123a;
        C4323a c4323aM19132b;
        C4323a c4323aM20786j = ((C5978b) this.f22320i).m20786j();
        if (c4323aM20786j == null || (c4323aM19141e = c4323aM20786j.m19141e("RGBottomBarStatusComponent")) == null || (c4323aM19123a = c4323aM19141e.m19123a(ErrorCode.MSP_ERROR_INVALID_PARA_VALUE)) == null || (c4323aM19132b = c4323aM19123a.m19132b("show_type", 4)) == null) {
            return;
        }
        c4323aM19132b.m19126a();
    }

    /* JADX INFO: renamed from: L */
    private final void m30521L() {
        C6908r c6908r = this.f29050t;
        if (c6908r != null) {
            c6908r.mo23851a();
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m30522M() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideRouteSearchLoading: ");
        }
        m30530e(true);
        m30520K();
        if (C6784b.m34169g0().m34235l().m37233a() == null || !C6784b.m34169g0().m34235l().m37233a().m26498r()) {
            return;
        }
        m30531f(true);
    }

    /* JADX INFO: renamed from: N */
    private final void m30523N() {
        C6936g.f33635g = false;
        C6924y c6924y = this.f29049s;
        if (c6924y != null) {
            c6924y.mo23851a();
        }
    }

    /* JADX INFO: renamed from: O */
    private final boolean m30524O() {
        C6924y c6924y = this.f29049s;
        if (c6924y != null) {
            return c6924y.mo23778f();
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    private final void m30525P() {
        if (EnumC4802b.FUNC_NEARBY_SEARCH.m21675b()) {
            if (C6771d.m34097k().m34075d()) {
                m30521L();
                LogUtil.m37974e(this.f22318g, "修改终点状态，不显示筛选框");
                return;
            }
            LogUtil.m37974e(this.f22318g, "onStart show nearby search view");
            if (TextUtils.isEmpty(C5415a.m26041k().m26047b())) {
                m30521L();
                return;
            }
            if (this.f34645j == null) {
                m30521L();
                return;
            }
            if (!C5414e.m26039g(C5415a.m26041k().m26047b())) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "should not show filter view, category is " + C5415a.m26041k().m26047b());
                }
                m30521L();
                return;
            }
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "show nearby search view, category is " + C5415a.m26041k().m26047b() + ' ');
            }
            ((C5978b) this.f22320i).m20786j().m19141e("RGScaleLogoComponent").m19123a(10003).m19124a(Integer.valueOf(((C5978b) this.f22320i).m26186K() ? JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_nearby_search_filter_width) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_shadow_left) : 0)).m19126a();
            C6908r c6908r = this.f29050t;
            if (c6908r == null) {
                this.f29050t = new C6908r(((C5978b) this.f22320i).mo20781e(), this.f34645j, ((C5978b) this.f22320i).m26210z(), C5415a.m26041k().m26047b());
            } else {
                c6908r.m36160b(C5415a.m26041k().m26047b());
            }
            C6908r c6908r2 = this.f29050t;
            if (c6908r2 != null) {
                c6908r2.mo23955g();
            }
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "nearby search view showed: ");
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    private final void m30526Q() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showRouteSearchLoading: ");
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "nearby search is loading: ");
        }
        String strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_nearby_search_loading_route_poi);
        m30530e(false);
        m30529a(strM37807g, new InterfaceC5235c() { // from class: com.baidu.navisdk.pronavi.ui.nearbysearch.a
            @Override // com.baidu.navisdk.module.pronavi.InterfaceC5235c
            /* JADX INFO: renamed from: a */
            public final void mo24813a() {
                RGNearbySearchComponent.m30528a(this.f29051a);
            }
        });
        if (C6784b.m34169g0().m34235l().m37233a() == null || !C6784b.m34169g0().m34235l().m37233a().m26498r()) {
            return;
        }
        m30531f(false);
    }

    /* JADX INFO: renamed from: R */
    private final void m30527R() {
        if (this.f29049s == null) {
            C5978b c5978b = (C5978b) this.f22320i;
            this.f29049s = new C6924y(c5978b, c5978b.mo20781e(), this.f34645j, ((C5978b) this.f22320i).m26210z());
        }
        if (this.f29049s != null) {
            C6936g.f33635g = true;
            if (C6938i.m36542u().m36568l()) {
                C6828x.m34987a().m35305j();
            }
            C6924y c6924y = this.f29049s;
            if (c6924y != null) {
                c6924y.mo23955g();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m30531f(boolean z10) {
        C4323a c4323aM19141e;
        C4323a c4323aM19123a;
        C4323a c4323aM19124a;
        C4323a c4323aM20786j = ((C5978b) this.f22320i).m20786j();
        if (c4323aM20786j == null || (c4323aM19141e = c4323aM20786j.m19141e("RGBucketGroupComponent")) == null || (c4323aM19123a = c4323aM19141e.m19123a(2016)) == null || (c4323aM19124a = c4323aM19123a.m19124a(Boolean.valueOf(z10))) == null) {
            return;
        }
        c4323aM19124a.m19126a();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 10001:
                m30527R();
                return null;
            case 10002:
                m30523N();
                return null;
            case 10003:
                return C4330h.m19157a().m19159a(Boolean.valueOf(m30524O()));
            case 10004:
                m30525P();
                return null;
            case 10005:
                m30521L();
                return null;
            case 10006:
                m30530e(c4323a.m19134b("paramA"));
                return null;
            case 10007:
                m30526Q();
                return null;
            case 10008:
                m30522M();
                return null;
            default:
                return super.mo19154a(c4323a);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1510446851:
                    if (!str2.equals(RGFSMTable.FsmState.IndoorPark)) {
                        return;
                    }
                    break;
                case -790691271:
                    if (!str2.equals(RGFSMTable.FsmState.ArriveDest)) {
                        return;
                    }
                    break;
                case 82833682:
                    if (!str2.equals(RGFSMTable.FsmState.Voice)) {
                        return;
                    }
                    break;
                case 137996810:
                    if (!str2.equals(RGFSMTable.FsmState.Colladamap)) {
                        return;
                    }
                    break;
                case 226885706:
                    if (str2.equals(RGFSMTable.FsmState.SimpleGuide)) {
                        m30521L();
                        return;
                    }
                    return;
                case 661670346:
                    if (!str2.equals(RGFSMTable.FsmState.EnlargeRoadmap)) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            m30523N();
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
        C6924y c6924y = this.f29049s;
        if (c6924y != null) {
            c6924y.mo23857a(z10);
        }
        C6908r c6908r = this.f29050t;
        if (c6908r != null) {
            c6908r.mo23857a(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C6924y c6924y = this.f29049s;
        if (c6924y != null) {
            c6924y.mo23860b();
        }
        this.f29049s = null;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        C6908r c6908r = this.f29050t;
        if (c6908r != null) {
            return c6908r.mo21135k();
        }
        return null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNearbySearchComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: t */
    public boolean mo30203t() {
        if (!m30524O()) {
            if (!m30524O()) {
                return super.mo30203t();
            }
            m30523N();
            C6828x.m34987a().m35248b();
            ((C5978b) this.f22320i).m20786j().m19141e("RGScaleLogoComponent").m19123a(10004).m19124a((Object) 2).m19126a();
            C6828x.m34987a().m35326n(true);
            return true;
        }
        m30523N();
        int iM25051a = C5264c.m25051a(C5369b.m25766i().mo21370c());
        if (C6784b.m34169g0().m34229f().m37349a(iM25051a)) {
            C7411b.m39083r().m39087a("3.5.a", Integer.toString(iM25051a), "1", null);
            RGRoutePlanFunc rGRoutePlanFunc = (RGRoutePlanFunc) ((C5978b) this.f22320i).m25972f("RGRoutePlanFunc");
            if (rGRoutePlanFunc != null) {
                rGRoutePlanFunc.m28226C();
            }
            C6823s.m34780f0().m34862a(false, false, false);
        }
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: x */
    public void mo28928x() {
        super.mo28928x();
        C6924y c6924y = this.f29049s;
        if (c6924y != null) {
            c6924y.mo23869h();
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m30530e(boolean z10) {
        C6908r c6908r = this.f29050t;
        if (c6908r != null) {
            c6908r.m36161d(z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo28926d(String str, String str2, Bundle bundle) {
        super.mo28926d(str, str2, bundle);
        if (C15526s.m79938b(str, RGFSMTable.FsmState.NearbySearch)) {
            m30521L();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        C6924y c6924y = this.f29049s;
        if (c6924y != null) {
            c6924y.mo23860b();
        }
        this.f29049s = null;
        if (C6936g.f33635g) {
            m30527R();
        }
        C6908r c6908r = this.f29050t;
        if (c6908r != null) {
            c6908r.mo23854a(this.f34645j, this.f28203q);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        super.mo27503a(i10, view);
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30528a(RGNearbySearchComponent rGNearbySearchComponent) {
        rGNearbySearchComponent.getClass();
        C6741d.m33915k().m33933i();
        C5571p c5571p = (C5571p) ((C5978b) rGNearbySearchComponent.f22320i).mo25969c(C5571p.class);
        if (c5571p != null) {
            c5571p.m27133a(true);
        }
        rGNearbySearchComponent.m30530e(true);
    }

    /* JADX INFO: renamed from: a */
    private final void m30529a(String str, InterfaceC5235c interfaceC5235c) {
        C4323a c4323aM19141e;
        C4323a c4323aM19123a;
        C4323a c4323aM19132b;
        C4323a c4323aM19132b2;
        C4323a c4323aM19132b3;
        C4323a c4323aM20786j = ((C5978b) this.f22320i).m20786j();
        if (c4323aM20786j == null || (c4323aM19141e = c4323aM20786j.m19141e("RGBottomBarStatusComponent")) == null || (c4323aM19123a = c4323aM19141e.m19123a(ErrorCode.MSP_ERROR_INVALID_PARA_VALUE)) == null || (c4323aM19132b = c4323aM19123a.m19132b("show_type", 3)) == null || (c4323aM19132b2 = c4323aM19132b.m19132b("show_text", str)) == null || (c4323aM19132b3 = c4323aM19132b2.m19132b("show_callback", interfaceC5235c)) == null) {
            return;
        }
        c4323aM19132b3.m19126a();
    }
}
