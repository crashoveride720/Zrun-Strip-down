package p472m3;

import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: m3.x */
/* JADX INFO: loaded from: classes.dex */
public final class C15901x implements InterfaceC15878j0 {

    /* JADX INFO: renamed from: a */
    public final C15902y f84354a;

    /* JADX INFO: renamed from: b */
    public final long f84355b;

    public C15901x(C15902y c15902y, long j10) {
        this.f84354a = c15902y;
        this.f84355b = j10;
    }

    /* JADX INFO: renamed from: a */
    public final C15880k0 m81322a(long j10, long j11) {
        return new C15880k0((j10 * 1000000) / ((long) this.f84354a.f84360e), this.f84355b + j11);
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: b */
    public InterfaceC15878j0.a mo72628b(long j10) {
        C18598a.m90020i(this.f84354a.f84366k);
        C15902y c15902y = this.f84354a;
        C15902y.a aVar = c15902y.f84366k;
        long[] jArr = aVar.f84368a;
        long[] jArr2 = aVar.f84369b;
        int iM90420g = C18643w0.m90420g(jArr, c15902y.m81332i(j10), true, false);
        C15880k0 c15880k0M81322a = m81322a(iM90420g == -1 ? 0L : jArr[iM90420g], iM90420g != -1 ? jArr2[iM90420g] : 0L);
        if (c15880k0M81322a.f84268a == j10 || iM90420g == jArr.length - 1) {
            return new InterfaceC15878j0.a(c15880k0M81322a);
        }
        int i10 = iM90420g + 1;
        return new InterfaceC15878j0.a(c15880k0M81322a, m81322a(jArr[i10], jArr2[i10]));
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: d */
    public boolean mo72629d() {
        return true;
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: f */
    public long mo72506f() {
        return this.f84354a.m81329f();
    }
}
