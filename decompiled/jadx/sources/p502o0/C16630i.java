package p502o0;

import java.util.Collection;
import p022b0.InterfaceC1349c0;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1368g0;
import p022b0.InterfaceC1437x1;
import p038c0.C2082p;
import p742y.AbstractC20312j2;

/* JADX INFO: renamed from: o0.i */
/* JADX INFO: loaded from: classes.dex */
public class C16630i implements InterfaceC1368g0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1368g0 f86462a;

    /* JADX INFO: renamed from: b */
    public final C16636o f86463b;

    /* JADX INFO: renamed from: c */
    public final C16637p f86464c;

    /* JADX INFO: renamed from: d */
    public final AbstractC20312j2.b f86465d;

    public C16630i(InterfaceC1368g0 interfaceC1368g0, AbstractC20312j2.b bVar, C16627f.a aVar) {
        this.f86462a = interfaceC1368g0;
        this.f86465d = bVar;
        this.f86463b = new C16636o(interfaceC1368g0.mo7293e(), aVar);
        this.f86464c = new C16637p(interfaceC1368g0.mo7299k());
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: c */
    public void mo83379c(AbstractC20312j2 abstractC20312j2) {
        C2082p.m8933a();
        this.f86465d.mo83379c(abstractC20312j2);
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: d */
    public void mo83380d(AbstractC20312j2 abstractC20312j2) {
        C2082p.m8933a();
        this.f86465d.mo83380d(abstractC20312j2);
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: e */
    public InterfaceC1349c0 mo7293e() {
        return this.f86463b;
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: h */
    public void mo7296h(Collection<AbstractC20312j2> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: j */
    public void mo7298j(Collection<AbstractC20312j2> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: k */
    public InterfaceC1364f0 mo7299k() {
        return this.f86464c;
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: l */
    public void mo83381l(AbstractC20312j2 abstractC20312j2) {
        C2082p.m8933a();
        this.f86465d.mo83381l(abstractC20312j2);
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: n */
    public InterfaceC1437x1<InterfaceC1368g0.a> mo7301n() {
        return this.f86462a.mo7301n();
    }

    @Override // p022b0.InterfaceC1368g0
    /* JADX INFO: renamed from: o */
    public boolean mo7302o() {
        return false;
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: q */
    public void mo83382q(AbstractC20312j2 abstractC20312j2) {
        C2082p.m8933a();
        this.f86465d.mo83382q(abstractC20312j2);
    }

    /* JADX INFO: renamed from: r */
    public void m83383r(int i10) {
        this.f86464c.m83412l(i10);
    }
}
