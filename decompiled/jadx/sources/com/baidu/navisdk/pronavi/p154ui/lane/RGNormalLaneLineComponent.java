package com.baidu.navisdk.pronavi.p154ui.lane;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6907q;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNormalLaneLineComponent extends RGUiComponent<C5978b> implements InterfaceC4673a0 {

    /* JADX INFO: renamed from: s */
    private C6907q f28914s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNormalLaneLineComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final C6907q m30319K() {
        C4330h c4330hM19126a = ((C5978b) this.f22320i).m20786j().m19141e("RGLandGuideBelowBucketComponent").m19123a(122661).m19126a();
        if ((c4330hM19126a != null ? c4330hM19126a.m19160a("resultA") : null) == null) {
            return null;
        }
        Object objM19160a = c4330hM19126a.m19160a("resultA");
        if (objM19160a != null) {
            return (C6907q) objM19160a;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.ui.routeguide.mapmode.subview.RGMMLaneLineView");
        return null;
    }

    /* JADX INFO: renamed from: L */
    private final int m30320L() {
        C6907q c6907q = this.f28914s;
        if (c6907q == null) {
            return 0;
        }
        if (c6907q.m36140Z() && !((C5978b) this.f22320i).m26186K()) {
            c6907q = null;
        }
        if (c6907q != null) {
            return c6907q.m36136V();
        }
        return 0;
    }

    /* JADX INFO: renamed from: M */
    private final Rect m30321M() {
        C6907q c6907q = this.f28914s;
        if (c6907q != null) {
            return c6907q.m36137W();
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    private final void m30322N() {
        C6907q c6907q = this.f28914s;
        if (c6907q != null) {
            c6907q.mo23851a();
        }
        m30325f(111);
    }

    /* JADX INFO: renamed from: O */
    private final void m30323O() {
        C4323a c4323aM19141e;
        C4323a c4323aM19123a;
        if (C6828x.m34987a().m35366y0()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showLaneLineView: isFuzzyMode");
                return;
            }
            return;
        }
        if (C6828x.m34987a().m35184N0()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "showLaneLineView: isVdrFuzzyMode");
                return;
            }
            return;
        }
        if (((C5978b) this.f22320i).m29108b(2)) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e(this.f22318g, "showLaneLineView: isD3Mode");
                return;
            }
            return;
        }
        C6907q c6907q = this.f28914s;
        if (c6907q != null) {
            c6907q.mo23955g();
            C4323a c4323aM20786j = ((C5978b) this.f22320i).m20786j();
            if (c4323aM20786j != null && (c4323aM19141e = c4323aM20786j.m19141e("RGBucketGroupComponent")) != null && (c4323aM19123a = c4323aM19141e.m19123a(2022)) != null) {
                c4323aM19123a.m19126a();
            }
        }
        m30325f(111);
    }

    /* JADX INFO: renamed from: f */
    private final void m30325f(int i10) {
        C4323a c4323aM19141e;
        C4323a c4323aM19123a;
        C4323a c4323aM19124a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshLeftBucketItemVisible: " + C7050b.m37580a(i10));
        }
        C4323a c4323aM20786j = ((C5978b) this.f22320i).m20786j();
        if (c4323aM20786j == null || (c4323aM19141e = c4323aM20786j.m19141e("RGLandGuideBelowBucketComponent")) == null || (c4323aM19123a = c4323aM19141e.m19123a(1017)) == null || (c4323aM19124a = c4323aM19123a.m19124a(Integer.valueOf(i10))) == null) {
            return;
        }
        c4323aM19124a.m19133b();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 10001:
                C4330h c4330hM19157a = C4330h.m19157a();
                C6907q c6907q = this.f28914s;
                return c4330hM19157a.m19159a(Boolean.valueOf(c6907q != null ? c6907q.mo23778f() : false));
            case 10002:
                return C4330h.m19157a().m19159a(Integer.valueOf(m30320L()));
            case 10003:
                m30323O();
                return null;
            case 10004:
                m30322N();
                return null;
            case 10005:
                m30324a((ArrayList<Integer>) c4323a.m19127a("paramA"));
                return null;
            case 10006:
                return C4330h.m19157a().m19159a(m30321M());
            case 10007:
                C4330h c4330hM19157a2 = C4330h.m19157a();
                C6907q c6907q2 = this.f28914s;
                return c4330hM19157a2.m19159a(Boolean.valueOf(c6907q2 != null ? c6907q2.m36140Z() : false));
            case 10008:
                C6907q c6907q3 = this.f28914s;
                if (c6907q3 != null) {
                    c6907q3.m36147b0();
                }
                return null;
            case 10009:
                C6907q c6907q4 = this.f28914s;
                if (c6907q4 != null) {
                    c6907q4.m36149d0();
                }
                return null;
            default:
                return super.mo19154a(c4323a);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (this.f28914s == null) {
            this.f28914s = C5121a.m23683e().m23697f(((C5978b) this.f22320i).mo20781e(), this.f34645j, ((C5978b) this.f22320i).m26210z());
        }
        return super.mo27505b(i10, view);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        C6907q c6907q = this.f28914s;
        if (c6907q != null) {
            c6907q.m36132R();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C6907q c6907q = this.f28914s;
        if (c6907q != null) {
            c6907q.mo23860b();
        }
        this.f28914s = null;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        C6907q c6907q = this.f28914s;
        if (c6907q != null) {
            return c6907q.mo21135k();
        }
        return null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNormalLaneLineComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return false;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        this.f34645j = view instanceof ViewGroup ? (ViewGroup) view : null;
        return super.mo27503a(i10, view);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        C6907q c6907q = this.f28914s;
        if (c6907q != null) {
            c6907q.m36144a(this.f34645j, configuration != null ? configuration.orientation : 1, 101);
        }
        C6907q c6907q2 = this.f28914s;
        if (c6907q2 != null) {
            c6907q2.mo24535a(((C5978b) this.f22320i).m26210z());
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30324a(ArrayList<Integer> arrayList) {
        try {
            C6907q c6907q = this.f28914s;
            if (c6907q != null) {
                c6907q.m36145a(arrayList);
            }
        } catch (Exception e10) {
            LogUtil.m37974e(this.f22318g, "Exception - updateLaneLineImage," + e10);
        }
        C6907q c6907qM30319K = m30319K();
        if (c6907qM30319K != null) {
            try {
                c6907qM30319K.m36145a(arrayList);
            } catch (Exception e11) {
                LogUtil.m37974e(this.f22318g, "Exception - updateLaneLineImage BelowGuide," + e11);
            }
        }
    }
}
