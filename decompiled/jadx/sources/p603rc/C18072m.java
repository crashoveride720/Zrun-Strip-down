package p603rc;

import id.InterfaceC14603q;
import java.io.IOException;
import p438kd.InterfaceC15294b;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.C18769d3;

/* JADX INFO: renamed from: rc.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C18072m implements InterfaceC18078p, InterfaceC18078p.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18082r.b f92926a;

    /* JADX INFO: renamed from: b */
    public final long f92927b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15294b f92928c;

    /* JADX INFO: renamed from: d */
    public InterfaceC18082r f92929d;

    /* JADX INFO: renamed from: e */
    public InterfaceC18078p f92930e;

    /* JADX INFO: renamed from: f */
    public InterfaceC18078p.a f92931f;

    /* JADX INFO: renamed from: g */
    public long f92932g = -9223372036854775807L;

    public C18072m(InterfaceC18082r.b bVar, InterfaceC15294b interfaceC15294b, long j10) {
        this.f92926a = bVar;
        this.f92928c = interfaceC15294b;
        this.f92927b = j10;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: a */
    public long mo88007a() {
        return ((InterfaceC18078p) C15703m0.m80634j(this.f92930e)).mo88007a();
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: b */
    public boolean mo88008b() {
        InterfaceC18078p interfaceC18078p = this.f92930e;
        return interfaceC18078p != null && interfaceC18078p.mo88008b();
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: c */
    public long mo88009c() {
        return ((InterfaceC18078p) C15703m0.m80634j(this.f92930e)).mo88009c();
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: d */
    public void mo88010d(long j10) {
        ((InterfaceC18078p) C15703m0.m80634j(this.f92930e)).mo88010d(j10);
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: e */
    public long mo88011e(long j10) {
        return ((InterfaceC18078p) C15703m0.m80634j(this.f92930e)).mo88011e(j10);
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: g */
    public long mo88013g() {
        return ((InterfaceC18078p) C15703m0.m80634j(this.f92930e)).mo88013g();
    }

    @Override // p603rc.InterfaceC18078p.a
    /* JADX INFO: renamed from: h */
    public void mo88014h(InterfaceC18078p interfaceC18078p) {
        ((InterfaceC18078p.a) C15703m0.m80634j(this.f92931f)).mo88014h(this);
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: i */
    public void mo88015i() throws IOException {
        InterfaceC18078p interfaceC18078p = this.f92930e;
        if (interfaceC18078p != null) {
            interfaceC18078p.mo88015i();
            return;
        }
        InterfaceC18082r interfaceC18082r = this.f92929d;
        if (interfaceC18082r != null) {
            interfaceC18082r.mo88083b();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m88186j(InterfaceC18082r.b bVar) {
        long jM88189q = m88189q(this.f92927b);
        InterfaceC18078p interfaceC18078pMo88084e = ((InterfaceC18082r) C15678a.m80393e(this.f92929d)).mo88084e(bVar, this.f92928c, jM88189q);
        this.f92930e = interfaceC18078pMo88084e;
        if (this.f92931f != null) {
            interfaceC18078pMo88084e.mo88022p(this, jM88189q);
        }
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: k */
    public C18081q0 mo88017k() {
        return ((InterfaceC18078p) C15703m0.m80634j(this.f92930e)).mo88017k();
    }

    /* JADX INFO: renamed from: l */
    public long m88187l() {
        return this.f92932g;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: m */
    public void mo88019m(long j10, boolean z10) {
        ((InterfaceC18078p) C15703m0.m80634j(this.f92930e)).mo88019m(j10, z10);
    }

    /* JADX INFO: renamed from: n */
    public long m88188n() {
        return this.f92927b;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: o */
    public long mo88021o(InterfaceC14603q[] interfaceC14603qArr, boolean[] zArr, InterfaceC18065i0[] interfaceC18065i0Arr, boolean[] zArr2, long j10) {
        long j11;
        long j12 = this.f92932g;
        if (j12 == -9223372036854775807L || j10 != this.f92927b) {
            j11 = j10;
        } else {
            this.f92932g = -9223372036854775807L;
            j11 = j12;
        }
        return ((InterfaceC18078p) C15703m0.m80634j(this.f92930e)).mo88021o(interfaceC14603qArr, zArr, interfaceC18065i0Arr, zArr2, j11);
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: p */
    public void mo88022p(InterfaceC18078p.a aVar, long j10) {
        this.f92931f = aVar;
        InterfaceC18078p interfaceC18078p = this.f92930e;
        if (interfaceC18078p != null) {
            interfaceC18078p.mo88022p(this, m88189q(this.f92927b));
        }
    }

    /* JADX INFO: renamed from: q */
    public final long m88189q(long j10) {
        long j11 = this.f92932g;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    @Override // p603rc.InterfaceC18067j0.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void mo88012f(InterfaceC18078p interfaceC18078p) {
        ((InterfaceC18078p.a) C15703m0.m80634j(this.f92931f)).mo88012f(this);
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: s */
    public boolean mo88024s(long j10) {
        InterfaceC18078p interfaceC18078p = this.f92930e;
        return interfaceC18078p != null && interfaceC18078p.mo88024s(j10);
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: t */
    public long mo88025t(long j10, C18769d3 c18769d3) {
        return ((InterfaceC18078p) C15703m0.m80634j(this.f92930e)).mo88025t(j10, c18769d3);
    }

    /* JADX INFO: renamed from: u */
    public void m88191u(long j10) {
        this.f92932g = j10;
    }

    /* JADX INFO: renamed from: v */
    public void m88192v() {
        if (this.f92930e != null) {
            ((InterfaceC18082r) C15678a.m80393e(this.f92929d)).mo88085f(this.f92930e);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m88193w(InterfaceC18082r interfaceC18082r) {
        C15678a.m80394f(this.f92929d == null);
        this.f92929d = interfaceC18082r;
    }
}
