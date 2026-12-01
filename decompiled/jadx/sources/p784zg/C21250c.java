package p784zg;

import p614rp.C18248r0;

/* JADX INFO: renamed from: zg.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C21250c {

    /* JADX INFO: renamed from: a */
    public final C21248a f103003a;

    public C21250c(C21248a c21248a) {
        this.f103003a = c21248a;
    }

    /* JADX INFO: renamed from: a */
    public void m99087a(int[] iArr, int i10) throws C21252e {
        C21249b c21249b = new C21249b(this.f103003a, iArr);
        int[] iArr2 = new int[i10];
        boolean z10 = true;
        for (int i11 = 0; i11 < i10; i11++) {
            C21248a c21248a = this.f103003a;
            int iM99079c = c21249b.m99079c(c21248a.m99069c(c21248a.m99070d() + i11));
            iArr2[(i10 - 1) - i11] = iM99079c;
            if (iM99079c != 0) {
                z10 = false;
            }
        }
        if (z10) {
            return;
        }
        C21249b[] c21249bArrM99090d = m99090d(this.f103003a.m99068b(i10, 1), new C21249b(this.f103003a, iArr2), i10);
        C21249b c21249b2 = c21249bArrM99090d[0];
        C21249b c21249b3 = c21249bArrM99090d[1];
        int[] iArrM99088b = m99088b(c21249b2);
        int[] iArrM99089c = m99089c(c21249b3, iArrM99088b);
        for (int i12 = 0; i12 < iArrM99088b.length; i12++) {
            int length = (iArr.length - 1) - this.f103003a.m99075i(iArrM99088b[i12]);
            if (length < 0) {
                throw new C21252e("Bad error location");
            }
            iArr[length] = C21248a.m99067a(iArr[length], iArrM99089c[i12]);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int[] m99088b(C21249b c21249b) throws C21252e {
        int iM99082f = c21249b.m99082f();
        if (iM99082f == 1) {
            return new int[]{c21249b.m99080d(1)};
        }
        int[] iArr = new int[iM99082f];
        int i10 = 0;
        for (int i11 = 1; i11 < this.f103003a.m99072f() && i10 < iM99082f; i11++) {
            if (c21249b.m99079c(i11) == 0) {
                iArr[i10] = this.f103003a.m99074h(i11);
                i10++;
            }
        }
        if (i10 == iM99082f) {
            return iArr;
        }
        throw new C21252e("Error locator degree does not match number of roots");
    }

    /* JADX INFO: renamed from: c */
    public final int[] m99089c(C21249b c21249b, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            int iM99074h = this.f103003a.m99074h(iArr[i10]);
            int iM99076j = 1;
            for (int i11 = 0; i11 < length; i11++) {
                if (i10 != i11) {
                    int iM99076j2 = this.f103003a.m99076j(iArr[i11], iM99074h);
                    iM99076j = this.f103003a.m99076j(iM99076j, (iM99076j2 & 1) == 0 ? iM99076j2 | 1 : iM99076j2 & (-2));
                }
            }
            iArr2[i10] = this.f103003a.m99076j(c21249b.m99079c(iM99074h), this.f103003a.m99074h(iM99076j));
            if (this.f103003a.m99070d() != 0) {
                iArr2[i10] = this.f103003a.m99076j(iArr2[i10], iM99074h);
            }
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: d */
    public final C21249b[] m99090d(C21249b c21249b, C21249b c21249b2, int i10) throws C21252e {
        if (c21249b.m99082f() < c21249b2.m99082f()) {
            c21249b2 = c21249b;
            c21249b = c21249b2;
        }
        C21249b c21249bM99073g = this.f103003a.m99073g();
        C21249b c21249bM99071e = this.f103003a.m99071e();
        do {
            C21249b c21249b3 = c21249b2;
            c21249b2 = c21249b;
            c21249b = c21249b3;
            C21249b c21249b4 = c21249bM99071e;
            C21249b c21249b5 = c21249bM99073g;
            c21249bM99073g = c21249b4;
            if (c21249b.m99082f() < i10 / 2) {
                int iM99080d = c21249bM99073g.m99080d(0);
                if (iM99080d == 0) {
                    throw new C21252e("sigmaTilde(0) was zero");
                }
                int iM99074h = this.f103003a.m99074h(iM99080d);
                return new C21249b[]{c21249bM99073g.m99084h(iM99074h), c21249b.m99084h(iM99074h)};
            }
            if (c21249b.m99083g()) {
                throw new C21252e("r_{i-1} was zero");
            }
            C21249b c21249bM99073g2 = this.f103003a.m99073g();
            int iM99074h2 = this.f103003a.m99074h(c21249b.m99080d(c21249b.m99082f()));
            while (c21249b2.m99082f() >= c21249b.m99082f() && !c21249b2.m99083g()) {
                int iM99082f = c21249b2.m99082f() - c21249b.m99082f();
                int iM99076j = this.f103003a.m99076j(c21249b2.m99080d(c21249b2.m99082f()), iM99074h2);
                c21249bM99073g2 = c21249bM99073g2.m99077a(this.f103003a.m99068b(iM99082f, iM99076j));
                c21249b2 = c21249b2.m99077a(c21249b.m99086j(iM99082f, iM99076j));
            }
            c21249bM99071e = c21249bM99073g2.m99085i(c21249bM99073g).m99077a(c21249b5);
        } while (c21249b2.m99082f() < c21249b.m99082f());
        C18248r0.m88772a("Division algorithm failed to reduce polynomial?");
        return null;
    }
}
