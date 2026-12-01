package com.baidu.navisdk.pronavi.p154ui.newnavi.component;

import android.content.res.Configuration;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.settings.C5134b;
import com.baidu.navisdk.pronavi.data.p138vm.C5574q;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewBottomComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C5134b f29118s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewBottomComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    private final C5134b m30624K() {
        RGNewBottomComponent rGNewBottomComponent;
        if (this.f29118s == null) {
            rGNewBottomComponent = this;
            rGNewBottomComponent.f29118s = new C5134b(((C5978b) m21129l()).mo20781e(), (C5978b) m21129l(), ((C5978b) m21129l()).m29094P(), ((C5978b) m21129l()).m26210z(), rGNewBottomComponent);
        } else {
            rGNewBottomComponent = this;
        }
        C5134b c5134b = rGNewBottomComponent.f29118s;
        if (c5134b != null) {
            return c5134b;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.module.newguide.settings.RGBottomBarSettingsPage");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30630b(RGNewBottomComponent rGNewBottomComponent, Boolean bool) {
        rGNewBottomComponent.getClass();
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            C5134b c5134b = rGNewBottomComponent.f29118s;
            if (c5134b != null) {
                c5134b.m23864e(zBooleanValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m30631c(RGNewBottomComponent rGNewBottomComponent, Boolean bool) {
        rGNewBottomComponent.getClass();
        bool.getClass();
        if (bool.booleanValue()) {
            C5134b c5134b = rGNewBottomComponent.f29118s;
            if (c5134b != null) {
                c5134b.mo23955g();
                return;
            }
            return;
        }
        C5134b c5134b2 = rGNewBottomComponent.f29118s;
        if (c5134b2 != null) {
            c5134b2.m23845V();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 5001:
                m37917p().setVisibility(0);
                return null;
            case 5002:
                m37917p().setVisibility(8);
                return null;
            case 5003:
                return C4330h.m19157a().m19164b("resultA", m30624K());
            case 5004:
            default:
                return super.mo19154a(c4323a);
            case 5005:
                C5134b c5134b = this.f29118s;
                if (c5134b != null) {
                    c5134b.m23867f0();
                }
                return null;
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C5134b c5134b = this.f29118s;
        if (c5134b != null) {
            c5134b.m23861b0();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNewBottomComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bn_rg_bottombar_container;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        super.mo27552r();
        C5574q c5574q = (C5574q) ((C5978b) m21129l()).mo25969c(C5574q.class);
        if (c5574q != null) {
            c5574q.m27148g().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.g
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewBottomComponent.m30628a(this.f29180a, (Boolean) obj);
                }
            });
            c5574q.m27147f().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.h
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewBottomComponent.m30630b(this.f29182a, (Boolean) obj);
                }
            });
            c5574q.m27145d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.i
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewBottomComponent.m30631c(this.f29184a, (Boolean) obj);
                }
            });
        }
        C5612w c5612w = (C5612w) ((C5978b) m21129l()).mo25969c(C5612w.class);
        if (c5612w != null) {
            c5612w.m27365h().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.j
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewBottomComponent.m30629a(this.f29187a, (Integer) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30629a(RGNewBottomComponent rGNewBottomComponent, Integer num) {
        rGNewBottomComponent.getClass();
        C5134b c5134b = rGNewBottomComponent.f29118s;
        if (c5134b != null) {
            c5134b.m23862d(rGNewBottomComponent.f28203q != 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30628a(RGNewBottomComponent rGNewBottomComponent, Boolean bool) {
        rGNewBottomComponent.getClass();
        if (bool != null) {
            if (bool.booleanValue()) {
                C5134b c5134b = rGNewBottomComponent.f29118s;
                if (c5134b != null) {
                    c5134b.m23842S();
                    return;
                }
                return;
            }
            C5134b c5134b2 = rGNewBottomComponent.f29118s;
            if (c5134b2 != null) {
                c5134b2.m23841R();
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        configuration.getClass();
        super.mo27504a(configuration);
    }
}
