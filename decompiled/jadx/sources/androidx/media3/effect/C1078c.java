package androidx.media3.effect;

import java.util.Objects;
import p567q2.C17586t;
import p567q2.InterfaceC17584s;
import p631t2.C18598a;

/* JADX INFO: renamed from: androidx.media3.effect.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1078c implements InterfaceC1084i.b, InterfaceC1084i.c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1084i f4844a;

    /* JADX INFO: renamed from: b */
    public final C1083h f4845b;

    /* JADX INFO: renamed from: c */
    public final C1093r f4846c;

    public C1078c(InterfaceC17584s interfaceC17584s, InterfaceC1084i interfaceC1084i, InterfaceC1084i interfaceC1084i2, C1093r c1093r) {
        C18598a.m90013b(interfaceC1084i != interfaceC1084i2, "Creating a self loop in the chain: " + interfaceC1084i);
        this.f4844a = interfaceC1084i;
        this.f4845b = new C1083h(interfaceC17584s, interfaceC1084i2, c1093r);
        this.f4846c = c1093r;
    }

    @Override // androidx.media3.effect.InterfaceC1084i.b
    /* JADX INFO: renamed from: a */
    public void mo5604a(final C17586t c17586t) {
        this.f4846c.m5764j(new C1093r.b() { // from class: x2.j
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                this.f98704a.f4844a.mo5579h(c17586t);
            }
        });
    }

    @Override // androidx.media3.effect.InterfaceC1084i.b
    /* JADX INFO: renamed from: b */
    public synchronized void mo5605b() {
        this.f4845b.mo5605b();
        C1093r c1093r = this.f4846c;
        final InterfaceC1084i interfaceC1084i = this.f4844a;
        Objects.requireNonNull(interfaceC1084i);
        c1093r.m5764j(new C1093r.b() { // from class: x2.k
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                interfaceC1084i.flush();
            }
        });
    }

    @Override // androidx.media3.effect.InterfaceC1084i.c
    /* JADX INFO: renamed from: c */
    public synchronized void mo5606c() {
        this.f4845b.m5685h();
    }

    @Override // androidx.media3.effect.InterfaceC1084i.c
    /* JADX INFO: renamed from: d */
    public synchronized void mo5607d(C17586t c17586t, long j10) {
        this.f4845b.m5684g(c17586t, j10);
    }

    @Override // androidx.media3.effect.InterfaceC1084i.b
    /* JADX INFO: renamed from: e */
    public synchronized void mo5592e() {
        this.f4845b.mo5592e();
    }
}
