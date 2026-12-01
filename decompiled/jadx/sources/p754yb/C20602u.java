package p754yb;

import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: yb.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C20602u implements InterfaceC20604w {

    /* JADX INFO: renamed from: a */
    public final long[] f101365a;

    /* JADX INFO: renamed from: b */
    public final long[] f101366b;

    /* JADX INFO: renamed from: c */
    public final long f101367c;

    /* JADX INFO: renamed from: d */
    public final boolean f101368d;

    public C20602u(long[] jArr, long[] jArr2, long j10) {
        C15678a.m80389a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z10 = length > 0;
        this.f101368d = z10;
        if (!z10 || jArr2[0] <= 0) {
            this.f101365a = jArr;
            this.f101366b = jArr2;
        } else {
            int i10 = length + 1;
            long[] jArr3 = new long[i10];
            this.f101365a = jArr3;
            long[] jArr4 = new long[i10];
            this.f101366b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f101367c = j10;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: b */
    public InterfaceC20604w.a mo9217b(long j10) {
        if (!this.f101368d) {
            return new InterfaceC20604w.a(C20605x.f101374c);
        }
        int iM80632i = C15703m0.m80632i(this.f101366b, j10, true, true);
        C20605x c20605x = new C20605x(this.f101366b[iM80632i], this.f101365a[iM80632i]);
        if (c20605x.f101375a == j10 || iM80632i == this.f101366b.length - 1) {
            return new InterfaceC20604w.a(c20605x);
        }
        int i10 = iM80632i + 1;
        return new InterfaceC20604w.a(c20605x, new C20605x(this.f101366b[i10], this.f101365a[i10]));
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: d */
    public boolean mo9218d() {
        return this.f101368d;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: f */
    public long mo9219f() {
        return this.f101367c;
    }
}
