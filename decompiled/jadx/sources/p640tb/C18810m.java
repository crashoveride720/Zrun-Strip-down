package p640tb;

import p456ld.C15678a;
import p456ld.C15689f0;
import p456ld.InterfaceC15684d;
import p456ld.InterfaceC15712u;

/* JADX INFO: renamed from: tb.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C18810m implements InterfaceC15712u {

    /* JADX INFO: renamed from: a */
    public final C15689f0 f95571a;

    /* JADX INFO: renamed from: b */
    public final a f95572b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18872z2 f95573c;

    /* JADX INFO: renamed from: d */
    public InterfaceC15712u f95574d;

    /* JADX INFO: renamed from: e */
    public boolean f95575e = true;

    /* JADX INFO: renamed from: f */
    public boolean f95576f;

    /* JADX INFO: renamed from: tb.m$a */
    public interface a {
        void onPlaybackParametersChanged(C18833q2 c18833q2);
    }

    public C18810m(a aVar, InterfaceC15684d interfaceC15684d) {
        this.f95572b = aVar;
        this.f95571a = new C15689f0(interfaceC15684d);
    }

    /* JADX INFO: renamed from: a */
    public void m91388a(InterfaceC18872z2 interfaceC18872z2) {
        if (interfaceC18872z2 == this.f95573c) {
            this.f95574d = null;
            this.f95573c = null;
            this.f95575e = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m91389b(InterfaceC18872z2 interfaceC18872z2) throws C18835r {
        InterfaceC15712u interfaceC15712u;
        InterfaceC15712u interfaceC15712uMo91098z = interfaceC18872z2.mo91098z();
        if (interfaceC15712uMo91098z == null || interfaceC15712uMo91098z == (interfaceC15712u = this.f95574d)) {
            return;
        }
        if (interfaceC15712u != null) {
            throw C18835r.m91515i(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f95574d = interfaceC15712uMo91098z;
        this.f95573c = interfaceC18872z2;
        interfaceC15712uMo91098z.mo80501g(this.f95571a.mo80500e());
    }

    /* JADX INFO: renamed from: c */
    public void m91390c(long j10) {
        this.f95571a.m80497a(j10);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m91391d(boolean z10) {
        InterfaceC18872z2 interfaceC18872z2 = this.f95573c;
        if (interfaceC18872z2 == null || interfaceC18872z2.mo45233a()) {
            return true;
        }
        if (this.f95573c.mo45237c()) {
            return false;
        }
        return z10 || this.f95573c.mo91091i();
    }

    @Override // p456ld.InterfaceC15712u
    /* JADX INFO: renamed from: e */
    public C18833q2 mo80500e() {
        InterfaceC15712u interfaceC15712u = this.f95574d;
        return interfaceC15712u != null ? interfaceC15712u.mo80500e() : this.f95571a.mo80500e();
    }

    /* JADX INFO: renamed from: f */
    public void m91392f() {
        this.f95576f = true;
        this.f95571a.m80498b();
    }

    @Override // p456ld.InterfaceC15712u
    /* JADX INFO: renamed from: g */
    public void mo80501g(C18833q2 c18833q2) {
        InterfaceC15712u interfaceC15712u = this.f95574d;
        if (interfaceC15712u != null) {
            interfaceC15712u.mo80501g(c18833q2);
            c18833q2 = this.f95574d.mo80500e();
        }
        this.f95571a.mo80501g(c18833q2);
    }

    /* JADX INFO: renamed from: h */
    public void m91393h() {
        this.f95576f = false;
        this.f95571a.m80499c();
    }

    /* JADX INFO: renamed from: i */
    public long m91394i(boolean z10) {
        m91395j(z10);
        return mo80502u();
    }

    /* JADX INFO: renamed from: j */
    public final void m91395j(boolean z10) {
        if (m91391d(z10)) {
            this.f95575e = true;
            if (this.f95576f) {
                this.f95571a.m80498b();
                return;
            }
            return;
        }
        InterfaceC15712u interfaceC15712u = (InterfaceC15712u) C15678a.m80393e(this.f95574d);
        long jMo80502u = interfaceC15712u.mo80502u();
        if (this.f95575e) {
            if (jMo80502u < this.f95571a.mo80502u()) {
                this.f95571a.m80499c();
                return;
            } else {
                this.f95575e = false;
                if (this.f95576f) {
                    this.f95571a.m80498b();
                }
            }
        }
        this.f95571a.m80497a(jMo80502u);
        C18833q2 c18833q2Mo80500e = interfaceC15712u.mo80500e();
        if (c18833q2Mo80500e.equals(this.f95571a.mo80500e())) {
            return;
        }
        this.f95571a.mo80501g(c18833q2Mo80500e);
        this.f95572b.onPlaybackParametersChanged(c18833q2Mo80500e);
    }

    @Override // p456ld.InterfaceC15712u
    /* JADX INFO: renamed from: u */
    public long mo80502u() {
        return this.f95575e ? this.f95571a.mo80502u() : ((InterfaceC15712u) C15678a.m80393e(this.f95574d)).mo80502u();
    }
}
