package p607rh;

import java.util.ArrayList;
import java.util.List;
import p580qg.C17678m;
import p580qg.InterfaceC17686u;
import p732xg.C20165b;

/* JADX INFO: renamed from: rh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C18142b {

    /* JADX INFO: renamed from: a */
    public final C20165b f93222a;

    /* JADX INFO: renamed from: c */
    public final int f93224c;

    /* JADX INFO: renamed from: d */
    public final int f93225d;

    /* JADX INFO: renamed from: e */
    public final int f93226e;

    /* JADX INFO: renamed from: f */
    public final int f93227f;

    /* JADX INFO: renamed from: g */
    public final float f93228g;

    /* JADX INFO: renamed from: i */
    public final InterfaceC17686u f93230i;

    /* JADX INFO: renamed from: b */
    public final List<C18141a> f93223b = new ArrayList(5);

    /* JADX INFO: renamed from: h */
    public final int[] f93229h = new int[3];

    public C18142b(C20165b c20165b, int i10, int i11, int i12, int i13, float f10, InterfaceC17686u interfaceC17686u) {
        this.f93222a = c20165b;
        this.f93224c = i10;
        this.f93225d = i11;
        this.f93226e = i12;
        this.f93227f = i13;
        this.f93228g = f10;
        this.f93230i = interfaceC17686u;
    }

    /* JADX INFO: renamed from: a */
    public static float m88421a(int[] iArr, int i10) {
        return (i10 - iArr[2]) - (iArr[1] / 2.0f);
    }

    /* JADX INFO: renamed from: b */
    public final float m88422b(int i10, int i11, int i12, int i13) {
        C20165b c20165b = this.f93222a;
        int iM95420i = c20165b.m95420i();
        int[] iArr = this.f93229h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i14 = i10;
        while (i14 >= 0 && c20165b.m95417f(i11, i14)) {
            int i15 = iArr[1];
            if (i15 > i12) {
                break;
            }
            iArr[1] = i15 + 1;
            i14--;
        }
        if (i14 >= 0 && iArr[1] <= i12) {
            while (i14 >= 0 && !c20165b.m95417f(i11, i14)) {
                int i16 = iArr[0];
                if (i16 > i12) {
                    break;
                }
                iArr[0] = i16 + 1;
                i14--;
            }
            if (iArr[0] > i12) {
                return Float.NaN;
            }
            int i17 = i10 + 1;
            while (i17 < iM95420i && c20165b.m95417f(i11, i17)) {
                int i18 = iArr[1];
                if (i18 > i12) {
                    break;
                }
                iArr[1] = i18 + 1;
                i17++;
            }
            if (i17 != iM95420i && iArr[1] <= i12) {
                while (i17 < iM95420i && !c20165b.m95417f(i11, i17)) {
                    int i19 = iArr[2];
                    if (i19 > i12) {
                        break;
                    }
                    iArr[2] = i19 + 1;
                    i17++;
                }
                int i20 = iArr[2];
                if (i20 <= i12 && Math.abs(((iArr[0] + iArr[1]) + i20) - i13) * 5 < i13 * 2 && m88424d(iArr)) {
                    return m88421a(iArr, i17);
                }
            }
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: c */
    public C18141a m88423c() throws C17678m {
        C18141a c18141aM88425e;
        C18141a c18141aM88425e2;
        int i10 = this.f93224c;
        int i11 = this.f93227f;
        int i12 = this.f93226e + i10;
        int i13 = this.f93225d + (i11 / 2);
        int[] iArr = new int[3];
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = ((i14 & 1) == 0 ? (i14 + 1) / 2 : -((i14 + 1) / 2)) + i13;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i16 = i10;
            while (i16 < i12 && !this.f93222a.m95417f(i16, i15)) {
                i16++;
            }
            int i17 = 0;
            while (i16 < i12) {
                if (!this.f93222a.m95417f(i16, i15)) {
                    if (i17 == 1) {
                        i17++;
                    }
                    iArr[i17] = iArr[i17] + 1;
                } else if (i17 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i17 != 2) {
                    i17++;
                    iArr[i17] = iArr[i17] + 1;
                } else {
                    if (m88424d(iArr) && (c18141aM88425e2 = m88425e(iArr, i15, i16)) != null) {
                        return c18141aM88425e2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i17 = 1;
                }
                i16++;
            }
            if (m88424d(iArr) && (c18141aM88425e = m88425e(iArr, i15, i12)) != null) {
                return c18141aM88425e;
            }
        }
        if (this.f93223b.isEmpty()) {
            throw C17678m.m86252a();
        }
        return this.f93223b.get(0);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m88424d(int[] iArr) {
        float f10 = this.f93228g;
        float f11 = f10 / 2.0f;
        for (int i10 = 0; i10 < 3; i10++) {
            if (Math.abs(f10 - iArr[i10]) >= f11) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final C18141a m88425e(int[] iArr, int i10, int i11) {
        int i12 = iArr[0] + iArr[1] + iArr[2];
        float fM88421a = m88421a(iArr, i11);
        float fM88422b = m88422b(i10, (int) fM88421a, iArr[1] * 2, i12);
        if (Float.isNaN(fM88422b)) {
            return null;
        }
        float f10 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (C18141a c18141a : this.f93223b) {
            if (c18141a.m88419f(f10, fM88422b, fM88421a)) {
                return c18141a.m88420g(fM88422b, fM88421a, f10);
            }
        }
        C18141a c18141a2 = new C18141a(fM88421a, fM88422b, f10);
        this.f93223b.add(c18141a2);
        InterfaceC17686u interfaceC17686u = this.f93230i;
        if (interfaceC17686u == null) {
            return null;
        }
        interfaceC17686u.mo70439a(c18141a2);
        return null;
    }
}
