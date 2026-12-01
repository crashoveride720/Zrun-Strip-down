package p713wo;

import com.p259uc.crashsdk.export.CrashStatKey;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import okhttp3.internal.http2.Http2Connection;
import p490n6.C16412h0;
import p687vo.C19614g0;
import to.C18912h;

/* JADX INFO: renamed from: wo.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C19779a implements Comparable<C19779a> {

    /* JADX INFO: renamed from: b */
    public static final a f98543b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final long f98544c = m94344h(0);

    /* JADX INFO: renamed from: d */
    public static final long f98545d = C19781c.m94374j(4611686018427387903L);

    /* JADX INFO: renamed from: e */
    public static final long f98546e = C19781c.m94374j(-4611686018427387903L);

    /* JADX INFO: renamed from: a */
    public final long f98547a;

    public /* synthetic */ C19779a(long j10) {
        this.f98547a = j10;
    }

    /* JADX INFO: renamed from: A */
    public static final boolean m94327A(long j10) {
        return !m94330D(j10);
    }

    /* JADX INFO: renamed from: B */
    public static final boolean m94328B(long j10) {
        return (((int) j10) & 1) == 1;
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m94329C(long j10) {
        return (((int) j10) & 1) == 0;
    }

    /* JADX INFO: renamed from: D */
    public static final boolean m94330D(long j10) {
        return j10 == f98545d || j10 == f98546e;
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m94331E(long j10) {
        return j10 < 0;
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m94332F(long j10) {
        return j10 > 0;
    }

    /* JADX INFO: renamed from: G */
    public static final long m94333G(long j10, long j11) {
        if (m94330D(j10)) {
            if (m94327A(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            C16412h0.m82600a("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (m94330D(j11)) {
            return j11;
        }
        if ((((int) j10) & 1) != (((int) j11) & 1)) {
            return m94328B(j10) ? m94340c(j10, m94357y(j10), m94357y(j11)) : m94340c(j10, m94357y(j11), m94357y(j10));
        }
        long jM94357y = m94357y(j10) + m94357y(j11);
        return m94329C(j10) ? C19781c.m94377m(jM94357y) : C19781c.m94375k(jM94357y);
    }

    /* JADX INFO: renamed from: H */
    public static final String m94334H(long j10) {
        StringBuilder sb2 = new StringBuilder();
        if (m94331E(j10)) {
            sb2.append('-');
        }
        sb2.append("PT");
        long jM94346m = m94346m(j10);
        long jM94349q = m94349q(jM94346m);
        int iM94353u = m94353u(jM94346m);
        int iM94355w = m94355w(jM94346m);
        int iM94354v = m94354v(jM94346m);
        long j11 = m94330D(j10) ? 9999999999999L : jM94349q;
        boolean z10 = false;
        boolean z11 = j11 != 0;
        boolean z12 = (iM94355w == 0 && iM94354v == 0) ? false : true;
        if (iM94353u != 0 || (z12 && z11)) {
            z10 = true;
        }
        if (z11) {
            sb2.append(j11);
            sb2.append('H');
        }
        if (z10) {
            sb2.append(iM94353u);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            m94341d(j10, sb2, iM94355w, iM94354v, 9, "S", true);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: I */
    public static final long m94335I(long j10, EnumC19782d enumC19782d) {
        enumC19782d.getClass();
        if (j10 == f98545d) {
            return Long.MAX_VALUE;
        }
        if (j10 == f98546e) {
            return Long.MIN_VALUE;
        }
        return C19783e.m94388b(m94357y(j10), m94356x(j10), enumC19782d);
    }

    /* JADX INFO: renamed from: J */
    public static String m94336J(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f98545d) {
            return "Infinity";
        }
        if (j10 == f98546e) {
            return "-Infinity";
        }
        boolean zM94331E = m94331E(j10);
        StringBuilder sb2 = new StringBuilder();
        if (zM94331E) {
            sb2.append('-');
        }
        long jM94346m = m94346m(j10);
        long jM94348o = m94348o(jM94346m);
        int iM94347n = m94347n(jM94346m);
        int iM94353u = m94353u(jM94346m);
        int iM94355w = m94355w(jM94346m);
        int iM94354v = m94354v(jM94346m);
        int i10 = 0;
        boolean z10 = jM94348o != 0;
        boolean z11 = iM94347n != 0;
        boolean z12 = iM94353u != 0;
        boolean z13 = (iM94355w == 0 && iM94354v == 0) ? false : true;
        if (z10) {
            sb2.append(jM94348o);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM94347n);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM94353u);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (iM94355w != 0 || z10 || z11 || z12) {
                m94341d(j10, sb2, iM94355w, iM94354v, 9, "s", false);
            } else if (iM94354v >= 1000000) {
                m94341d(j10, sb2, iM94354v / CrashStatKey.STATS_REPORT_FINISHED, iM94354v % CrashStatKey.STATS_REPORT_FINISHED, 6, "ms", false);
            } else if (iM94354v >= 1000) {
                m94341d(j10, sb2, iM94354v / 1000, iM94354v % 1000, 3, "us", false);
            } else {
                sb2.append(iM94354v);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (zM94331E && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: K */
    public static final long m94337K(long j10) {
        return C19781c.m94373i(-m94357y(j10), ((int) j10) & 1);
    }

    /* JADX INFO: renamed from: c */
    public static final long m94340c(long j10, long j11, long j12) {
        long jM94379o = C19781c.m94379o(j12);
        long j13 = j11 + jM94379o;
        if (-4611686018426L > j13 || j13 >= 4611686018427L) {
            return C19781c.m94374j(C18912h.m91901m(j13, -4611686018427387903L, 4611686018427387903L));
        }
        return C19781c.m94376l(C19781c.m94378n(j13) + (j12 - C19781c.m94378n(jM94379o)));
    }

    /* JADX INFO: renamed from: d */
    public static final void m94341d(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String strM93933x0 = C19614g0.m93933x0(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strM93933x0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strM93933x0.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb2.append((CharSequence) strM93933x0, 0, ((i13 + 3) / 3) * 3);
            } else {
                sb2.append((CharSequence) strM93933x0, 0, i15);
            }
        }
        sb2.append(str);
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ C19779a m94342e(long j10) {
        return new C19779a(j10);
    }

    /* JADX INFO: renamed from: g */
    public static int m94343g(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return C15526s.m79940d(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return m94331E(j10) ? -i10 : i10;
    }

    /* JADX INFO: renamed from: h */
    public static long m94344h(long j10) {
        if (!C19780b.m94364a()) {
            return j10;
        }
        if (m94329C(j10)) {
            long jM94357y = m94357y(j10);
            if (-4611686018426999999L <= jM94357y && jM94357y < 4611686018427000000L) {
                return j10;
            }
            throw new AssertionError(m94357y(j10) + " ns is out of nanoseconds range");
        }
        long jM94357y2 = m94357y(j10);
        if (-4611686018427387903L > jM94357y2 || jM94357y2 >= 4611686018427387904L) {
            throw new AssertionError(m94357y(j10) + " ms is out of milliseconds range");
        }
        long jM94357y3 = m94357y(j10);
        if (-4611686018426L > jM94357y3 || jM94357y3 >= 4611686018427L) {
            return j10;
        }
        throw new AssertionError(m94357y(j10) + " ms is denormalized");
    }

    /* JADX INFO: renamed from: l */
    public static boolean m94345l(long j10, Object obj) {
        return (obj instanceof C19779a) && j10 == ((C19779a) obj).m94359L();
    }

    /* JADX INFO: renamed from: m */
    public static final long m94346m(long j10) {
        return m94331E(j10) ? m94337K(j10) : j10;
    }

    /* JADX INFO: renamed from: n */
    public static final int m94347n(long j10) {
        if (m94330D(j10)) {
            return 0;
        }
        return (int) (m94349q(j10) % ((long) 24));
    }

    /* JADX INFO: renamed from: o */
    public static final long m94348o(long j10) {
        return m94335I(j10, EnumC19782d.DAYS);
    }

    /* JADX INFO: renamed from: q */
    public static final long m94349q(long j10) {
        return m94335I(j10, EnumC19782d.HOURS);
    }

    /* JADX INFO: renamed from: r */
    public static final long m94350r(long j10) {
        return (m94328B(j10) && m94327A(j10)) ? m94357y(j10) : m94335I(j10, EnumC19782d.MILLISECONDS);
    }

    /* JADX INFO: renamed from: s */
    public static final long m94351s(long j10) {
        return m94335I(j10, EnumC19782d.MINUTES);
    }

    /* JADX INFO: renamed from: t */
    public static final long m94352t(long j10) {
        return m94335I(j10, EnumC19782d.SECONDS);
    }

    /* JADX INFO: renamed from: u */
    public static final int m94353u(long j10) {
        if (m94330D(j10)) {
            return 0;
        }
        return (int) (m94351s(j10) % ((long) 60));
    }

    /* JADX INFO: renamed from: v */
    public static final int m94354v(long j10) {
        if (m94330D(j10)) {
            return 0;
        }
        return (int) (m94328B(j10) ? C19781c.m94378n(m94357y(j10) % ((long) 1000)) : m94357y(j10) % ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS));
    }

    /* JADX INFO: renamed from: w */
    public static final int m94355w(long j10) {
        if (m94330D(j10)) {
            return 0;
        }
        return (int) (m94352t(j10) % ((long) 60));
    }

    /* JADX INFO: renamed from: x */
    public static final EnumC19782d m94356x(long j10) {
        return m94329C(j10) ? EnumC19782d.NANOSECONDS : EnumC19782d.MILLISECONDS;
    }

    /* JADX INFO: renamed from: y */
    public static final long m94357y(long j10) {
        return j10 >> 1;
    }

    /* JADX INFO: renamed from: z */
    public static int m94358z(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ long m94359L() {
        return this.f98547a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C19779a c19779a) {
        return m94360f(c19779a.m94359L());
    }

    public boolean equals(Object obj) {
        return m94345l(this.f98547a, obj);
    }

    /* JADX INFO: renamed from: f */
    public int m94360f(long j10) {
        return m94343g(this.f98547a, j10);
    }

    public int hashCode() {
        return m94358z(this.f98547a);
    }

    public String toString() {
        return m94336J(this.f98547a);
    }

    /* JADX INFO: renamed from: wo.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m94361a() {
            return C19779a.f98545d;
        }

        /* JADX INFO: renamed from: b */
        public final long m94362b() {
            return C19779a.f98544c;
        }

        /* JADX INFO: renamed from: c */
        public final long m94363c(String str) {
            str.getClass();
            try {
                return C19781c.m94380p(str, true);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + str + "'.", e10);
            }
        }

        public a() {
        }
    }
}
