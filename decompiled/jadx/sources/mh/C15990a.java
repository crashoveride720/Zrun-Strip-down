package mh;

import p580qg.C17669d;

/* JADX INFO: renamed from: mh.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C15990a {

    /* JADX INFO: renamed from: a */
    public final C15991b f84675a = C15991b.f84676f;

    /* JADX INFO: renamed from: a */
    public int m81628a(int[] iArr, int i10, int[] iArr2) throws C17669d {
        C15992c c15992c = new C15992c(this.f84675a, iArr);
        int[] iArr3 = new int[i10];
        boolean z10 = false;
        for (int i11 = i10; i11 > 0; i11--) {
            int iM81643b = c15992c.m81643b(this.f84675a.m81634c(i11));
            iArr3[i10 - i11] = iM81643b;
            if (iM81643b != 0) {
                z10 = true;
            }
        }
        if (!z10) {
            return 0;
        }
        C15992c c15992cM81635d = this.f84675a.m81635d();
        if (iArr2 != null) {
            for (int i12 : iArr2) {
                int iM81634c = this.f84675a.m81634c((iArr.length - 1) - i12);
                C15991b c15991b = this.f84675a;
                c15992cM81635d = c15992cM81635d.m81648g(new C15992c(c15991b, new int[]{c15991b.m81641j(0, iM81634c), 1}));
            }
        }
        C15992c[] c15992cArrM81631d = m81631d(this.f84675a.m81633b(i10, 1), new C15992c(this.f84675a, iArr3), i10);
        C15992c c15992c2 = c15992cArrM81631d[0];
        C15992c c15992c3 = c15992cArrM81631d[1];
        int[] iArrM81629b = m81629b(c15992c2);
        int[] iArrM81630c = m81630c(c15992c3, c15992c2, iArrM81629b);
        for (int i13 = 0; i13 < iArrM81629b.length; i13++) {
            int length = (iArr.length - 1) - this.f84675a.m81639h(iArrM81629b[i13]);
            if (length < 0) {
                throw C17669d.m86235a();
            }
            iArr[length] = this.f84675a.m81641j(iArr[length], iArrM81630c[i13]);
        }
        return iArrM81629b.length;
    }

    /* JADX INFO: renamed from: b */
    public final int[] m81629b(C15992c c15992c) throws C17669d {
        int iM81645d = c15992c.m81645d();
        int[] iArr = new int[iM81645d];
        int i10 = 0;
        for (int i11 = 1; i11 < this.f84675a.m81636e() && i10 < iM81645d; i11++) {
            if (c15992c.m81643b(i11) == 0) {
                iArr[i10] = this.f84675a.m81638g(i11);
                i10++;
            }
        }
        if (i10 == iM81645d) {
            return iArr;
        }
        throw C17669d.m86235a();
    }

    /* JADX INFO: renamed from: c */
    public final int[] m81630c(C15992c c15992c, C15992c c15992c2, int[] iArr) {
        C15991b c15991b;
        int iM81645d = c15992c2.m81645d();
        int[] iArr2 = new int[iM81645d];
        int i10 = 1;
        while (true) {
            c15991b = this.f84675a;
            if (i10 > iM81645d) {
                break;
            }
            iArr2[iM81645d - i10] = c15991b.m81640i(i10, c15992c2.m81644c(i10));
            i10++;
        }
        C15992c c15992c3 = new C15992c(c15991b, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            int iM81638g = this.f84675a.m81638g(iArr[i11]);
            iArr3[i11] = this.f84675a.m81640i(this.f84675a.m81641j(0, c15992c.m81643b(iM81638g)), this.f84675a.m81638g(c15992c3.m81643b(iM81638g)));
        }
        return iArr3;
    }

    /* JADX INFO: renamed from: d */
    public final C15992c[] m81631d(C15992c c15992c, C15992c c15992c2, int i10) throws C17669d {
        if (c15992c.m81645d() < c15992c2.m81645d()) {
            c15992c2 = c15992c;
            c15992c = c15992c2;
        }
        C15992c c15992cM81637f = this.f84675a.m81637f();
        C15992c c15992cM81635d = this.f84675a.m81635d();
        while (true) {
            C15992c c15992c3 = c15992c2;
            c15992c2 = c15992c;
            c15992c = c15992c3;
            C15992c c15992c4 = c15992cM81635d;
            C15992c c15992c5 = c15992cM81637f;
            c15992cM81637f = c15992c4;
            if (c15992c.m81645d() < i10 / 2) {
                int iM81644c = c15992cM81637f.m81644c(0);
                if (iM81644c == 0) {
                    throw C17669d.m86235a();
                }
                int iM81638g = this.f84675a.m81638g(iM81644c);
                return new C15992c[]{c15992cM81637f.m81647f(iM81638g), c15992c.m81647f(iM81638g)};
            }
            if (c15992c.m81646e()) {
                throw C17669d.m86235a();
            }
            C15992c c15992cM81637f2 = this.f84675a.m81637f();
            int iM81638g2 = this.f84675a.m81638g(c15992c.m81644c(c15992c.m81645d()));
            while (c15992c2.m81645d() >= c15992c.m81645d() && !c15992c2.m81646e()) {
                int iM81645d = c15992c2.m81645d() - c15992c.m81645d();
                int iM81640i = this.f84675a.m81640i(c15992c2.m81644c(c15992c2.m81645d()), iM81638g2);
                c15992cM81637f2 = c15992cM81637f2.m81642a(this.f84675a.m81633b(iM81645d, iM81640i));
                c15992c2 = c15992c2.m81651j(c15992c.m81649h(iM81645d, iM81640i));
            }
            c15992cM81635d = c15992cM81637f2.m81648g(c15992cM81637f).m81651j(c15992c5).m81650i();
        }
    }
}
