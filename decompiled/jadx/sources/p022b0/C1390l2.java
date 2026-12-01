package p022b0;

import p038c0.C2081o;

/* JADX INFO: renamed from: b0.l2 */
/* JADX INFO: loaded from: classes.dex */
public class C1390l2 extends C1365f1 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC1364f0 f6405b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1406p2 f6406c;

    /* JADX INFO: renamed from: d */
    public boolean f6407d;

    /* JADX INFO: renamed from: e */
    public boolean f6408e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1439y f6409f;

    public C1390l2(InterfaceC1364f0 interfaceC1364f0, InterfaceC1439y interfaceC1439y) {
        super(interfaceC1364f0);
        this.f6407d = false;
        this.f6408e = false;
        this.f6405b = interfaceC1364f0;
        this.f6409f = interfaceC1439y;
        this.f6406c = interfaceC1439y.m7626o(null);
        m7403n(interfaceC1439y.m7623M());
        m7402m(interfaceC1439y.m7624T());
    }

    @Override // p022b0.C1365f1, p742y.InterfaceC20336r
    /* JADX INFO: renamed from: f */
    public boolean mo7284f() {
        if (C2081o.m8932a(this.f6406c, 5)) {
            return this.f6405b.mo7284f();
        }
        return false;
    }

    @Override // p022b0.C1365f1, p022b0.InterfaceC1364f0
    public InterfaceC1364f0 getImplementation() {
        return this.f6405b;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC1439y m7401l() {
        return this.f6409f;
    }

    /* JADX INFO: renamed from: m */
    public void m7402m(boolean z10) {
        this.f6408e = z10;
    }

    /* JADX INFO: renamed from: n */
    public void m7403n(boolean z10) {
        this.f6407d = z10;
    }
}
