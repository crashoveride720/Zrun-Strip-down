package ec;

import p456ld.C15703m0;
import p456ld.C15711t;
import p754yb.C20605x;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: ec.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13326b implements InterfaceC13331g {

    /* JADX INFO: renamed from: a */
    public final long f75100a;

    /* JADX INFO: renamed from: b */
    public final C15711t f75101b;

    /* JADX INFO: renamed from: c */
    public final C15711t f75102c;

    /* JADX INFO: renamed from: d */
    public long f75103d;

    public C13326b(long j10, long j11, long j12) {
        this.f75103d = j10;
        this.f75100a = j12;
        C15711t c15711t = new C15711t();
        this.f75101b = c15711t;
        C15711t c15711t2 = new C15711t();
        this.f75102c = c15711t2;
        c15711t.m80719a(0L);
        c15711t2.m80719a(j11);
    }

    /* JADX INFO: renamed from: a */
    public boolean m71723a(long j10) {
        C15711t c15711t = this.f75101b;
        return j10 - c15711t.m80720b(c15711t.m80721c() - 1) < 100000;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: b */
    public InterfaceC20604w.a mo9217b(long j10) {
        int iM80628g = C15703m0.m80628g(this.f75101b, j10, true, true);
        C20605x c20605x = new C20605x(this.f75101b.m80720b(iM80628g), this.f75102c.m80720b(iM80628g));
        if (c20605x.f101375a == j10 || iM80628g == this.f75101b.m80721c() - 1) {
            return new InterfaceC20604w.a(c20605x);
        }
        int i10 = iM80628g + 1;
        return new InterfaceC20604w.a(c20605x, new C20605x(this.f75101b.m80720b(i10), this.f75102c.m80720b(i10)));
    }

    @Override // ec.InterfaceC13331g
    /* JADX INFO: renamed from: c */
    public long mo71721c() {
        return this.f75100a;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: d */
    public boolean mo9218d() {
        return true;
    }

    @Override // ec.InterfaceC13331g
    /* JADX INFO: renamed from: e */
    public long mo71722e(long j10) {
        return this.f75101b.m80720b(C15703m0.m80628g(this.f75102c, j10, true, true));
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: f */
    public long mo9219f() {
        return this.f75103d;
    }

    /* JADX INFO: renamed from: g */
    public void m71724g(long j10, long j11) {
        if (m71723a(j10)) {
            return;
        }
        this.f75101b.m80719a(j10);
        this.f75102c.m80719a(j11);
    }

    /* JADX INFO: renamed from: h */
    public void m71725h(long j10) {
        this.f75103d = j10;
    }
}
