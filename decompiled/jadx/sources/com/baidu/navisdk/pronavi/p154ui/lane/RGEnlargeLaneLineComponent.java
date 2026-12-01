package com.baidu.navisdk.pronavi.p154ui.lane;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6907q;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class RGEnlargeLaneLineComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C6907q f28913s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGEnlargeLaneLineComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final int m30314K() {
        C6907q c6907q = this.f28913s;
        if (c6907q != null) {
            return c6907q.m36136V();
        }
        return 0;
    }

    /* JADX INFO: renamed from: L */
    private final boolean m30315L() {
        return ((C5978b) this.f22320i).m29105a("RGNormalLaneLineComponent", 10007);
    }

    /* JADX INFO: renamed from: M */
    private final boolean m30316M() {
        return 1 == this.f28203q || !mo27578J() || (mo27578J() && C6378a.f29433a.m31108i());
    }

    /* JADX INFO: renamed from: e */
    private final void m30318e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "setEnlargeLaneShow: " + z10);
        }
        C6907q c6907q = this.f28913s;
        if (c6907q != null) {
            if (!z10) {
                c6907q.mo23851a();
            } else if (this.f28203q != 2 || m30315L()) {
                c6907q.mo23955g();
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        boolean zM30316M = m30316M();
        C6907q c6907q = this.f28913s;
        if (!zM30316M) {
            if (c6907q != null) {
                c6907q.mo23860b();
            }
            this.f28913s = null;
        } else if (c6907q == null) {
            this.f28913s = C5121a.m23683e().m23690b(((C5978b) this.f22320i).mo20781e(), this.f34645j, ((C5978b) this.f22320i).m26210z());
        }
        C6907q c6907q2 = this.f28913s;
        if (c6907q2 != null) {
            c6907q2.m36144a(this.f34645j, configuration != null ? configuration.orientation : 1, 100);
        }
        C6907q c6907q3 = this.f28913s;
        if (c6907q3 != null) {
            c6907q3.mo24535a(((C5978b) this.f22320i).m26210z());
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        super.mo27505b(i10, view);
        this.f28913s = m30316M() ? C5121a.m23683e().m23690b(((C5978b) this.f22320i).mo20781e(), this.f34645j, ((C5978b) this.f22320i).m26210z()) : null;
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        C6907q c6907q = this.f28913s;
        if (c6907q != null) {
            c6907q.m36132R();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGEnlargeLaneLineComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: n */
    public boolean mo27919n() {
        return false;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C6907q c6907q = this.f28913s;
        if (c6907q != null) {
            c6907q.mo23860b();
        }
        this.f28913s = null;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        this.f34645j = view instanceof ViewGroup ? (ViewGroup) view : null;
        return super.mo27503a(i10, view);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 10001:
                return C4330h.m19157a().m19159a(Integer.valueOf(m30314K()));
            case 10002:
                m30317a((ArrayList<Integer>) c4323a.m19127a("paramA"));
                return null;
            case 10003:
                Object objM19127a = c4323a.m19127a("paramA");
                objM19127a.getClass();
                m30318e(((Boolean) objM19127a).booleanValue());
                return null;
            default:
                return super.mo19154a(c4323a);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30317a(ArrayList<Integer> arrayList) {
        try {
            C6907q c6907q = this.f28913s;
            if (c6907q != null) {
                c6907q.m36145a(arrayList);
            }
        } catch (Exception e10) {
            LogUtil.m37974e(this.f22318g, "Exception - updateEnlargeLaneLineImage," + e10);
        }
    }
}
