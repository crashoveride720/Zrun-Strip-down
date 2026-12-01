package p784zg;

import p490n6.C16412h0;
import p614rp.C18246q0;

/* JADX INFO: renamed from: zg.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C21249b {

    /* JADX INFO: renamed from: a */
    public final C21248a f103001a;

    /* JADX INFO: renamed from: b */
    public final int[] f103002b;

    public C21249b(C21248a c21248a, int[] iArr) {
        if (iArr.length == 0) {
            C18246q0.m88765a();
            throw null;
        }
        this.f103001a = c21248a;
        int length = iArr.length;
        int i10 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f103002b = iArr;
            return;
        }
        while (i10 < length && iArr[i10] == 0) {
            i10++;
        }
        if (i10 == length) {
            this.f103002b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i10];
        this.f103002b = iArr2;
        System.arraycopy(iArr, i10, iArr2, 0, iArr2.length);
    }

    /* JADX INFO: renamed from: a */
    public C21249b m99077a(C21249b c21249b) {
        if (!this.f103001a.equals(c21249b.f103001a)) {
            C16412h0.m82600a("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (m99083g()) {
            return c21249b;
        }
        if (c21249b.m99083g()) {
            return this;
        }
        int[] iArr = this.f103002b;
        int[] iArr2 = c21249b.f103002b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i10 = length; i10 < iArr.length; i10++) {
            iArr3[i10] = C21248a.m99067a(iArr2[i10 - length], iArr[i10]);
        }
        return new C21249b(this.f103001a, iArr3);
    }

    /* JADX INFO: renamed from: b */
    public C21249b[] m99078b(C21249b c21249b) {
        if (!this.f103001a.equals(c21249b.f103001a)) {
            C16412h0.m82600a("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (c21249b.m99083g()) {
            C16412h0.m82600a("Divide by 0");
            return null;
        }
        C21249b c21249bM99073g = this.f103001a.m99073g();
        int iM99074h = this.f103001a.m99074h(c21249b.m99080d(c21249b.m99082f()));
        C21249b c21249bM99077a = this;
        while (c21249bM99077a.m99082f() >= c21249b.m99082f() && !c21249bM99077a.m99083g()) {
            int iM99082f = c21249bM99077a.m99082f() - c21249b.m99082f();
            int iM99076j = this.f103001a.m99076j(c21249bM99077a.m99080d(c21249bM99077a.m99082f()), iM99074h);
            C21249b c21249bM99086j = c21249b.m99086j(iM99082f, iM99076j);
            c21249bM99073g = c21249bM99073g.m99077a(this.f103001a.m99068b(iM99082f, iM99076j));
            c21249bM99077a = c21249bM99077a.m99077a(c21249bM99086j);
        }
        return new C21249b[]{c21249bM99073g, c21249bM99077a};
    }

    /* JADX INFO: renamed from: c */
    public int m99079c(int i10) {
        if (i10 == 0) {
            return m99080d(0);
        }
        int[] iArr = this.f103002b;
        if (i10 == 1) {
            int iM99067a = 0;
            for (int i11 : iArr) {
                iM99067a = C21248a.m99067a(iM99067a, i11);
            }
            return iM99067a;
        }
        int iM99067a2 = iArr[0];
        int length = iArr.length;
        for (int i12 = 1; i12 < length; i12++) {
            iM99067a2 = C21248a.m99067a(this.f103001a.m99076j(i10, iM99067a2), this.f103002b[i12]);
        }
        return iM99067a2;
    }

    /* JADX INFO: renamed from: d */
    public int m99080d(int i10) {
        int[] iArr = this.f103002b;
        return iArr[(iArr.length - 1) - i10];
    }

    /* JADX INFO: renamed from: e */
    public int[] m99081e() {
        return this.f103002b;
    }

    /* JADX INFO: renamed from: f */
    public int m99082f() {
        return this.f103002b.length - 1;
    }

    /* JADX INFO: renamed from: g */
    public boolean m99083g() {
        return this.f103002b[0] == 0;
    }

    /* JADX INFO: renamed from: h */
    public C21249b m99084h(int i10) {
        if (i10 == 0) {
            return this.f103001a.m99073g();
        }
        if (i10 == 1) {
            return this;
        }
        int length = this.f103002b.length;
        int[] iArr = new int[length];
        int i11 = 0;
        while (true) {
            C21248a c21248a = this.f103001a;
            if (i11 >= length) {
                return new C21249b(c21248a, iArr);
            }
            iArr[i11] = c21248a.m99076j(this.f103002b[i11], i10);
            i11++;
        }
    }

    /* JADX INFO: renamed from: i */
    public C21249b m99085i(C21249b c21249b) {
        if (!this.f103001a.equals(c21249b.f103001a)) {
            C16412h0.m82600a("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (m99083g() || c21249b.m99083g()) {
            return this.f103001a.m99073g();
        }
        int[] iArr = this.f103002b;
        int length = iArr.length;
        int[] iArr2 = c21249b.f103002b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            for (int i12 = 0; i12 < length2; i12++) {
                int i13 = i10 + i12;
                iArr3[i13] = C21248a.m99067a(iArr3[i13], this.f103001a.m99076j(i11, iArr2[i12]));
            }
        }
        return new C21249b(this.f103001a, iArr3);
    }

    /* JADX INFO: renamed from: j */
    public C21249b m99086j(int i10, int i11) {
        if (i10 < 0) {
            C18246q0.m88765a();
            return null;
        }
        if (i11 == 0) {
            return this.f103001a.m99073g();
        }
        int length = this.f103002b.length;
        int[] iArr = new int[i10 + length];
        int i12 = 0;
        while (true) {
            C21248a c21248a = this.f103001a;
            if (i12 >= length) {
                return new C21249b(c21248a, iArr);
            }
            iArr[i12] = c21248a.m99076j(this.f103002b[i12], i11);
            i12++;
        }
    }

    public String toString() {
        if (m99083g()) {
            return "0";
        }
        StringBuilder sb2 = new StringBuilder(m99082f() * 8);
        for (int iM99082f = m99082f(); iM99082f >= 0; iM99082f--) {
            int iM99080d = m99080d(iM99082f);
            if (iM99080d != 0) {
                if (iM99080d < 0) {
                    if (iM99082f == m99082f()) {
                        sb2.append("-");
                    } else {
                        sb2.append(" - ");
                    }
                    iM99080d = -iM99080d;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iM99082f == 0 || iM99080d != 1) {
                    int iM99075i = this.f103001a.m99075i(iM99080d);
                    if (iM99075i == 0) {
                        sb2.append('1');
                    } else if (iM99075i == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(iM99075i);
                    }
                }
                if (iM99082f != 0) {
                    if (iM99082f == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iM99082f);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
