package p603rc;

import android.net.Uri;
import p456ld.C15678a;
import p640tb.AbstractC18809l3;
import p640tb.C18863x1;

/* JADX INFO: renamed from: rc.l0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18071l0 extends AbstractC18809l3 {

    /* JADX INFO: renamed from: p */
    public static final Object f92911p = new Object();

    /* JADX INFO: renamed from: q */
    public static final C18863x1 f92912q = new C18863x1.c().m91613c("SinglePeriodTimeline").m91617g(Uri.EMPTY).m91611a();

    /* JADX INFO: renamed from: c */
    public final long f92913c;

    /* JADX INFO: renamed from: d */
    public final long f92914d;

    /* JADX INFO: renamed from: e */
    public final long f92915e;

    /* JADX INFO: renamed from: f */
    public final long f92916f;

    /* JADX INFO: renamed from: g */
    public final long f92917g;

    /* JADX INFO: renamed from: h */
    public final long f92918h;

    /* JADX INFO: renamed from: i */
    public final long f92919i;

    /* JADX INFO: renamed from: j */
    public final boolean f92920j;

    /* JADX INFO: renamed from: k */
    public final boolean f92921k;

    /* JADX INFO: renamed from: l */
    public final boolean f92922l;

    /* JADX INFO: renamed from: m */
    public final Object f92923m;

    /* JADX INFO: renamed from: n */
    public final C18863x1 f92924n;

    /* JADX INFO: renamed from: o */
    public final C18863x1.g f92925o;

    public C18071l0(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, Object obj, C18863x1 c18863x1) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, obj, c18863x1, z12 ? c18863x1.f95805d : null);
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: f */
    public int mo88169f(Object obj) {
        return f92911p.equals(obj) ? 0 : -1;
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: k */
    public AbstractC18809l3.b mo88086k(int i10, AbstractC18809l3.b bVar, boolean z10) {
        C15678a.m80391c(i10, 0, 1);
        return bVar.m91377v(null, z10 ? f92911p : null, 0, this.f92916f, -this.f92918h);
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: m */
    public int mo88172m() {
        return 1;
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: q */
    public Object mo88174q(int i10) {
        C15678a.m80391c(i10, 0, 1);
        return f92911p;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: s */
    public AbstractC18809l3.d mo88087s(int i10, AbstractC18809l3.d dVar, long j10) {
        long j11;
        C15678a.m80391c(i10, 0, 1);
        long j12 = this.f92919i;
        boolean z10 = this.f92921k;
        if (!z10 || this.f92922l || j10 == 0) {
            j11 = j12;
        } else {
            long j13 = this.f92917g;
            if (j13 != -9223372036854775807L) {
                j12 += j10;
                if (j12 <= j13) {
                    j11 = j12;
                }
            }
            j11 = -9223372036854775807L;
        }
        return dVar.m91387i(AbstractC18809l3.d.f95550r, this.f92924n, this.f92923m, this.f92913c, this.f92914d, this.f92915e, this.f92920j, z10, this.f92925o, j11, this.f92917g, 0, 0, this.f92918h);
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: t */
    public int mo88175t() {
        return 1;
    }

    public C18071l0(long j10, boolean z10, boolean z11, boolean z12, Object obj, C18863x1 c18863x1) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, c18863x1);
    }

    public C18071l0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, Object obj, C18863x1 c18863x1, C18863x1.g gVar) {
        this.f92913c = j10;
        this.f92914d = j11;
        this.f92915e = j12;
        this.f92916f = j13;
        this.f92917g = j14;
        this.f92918h = j15;
        this.f92919i = j16;
        this.f92920j = z10;
        this.f92921k = z11;
        this.f92922l = z12;
        this.f92923m = obj;
        this.f92924n = (C18863x1) C15678a.m80393e(c18863x1);
        this.f92925o = gVar;
    }
}
