package p607rh;

import java.util.Map;
import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.C17685t;
import p580qg.EnumC17670e;
import p580qg.InterfaceC17686u;
import p581qh.C17698j;
import p732xg.AbstractC20172i;
import p732xg.C20165b;
import p732xg.C20170g;
import p732xg.C20174k;
import p758yg.C20666a;

/* JADX INFO: renamed from: rh.c */
/* JADX INFO: loaded from: classes4.dex */
public class C18143c {

    /* JADX INFO: renamed from: a */
    public final C20165b f93231a;

    /* JADX INFO: renamed from: b */
    public InterfaceC17686u f93232b;

    public C18143c(C20165b c20165b) {
        this.f93231a = c20165b;
    }

    /* JADX INFO: renamed from: c */
    public static int m88426c(C17685t c17685t, C17685t c17685t2, C17685t c17685t3, float f10) throws C17678m {
        int iM97273c = (C20666a.m97273c(C17685t.m86263b(c17685t, c17685t2) / f10) + C20666a.m97273c(C17685t.m86263b(c17685t, c17685t3) / f10)) / 2;
        int i10 = iM97273c + 7;
        int i11 = i10 & 3;
        if (i11 == 0) {
            return iM97273c + 8;
        }
        if (i11 == 2) {
            return iM97273c + 6;
        }
        if (i11 != 3) {
            return i10;
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: d */
    public static C20174k m88427d(C17685t c17685t, C17685t c17685t2, C17685t c17685t3, C17685t c17685t4, int i10) {
        float fM86265c;
        float fM86266d;
        float f10;
        float f11 = i10 - 3.5f;
        if (c17685t4 != null) {
            fM86265c = c17685t4.m86265c();
            fM86266d = c17685t4.m86266d();
            f10 = f11 - 3.0f;
        } else {
            fM86265c = (c17685t2.m86265c() - c17685t.m86265c()) + c17685t3.m86265c();
            fM86266d = (c17685t2.m86266d() - c17685t.m86266d()) + c17685t3.m86266d();
            f10 = f11;
        }
        return C20174k.m95461b(3.5f, 3.5f, f11, 3.5f, f10, f10, 3.5f, f11, c17685t.m86265c(), c17685t.m86266d(), c17685t2.m86265c(), c17685t2.m86266d(), fM86265c, fM86266d, c17685t3.m86265c(), c17685t3.m86266d());
    }

    /* JADX INFO: renamed from: h */
    public static C20165b m88428h(C20165b c20165b, C20174k c20174k, int i10) throws C17678m {
        return AbstractC20172i.m95456b().mo95450d(c20165b, i10, i10, c20174k);
    }

    /* JADX INFO: renamed from: a */
    public final float m88429a(C17685t c17685t, C17685t c17685t2, C17685t c17685t3) {
        return (m88430b(c17685t, c17685t2) + m88430b(c17685t, c17685t3)) / 2.0f;
    }

    /* JADX INFO: renamed from: b */
    public final float m88430b(C17685t c17685t, C17685t c17685t2) {
        float fM88435j = m88435j((int) c17685t.m86265c(), (int) c17685t.m86266d(), (int) c17685t2.m86265c(), (int) c17685t2.m86266d());
        float fM88435j2 = m88435j((int) c17685t2.m86265c(), (int) c17685t2.m86266d(), (int) c17685t.m86265c(), (int) c17685t.m86266d());
        if (Float.isNaN(fM88435j)) {
            return fM88435j2 / 7.0f;
        }
        return Float.isNaN(fM88435j2) ? fM88435j / 7.0f : (fM88435j + fM88435j2) / 14.0f;
    }

    /* JADX INFO: renamed from: e */
    public final C20170g m88431e(Map<EnumC17670e, ?> map) throws C17678m, C17673h {
        this.f93232b = map == null ? null : (InterfaceC17686u) map.get(EnumC17670e.NEED_RESULT_POINT_CALLBACK);
        return m88433g(new C18145e(this.f93231a, this.f93232b).m88449g(map));
    }

    /* JADX INFO: renamed from: f */
    public final C18141a m88432f(float f10, int i10, int i11, float f11) throws C17678m {
        int i12 = (int) (f11 * f10);
        int iMax = Math.max(0, i10 - i12);
        int iMin = Math.min(this.f93231a.m95423l() - 1, i10 + i12) - iMax;
        float f12 = 3.0f * f10;
        if (iMin < f12) {
            throw C17678m.m86252a();
        }
        int iMax2 = Math.max(0, i11 - i12);
        int iMin2 = Math.min(this.f93231a.m95420i() - 1, i11 + i12) - iMax2;
        if (iMin2 >= f12) {
            return new C18142b(this.f93231a, iMax, iMax2, iMin, iMin2, f10, this.f93232b).m88423c();
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: g */
    public final C20170g m88433g(C18146f c18146f) throws C17678m, C17673h {
        C18141a c18141aM88432f;
        C18144d c18144dM88457b = c18146f.m88457b();
        C18144d c18144dM88458c = c18146f.m88458c();
        C18144d c18144dM88456a = c18146f.m88456a();
        float fM88429a = m88429a(c18144dM88457b, c18144dM88458c, c18144dM88456a);
        if (fM88429a < 1.0f) {
            throw C17678m.m86252a();
        }
        int iM88426c = m88426c(c18144dM88457b, c18144dM88458c, c18144dM88456a, fM88429a);
        C17698j c17698jM86303g = C17698j.m86303g(iM88426c);
        int iM86307e = c17698jM86303g.m86307e() - 7;
        if (c17698jM86303g.m86306d().length <= 0) {
            c18141aM88432f = null;
            break;
        }
        float fM86265c = (c18144dM88458c.m86265c() - c18144dM88457b.m86265c()) + c18144dM88456a.m86265c();
        float fM86266d = (c18144dM88458c.m86266d() - c18144dM88457b.m86266d()) + c18144dM88456a.m86266d();
        float f10 = 1.0f - (3.0f / iM86307e);
        int iM86265c = (int) (c18144dM88457b.m86265c() + ((fM86265c - c18144dM88457b.m86265c()) * f10));
        int iM86266d = (int) (c18144dM88457b.m86266d() + (f10 * (fM86266d - c18144dM88457b.m86266d())));
        int i10 = 4;
        while (true) {
            if (i10 > 16) {
                c18141aM88432f = null;
                break;
            }
            try {
                c18141aM88432f = m88432f(fM88429a, iM86265c, iM86266d, i10);
                break;
            } catch (C17678m unused) {
                i10 <<= 1;
            }
        }
        return new C20170g(m88428h(this.f93231a, m88427d(c18144dM88457b, c18144dM88458c, c18144dM88456a, c18141aM88432f, iM88426c), iM88426c), c18141aM88432f == null ? new C17685t[]{c18144dM88456a, c18144dM88457b, c18144dM88458c} : new C17685t[]{c18144dM88456a, c18144dM88457b, c18144dM88458c, c18141aM88432f});
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[RETURN] */
    /* JADX INFO: renamed from: i */
    public final float m88434i(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 1;
        boolean z10 = Math.abs(i13 - i11) > Math.abs(i12 - i10);
        if (z10) {
            i15 = i10;
            i14 = i11;
            i17 = i12;
            i16 = i13;
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        int iAbs = Math.abs(i16 - i14);
        int iAbs2 = Math.abs(i17 - i15);
        int i20 = 2;
        int i21 = (-iAbs) / 2;
        int i22 = i14 < i16 ? 1 : -1;
        int i23 = i15 < i17 ? 1 : -1;
        int i24 = i16 + i22;
        int i25 = i14;
        int i26 = i15;
        int i27 = 0;
        while (i25 != i24) {
            boolean z11 = z10;
            if ((i27 == i19 ? i19 : 0) == this.f93231a.m95417f(z10 ? i26 : i25, z10 ? i25 : i26)) {
                if (i27 == 2) {
                    return C20666a.m97272b(i25, i26, i14, i15);
                }
                i27++;
            }
            i21 += iAbs2;
            if (i21 > 0) {
                if (i26 == i17) {
                    i18 = 2;
                    if (i27 == i18) {
                        return C20666a.m97272b(i24, i17, i14, i15);
                    }
                    return Float.NaN;
                }
                i26 += i23;
                i21 -= iAbs;
            }
            i25 += i22;
            iAbs = iAbs;
            z10 = z11;
            i19 = 1;
            i20 = 2;
        }
        i18 = i20;
        if (i27 == i18) {
            return C20666a.m97272b(i24, i17, i14, i15);
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: j */
    public final float m88435j(int i10, int i11, int i12, int i13) {
        float fM95423l;
        float fM95420i;
        float fM88434i = m88434i(i10, i11, i12, i13);
        int iM95423l = i10 - (i12 - i10);
        int iM95420i = 0;
        if (iM95423l < 0) {
            fM95423l = i10 / (i10 - iM95423l);
            iM95423l = 0;
        } else if (iM95423l >= this.f93231a.m95423l()) {
            fM95423l = ((this.f93231a.m95423l() - 1) - i10) / (iM95423l - i10);
            iM95423l = this.f93231a.m95423l() - 1;
        } else {
            fM95423l = 1.0f;
        }
        float f10 = i11;
        int i14 = (int) (f10 - ((i13 - i11) * fM95423l));
        if (i14 < 0) {
            fM95420i = f10 / (i11 - i14);
        } else if (i14 >= this.f93231a.m95420i()) {
            fM95420i = ((this.f93231a.m95420i() - 1) - i11) / (i14 - i11);
            iM95420i = this.f93231a.m95420i() - 1;
        } else {
            iM95420i = i14;
            fM95420i = 1.0f;
        }
        return (fM88434i + m88434i(i10, i11, (int) (i10 + ((iM95423l - i10) * fM95420i)), iM95420i)) - 1.0f;
    }
}
