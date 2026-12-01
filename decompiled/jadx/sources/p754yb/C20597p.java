package p754yb;

import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: yb.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C20597p implements InterfaceC20604w {

    /* JADX INFO: renamed from: a */
    public final C20598q f101344a;

    /* JADX INFO: renamed from: b */
    public final long f101345b;

    public C20597p(C20598q c20598q, long j10) {
        this.f101344a = c20598q;
        this.f101345b = j10;
    }

    /* JADX INFO: renamed from: a */
    public final C20605x m97134a(long j10, long j11) {
        return new C20605x((j10 * 1000000) / ((long) this.f101344a.f101350e), this.f101345b + j11);
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: b */
    public InterfaceC20604w.a mo9217b(long j10) {
        C15678a.m80396h(this.f101344a.f101356k);
        C20598q c20598q = this.f101344a;
        C20598q.a aVar = c20598q.f101356k;
        long[] jArr = aVar.f101358a;
        long[] jArr2 = aVar.f101359b;
        int iM80632i = C15703m0.m80632i(jArr, c20598q.m97144i(j10), true, false);
        C20605x c20605xM97134a = m97134a(iM80632i == -1 ? 0L : jArr[iM80632i], iM80632i != -1 ? jArr2[iM80632i] : 0L);
        if (c20605xM97134a.f101375a == j10 || iM80632i == jArr.length - 1) {
            return new InterfaceC20604w.a(c20605xM97134a);
        }
        int i10 = iM80632i + 1;
        return new InterfaceC20604w.a(c20605xM97134a, m97134a(jArr[i10], jArr2[i10]));
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: d */
    public boolean mo9218d() {
        return true;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: f */
    public long mo9219f() {
        return this.f101344a.m97141f();
    }
}
