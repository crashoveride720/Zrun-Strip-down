package ch;

import com.zijun.voicelib.llm.LlmConfig;
import p580qg.C17678m;
import p580qg.C17685t;
import p732xg.AbstractC20172i;
import p732xg.C20165b;
import p732xg.C20170g;
import p758yg.C20667b;

/* JADX INFO: renamed from: ch.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C2196a {

    /* JADX INFO: renamed from: a */
    public final C20165b f9879a;

    /* JADX INFO: renamed from: b */
    public final C20667b f9880b;

    public C2196a(C20165b c20165b) throws C17678m {
        this.f9879a = c20165b;
        this.f9880b = new C20667b(c20165b);
    }

    /* JADX INFO: renamed from: f */
    public static C17685t m9298f(C17685t c17685t, float f10, float f11) {
        float fM86265c = c17685t.m86265c();
        float fM86266d = c17685t.m86266d();
        return new C17685t(fM86265c < f10 ? fM86265c - 1.0f : fM86265c + 1.0f, fM86266d < f11 ? fM86266d - 1.0f : fM86266d + 1.0f);
    }

    /* JADX INFO: renamed from: g */
    public static C20165b m9299g(C20165b c20165b, C17685t c17685t, C17685t c17685t2, C17685t c17685t3, C17685t c17685t4, int i10, int i11) throws C17678m {
        float f10 = i10 - 0.5f;
        float f11 = i11 - 0.5f;
        return AbstractC20172i.m95456b().mo95449c(c20165b, i10, i11, 0.5f, 0.5f, f10, 0.5f, f10, f11, 0.5f, f11, c17685t.m86265c(), c17685t.m86266d(), c17685t4.m86265c(), c17685t4.m86266d(), c17685t3.m86265c(), c17685t3.m86266d(), c17685t2.m86265c(), c17685t2.m86266d());
    }

    /* JADX INFO: renamed from: h */
    public static C17685t m9300h(C17685t c17685t, C17685t c17685t2, int i10) {
        float f10 = i10 + 1;
        return new C17685t(c17685t.m86265c() + ((c17685t2.m86265c() - c17685t.m86265c()) / f10), c17685t.m86266d() + ((c17685t2.m86266d() - c17685t.m86266d()) / f10));
    }

    /* JADX INFO: renamed from: a */
    public final C17685t m9301a(C17685t[] c17685tArr) {
        C17685t c17685t = c17685tArr[0];
        C17685t c17685t2 = c17685tArr[1];
        C17685t c17685t3 = c17685tArr[2];
        C17685t c17685t4 = c17685tArr[3];
        int iM9307j = m9307j(c17685t, c17685t4);
        C17685t c17685tM9300h = m9300h(c17685t, c17685t2, (m9307j(c17685t2, c17685t4) + 1) << 2);
        C17685t c17685tM9300h2 = m9300h(c17685t3, c17685t2, (iM9307j + 1) << 2);
        int iM9307j2 = m9307j(c17685tM9300h, c17685t4);
        int iM9307j3 = m9307j(c17685tM9300h2, c17685t4);
        float f10 = iM9307j2 + 1;
        C17685t c17685t5 = new C17685t(c17685t4.m86265c() + ((c17685t3.m86265c() - c17685t2.m86265c()) / f10), c17685t4.m86266d() + ((c17685t3.m86266d() - c17685t2.m86266d()) / f10));
        float f11 = iM9307j3 + 1;
        C17685t c17685t6 = new C17685t(c17685t4.m86265c() + ((c17685t.m86265c() - c17685t2.m86265c()) / f11), c17685t4.m86266d() + ((c17685t.m86266d() - c17685t2.m86266d()) / f11));
        if (m9305e(c17685t5)) {
            if (!m9305e(c17685t6) || m9307j(c17685tM9300h, c17685t5) + m9307j(c17685tM9300h2, c17685t5) > m9307j(c17685tM9300h, c17685t6) + m9307j(c17685tM9300h2, c17685t6)) {
                return c17685t5;
            }
        } else if (!m9305e(c17685t6)) {
            return null;
        }
        return c17685t6;
    }

    /* JADX INFO: renamed from: b */
    public C20170g m9302b() throws C17678m {
        int iMax;
        C17685t[] c17685tArrM9304d = m9304d(m9303c(this.f9880b.m97277c()));
        C17685t c17685tM9301a = m9301a(c17685tArrM9304d);
        c17685tArrM9304d[3] = c17685tM9301a;
        if (c17685tM9301a == null) {
            throw C17678m.m86252a();
        }
        C17685t[] c17685tArrM9306i = m9306i(c17685tArrM9304d);
        C17685t c17685t = c17685tArrM9306i[0];
        C17685t c17685t2 = c17685tArrM9306i[1];
        C17685t c17685t3 = c17685tArrM9306i[2];
        C17685t c17685t4 = c17685tArrM9306i[3];
        int iM9307j = m9307j(c17685t, c17685t4);
        int i10 = iM9307j + 1;
        int iM9307j2 = m9307j(c17685t3, c17685t4);
        int i11 = iM9307j2 + 1;
        if ((i10 & 1) == 1) {
            i10 = iM9307j + 2;
        }
        if ((i11 & 1) == 1) {
            i11 = iM9307j2 + 2;
        }
        if (i10 * 4 >= i11 * 7 || i11 * 4 >= i10 * 7) {
            iMax = i10;
        } else {
            iMax = Math.max(i10, i11);
            i11 = iMax;
        }
        return new C20170g(m9299g(this.f9879a, c17685t, c17685t2, c17685t3, c17685t4, iMax, i11), new C17685t[]{c17685t, c17685t2, c17685t3, c17685t4});
    }

    /* JADX INFO: renamed from: c */
    public final C17685t[] m9303c(C17685t[] c17685tArr) {
        C17685t c17685t = c17685tArr[0];
        C17685t c17685t2 = c17685tArr[1];
        C17685t c17685t3 = c17685tArr[3];
        C17685t c17685t4 = c17685tArr[2];
        int iM9307j = m9307j(c17685t, c17685t2);
        int iM9307j2 = m9307j(c17685t2, c17685t3);
        int iM9307j3 = m9307j(c17685t3, c17685t4);
        int iM9307j4 = m9307j(c17685t4, c17685t);
        C17685t[] c17685tArr2 = {c17685t4, c17685t, c17685t2, c17685t3};
        if (iM9307j > iM9307j2) {
            c17685tArr2[0] = c17685t;
            c17685tArr2[1] = c17685t2;
            c17685tArr2[2] = c17685t3;
            c17685tArr2[3] = c17685t4;
            iM9307j = iM9307j2;
        }
        if (iM9307j > iM9307j3) {
            c17685tArr2[0] = c17685t2;
            c17685tArr2[1] = c17685t3;
            c17685tArr2[2] = c17685t4;
            c17685tArr2[3] = c17685t;
        } else {
            iM9307j3 = iM9307j;
        }
        if (iM9307j3 > iM9307j4) {
            c17685tArr2[0] = c17685t3;
            c17685tArr2[1] = c17685t4;
            c17685tArr2[2] = c17685t;
            c17685tArr2[3] = c17685t2;
        }
        return c17685tArr2;
    }

    /* JADX INFO: renamed from: d */
    public final C17685t[] m9304d(C17685t[] c17685tArr) {
        C17685t c17685t = c17685tArr[0];
        C17685t c17685t2 = c17685tArr[1];
        C17685t c17685t3 = c17685tArr[2];
        C17685t c17685t4 = c17685tArr[3];
        int iM9307j = (m9307j(c17685t, c17685t4) + 1) << 2;
        if (m9307j(m9300h(c17685t2, c17685t3, iM9307j), c17685t) < m9307j(m9300h(c17685t3, c17685t2, iM9307j), c17685t4)) {
            c17685tArr[0] = c17685t;
            c17685tArr[1] = c17685t2;
            c17685tArr[2] = c17685t3;
            c17685tArr[3] = c17685t4;
            return c17685tArr;
        }
        c17685tArr[0] = c17685t2;
        c17685tArr[1] = c17685t3;
        c17685tArr[2] = c17685t4;
        c17685tArr[3] = c17685t;
        return c17685tArr;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9305e(C17685t c17685t) {
        return c17685t.m86265c() >= LlmConfig.TEMPERATURE_MIN && c17685t.m86265c() < ((float) this.f9879a.m95423l()) && c17685t.m86266d() > LlmConfig.TEMPERATURE_MIN && c17685t.m86266d() < ((float) this.f9879a.m95420i());
    }

    /* JADX INFO: renamed from: i */
    public final C17685t[] m9306i(C17685t[] c17685tArr) {
        C17685t c17685t = c17685tArr[0];
        C17685t c17685t2 = c17685tArr[1];
        C17685t c17685t3 = c17685tArr[2];
        C17685t c17685t4 = c17685tArr[3];
        int iM9307j = m9307j(c17685t, c17685t4) + 1;
        C17685t c17685tM9300h = m9300h(c17685t, c17685t2, (m9307j(c17685t3, c17685t4) + 1) << 2);
        C17685t c17685tM9300h2 = m9300h(c17685t3, c17685t2, iM9307j << 2);
        int iM9307j2 = m9307j(c17685tM9300h, c17685t4);
        int i10 = iM9307j2 + 1;
        int iM9307j3 = m9307j(c17685tM9300h2, c17685t4);
        int i11 = iM9307j3 + 1;
        if ((i10 & 1) == 1) {
            i10 = iM9307j2 + 2;
        }
        if ((i11 & 1) == 1) {
            i11 = iM9307j3 + 2;
        }
        float fM86265c = (((c17685t.m86265c() + c17685t2.m86265c()) + c17685t3.m86265c()) + c17685t4.m86265c()) / 4.0f;
        float fM86266d = (((c17685t.m86266d() + c17685t2.m86266d()) + c17685t3.m86266d()) + c17685t4.m86266d()) / 4.0f;
        C17685t c17685tM9298f = m9298f(c17685t, fM86265c, fM86266d);
        C17685t c17685tM9298f2 = m9298f(c17685t2, fM86265c, fM86266d);
        C17685t c17685tM9298f3 = m9298f(c17685t3, fM86265c, fM86266d);
        C17685t c17685tM9298f4 = m9298f(c17685t4, fM86265c, fM86266d);
        int i12 = i11 << 2;
        int i13 = i10 << 2;
        return new C17685t[]{m9300h(m9300h(c17685tM9298f, c17685tM9298f2, i12), c17685tM9298f4, i13), m9300h(m9300h(c17685tM9298f2, c17685tM9298f, i12), c17685tM9298f3, i13), m9300h(m9300h(c17685tM9298f3, c17685tM9298f4, i12), c17685tM9298f2, i13), m9300h(m9300h(c17685tM9298f4, c17685tM9298f3, i12), c17685tM9298f, i13)};
    }

    /* JADX INFO: renamed from: j */
    public final int m9307j(C17685t c17685t, C17685t c17685t2) {
        int iM86265c = (int) c17685t.m86265c();
        int iM86266d = (int) c17685t.m86266d();
        int iM86265c2 = (int) c17685t2.m86265c();
        int iM86266d2 = (int) c17685t2.m86266d();
        int i10 = 0;
        boolean z10 = Math.abs(iM86266d2 - iM86266d) > Math.abs(iM86265c2 - iM86265c);
        if (z10) {
            iM86266d = iM86265c;
            iM86265c = iM86266d;
            iM86266d2 = iM86265c2;
            iM86265c2 = iM86266d2;
        }
        int iAbs = Math.abs(iM86265c2 - iM86265c);
        int iAbs2 = Math.abs(iM86266d2 - iM86266d);
        int i11 = (-iAbs) / 2;
        int i12 = iM86266d < iM86266d2 ? 1 : -1;
        int i13 = iM86265c >= iM86265c2 ? -1 : 1;
        boolean zM95417f = this.f9879a.m95417f(z10 ? iM86266d : iM86265c, z10 ? iM86265c : iM86266d);
        while (iM86265c != iM86265c2) {
            boolean zM95417f2 = this.f9879a.m95417f(z10 ? iM86266d : iM86265c, z10 ? iM86265c : iM86266d);
            if (zM95417f2 != zM95417f) {
                i10++;
                zM95417f = zM95417f2;
            }
            i11 += iAbs2;
            if (i11 > 0) {
                if (iM86266d == iM86266d2) {
                    return i10;
                }
                iM86266d += i12;
                i11 -= iAbs;
            }
            iM86265c += i13;
        }
        return i10;
    }
}
