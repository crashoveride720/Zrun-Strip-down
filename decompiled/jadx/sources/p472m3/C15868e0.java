package p472m3;

import p631t2.C18598a;
import p631t2.C18643w0;
import p631t2.C18644x;

/* JADX INFO: renamed from: m3.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15868e0 implements InterfaceC15878j0 {

    /* JADX INFO: renamed from: a */
    public final C18644x f84224a;

    /* JADX INFO: renamed from: b */
    public final C18644x f84225b;

    /* JADX INFO: renamed from: c */
    public long f84226c;

    public C15868e0(long[] jArr, long[] jArr2, long j10) {
        C18598a.m90012a(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f84224a = new C18644x(length);
            this.f84225b = new C18644x(length);
        } else {
            int i10 = length + 1;
            C18644x c18644x = new C18644x(i10);
            this.f84224a = c18644x;
            C18644x c18644x2 = new C18644x(i10);
            this.f84225b = c18644x2;
            c18644x.m90462a(0L);
            c18644x2.m90462a(0L);
        }
        this.f84224a.m90463b(jArr);
        this.f84225b.m90463b(jArr2);
        this.f84226c = j10;
    }

    /* JADX INFO: renamed from: a */
    public void m81178a(long j10, long j11) {
        if (this.f84225b.m90465d() == 0 && j10 > 0) {
            this.f84224a.m90462a(0L);
            this.f84225b.m90462a(0L);
        }
        this.f84224a.m90462a(j11);
        this.f84225b.m90462a(j10);
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: b */
    public InterfaceC15878j0.a mo72628b(long j10) {
        if (this.f84225b.m90465d() == 0) {
            return new InterfaceC15878j0.a(C15880k0.f84267c);
        }
        int iM90414e = C18643w0.m90414e(this.f84225b, j10, true, true);
        C15880k0 c15880k0 = new C15880k0(this.f84225b.m90464c(iM90414e), this.f84224a.m90464c(iM90414e));
        if (c15880k0.f84268a == j10 || iM90414e == this.f84225b.m90465d() - 1) {
            return new InterfaceC15878j0.a(c15880k0);
        }
        int i10 = iM90414e + 1;
        return new InterfaceC15878j0.a(c15880k0, new C15880k0(this.f84225b.m90464c(i10), this.f84224a.m90464c(i10)));
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: d */
    public boolean mo72629d() {
        return this.f84225b.m90465d() > 0;
    }

    /* JADX INFO: renamed from: e */
    public long m81179e(long j10) {
        if (this.f84225b.m90465d() == 0) {
            return -9223372036854775807L;
        }
        return this.f84225b.m90464c(C18643w0.m90414e(this.f84224a, j10, true, true));
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: f */
    public long mo72506f() {
        return this.f84226c;
    }

    /* JADX INFO: renamed from: g */
    public boolean m81180g(long j10, long j11) {
        if (this.f84225b.m90465d() == 0) {
            return false;
        }
        C18644x c18644x = this.f84225b;
        return j10 - c18644x.m90464c(c18644x.m90465d() - 1) < j11;
    }

    /* JADX INFO: renamed from: i */
    public void m81181i(long j10) {
        this.f84226c = j10;
    }
}
