package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3007c0;
import com.baidu.p057b.p065d.C3573d;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ub5 {

    /* JADX INFO: renamed from: f */
    public static final ub5 f57871f = new ub5(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f57872a;

    /* JADX INFO: renamed from: b */
    public int[] f57873b;

    /* JADX INFO: renamed from: c */
    public Object[] f57874c;

    /* JADX INFO: renamed from: d */
    public int f57875d;

    /* JADX INFO: renamed from: e */
    public boolean f57876e;

    public ub5(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f57875d = -1;
        this.f57872a = i10;
        this.f57873b = iArr;
        this.f57874c = objArr;
        this.f57876e = z10;
    }

    /* JADX INFO: renamed from: a */
    public static ub5 m56498a() {
        return f57871f;
    }

    /* JADX INFO: renamed from: b */
    public static ub5 m56499b() {
        return new ub5();
    }

    /* JADX INFO: renamed from: c */
    public static ub5 m56500c(ub5 ub5Var, ub5 ub5Var2) {
        int i10 = ub5Var.f57872a + ub5Var2.f57872a;
        int[] iArrCopyOf = Arrays.copyOf(ub5Var.f57873b, i10);
        System.arraycopy(ub5Var2.f57873b, 0, iArrCopyOf, ub5Var.f57872a, ub5Var2.f57872a);
        Object[] objArrCopyOf = Arrays.copyOf(ub5Var.f57874c, i10);
        System.arraycopy(ub5Var2.f57874c, 0, objArrCopyOf, ub5Var.f57872a, ub5Var2.f57872a);
        return new ub5(i10, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: d */
    public final void m56501d() {
        if (this.f57876e) {
            this.f57876e = false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m56502e() {
        if (!this.f57876e) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ub5)) {
            return false;
        }
        ub5 ub5Var = (ub5) obj;
        int i10 = this.f57872a;
        if (i10 == ub5Var.f57872a) {
            int[] iArr = this.f57873b;
            int[] iArr2 = ub5Var.f57873b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f57874c;
            Object[] objArr2 = ub5Var.f57874c;
            int i12 = this.f57872a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m56503f(p85 p85Var) throws IOException {
        for (int i10 = 0; i10 < this.f57872a; i10++) {
            p85Var.m54153I(this.f57873b[i10] >>> 3, this.f57874c[i10]);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m56504g(p85 p85Var) throws IOException {
        if (this.f57872a != 0) {
            for (int i10 = 0; i10 < this.f57872a; i10++) {
                int i11 = this.f57873b[i10];
                Object obj = this.f57874c[i10];
                int i12 = i11 >>> 3;
                int i13 = i11 & 7;
                if (i13 == 0) {
                    p85Var.m54172p(i12, ((Long) obj).longValue());
                } else if (i13 == 1) {
                    p85Var.m54179w(i12, ((Long) obj).longValue());
                } else if (i13 == 2) {
                    p85Var.m54145A(i12, (c85) obj);
                } else if (i13 == 3) {
                    p85Var.m54151G(i12);
                    ((ub5) obj).m56504g(p85Var);
                    p85Var.m54152H(i12);
                } else {
                    if (i13 != 5) {
                        C3573d.m15456a(new ba5("Protocol message tag had invalid wire type."));
                        return;
                    }
                    p85Var.m54180x(i12, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m56505h() {
        int i10 = this.f57875d;
        if (i10 != -1) {
            return i10;
        }
        int iNumberOfLeadingZeros = 0;
        for (int i11 = 0; i11 < this.f57872a; i11++) {
            int i12 = this.f57873b[i11] >>> 3;
            c85 c85Var = (c85) this.f57874c[i11];
            int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(8) * 9;
            int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(16) * 9;
            int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i12) * 9;
            int iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(24) * 9;
            int iMo46096o = c85Var.mo46096o();
            int i13 = (352 - iNumberOfLeadingZeros2) >>> 6;
            iNumberOfLeadingZeros += i13 + i13 + ((352 - iNumberOfLeadingZeros3) >>> 6) + ((352 - iNumberOfLeadingZeros4) >>> 6) + ((352 - iNumberOfLeadingZeros5) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(iMo46096o) * 9)) >>> 6) + iMo46096o;
        }
        this.f57875d = iNumberOfLeadingZeros;
        return iNumberOfLeadingZeros;
    }

    public final int hashCode() {
        int i10 = this.f57872a;
        int i11 = i10 + 527;
        int[] iArr = this.f57873b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i11 * 31) + i12) * 31;
        Object[] objArr = this.f57874c;
        int i15 = this.f57872a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final int m56506i() {
        int iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2;
        int iNumberOfLeadingZeros3;
        int i10 = this.f57875d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f57872a; i12++) {
            int i13 = this.f57873b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f57874c[i12]).getClass();
                    iNumberOfLeadingZeros3 = ((352 - (Integer.numberOfLeadingZeros(i14 << 3) * 9)) >>> 6) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    c85 c85Var = (c85) this.f57874c[i12];
                    int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i16) * 9;
                    int iMo46096o = c85Var.mo46096o();
                    iNumberOfLeadingZeros3 = ((352 - iNumberOfLeadingZeros4) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(iMo46096o) * 9)) >>> 6) + iMo46096o;
                } else if (i15 == 3) {
                    int iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i14 << 3) * 9;
                    iNumberOfLeadingZeros2 = ((ub5) this.f57874c[i12]).m56506i();
                    int i17 = (352 - iNumberOfLeadingZeros5) >>> 6;
                    iNumberOfLeadingZeros = i17 + i17;
                } else {
                    if (i15 != 5) {
                        C3007c0.m13286a(new ba5("Protocol message tag had invalid wire type."));
                        return 0;
                    }
                    ((Integer) this.f57874c[i12]).getClass();
                    iNumberOfLeadingZeros3 = ((352 - (Integer.numberOfLeadingZeros(i14 << 3) * 9)) >>> 6) + 4;
                }
                i11 += iNumberOfLeadingZeros3;
            } else {
                int i18 = i14 << 3;
                long jLongValue = ((Long) this.f57874c[i12]).longValue();
                iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i18) * 9)) >>> 6;
                iNumberOfLeadingZeros2 = (640 - (Long.numberOfLeadingZeros(jLongValue) * 9)) >>> 6;
            }
            iNumberOfLeadingZeros3 = iNumberOfLeadingZeros + iNumberOfLeadingZeros2;
            i11 += iNumberOfLeadingZeros3;
        }
        this.f57875d = i11;
        return i11;
    }

    /* JADX INFO: renamed from: j */
    public final void m56507j(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f57872a; i11++) {
            ta5.m56064b(sb2, i10, String.valueOf(this.f57873b[i11] >>> 3), this.f57874c[i11]);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m56508k(int i10, Object obj) {
        m56502e();
        m56510m(this.f57872a + 1);
        int[] iArr = this.f57873b;
        int i11 = this.f57872a;
        iArr[i11] = i10;
        this.f57874c[i11] = obj;
        this.f57872a = i11 + 1;
    }

    /* JADX INFO: renamed from: l */
    public final ub5 m56509l(ub5 ub5Var) {
        if (ub5Var.equals(f57871f)) {
            return this;
        }
        m56502e();
        int i10 = this.f57872a + ub5Var.f57872a;
        m56510m(i10);
        System.arraycopy(ub5Var.f57873b, 0, this.f57873b, this.f57872a, ub5Var.f57872a);
        System.arraycopy(ub5Var.f57874c, 0, this.f57874c, this.f57872a, ub5Var.f57872a);
        this.f57872a = i10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final void m56510m(int i10) {
        int[] iArr = this.f57873b;
        if (i10 > iArr.length) {
            int i11 = this.f57872a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f57873b = Arrays.copyOf(iArr, i10);
            this.f57874c = Arrays.copyOf(this.f57874c, i10);
        }
    }

    public ub5() {
        this(0, new int[8], new Object[8], true);
    }
}
