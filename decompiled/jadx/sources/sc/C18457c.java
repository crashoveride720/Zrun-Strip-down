package sc;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.InterfaceC18790i;

/* JADX INFO: renamed from: sc.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C18457c implements InterfaceC18790i {

    /* JADX INFO: renamed from: g */
    public static final C18457c f94130g = new C18457c(null, new a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h */
    public static final a f94131h = new a(0).m89602j(0);

    /* JADX INFO: renamed from: i */
    public static final InterfaceC18790i.a<C18457c> f94132i = new InterfaceC18790i.a() { // from class: sc.a
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18457c.m89587b(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final Object f94133a;

    /* JADX INFO: renamed from: b */
    public final int f94134b;

    /* JADX INFO: renamed from: c */
    public final long f94135c;

    /* JADX INFO: renamed from: d */
    public final long f94136d;

    /* JADX INFO: renamed from: e */
    public final int f94137e;

    /* JADX INFO: renamed from: f */
    public final a[] f94138f;

    public C18457c(Object obj, a[] aVarArr, long j10, long j11, int i10) {
        this.f94133a = obj;
        this.f94135c = j10;
        this.f94136d = j11;
        this.f94134b = aVarArr.length + i10;
        this.f94138f = aVarArr;
        this.f94137e = i10;
    }

    /* JADX INFO: renamed from: b */
    public static C18457c m89587b(Bundle bundle) {
        a[] aVarArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(m89588g(1));
        if (parcelableArrayList == null) {
            aVarArr = new a[0];
        } else {
            a[] aVarArr2 = new a[parcelableArrayList.size()];
            for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                aVarArr2[i10] = (a) a.f94139h.mo76066a((Bundle) parcelableArrayList.get(i10));
            }
            aVarArr = aVarArr2;
        }
        return new C18457c(null, aVarArr, bundle.getLong(m89588g(2), 0L), bundle.getLong(m89588g(3), -9223372036854775807L), bundle.getInt(m89588g(4)));
    }

    /* JADX INFO: renamed from: g */
    private static String m89588g(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: c */
    public a m89589c(int i10) {
        int i11 = this.f94137e;
        return i10 < i11 ? f94131h : this.f94138f[i10 - i11];
    }

    /* JADX INFO: renamed from: d */
    public int m89590d(long j10, long j11) {
        if (j10 != Long.MIN_VALUE && (j11 == -9223372036854775807L || j10 < j11)) {
            int i10 = this.f94137e;
            while (i10 < this.f94134b && ((m89589c(i10).f94140a != Long.MIN_VALUE && m89589c(i10).f94140a <= j10) || !m89589c(i10).m89601i())) {
                i10++;
            }
            if (i10 < this.f94134b) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public int m89591e(long j10, long j11) {
        int i10 = this.f94134b - 1;
        while (i10 >= 0) {
            long j12 = j10;
            long j13 = j11;
            if (!m89592f(j12, j13, i10)) {
                break;
            }
            i10--;
            j10 = j12;
            j11 = j13;
        }
        if (i10 < 0 || !m89589c(i10).m89600g()) {
            return -1;
        }
        return i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C18457c.class == obj.getClass()) {
            C18457c c18457c = (C18457c) obj;
            if (C15703m0.m80620c(this.f94133a, c18457c.f94133a) && this.f94134b == c18457c.f94134b && this.f94135c == c18457c.f94135c && this.f94136d == c18457c.f94136d && this.f94137e == c18457c.f94137e && Arrays.equals(this.f94138f, c18457c.f94138f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m89592f(long j10, long j11, int i10) {
        if (j10 == Long.MIN_VALUE) {
            return false;
        }
        long j12 = m89589c(i10).f94140a;
        if (j12 == Long.MIN_VALUE) {
            return j11 == -9223372036854775807L || j10 < j11;
        }
        return j10 < j12;
    }

    public int hashCode() {
        int i10 = this.f94134b * 31;
        Object obj = this.f94133a;
        return ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f94135c)) * 31) + ((int) this.f94136d)) * 31) + this.f94137e) * 31) + Arrays.hashCode(this.f94138f);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AdPlaybackState(adsId=");
        sb2.append(this.f94133a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f94135c);
        sb2.append(", adGroups=[");
        for (int i10 = 0; i10 < this.f94138f.length; i10++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.f94138f[i10].f94140a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < this.f94138f[i10].f94143d.length; i11++) {
                sb2.append("ad(state=");
                int i12 = this.f94138f[i10].f94143d[i11];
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
                sb2.append(this.f94138f[i10].f94144e[i11]);
                sb2.append(')');
                if (i11 < this.f94138f[i10].f94143d.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < this.f94138f.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: sc.c$a */
    public static final class a implements InterfaceC18790i {

        /* JADX INFO: renamed from: h */
        public static final InterfaceC18790i.a<a> f94139h = new InterfaceC18790i.a() { // from class: sc.b
            @Override // p640tb.InterfaceC18790i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC18790i mo76066a(Bundle bundle) {
                return C18457c.a.m89596d(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final long f94140a;

        /* JADX INFO: renamed from: b */
        public final int f94141b;

        /* JADX INFO: renamed from: c */
        public final Uri[] f94142c;

        /* JADX INFO: renamed from: d */
        public final int[] f94143d;

        /* JADX INFO: renamed from: e */
        public final long[] f94144e;

        /* JADX INFO: renamed from: f */
        public final long f94145f;

        /* JADX INFO: renamed from: g */
        public final boolean f94146g;

        public a(long j10, int i10, int[] iArr, Uri[] uriArr, long[] jArr, long j11, boolean z10) {
            C15678a.m80389a(iArr.length == uriArr.length);
            this.f94140a = j10;
            this.f94141b = i10;
            this.f94143d = iArr;
            this.f94142c = uriArr;
            this.f94144e = jArr;
            this.f94145f = j11;
            this.f94146g = z10;
        }

        /* JADX INFO: renamed from: b */
        public static long[] m89594b(long[] jArr, int i10) {
            int length = jArr.length;
            int iMax = Math.max(i10, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        /* JADX INFO: renamed from: c */
        public static int[] m89595c(int[] iArr, int i10) {
            int length = iArr.length;
            int iMax = Math.max(i10, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: renamed from: d */
        public static a m89596d(Bundle bundle) {
            long j10 = bundle.getLong(m89597h(0));
            int i10 = bundle.getInt(m89597h(1), -1);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(m89597h(2));
            int[] intArray = bundle.getIntArray(m89597h(3));
            long[] longArray = bundle.getLongArray(m89597h(4));
            long j11 = bundle.getLong(m89597h(5));
            boolean z10 = bundle.getBoolean(m89597h(6));
            int[] iArr = intArray;
            if (iArr == null) {
                iArr = new int[0];
            }
            Uri[] uriArr = parcelableArrayList == null ? new Uri[0] : (Uri[]) parcelableArrayList.toArray(new Uri[0]);
            if (longArray == null) {
                longArray = new long[0];
            }
            return new a(j10, i10, iArr, uriArr, longArray, j11, z10);
        }

        /* JADX INFO: renamed from: h */
        private static String m89597h(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: renamed from: e */
        public int m89598e() {
            return m89599f(-1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f94140a == aVar.f94140a && this.f94141b == aVar.f94141b && Arrays.equals(this.f94142c, aVar.f94142c) && Arrays.equals(this.f94143d, aVar.f94143d) && Arrays.equals(this.f94144e, aVar.f94144e) && this.f94145f == aVar.f94145f && this.f94146g == aVar.f94146g) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public int m89599f(int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f94143d;
                if (i12 >= iArr.length || this.f94146g || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        /* JADX INFO: renamed from: g */
        public boolean m89600g() {
            if (this.f94141b == -1) {
                return true;
            }
            for (int i10 = 0; i10 < this.f94141b; i10++) {
                int i11 = this.f94143d[i10];
                if (i11 == 0 || i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f94141b * 31;
            long j10 = this.f94140a;
            int iHashCode = (((((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.f94142c)) * 31) + Arrays.hashCode(this.f94143d)) * 31) + Arrays.hashCode(this.f94144e)) * 31;
            long j11 = this.f94145f;
            return ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f94146g ? 1 : 0);
        }

        /* JADX INFO: renamed from: i */
        public boolean m89601i() {
            return this.f94141b == -1 || m89598e() < this.f94141b;
        }

        /* JADX INFO: renamed from: j */
        public a m89602j(int i10) {
            int[] iArrM89595c = m89595c(this.f94143d, i10);
            long[] jArrM89594b = m89594b(this.f94144e, i10);
            return new a(this.f94140a, i10, iArrM89595c, (Uri[]) Arrays.copyOf(this.f94142c, i10), jArrM89594b, this.f94145f, this.f94146g);
        }

        public a(long j10) {
            this(j10, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }
    }
}
