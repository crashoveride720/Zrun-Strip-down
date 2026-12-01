package p567q2;

import android.net.Uri;
import java.util.Arrays;
import java.util.Objects;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17548a {

    /* JADX INFO: renamed from: g */
    public static final C17548a f89363g = new C17548a(null, new a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h */
    public static final a f89364h = new a(0).m85611h(0);

    /* JADX INFO: renamed from: i */
    public static final String f89365i = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: j */
    public static final String f89366j = C18643w0.m90449t0(2);

    /* JADX INFO: renamed from: k */
    public static final String f89367k = C18643w0.m90449t0(3);

    /* JADX INFO: renamed from: l */
    public static final String f89368l = C18643w0.m90449t0(4);

    /* JADX INFO: renamed from: a */
    public final Object f89369a;

    /* JADX INFO: renamed from: b */
    public final int f89370b;

    /* JADX INFO: renamed from: c */
    public final long f89371c;

    /* JADX INFO: renamed from: d */
    public final long f89372d;

    /* JADX INFO: renamed from: e */
    public final int f89373e;

    /* JADX INFO: renamed from: f */
    public final a[] f89374f;

    public C17548a(Object obj, a[] aVarArr, long j10, long j11, int i10) {
        this.f89369a = obj;
        this.f89371c = j10;
        this.f89372d = j11;
        this.f89370b = aVarArr.length + i10;
        this.f89374f = aVarArr;
        this.f89373e = i10;
    }

    /* JADX INFO: renamed from: a */
    public a m85599a(int i10) {
        int i11 = this.f89373e;
        return i10 < i11 ? f89364h : this.f89374f[i10 - i11];
    }

    /* JADX INFO: renamed from: b */
    public int m85600b(long j10, long j11) {
        if (j10 != Long.MIN_VALUE && (j11 == -9223372036854775807L || j10 < j11)) {
            int i10 = this.f89373e;
            while (i10 < this.f89370b && ((m85599a(i10).f89386a != Long.MIN_VALUE && m85599a(i10).f89386a <= j10) || !m85599a(i10).m85610g())) {
                i10++;
            }
            if (i10 < this.f89370b && (j11 == -9223372036854775807L || m85599a(i10).f89386a <= j11)) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public int m85601c(long j10, long j11) {
        int i10 = this.f89370b - 1;
        int i11 = i10 - (m85602d(i10) ? 1 : 0);
        while (i11 >= 0) {
            long j12 = j10;
            long j13 = j11;
            if (!m85603e(j12, j13, i11)) {
                break;
            }
            i11--;
            j10 = j12;
            j11 = j13;
        }
        if (i11 < 0 || !m85599a(i11).m85608e()) {
            return -1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85602d(int i10) {
        return i10 == this.f89370b - 1 && m85599a(i10).m85609f();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m85603e(long j10, long j11, int i10) {
        if (j10 == Long.MIN_VALUE) {
            return false;
        }
        a aVarM85599a = m85599a(i10);
        long j12 = aVarM85599a.f89386a;
        if (j12 == Long.MIN_VALUE) {
            return j11 == -9223372036854775807L || aVarM85599a.m85609f() || j10 < j11;
        }
        return j10 < j12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C17548a.class == obj.getClass()) {
            C17548a c17548a = (C17548a) obj;
            if (Objects.equals(this.f89369a, c17548a.f89369a) && this.f89370b == c17548a.f89370b && this.f89371c == c17548a.f89371c && this.f89372d == c17548a.f89372d && this.f89373e == c17548a.f89373e && Arrays.equals(this.f89374f, c17548a.f89374f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f89370b * 31;
        Object obj = this.f89369a;
        return ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f89371c)) * 31) + ((int) this.f89372d)) * 31) + this.f89373e) * 31) + Arrays.hashCode(this.f89374f);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AdPlaybackState(adsId=");
        sb2.append(this.f89369a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f89371c);
        sb2.append(", adGroups=[");
        for (int i10 = 0; i10 < this.f89374f.length; i10++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.f89374f[i10].f89386a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < this.f89374f[i10].f89391f.length; i11++) {
                sb2.append("ad(state=");
                int i12 = this.f89374f[i10].f89391f[i11];
                if (i12 == 0) {
                    sb2.append('_');
                } else if (i12 == 1) {
                    sb2.append(Matrix.MATRIX_TYPE_RANDOM_REGULAR);
                } else if (i12 == 2) {
                    sb2.append('S');
                } else if (i12 == 3) {
                    sb2.append('P');
                } else if (i12 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(this.f89374f[i10].f89392g[i11]);
                sb2.append(')');
                if (i11 < this.f89374f[i10].f89391f.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < this.f89374f.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: q2.a$a */
    public static final class a {

        /* JADX INFO: renamed from: l */
        public static final String f89375l = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: m */
        public static final String f89376m = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: n */
        public static final String f89377n = C18643w0.m90449t0(2);

        /* JADX INFO: renamed from: o */
        public static final String f89378o = C18643w0.m90449t0(3);

        /* JADX INFO: renamed from: p */
        public static final String f89379p = C18643w0.m90449t0(4);

        /* JADX INFO: renamed from: q */
        public static final String f89380q = C18643w0.m90449t0(5);

        /* JADX INFO: renamed from: r */
        public static final String f89381r = C18643w0.m90449t0(6);

        /* JADX INFO: renamed from: s */
        public static final String f89382s = C18643w0.m90449t0(7);

        /* JADX INFO: renamed from: t */
        public static final String f89383t = C18643w0.m90449t0(8);

        /* JADX INFO: renamed from: u */
        public static final String f89384u = C18643w0.m90449t0(9);

        /* JADX INFO: renamed from: v */
        public static final String f89385v = C18643w0.m90449t0(10);

        /* JADX INFO: renamed from: a */
        public final long f89386a;

        /* JADX INFO: renamed from: b */
        public final int f89387b;

        /* JADX INFO: renamed from: c */
        public final int f89388c;

        /* JADX INFO: renamed from: d */
        @Deprecated
        public final Uri[] f89389d;

        /* JADX INFO: renamed from: e */
        public final C17590w[] f89390e;

        /* JADX INFO: renamed from: f */
        public final int[] f89391f;

        /* JADX INFO: renamed from: g */
        public final long[] f89392g;

        /* JADX INFO: renamed from: h */
        public final String[] f89393h;

        /* JADX INFO: renamed from: i */
        public final long f89394i;

        /* JADX INFO: renamed from: j */
        public final boolean f89395j;

        /* JADX INFO: renamed from: k */
        public final boolean f89396k;

        public a(long j10, int i10, int i11, int[] iArr, C17590w[] c17590wArr, long[] jArr, long j11, boolean z10, String[] strArr, boolean z11) {
            int i12 = 0;
            C18598a.m90012a(iArr.length == c17590wArr.length);
            this.f89386a = j10;
            this.f89387b = i10;
            this.f89388c = i11;
            this.f89391f = iArr;
            this.f89390e = c17590wArr;
            this.f89392g = jArr;
            this.f89394i = j11;
            this.f89395j = z10;
            this.f89389d = new Uri[c17590wArr.length];
            while (true) {
                Uri[] uriArr = this.f89389d;
                if (i12 >= uriArr.length) {
                    this.f89393h = strArr;
                    this.f89396k = z11;
                    return;
                } else {
                    C17590w c17590w = c17590wArr[i12];
                    uriArr[i12] = c17590w == null ? null : ((C17590w.h) C18598a.m90016e(c17590w.f89736b)).f89831a;
                    i12++;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static long[] m85604a(long[] jArr, int i10) {
            int length = jArr.length;
            int iMax = Math.max(i10, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        /* JADX INFO: renamed from: b */
        public static int[] m85605b(int[] iArr, int i10) {
            int length = iArr.length;
            int iMax = Math.max(i10, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: renamed from: c */
        public int m85606c() {
            return m85607d(-1);
        }

        /* JADX INFO: renamed from: d */
        public int m85607d(int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f89391f;
                if (i12 >= iArr.length || this.f89395j || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        /* JADX INFO: renamed from: e */
        public boolean m85608e() {
            if (this.f89387b == -1) {
                return true;
            }
            for (int i10 = 0; i10 < this.f89387b; i10++) {
                int i11 = this.f89391f[i10];
                if (i11 == 0 || i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f89386a == aVar.f89386a && this.f89387b == aVar.f89387b && this.f89388c == aVar.f89388c && Arrays.equals(this.f89390e, aVar.f89390e) && Arrays.equals(this.f89391f, aVar.f89391f) && Arrays.equals(this.f89392g, aVar.f89392g) && this.f89394i == aVar.f89394i && this.f89395j == aVar.f89395j && Arrays.equals(this.f89393h, aVar.f89393h) && this.f89396k == aVar.f89396k) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public boolean m85609f() {
            return this.f89396k && this.f89386a == Long.MIN_VALUE && this.f89387b == -1;
        }

        /* JADX INFO: renamed from: g */
        public boolean m85610g() {
            return this.f89387b == -1 || m85606c() < this.f89387b;
        }

        /* JADX INFO: renamed from: h */
        public a m85611h(int i10) {
            int[] iArrM85605b = m85605b(this.f89391f, i10);
            long[] jArrM85604a = m85604a(this.f89392g, i10);
            return new a(this.f89386a, i10, this.f89388c, iArrM85605b, (C17590w[]) Arrays.copyOf(this.f89390e, i10), jArrM85604a, this.f89394i, this.f89395j, (String[]) Arrays.copyOf(this.f89393h, i10), this.f89396k);
        }

        public int hashCode() {
            int i10 = ((this.f89387b * 31) + this.f89388c) * 31;
            long j10 = this.f89386a;
            int iHashCode = (((((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.f89390e)) * 31) + Arrays.hashCode(this.f89391f)) * 31) + Arrays.hashCode(this.f89392g)) * 31;
            long j11 = this.f89394i;
            return ((((((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f89395j ? 1 : 0)) * 31) + Arrays.hashCode(this.f89393h)) * 31) + (this.f89396k ? 1 : 0);
        }

        public a(long j10) {
            this(j10, -1, -1, new int[0], new C17590w[0], new long[0], 0L, false, new String[0], false);
        }
    }
}
