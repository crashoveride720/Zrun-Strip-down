package p456ld;

import p640tb.C18833q2;

/* JADX INFO: renamed from: ld.f0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15689f0 implements InterfaceC15712u {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15684d f83788a;

    /* JADX INFO: renamed from: b */
    public boolean f83789b;

    /* JADX INFO: renamed from: c */
    public long f83790c;

    /* JADX INFO: renamed from: d */
    public long f83791d;

    /* JADX INFO: renamed from: e */
    public C18833q2 f83792e = C18833q2.f95688d;

    public C15689f0(InterfaceC15684d interfaceC15684d) {
        this.f83788a = interfaceC15684d;
    }

    /* JADX INFO: renamed from: a */
    public void m80497a(long j10) {
        this.f83790c = j10;
        if (this.f83789b) {
            this.f83791d = this.f83788a.mo80480a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m80498b() {
        if (this.f83789b) {
            return;
        }
        this.f83791d = this.f83788a.mo80480a();
        this.f83789b = true;
    }

    /* JADX INFO: renamed from: c */
    public void m80499c() {
        if (this.f83789b) {
            m80497a(mo80502u());
            this.f83789b = false;
        }
    }

    @Override // p456ld.InterfaceC15712u
    /* JADX INFO: renamed from: e */
    public C18833q2 mo80500e() {
        return this.f83792e;
    }

    @Override // p456ld.InterfaceC15712u
    /* JADX INFO: renamed from: g */
    public void mo80501g(C18833q2 c18833q2) {
        if (this.f83789b) {
            m80497a(mo80502u());
        }
        this.f83792e = c18833q2;
    }

    @Override // p456ld.InterfaceC15712u
    /* JADX INFO: renamed from: u */
    public long mo80502u() {
        long j10 = this.f83790c;
        if (!this.f83789b) {
            return j10;
        }
        long jMo80480a = this.f83788a.mo80480a() - this.f83791d;
        C18833q2 c18833q2 = this.f83792e;
        return j10 + (c18833q2.f95690a == 1.0f ? C15703m0.m80659v0(jMo80480a) : c18833q2.m91498b(jMo80480a));
    }
}
