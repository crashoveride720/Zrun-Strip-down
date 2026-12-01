package p004a3;

import java.math.RoundingMode;
import mg.C15987c;
import ng.C16475f;
import p472m3.C15895s;
import p614rp.C18246q0;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: a3.v0 */
/* JADX INFO: loaded from: classes.dex */
public class C0115v0 implements C0103p0.e {

    /* JADX INFO: renamed from: b */
    public final int f455b;

    /* JADX INFO: renamed from: c */
    public final int f456c;

    /* JADX INFO: renamed from: d */
    public final int f457d;

    /* JADX INFO: renamed from: e */
    public final int f458e;

    /* JADX INFO: renamed from: f */
    public final int f459f;

    /* JADX INFO: renamed from: g */
    public final int f460g;

    /* JADX INFO: renamed from: h */
    public final int f461h;

    /* JADX INFO: renamed from: a3.v0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f462a = 250000;

        /* JADX INFO: renamed from: b */
        public int f463b = 750000;

        /* JADX INFO: renamed from: c */
        public int f464c = 4;

        /* JADX INFO: renamed from: d */
        public int f465d = 250000;

        /* JADX INFO: renamed from: e */
        public int f466e = 50000000;

        /* JADX INFO: renamed from: f */
        public int f467f = 2;

        /* JADX INFO: renamed from: g */
        public int f468g = 4;

        /* JADX INFO: renamed from: h */
        public C0115v0 m553h() {
            return new C0115v0(this);
        }
    }

    public C0115v0(a aVar) {
        this.f455b = aVar.f462a;
        this.f456c = aVar.f463b;
        this.f457d = aVar.f464c;
        this.f458e = aVar.f465d;
        this.f459f = aVar.f466e;
        this.f460g = aVar.f467f;
        this.f461h = aVar.f468g;
    }

    /* JADX INFO: renamed from: b */
    public static int m540b(int i10, int i11, int i12) {
        return C16475f.m82782e(((((long) i10) * ((long) i11)) * ((long) i12)) / 1000000);
    }

    /* JADX INFO: renamed from: d */
    public static int m541d(int i10) {
        int iM81295b = C15895s.m81295b(i10);
        C18598a.m90018g(iM81295b != -2147483647);
        return iM81295b;
    }

    @Override // p004a3.C0103p0.e
    /* JADX INFO: renamed from: a */
    public int mo502a(int i10, int i11, int i12, int i13, int i14, int i15, double d10) {
        return (((Math.max(i10, (int) (((double) m542c(i10, i11, i12, i13, i14, i15)) * d10)) + i13) - 1) / i13) * i13;
    }

    /* JADX INFO: renamed from: c */
    public int m542c(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i12 == 0) {
            return m545g(i10, i14, i13);
        }
        if (i12 == 1) {
            return m543e(i11);
        }
        if (i12 == 2) {
            return m544f(i11, i15);
        }
        C18246q0.m88765a();
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public int m543e(int i10) {
        return C16475f.m82782e((((long) this.f459f) * ((long) m541d(i10))) / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX INFO: renamed from: f */
    public int m544f(int i10, int i11) {
        int i12;
        int iM541d;
        int i13 = this.f458e;
        if (i10 != 5) {
            if (i10 == 8) {
                i12 = this.f461h;
            }
            if (i11 != -1) {
                iM541d = C15987c.m81616b(i11, 8, RoundingMode.CEILING);
            } else {
                iM541d = m541d(i10);
            }
            return C16475f.m82782e((((long) i13) * ((long) iM541d)) / 1000000);
        }
        i12 = this.f460g;
        i13 *= i12;
        if (i11 != -1) {
            iM541d = C15987c.m81616b(i11, 8, RoundingMode.CEILING);
        } else {
            iM541d = m541d(i10);
        }
        return C16475f.m82782e((((long) i13) * ((long) iM541d)) / 1000000);
    }

    /* JADX INFO: renamed from: g */
    public int m545g(int i10, int i11, int i12) {
        return C18643w0.m90436n(i10 * this.f457d, m540b(this.f455b, i11, i12), m540b(this.f456c, i11, i12));
    }
}
