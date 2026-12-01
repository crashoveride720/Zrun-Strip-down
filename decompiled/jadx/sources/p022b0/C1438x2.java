package p022b0;

import p630t1.C18595i;
import p742y.InterfaceC20341s1;

/* JADX INFO: renamed from: b0.x2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1438x2 implements InterfaceC20341s1 {

    /* JADX INFO: renamed from: d */
    public final long f6593d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20341s1 f6594e;

    public C1438x2(long j10, InterfaceC20341s1 interfaceC20341s1) {
        C18595i.m90002b(j10 >= 0, "Timeout must be non-negative.");
        this.f6593d = j10;
        this.f6594e = interfaceC20341s1;
    }

    @Override // p742y.InterfaceC20341s1
    /* JADX INFO: renamed from: a */
    public long mo7367a() {
        return this.f6593d;
    }

    @Override // p742y.InterfaceC20341s1
    /* JADX INFO: renamed from: c */
    public InterfaceC20341s1.c mo7369c(InterfaceC20341s1.b bVar) {
        InterfaceC20341s1.c cVarMo7369c = this.f6594e.mo7369c(bVar);
        return (mo7367a() <= 0 || bVar.mo7337a() < mo7367a() - cVarMo7369c.m95975b()) ? cVarMo7369c : InterfaceC20341s1.c.f100309d;
    }
}
