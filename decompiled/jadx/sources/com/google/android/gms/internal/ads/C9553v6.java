package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.v6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9553v6 {

    /* JADX INFO: renamed from: a */
    public final List f58346a;

    /* JADX INFO: renamed from: b */
    public final int f58347b;

    /* JADX INFO: renamed from: c */
    public final int f58348c;

    /* JADX INFO: renamed from: d */
    public final int f58349d;

    /* JADX INFO: renamed from: e */
    public final int f58350e;

    /* JADX INFO: renamed from: f */
    public final int f58351f;

    /* JADX INFO: renamed from: g */
    public final int f58352g;

    /* JADX INFO: renamed from: h */
    public final int f58353h;

    /* JADX INFO: renamed from: i */
    public final int f58354i;

    /* JADX INFO: renamed from: j */
    public final int f58355j;

    /* JADX INFO: renamed from: k */
    public final int f58356k;

    /* JADX INFO: renamed from: l */
    public final float f58357l;

    /* JADX INFO: renamed from: m */
    public final int f58358m;

    /* JADX INFO: renamed from: n */
    public final String f58359n;

    /* JADX INFO: renamed from: o */
    public final c24 f58360o;

    public C9553v6(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, float f10, int i22, String str, c24 c24Var) {
        this.f58346a = list;
        this.f58347b = i10;
        this.f58348c = i11;
        this.f58349d = i14;
        this.f58350e = i15;
        this.f58351f = i16;
        this.f58352g = i17;
        this.f58353h = i18;
        this.f58354i = i19;
        this.f58355j = i20;
        this.f58356k = i21;
        this.f58357l = f10;
        this.f58358m = i22;
        this.f58359n = str;
        this.f58360o = c24Var;
    }

    /* JADX INFO: renamed from: a */
    public static C9553v6 m56846a(rq2 rq2Var) throws C8896dj {
        return m56848c(rq2Var, false, null);
    }

    /* JADX INFO: renamed from: b */
    public static C9553v6 m56847b(rq2 rq2Var, c24 c24Var) throws C8896dj {
        return m56848c(rq2Var, true, c24Var);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0296  */
    /* JADX WARN: Code duplicated, block: B:116:0x0299  */
    /* JADX WARN: Code duplicated, block: B:39:0x0133 A[PHI: r34
      0x0133: PHI (r34v2 int) = (r34v0 int), (r34v0 int), (r34v0 int), (r34v0 int), (r34v3 int) binds: [B:41:0x013c, B:42:0x013e, B:96:0x023e, B:97:0x0240, B:38:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    public static C9553v6 m56848c(rq2 rq2Var, boolean z10, c24 c24Var) throws C8896dj {
        boolean z11;
        boolean z12;
        String str;
        int i10;
        int i11;
        yx3 yx3Var;
        int i12;
        int iMax;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16 = 4;
        boolean z13 = true;
        if (z10) {
            try {
                rq2Var.m55241J(4);
            } catch (ArrayIndexOutOfBoundsException e10) {
                e = e10;
                z12 = true;
                if (z12 != z10) {
                    str = "HEVC config";
                } else {
                    str = "L-HEVC config";
                }
                throw C8896dj.m48237b("Error parsing".concat(str), e);
            }
        } else {
            try {
                rq2Var.m55241J(21);
            } catch (ArrayIndexOutOfBoundsException e11) {
                e = e11;
                z11 = z13;
                z12 = z11;
                if (z12 != z10) {
                    str = "HEVC config";
                } else {
                    str = "L-HEVC config";
                }
                throw C8896dj.m48237b("Error parsing".concat(str), e);
            }
        }
        int iM55249R = rq2Var.m55249R() & 3;
        int iM55249R2 = rq2Var.m55249R();
        int iM55237F = rq2Var.m55237F();
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < iM55249R2; i19++) {
            rq2Var.m55241J(1);
            int iM55250S = rq2Var.m55250S();
            for (int i20 = 0; i20 < iM55250S; i20++) {
                int iM55250S2 = rq2Var.m55250S();
                i18 += iM55250S2 + 4;
                rq2Var.m55241J(iM55250S2);
            }
        }
        rq2Var.m55238G(iM55237F);
        byte[] bArr = new byte[i18];
        c24 c24Var2 = c24Var;
        int i21 = 0;
        float f10 = 1.0f;
        int i22 = -1;
        int i23 = -1;
        int i24 = -1;
        int i25 = -1;
        int i26 = -1;
        int i27 = -1;
        int i28 = -1;
        int i29 = -1;
        int i30 = -1;
        int i31 = -1;
        int i32 = -1;
        int i33 = -1;
        String strM47252c = null;
        int i34 = 0;
        while (i34 < iM55249R2) {
            int iM55249R3 = rq2Var.m55249R() & 63;
            int iM55250S3 = rq2Var.m55250S();
            z11 = z13;
            int i35 = i17;
            c24 c24VarM49614f = c24Var2;
            while (i35 < iM55250S3) {
                try {
                    int iM55250S4 = rq2Var.m55250S();
                    int i36 = i35;
                    System.arraycopy(g54.f48158a, i17, bArr, i21, i16);
                    int i37 = i21 + 4;
                    System.arraycopy(rq2Var.m55239H(), rq2Var.m55237F(), bArr, i37, iM55250S4);
                    int i38 = 32;
                    if (iM55249R3 == 32) {
                        if (i36 == 0) {
                            c24VarM49614f = g54.m49614f(bArr, i37, i37 + iM55250S4);
                            i11 = i37;
                            i10 = iM55249R;
                            i15 = 0;
                            i14 = 0;
                        }
                        i21 = i11 + iM55250S4;
                        rq2Var.m55241J(iM55250S4);
                        i35 = i15 + 1;
                        i17 = i14;
                        iM55249R = i10;
                        i16 = 4;
                    } else {
                        i38 = iM55249R3;
                    }
                    i10 = iM55249R;
                    if (i38 != 33) {
                        i11 = i37;
                        int i39 = 8;
                        if (i38 == 39 && i36 == 0) {
                            int i40 = i21 + 6;
                            int i41 = (i11 + iM55250S4) - 1;
                            while (true) {
                                byte b10 = bArr[i41];
                                if (b10 != 0) {
                                    if (b10 == 0 || i41 <= i40) {
                                        break;
                                    }
                                    ud4 ud4Var = new ud4(bArr, i40, i41 + 1);
                                    while (true) {
                                        if (ud4Var.m56531d(16)) {
                                            int i42 = i39;
                                            int iM56533f = ud4Var.m56533f(i42);
                                            int i43 = 0;
                                            while (iM56533f == 255) {
                                                i43 += 255;
                                                iM56533f = ud4Var.m56533f(i42);
                                            }
                                            int i44 = i43 + iM56533f;
                                            int iM56533f2 = ud4Var.m56533f(i42);
                                            int i45 = 0;
                                            while (iM56533f2 == 255) {
                                                i45 += 255;
                                                iM56533f2 = ud4Var.m56533f(8);
                                            }
                                            i39 = 8;
                                            int i46 = i45 + iM56533f2;
                                            if (i46 == 0 || !ud4Var.m56531d(i46)) {
                                                break;
                                            }
                                            if (i44 == 176) {
                                                int iM56534g = ud4Var.m56534g();
                                                boolean zM56532e = ud4Var.m56532e();
                                                int iM56534g2 = zM56532e ? ud4Var.m56534g() : 0;
                                                int iM56534g3 = ud4Var.m56534g();
                                                int iM56534g4 = -1;
                                                int iM56534g5 = -1;
                                                int i47 = -1;
                                                int iM56533f3 = -1;
                                                int i48 = -1;
                                                int iM56533f4 = -1;
                                                int i49 = 0;
                                                while (true) {
                                                    if (i49 > iM56534g3) {
                                                        yx3Var = new yx3(iM56534g, iM56534g2, iM56534g3 + 1, iM56534g4, iM56534g5, i47, iM56533f3, i48, iM56533f4);
                                                        break;
                                                    }
                                                    iM56534g4 = ud4Var.m56534g();
                                                    iM56534g5 = ud4Var.m56534g();
                                                    boolean z14 = zM56532e;
                                                    int iM56533f5 = ud4Var.m56533f(6);
                                                    if (iM56533f5 != 63) {
                                                        if (iM56533f5 == 0) {
                                                            i12 = iM56533f5;
                                                            iMax = Math.max(0, iM56534g - 30);
                                                        } else {
                                                            i12 = iM56533f5;
                                                            iMax = Math.max(0, (i12 + iM56534g) - 31);
                                                        }
                                                        iM56533f3 = ud4Var.m56533f(iMax);
                                                        if (z14) {
                                                            int iM56533f6 = ud4Var.m56533f(6);
                                                            if (iM56533f6 != 63) {
                                                                if (iM56533f6 == 0) {
                                                                    i13 = iM56533f6;
                                                                    iMax2 = Math.max(0, iM56534g2 - 30);
                                                                } else {
                                                                    i13 = iM56533f6;
                                                                    iMax2 = Math.max(0, (i13 + iM56534g2) - 31);
                                                                }
                                                                iM56533f4 = ud4Var.m56533f(iMax2);
                                                                i48 = i13;
                                                            }
                                                        }
                                                        if (ud4Var.m56532e()) {
                                                            ud4Var.m56529b(10);
                                                        }
                                                        i49++;
                                                        zM56532e = z14;
                                                        i47 = i12;
                                                    }
                                                }
                                            } else {
                                                ud4Var.m56529b(i46 * 8);
                                            }
                                        }
                                    }
                                } else if (i41 > i40) {
                                    i41--;
                                }
                                yx3Var = null;
                                break;
                            }
                            if (yx3Var == null || c24VarM49614f == null) {
                                i14 = 0;
                            } else {
                                i14 = 0;
                                if (yx3Var.f60601a == ((sr3) c24VarM49614f.f45055a.get(0)).f56561b) {
                                    i15 = i36;
                                    i32 = 4;
                                } else {
                                    i32 = 5;
                                }
                            }
                            i15 = i36;
                        } else {
                            i14 = 0;
                            i15 = i36;
                        }
                    } else if (i36 == 0) {
                        zy3 zy3VarM49615g = g54.m49615g(bArr, i37, i37 + iM55250S4, c24VarM49614f);
                        int i50 = zy3VarM49615g.f61358a + 1;
                        int i51 = zy3VarM49615g.f61362e;
                        int i52 = zy3VarM49615g.f61363f;
                        int i53 = zy3VarM49615g.f61364g;
                        i11 = i37;
                        int i54 = zy3VarM49615g.f61365h;
                        int i55 = zy3VarM49615g.f61360c + 8;
                        int i56 = zy3VarM49615g.f61361d + 8;
                        int i57 = zy3VarM49615g.f61368k;
                        int i58 = zy3VarM49615g.f61369l;
                        int i59 = zy3VarM49615g.f61370m;
                        float f11 = zy3VarM49615g.f61366i;
                        int i60 = zy3VarM49615g.f61367j;
                        ut3 ut3Var = zy3VarM49615g.f61359b;
                        if (ut3Var != null) {
                            strM47252c = bs1.m47252c(ut3Var.f58091a, ut3Var.f58092b, ut3Var.f58093c, ut3Var.f58094d, ut3Var.f58095e, ut3Var.f58096f);
                        }
                        i31 = i59;
                        f10 = f11;
                        i33 = i60;
                        i15 = i36;
                        i28 = i56;
                        i29 = i57;
                        i30 = i58;
                        i25 = i53;
                        i26 = i54;
                        i27 = i55;
                        i14 = 0;
                        i23 = i51;
                        i24 = i52;
                        i22 = i50;
                    } else {
                        i11 = i37;
                        i14 = 0;
                        i15 = i36;
                    }
                    i21 = i11 + iM55250S4;
                    rq2Var.m55241J(iM55250S4);
                    i35 = i15 + 1;
                    i17 = i14;
                    iM55249R = i10;
                    i16 = 4;
                } catch (ArrayIndexOutOfBoundsException e12) {
                    e = e12;
                    z12 = z11;
                    if (z12 != z10) {
                        str = "HEVC config";
                    } else {
                        str = "L-HEVC config";
                    }
                    throw C8896dj.m48237b("Error parsing".concat(str), e);
                }
            }
            i34++;
            c24Var2 = c24VarM49614f;
            z13 = z11;
            iM55249R = iM55249R;
            i16 = 4;
        }
        z11 = z13;
        return new C9553v6(i18 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iM55249R + 1, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, f10, i33, strM47252c, c24Var2);
    }
}
