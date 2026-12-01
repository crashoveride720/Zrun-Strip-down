package tg;

import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import p580qg.C17678m;
import p580qg.C17685t;
import p606rg.C18138a;
import p732xg.AbstractC20172i;
import p732xg.C20165b;
import p758yg.C20666a;
import p758yg.C20667b;
import p784zg.C21248a;
import p784zg.C21250c;
import p784zg.C21252e;

/* JADX INFO: renamed from: tg.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C18884a {

    /* JADX INFO: renamed from: g */
    public static final int[] f96000g = {3808, 476, 2107, 1799};

    /* JADX INFO: renamed from: a */
    public final C20165b f96001a;

    /* JADX INFO: renamed from: b */
    public boolean f96002b;

    /* JADX INFO: renamed from: c */
    public int f96003c;

    /* JADX INFO: renamed from: d */
    public int f96004d;

    /* JADX INFO: renamed from: e */
    public int f96005e;

    /* JADX INFO: renamed from: f */
    public int f96006f;

    /* JADX INFO: renamed from: tg.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f96007a;

        /* JADX INFO: renamed from: b */
        public final int f96008b;

        public a(int i10, int i11) {
            this.f96007a = i10;
            this.f96008b = i11;
        }

        /* JADX INFO: renamed from: a */
        public int m91819a() {
            return this.f96007a;
        }

        /* JADX INFO: renamed from: b */
        public int m91820b() {
            return this.f96008b;
        }

        /* JADX INFO: renamed from: c */
        public C17685t m91821c() {
            return new C17685t(this.f96007a, this.f96008b);
        }

        public String toString() {
            return "<" + this.f96007a + ' ' + this.f96008b + '>';
        }
    }

    public C18884a(C20165b c20165b) {
        this.f96001a = c20165b;
    }

    /* JADX INFO: renamed from: b */
    public static float m91801b(C17685t c17685t, C17685t c17685t2) {
        return C20666a.m97271a(c17685t.m86265c(), c17685t.m86266d(), c17685t2.m86265c(), c17685t2.m86266d());
    }

    /* JADX INFO: renamed from: c */
    public static float m91802c(a aVar, a aVar2) {
        return C20666a.m97272b(aVar.m91819a(), aVar.m91820b(), aVar2.m91819a(), aVar2.m91820b());
    }

    /* JADX INFO: renamed from: d */
    public static C17685t[] m91803d(C17685t[] c17685tArr, int i10, int i11) {
        float f10 = i11 / (i10 * 2.0f);
        float fM86265c = c17685tArr[0].m86265c() - c17685tArr[2].m86265c();
        float fM86266d = c17685tArr[0].m86266d() - c17685tArr[2].m86266d();
        float fM86265c2 = (c17685tArr[0].m86265c() + c17685tArr[2].m86265c()) / 2.0f;
        float fM86266d2 = (c17685tArr[0].m86266d() + c17685tArr[2].m86266d()) / 2.0f;
        float f11 = fM86265c * f10;
        float f12 = fM86266d * f10;
        C17685t c17685t = new C17685t(fM86265c2 + f11, fM86266d2 + f12);
        C17685t c17685t2 = new C17685t(fM86265c2 - f11, fM86266d2 - f12);
        float fM86265c3 = c17685tArr[1].m86265c() - c17685tArr[3].m86265c();
        float fM86266d3 = c17685tArr[1].m86266d() - c17685tArr[3].m86266d();
        float fM86265c4 = (c17685tArr[1].m86265c() + c17685tArr[3].m86265c()) / 2.0f;
        float fM86266d4 = (c17685tArr[1].m86266d() + c17685tArr[3].m86266d()) / 2.0f;
        float f13 = fM86265c3 * f10;
        float f14 = f10 * fM86266d3;
        return new C17685t[]{c17685t, new C17685t(fM86265c4 + f13, fM86266d4 + f14), c17685t2, new C17685t(fM86265c4 - f13, fM86266d4 - f14)};
    }

    /* JADX INFO: renamed from: h */
    public static int m91804h(long j10, boolean z10) throws C17678m {
        int i10;
        int i11;
        if (z10) {
            i10 = 7;
            i11 = 2;
        } else {
            i10 = 10;
            i11 = 4;
        }
        int i12 = i10 - i11;
        int[] iArr = new int[i10];
        for (int i13 = i10 - 1; i13 >= 0; i13--) {
            iArr[i13] = ((int) j10) & 15;
            j10 >>= 4;
        }
        try {
            new C21250c(C21248a.f102989k).m99087a(iArr, i12);
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                i14 = (i14 << 4) + iArr[i15];
            }
            return i14;
        } catch (C21252e unused) {
            throw C17678m.m86252a();
        }
    }

    /* JADX INFO: renamed from: m */
    public static int m91805m(int[] iArr, int i10) throws C17678m {
        int i11 = 0;
        for (int i12 : iArr) {
            i11 = (i11 << 3) + ((i12 >> (i10 - 2)) << 1) + (i12 & 1);
        }
        int i13 = ((i11 & 1) << 11) + (i11 >> 1);
        for (int i14 = 0; i14 < 4; i14++) {
            if (Integer.bitCount(f96000g[i14] ^ i13) <= 2) {
                return i14;
            }
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: a */
    public C18138a m91806a(boolean z10) throws C17678m {
        C17685t[] c17685tArrM91808f = m91808f(m91812k());
        if (z10) {
            C17685t c17685t = c17685tArrM91808f[0];
            c17685tArrM91808f[0] = c17685tArrM91808f[2];
            c17685tArrM91808f[2] = c17685t;
        }
        m91807e(c17685tArrM91808f);
        C20165b c20165b = this.f96001a;
        int i10 = this.f96006f;
        return new C18138a(m91817q(c20165b, c17685tArrM91808f[i10 % 4], c17685tArrM91808f[(i10 + 1) % 4], c17685tArrM91808f[(i10 + 2) % 4], c17685tArrM91808f[(i10 + 3) % 4]), m91813l(c17685tArrM91808f), this.f96002b, this.f96004d, this.f96003c);
    }

    /* JADX INFO: renamed from: e */
    public final void m91807e(C17685t[] c17685tArr) throws C17678m {
        long j10;
        long j11;
        if (!m91815o(c17685tArr[0]) || !m91815o(c17685tArr[1]) || !m91815o(c17685tArr[2]) || !m91815o(c17685tArr[3])) {
            throw C17678m.m86252a();
        }
        int i10 = this.f96005e * 2;
        int[] iArr = {m91818r(c17685tArr[0], c17685tArr[1], i10), m91818r(c17685tArr[1], c17685tArr[2], i10), m91818r(c17685tArr[2], c17685tArr[3], i10), m91818r(c17685tArr[3], c17685tArr[0], i10)};
        this.f96006f = m91805m(iArr, i10);
        long j12 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = iArr[(this.f96006f + i11) % 4];
            if (this.f96002b) {
                j10 = j12 << 7;
                j11 = (i12 >> 1) & 127;
            } else {
                j10 = j12 << 10;
                j11 = ((i12 >> 2) & BNDynamicOverlay.Key.ROUTE_EXPLAIN_BUBBLE) + ((i12 >> 1) & 31);
            }
            j12 = j10 + j11;
        }
        int iM91804h = m91804h(j12, this.f96002b);
        if (this.f96002b) {
            this.f96003c = (iM91804h >> 6) + 1;
            this.f96004d = (iM91804h & 63) + 1;
        } else {
            this.f96003c = (iM91804h >> 11) + 1;
            this.f96004d = (iM91804h & 2047) + 1;
        }
    }

    /* JADX INFO: renamed from: f */
    public final C17685t[] m91808f(a aVar) throws C17678m {
        this.f96005e = 1;
        a aVar2 = aVar;
        a aVar3 = aVar2;
        a aVar4 = aVar3;
        boolean z10 = true;
        while (this.f96005e < 9) {
            a aVarM91811j = m91811j(aVar, z10, 1, -1);
            a aVarM91811j2 = m91811j(aVar2, z10, 1, 1);
            a aVarM91811j3 = m91811j(aVar3, z10, -1, 1);
            a aVarM91811j4 = m91811j(aVar4, z10, -1, -1);
            if (this.f96005e > 2) {
                double dM91802c = (m91802c(aVarM91811j4, aVarM91811j) * this.f96005e) / (m91802c(aVar4, aVar) * (this.f96005e + 2));
                if (dM91802c < 0.75d || dM91802c > 1.25d || !m91816p(aVarM91811j, aVarM91811j2, aVarM91811j3, aVarM91811j4)) {
                    break;
                }
            }
            z10 = !z10;
            this.f96005e++;
            aVar4 = aVarM91811j4;
            aVar = aVarM91811j;
            aVar2 = aVarM91811j2;
            aVar3 = aVarM91811j3;
        }
        int i10 = this.f96005e;
        if (i10 != 5 && i10 != 7) {
            throw C17678m.m86252a();
        }
        this.f96002b = i10 == 5;
        C17685t[] c17685tArr = {new C17685t(aVar.m91819a() + 0.5f, aVar.m91820b() - 0.5f), new C17685t(aVar2.m91819a() + 0.5f, aVar2.m91820b() + 0.5f), new C17685t(aVar3.m91819a() - 0.5f, aVar3.m91820b() + 0.5f), new C17685t(aVar4.m91819a() - 0.5f, aVar4.m91820b() - 0.5f)};
        int i11 = this.f96005e;
        return m91803d(c17685tArr, (i11 * 2) - 3, i11 * 2);
    }

    /* JADX INFO: renamed from: g */
    public final int m91809g(a aVar, a aVar2) {
        float fM91802c = m91802c(aVar, aVar2);
        float fM91819a = (aVar2.m91819a() - aVar.m91819a()) / fM91802c;
        float fM91820b = (aVar2.m91820b() - aVar.m91820b()) / fM91802c;
        float fM91819a2 = aVar.m91819a();
        float fM91820b2 = aVar.m91820b();
        boolean zM95417f = this.f96001a.m95417f(aVar.m91819a(), aVar.m91820b());
        int iCeil = (int) Math.ceil(fM91802c);
        int i10 = 0;
        for (int i11 = 0; i11 < iCeil; i11++) {
            fM91819a2 += fM91819a;
            fM91820b2 += fM91820b;
            if (this.f96001a.m95417f(C20666a.m97273c(fM91819a2), C20666a.m97273c(fM91820b2)) != zM95417f) {
                i10++;
            }
        }
        float f10 = i10 / fM91802c;
        if (f10 <= 0.1f || f10 >= 0.9f) {
            return (f10 <= 0.1f) == zM95417f ? 1 : -1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public final int m91810i() {
        boolean z10 = this.f96002b;
        int i10 = this.f96003c;
        if (z10) {
            return (i10 * 4) + 11;
        }
        return i10 <= 4 ? (i10 * 4) + 15 : (i10 * 4) + ((((i10 - 4) / 8) + 1) * 2) + 15;
    }

    /* JADX INFO: renamed from: j */
    public final a m91811j(a aVar, boolean z10, int i10, int i11) {
        int iM91819a = aVar.m91819a() + i10;
        int iM91820b = aVar.m91820b();
        while (true) {
            iM91820b += i11;
            if (!m91814n(iM91819a, iM91820b) || this.f96001a.m95417f(iM91819a, iM91820b) != z10) {
                break;
            }
            iM91819a += i10;
        }
        int i12 = iM91819a - i10;
        int i13 = iM91820b - i11;
        while (m91814n(i12, i13) && this.f96001a.m95417f(i12, i13) == z10) {
            i12 += i10;
        }
        int i14 = i12 - i10;
        while (m91814n(i14, i13) && this.f96001a.m95417f(i14, i13) == z10) {
            i13 += i11;
        }
        return new a(i14, i13 - i11);
    }

    /* JADX INFO: renamed from: k */
    public final a m91812k() {
        C17685t c17685tM91821c;
        C17685t c17685t;
        C17685t c17685t2;
        C17685t c17685t3;
        C17685t c17685tM91821c2;
        C17685t c17685tM91821c3;
        C17685t c17685tM91821c4;
        C17685t c17685tM91821c5;
        try {
            C17685t[] c17685tArrM97277c = new C20667b(this.f96001a).m97277c();
            c17685t2 = c17685tArrM97277c[0];
            c17685t3 = c17685tArrM97277c[1];
            c17685t = c17685tArrM97277c[2];
            c17685tM91821c = c17685tArrM97277c[3];
        } catch (C17678m unused) {
            int iM95423l = this.f96001a.m95423l() / 2;
            int iM95420i = this.f96001a.m95420i() / 2;
            int i10 = iM95423l + 7;
            int i11 = iM95420i - 7;
            C17685t c17685tM91821c6 = m91811j(new a(i10, i11), false, 1, -1).m91821c();
            int i12 = iM95420i + 7;
            C17685t c17685tM91821c7 = m91811j(new a(i10, i12), false, 1, 1).m91821c();
            int i13 = iM95423l - 7;
            C17685t c17685tM91821c8 = m91811j(new a(i13, i12), false, -1, 1).m91821c();
            c17685tM91821c = m91811j(new a(i13, i11), false, -1, -1).m91821c();
            c17685t = c17685tM91821c8;
            c17685t2 = c17685tM91821c6;
            c17685t3 = c17685tM91821c7;
        }
        int iM97273c = C20666a.m97273c((((c17685t2.m86265c() + c17685tM91821c.m86265c()) + c17685t3.m86265c()) + c17685t.m86265c()) / 4.0f);
        int iM97273c2 = C20666a.m97273c((((c17685t2.m86266d() + c17685tM91821c.m86266d()) + c17685t3.m86266d()) + c17685t.m86266d()) / 4.0f);
        try {
            C17685t[] c17685tArrM97277c2 = new C20667b(this.f96001a, 15, iM97273c, iM97273c2).m97277c();
            c17685tM91821c2 = c17685tArrM97277c2[0];
            c17685tM91821c3 = c17685tArrM97277c2[1];
            c17685tM91821c4 = c17685tArrM97277c2[2];
            c17685tM91821c5 = c17685tArrM97277c2[3];
        } catch (C17678m unused2) {
            int i14 = iM97273c + 7;
            int i15 = iM97273c2 - 7;
            c17685tM91821c2 = m91811j(new a(i14, i15), false, 1, -1).m91821c();
            int i16 = iM97273c2 + 7;
            c17685tM91821c3 = m91811j(new a(i14, i16), false, 1, 1).m91821c();
            int i17 = iM97273c - 7;
            c17685tM91821c4 = m91811j(new a(i17, i16), false, -1, 1).m91821c();
            c17685tM91821c5 = m91811j(new a(i17, i15), false, -1, -1).m91821c();
        }
        return new a(C20666a.m97273c((((c17685tM91821c2.m86265c() + c17685tM91821c5.m86265c()) + c17685tM91821c3.m86265c()) + c17685tM91821c4.m86265c()) / 4.0f), C20666a.m97273c((((c17685tM91821c2.m86266d() + c17685tM91821c5.m86266d()) + c17685tM91821c3.m86266d()) + c17685tM91821c4.m86266d()) / 4.0f));
    }

    /* JADX INFO: renamed from: l */
    public final C17685t[] m91813l(C17685t[] c17685tArr) {
        return m91803d(c17685tArr, this.f96005e * 2, m91810i());
    }

    /* JADX INFO: renamed from: n */
    public final boolean m91814n(int i10, int i11) {
        return i10 >= 0 && i10 < this.f96001a.m95423l() && i11 > 0 && i11 < this.f96001a.m95420i();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m91815o(C17685t c17685t) {
        return m91814n(C20666a.m97273c(c17685t.m86265c()), C20666a.m97273c(c17685t.m86266d()));
    }

    /* JADX INFO: renamed from: p */
    public final boolean m91816p(a aVar, a aVar2, a aVar3, a aVar4) {
        a aVar5 = new a(aVar.m91819a() - 3, aVar.m91820b() + 3);
        a aVar6 = new a(aVar2.m91819a() - 3, aVar2.m91820b() - 3);
        a aVar7 = new a(aVar3.m91819a() + 3, aVar3.m91820b() - 3);
        a aVar8 = new a(aVar4.m91819a() + 3, aVar4.m91820b() + 3);
        int iM91809g = m91809g(aVar8, aVar5);
        return iM91809g != 0 && m91809g(aVar5, aVar6) == iM91809g && m91809g(aVar6, aVar7) == iM91809g && m91809g(aVar7, aVar8) == iM91809g;
    }

    /* JADX INFO: renamed from: q */
    public final C20165b m91817q(C20165b c20165b, C17685t c17685t, C17685t c17685t2, C17685t c17685t3, C17685t c17685t4) throws C17678m {
        AbstractC20172i abstractC20172iM95456b = AbstractC20172i.m95456b();
        int iM91810i = m91810i();
        float f10 = iM91810i / 2.0f;
        int i10 = this.f96005e;
        float f11 = f10 - i10;
        float f12 = f10 + i10;
        return abstractC20172iM95456b.mo95449c(c20165b, iM91810i, iM91810i, f11, f11, f12, f11, f12, f12, f11, f12, c17685t.m86265c(), c17685t.m86266d(), c17685t2.m86265c(), c17685t2.m86266d(), c17685t3.m86265c(), c17685t3.m86266d(), c17685t4.m86265c(), c17685t4.m86266d());
    }

    /* JADX INFO: renamed from: r */
    public final int m91818r(C17685t c17685t, C17685t c17685t2, int i10) {
        float fM91801b = m91801b(c17685t, c17685t2);
        float f10 = fM91801b / i10;
        float fM86265c = c17685t.m86265c();
        float fM86266d = c17685t.m86266d();
        float fM86265c2 = ((c17685t2.m86265c() - c17685t.m86265c()) * f10) / fM91801b;
        float fM86266d2 = (f10 * (c17685t2.m86266d() - c17685t.m86266d())) / fM91801b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            float f11 = i12;
            if (this.f96001a.m95417f(C20666a.m97273c((f11 * fM86265c2) + fM86265c), C20666a.m97273c((f11 * fM86266d2) + fM86266d))) {
                i11 |= 1 << ((i10 - i12) - 1);
            }
        }
        return i11;
    }
}
