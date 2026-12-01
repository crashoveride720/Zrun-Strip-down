package com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ViewGroup;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.module.newguide.abs.AbstractC5123b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.fuzzy.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6170c extends AbstractC5123b {
    public C6170c(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, int i10) {
        super(context, viewGroup, interfaceC7030a, i10);
        m30144Y();
    }

    /* JADX INFO: renamed from: Y */
    private final void m30144Y() {
        AbstractC6168a c6171d;
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo23851a();
            abstractC6168aM23711R.mo23860b();
        }
        if (C7050b.m37611s()) {
            C6828x.m34987a().m35167H1();
            c6171d = new C6171d(this.f34374a, this.f34375b);
        } else {
            C6828x.m34987a().m35323m0();
            c6171d = new C6172e(this.f34374a, this.f34375b);
        }
        m23718a(c6171d);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5123b
    /* JADX INFO: renamed from: S */
    public void mo23712S() {
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo30123S();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5123b
    /* JADX INFO: renamed from: T */
    public boolean mo23713T() {
        if (!(m23711R() instanceof C6172e)) {
            AbstractC6168a abstractC6168aM23711R = m23711R();
            if (abstractC6168aM23711R != null ? abstractC6168aM23711R.mo23778f() : false) {
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5123b
    /* JADX INFO: renamed from: U */
    public void mo23714U() {
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo30124T();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5123b
    /* JADX INFO: renamed from: V */
    public void mo23715V() {
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo30125U();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5123b
    /* JADX INFO: renamed from: W */
    public void mo23716W() {
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo30126V();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5123b
    /* JADX INFO: renamed from: X */
    public void mo23717X() {
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo30127W();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo23857a(z10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo23860b();
        }
        m23718a((AbstractC6168a) null);
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5123b
    /* JADX INFO: renamed from: e */
    public void mo23720e(int i10) {
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo30130e(i10);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5123b
    /* JADX INFO: renamed from: f */
    public void mo23721f(int i10) {
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo30131f(i10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f34380g) {
            return false;
        }
        if (C7050b.m37609q()) {
            if (!(m23711R() instanceof C6172e)) {
                AbstractC6168a abstractC6168aM23711R = m23711R();
                if (abstractC6168aM23711R != null) {
                    abstractC6168aM23711R.mo23851a();
                }
                AbstractC6168a abstractC6168aM23711R2 = m23711R();
                if (abstractC6168aM23711R2 != null) {
                    abstractC6168aM23711R2.mo23860b();
                }
            }
            C6828x.m34987a().m35323m0();
            m23718a(new C6172e(this.f34374a, this.f34375b));
        } else {
            if (!(m23711R() instanceof C6171d)) {
                AbstractC6168a abstractC6168aM23711R3 = m23711R();
                if (abstractC6168aM23711R3 != null) {
                    abstractC6168aM23711R3.mo23851a();
                }
                AbstractC6168a abstractC6168aM23711R4 = m23711R();
                if (abstractC6168aM23711R4 != null) {
                    abstractC6168aM23711R4.mo23860b();
                }
            }
            C6828x.m34987a().m35167H1();
            m23718a(new C6171d(this.f34374a, this.f34375b));
        }
        AbstractC6168a abstractC6168aM23711R5 = m23711R();
        if (abstractC6168aM23711R5 != null) {
            abstractC6168aM23711R5.mo23955g();
        }
        return super.mo23955g();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a
    /* JADX INFO: renamed from: v */
    public GuidePanelMessage mo24433v() {
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            return abstractC6168aM23711R.mo30122R();
        }
        return null;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo23854a(viewGroup, i10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo23851a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
        super.mo24431b(bundle);
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo24431b(bundle);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5123b
    /* JADX INFO: renamed from: b */
    public void mo23719b(Drawable drawable) {
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo30128b(drawable);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.abs.AbstractC5123b
    /* JADX INFO: renamed from: g */
    public void mo23722g(int i10) {
        AbstractC6168a abstractC6168aM23711R = m23711R();
        if (abstractC6168aM23711R != null) {
            abstractC6168aM23711R.mo30132g(i10);
        }
    }
}
