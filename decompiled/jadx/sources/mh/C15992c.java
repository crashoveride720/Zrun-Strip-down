package mh;

import p490n6.C16412h0;
import p614rp.C18246q0;

/* JADX INFO: renamed from: mh.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C15992c {

    /* JADX INFO: renamed from: a */
    public final C15991b f84682a;

    /* JADX INFO: renamed from: b */
    public final int[] f84683b;

    public C15992c(C15991b c15991b, int[] iArr) {
        if (iArr.length == 0) {
            C18246q0.m88765a();
            throw null;
        }
        this.f84682a = c15991b;
        int length = iArr.length;
        int i10 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f84683b = iArr;
            return;
        }
        while (i10 < length && iArr[i10] == 0) {
            i10++;
        }
        if (i10 == length) {
            this.f84683b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i10];
        this.f84683b = iArr2;
        System.arraycopy(iArr, i10, iArr2, 0, iArr2.length);
    }

    /* JADX INFO: renamed from: a */
    public C15992c m81642a(C15992c c15992c) {
        if (!this.f84682a.equals(c15992c.f84682a)) {
            C16412h0.m82600a("ModulusPolys do not have same ModulusGF field");
            return null;
        }
        if (m81646e()) {
            return c15992c;
        }
        if (c15992c.m81646e()) {
            return this;
        }
        int[] iArr = this.f84683b;
        int[] iArr2 = c15992c.f84683b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        int i10 = length;
        while (true) {
            int length2 = iArr.length;
            C15991b c15991b = this.f84682a;
            if (i10 >= length2) {
                return new C15992c(c15991b, iArr3);
            }
            iArr3[i10] = c15991b.m81632a(iArr2[i10 - length], iArr[i10]);
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m81643b(int i10) {
        if (i10 == 0) {
            return m81644c(0);
        }
        int[] iArr = this.f84683b;
        if (i10 == 1) {
            int iM81632a = 0;
            for (int i11 : iArr) {
                iM81632a = this.f84682a.m81632a(iM81632a, i11);
            }
            return iM81632a;
        }
        int iM81632a2 = iArr[0];
        int length = iArr.length;
        for (int i12 = 1; i12 < length; i12++) {
            C15991b c15991b = this.f84682a;
            iM81632a2 = c15991b.m81632a(c15991b.m81640i(i10, iM81632a2), this.f84683b[i12]);
        }
        return iM81632a2;
    }

    /* JADX INFO: renamed from: c */
    public int m81644c(int i10) {
        int[] iArr = this.f84683b;
        return iArr[(iArr.length - 1) - i10];
    }

    /* JADX INFO: renamed from: d */
    public int m81645d() {
        return this.f84683b.length - 1;
    }

    /* JADX INFO: renamed from: e */
    public boolean m81646e() {
        return this.f84683b[0] == 0;
    }

    /* JADX INFO: renamed from: f */
    public C15992c m81647f(int i10) {
        if (i10 == 0) {
            return this.f84682a.m81637f();
        }
        if (i10 == 1) {
            return this;
        }
        int length = this.f84683b.length;
        int[] iArr = new int[length];
        int i11 = 0;
        while (true) {
            C15991b c15991b = this.f84682a;
            if (i11 >= length) {
                return new C15992c(c15991b, iArr);
            }
            iArr[i11] = c15991b.m81640i(this.f84683b[i11], i10);
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    public C15992c m81648g(C15992c c15992c) {
        if (!this.f84682a.equals(c15992c.f84682a)) {
            C16412h0.m82600a("ModulusPolys do not have same ModulusGF field");
            return null;
        }
        if (m81646e() || c15992c.m81646e()) {
            return this.f84682a.m81637f();
        }
        int[] iArr = this.f84683b;
        int length = iArr.length;
        int[] iArr2 = c15992c.f84683b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            for (int i12 = 0; i12 < length2; i12++) {
                int i13 = i10 + i12;
                C15991b c15991b = this.f84682a;
                iArr3[i13] = c15991b.m81632a(iArr3[i13], c15991b.m81640i(i11, iArr2[i12]));
            }
        }
        return new C15992c(this.f84682a, iArr3);
    }

    /* JADX INFO: renamed from: h */
    public C15992c m81649h(int i10, int i11) {
        if (i10 < 0) {
            C18246q0.m88765a();
            return null;
        }
        if (i11 == 0) {
            return this.f84682a.m81637f();
        }
        int length = this.f84683b.length;
        int[] iArr = new int[i10 + length];
        int i12 = 0;
        while (true) {
            C15991b c15991b = this.f84682a;
            if (i12 >= length) {
                return new C15992c(c15991b, iArr);
            }
            iArr[i12] = c15991b.m81640i(this.f84683b[i12], i11);
            i12++;
        }
    }

    /* JADX INFO: renamed from: i */
    public C15992c m81650i() {
        int length = this.f84683b.length;
        int[] iArr = new int[length];
        int i10 = 0;
        while (true) {
            C15991b c15991b = this.f84682a;
            if (i10 >= length) {
                return new C15992c(c15991b, iArr);
            }
            iArr[i10] = c15991b.m81641j(0, this.f84683b[i10]);
            i10++;
        }
    }

    /* JADX INFO: renamed from: j */
    public C15992c m81651j(C15992c c15992c) {
        if (this.f84682a.equals(c15992c.f84682a)) {
            return c15992c.m81646e() ? this : m81642a(c15992c.m81650i());
        }
        C16412h0.m82600a("ModulusPolys do not have same ModulusGF field");
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(m81645d() * 8);
        for (int iM81645d = m81645d(); iM81645d >= 0; iM81645d--) {
            int iM81644c = m81644c(iM81645d);
            if (iM81644c != 0) {
                if (iM81644c < 0) {
                    sb2.append(" - ");
                    iM81644c = -iM81644c;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iM81645d == 0 || iM81644c != 1) {
                    sb2.append(iM81644c);
                }
                if (iM81645d != 0) {
                    if (iM81645d == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iM81645d);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
