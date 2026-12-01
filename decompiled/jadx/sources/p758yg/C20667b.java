package p758yg;

import p580qg.C17678m;
import p580qg.C17685t;
import p732xg.C20165b;

/* JADX INFO: renamed from: yg.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C20667b {

    /* JADX INFO: renamed from: a */
    public final C20165b f101548a;

    /* JADX INFO: renamed from: b */
    public final int f101549b;

    /* JADX INFO: renamed from: c */
    public final int f101550c;

    /* JADX INFO: renamed from: d */
    public final int f101551d;

    /* JADX INFO: renamed from: e */
    public final int f101552e;

    /* JADX INFO: renamed from: f */
    public final int f101553f;

    /* JADX INFO: renamed from: g */
    public final int f101554g;

    public C20667b(C20165b c20165b, int i10, int i11, int i12) throws C17678m {
        this.f101548a = c20165b;
        int iM95420i = c20165b.m95420i();
        this.f101549b = iM95420i;
        int iM95423l = c20165b.m95423l();
        this.f101550c = iM95423l;
        int i13 = i10 / 2;
        int i14 = i11 - i13;
        this.f101551d = i14;
        int i15 = i11 + i13;
        this.f101552e = i15;
        int i16 = i12 - i13;
        this.f101554g = i16;
        int i17 = i12 + i13;
        this.f101553f = i17;
        if (i16 < 0 || i14 < 0 || i17 >= iM95420i || i15 >= iM95423l) {
            throw C17678m.m86252a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17685t[] m97275a(C17685t c17685t, C17685t c17685t2, C17685t c17685t3, C17685t c17685t4) {
        float fM86265c = c17685t.m86265c();
        float fM86266d = c17685t.m86266d();
        float fM86265c2 = c17685t2.m86265c();
        float fM86266d2 = c17685t2.m86266d();
        float fM86265c3 = c17685t3.m86265c();
        float fM86266d3 = c17685t3.m86266d();
        float fM86265c4 = c17685t4.m86265c();
        float fM86266d4 = c17685t4.m86266d();
        return fM86265c < ((float) this.f101550c) / 2.0f ? new C17685t[]{new C17685t(fM86265c4 - 1.0f, fM86266d4 + 1.0f), new C17685t(fM86265c2 + 1.0f, fM86266d2 + 1.0f), new C17685t(fM86265c3 - 1.0f, fM86266d3 - 1.0f), new C17685t(fM86265c + 1.0f, fM86266d - 1.0f)} : new C17685t[]{new C17685t(fM86265c4 + 1.0f, fM86266d4 + 1.0f), new C17685t(fM86265c2 + 1.0f, fM86266d2 - 1.0f), new C17685t(fM86265c3 - 1.0f, fM86266d3 + 1.0f), new C17685t(fM86265c - 1.0f, fM86266d - 1.0f)};
    }

    /* JADX INFO: renamed from: b */
    public final boolean m97276b(int i10, int i11, int i12, boolean z10) {
        if (z10) {
            while (i10 <= i11) {
                if (this.f101548a.m95417f(i10, i12)) {
                    return true;
                }
                i10++;
            }
            return false;
        }
        while (i10 <= i11) {
            if (this.f101548a.m95417f(i12, i10)) {
                return true;
            }
            i10++;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public C17685t[] m97277c() throws C17678m {
        int i10 = this.f101551d;
        int i11 = this.f101552e;
        int i12 = this.f101554g;
        int i13 = this.f101553f;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = true;
        while (z15) {
            boolean z16 = false;
            boolean zM97276b = true;
            while (true) {
                if ((!zM97276b && z11) || i11 >= this.f101550c) {
                    break;
                }
                zM97276b = m97276b(i12, i13, i11, false);
                if (zM97276b) {
                    i11++;
                    z11 = true;
                    z16 = true;
                } else if (!z11) {
                    i11++;
                }
            }
            if (i11 < this.f101550c) {
                boolean zM97276b2 = true;
                while (true) {
                    if ((!zM97276b2 && z12) || i13 >= this.f101549b) {
                        break;
                    }
                    zM97276b2 = m97276b(i10, i11, i13, true);
                    if (zM97276b2) {
                        i13++;
                        z12 = true;
                        z16 = true;
                    } else if (!z12) {
                        i13++;
                    }
                }
                if (i13 < this.f101549b) {
                    boolean zM97276b3 = true;
                    while (true) {
                        if ((!zM97276b3 && z13) || i10 < 0) {
                            break;
                        }
                        zM97276b3 = m97276b(i12, i13, i10, false);
                        if (zM97276b3) {
                            i10--;
                            z13 = true;
                            z16 = true;
                        } else if (!z13) {
                            i10--;
                        }
                    }
                    if (i10 >= 0) {
                        z15 = z16;
                        boolean zM97276b4 = true;
                        while (true) {
                            if ((!zM97276b4 && z14) || i12 < 0) {
                                break;
                            }
                            zM97276b4 = m97276b(i10, i11, i12, true);
                            if (zM97276b4) {
                                i12--;
                                z15 = true;
                                z14 = true;
                            } else if (!z14) {
                                i12--;
                            }
                        }
                        if (i12 < 0) {
                        }
                    }
                }
            }
            z10 = true;
            break;
        }
        if (z10) {
            throw C17678m.m86252a();
        }
        int i14 = i11 - i10;
        C17685t c17685tM97278d = null;
        C17685t c17685tM97278d2 = null;
        for (int i15 = 1; c17685tM97278d2 == null && i15 < i14; i15++) {
            c17685tM97278d2 = m97278d(i10, i13 - i15, i10 + i15, i13);
        }
        if (c17685tM97278d2 == null) {
            throw C17678m.m86252a();
        }
        C17685t c17685tM97278d3 = null;
        for (int i16 = 1; c17685tM97278d3 == null && i16 < i14; i16++) {
            c17685tM97278d3 = m97278d(i10, i12 + i16, i10 + i16, i12);
        }
        if (c17685tM97278d3 == null) {
            throw C17678m.m86252a();
        }
        C17685t c17685tM97278d4 = null;
        for (int i17 = 1; c17685tM97278d4 == null && i17 < i14; i17++) {
            c17685tM97278d4 = m97278d(i11, i12 + i17, i11 - i17, i12);
        }
        if (c17685tM97278d4 == null) {
            throw C17678m.m86252a();
        }
        for (int i18 = 1; c17685tM97278d == null && i18 < i14; i18++) {
            c17685tM97278d = m97278d(i11, i13 - i18, i11 - i18, i13);
        }
        if (c17685tM97278d != null) {
            return m97275a(c17685tM97278d, c17685tM97278d2, c17685tM97278d4, c17685tM97278d3);
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: d */
    public final C17685t m97278d(float f10, float f11, float f12, float f13) {
        int iM97273c = C20666a.m97273c(C20666a.m97271a(f10, f11, f12, f13));
        float f14 = iM97273c;
        float f15 = (f12 - f10) / f14;
        float f16 = (f13 - f11) / f14;
        for (int i10 = 0; i10 < iM97273c; i10++) {
            float f17 = i10;
            int iM97273c2 = C20666a.m97273c((f17 * f15) + f10);
            int iM97273c3 = C20666a.m97273c((f17 * f16) + f11);
            if (this.f101548a.m95417f(iM97273c2, iM97273c3)) {
                return new C17685t(iM97273c2, iM97273c3);
            }
        }
        return null;
    }

    public C20667b(C20165b c20165b) throws C17678m {
        this(c20165b, 10, c20165b.m95423l() / 2, c20165b.m95420i() / 2);
    }
}
