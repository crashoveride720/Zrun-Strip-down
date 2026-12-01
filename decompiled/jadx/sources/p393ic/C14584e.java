package p393ic;

import p456ld.C15703m0;
import p754yb.C20605x;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: ic.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C14584e implements InterfaceC20604w {

    /* JADX INFO: renamed from: a */
    public final C14582c f79825a;

    /* JADX INFO: renamed from: b */
    public final int f79826b;

    /* JADX INFO: renamed from: c */
    public final long f79827c;

    /* JADX INFO: renamed from: d */
    public final long f79828d;

    /* JADX INFO: renamed from: e */
    public final long f79829e;

    public C14584e(C14582c c14582c, int i10, long j10, long j11) {
        this.f79825a = c14582c;
        this.f79826b = i10;
        this.f79827c = j10;
        long j12 = (j11 - j10) / ((long) c14582c.f79820e);
        this.f79828d = j12;
        this.f79829e = m75918a(j12);
    }

    /* JADX INFO: renamed from: a */
    public final long m75918a(long j10) {
        return C15703m0.m80582D0(j10 * ((long) this.f79826b), 1000000L, this.f79825a.f79818c);
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: b */
    public InterfaceC20604w.a mo9217b(long j10) {
        long jM80648q = C15703m0.m80648q((((long) this.f79825a.f79818c) * j10) / (((long) this.f79826b) * 1000000), 0L, this.f79828d - 1);
        long j11 = this.f79827c + (((long) this.f79825a.f79820e) * jM80648q);
        long jM75918a = m75918a(jM80648q);
        C20605x c20605x = new C20605x(jM75918a, j11);
        if (jM75918a >= j10 || jM80648q == this.f79828d - 1) {
            return new InterfaceC20604w.a(c20605x);
        }
        long j12 = jM80648q + 1;
        return new InterfaceC20604w.a(c20605x, new C20605x(m75918a(j12), this.f79827c + (((long) this.f79825a.f79820e) * j12)));
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: d */
    public boolean mo9218d() {
        return true;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: f */
    public long mo9219f() {
        return this.f79829e;
    }
}
