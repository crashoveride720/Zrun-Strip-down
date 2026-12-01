package p321f3;

import android.net.Uri;
import p567q2.AbstractC17569k0;
import p567q2.C17590w;
import p631t2.C18598a;

/* JADX INFO: renamed from: f3.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C13506c1 extends AbstractC17569k0 {

    /* JADX INFO: renamed from: r */
    public static final Object f75582r = new Object();

    /* JADX INFO: renamed from: s */
    public static final C17590w f75583s = new C17590w.c().m85847e("SinglePeriodTimeline").m85852j(Uri.EMPTY).m85843a();

    /* JADX INFO: renamed from: e */
    public final long f75584e;

    /* JADX INFO: renamed from: f */
    public final long f75585f;

    /* JADX INFO: renamed from: g */
    public final long f75586g;

    /* JADX INFO: renamed from: h */
    public final long f75587h;

    /* JADX INFO: renamed from: i */
    public final long f75588i;

    /* JADX INFO: renamed from: j */
    public final long f75589j;

    /* JADX INFO: renamed from: k */
    public final long f75590k;

    /* JADX INFO: renamed from: l */
    public final boolean f75591l;

    /* JADX INFO: renamed from: m */
    public final boolean f75592m;

    /* JADX INFO: renamed from: n */
    public final boolean f75593n;

    /* JADX INFO: renamed from: o */
    public final Object f75594o;

    /* JADX INFO: renamed from: p */
    public final C17590w f75595p;

    /* JADX INFO: renamed from: q */
    public final C17590w.g f75596q;

    public C13506c1(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, Object obj, C17590w c17590w) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, obj, c17590w, z12 ? c17590w.f89738d : null);
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: b */
    public int mo72297b(Object obj) {
        return f75582r.equals(obj) ? 0 : -1;
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: g */
    public AbstractC17569k0.b mo72298g(int i10, AbstractC17569k0.b bVar, boolean z10) {
        C18598a.m90014c(i10, 0, 1);
        return bVar.m85756s(null, z10 ? f75582r : null, 0, this.f75587h, -this.f75589j);
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: i */
    public int mo72299i() {
        return 1;
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: m */
    public Object mo72300m(int i10) {
        C18598a.m90014c(i10, 0, 1);
        return f75582r;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: o */
    public AbstractC17569k0.c mo72301o(int i10, AbstractC17569k0.c cVar, long j10) {
        long j11;
        C18598a.m90014c(i10, 0, 1);
        long j12 = this.f75590k;
        boolean z10 = this.f75592m;
        if (!z10 || this.f75593n || j10 == 0) {
            j11 = j12;
        } else {
            long j13 = this.f75588i;
            if (j13 != -9223372036854775807L) {
                j12 += j10;
                if (j12 <= j13) {
                    j11 = j12;
                }
            }
            j11 = -9223372036854775807L;
        }
        return cVar.m85764g(AbstractC17569k0.c.f89527q, this.f75595p, this.f75594o, this.f75584e, this.f75585f, this.f75586g, this.f75591l, z10, this.f75596q, j11, this.f75588i, 0, 0, this.f75589j);
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: p */
    public int mo72302p() {
        return 1;
    }

    public C13506c1(long j10, boolean z10, boolean z11, boolean z12, Object obj, C17590w c17590w) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, c17590w);
    }

    public C13506c1(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, Object obj, C17590w c17590w, C17590w.g gVar) {
        this.f75584e = j10;
        this.f75585f = j11;
        this.f75586g = j12;
        this.f75587h = j13;
        this.f75588i = j14;
        this.f75589j = j15;
        this.f75590k = j16;
        this.f75591l = z10;
        this.f75592m = z11;
        this.f75593n = z12;
        this.f75594o = obj;
        this.f75595p = (C17590w) C18598a.m90016e(c17590w);
        this.f75596q = gVar;
    }
}
