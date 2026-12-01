package p294e1;

import java.util.ArrayList;
import java.util.HashMap;
import p023b1.C1450d;

/* JADX INFO: renamed from: e1.g */
/* JADX INFO: loaded from: classes.dex */
public class C13247g extends C13253m {

    /* JADX INFO: renamed from: H1 */
    public C13245e[] f74592H1;

    /* JADX INFO: renamed from: k1 */
    public int f74594k1 = -1;

    /* JADX INFO: renamed from: l1 */
    public int f74595l1 = -1;

    /* JADX INFO: renamed from: m1 */
    public int f74596m1 = -1;

    /* JADX INFO: renamed from: n1 */
    public int f74597n1 = -1;

    /* JADX INFO: renamed from: o1 */
    public int f74598o1 = -1;

    /* JADX INFO: renamed from: p1 */
    public int f74599p1 = -1;

    /* JADX INFO: renamed from: q1 */
    public float f74600q1 = 0.5f;

    /* JADX INFO: renamed from: r1 */
    public float f74601r1 = 0.5f;

    /* JADX INFO: renamed from: s1 */
    public float f74602s1 = 0.5f;

    /* JADX INFO: renamed from: t1 */
    public float f74603t1 = 0.5f;

    /* JADX INFO: renamed from: u1 */
    public float f74604u1 = 0.5f;

    /* JADX INFO: renamed from: v1 */
    public float f74605v1 = 0.5f;

    /* JADX INFO: renamed from: w1 */
    public int f74606w1 = 0;

    /* JADX INFO: renamed from: x1 */
    public int f74607x1 = 0;

    /* JADX INFO: renamed from: y1 */
    public int f74608y1 = 2;

    /* JADX INFO: renamed from: z1 */
    public int f74609z1 = 2;

    /* JADX INFO: renamed from: A1 */
    public int f74585A1 = 0;

    /* JADX INFO: renamed from: B1 */
    public int f74586B1 = -1;

    /* JADX INFO: renamed from: C1 */
    public int f74587C1 = 0;

    /* JADX INFO: renamed from: D1 */
    public ArrayList<a> f74588D1 = new ArrayList<>();

    /* JADX INFO: renamed from: E1 */
    public C13245e[] f74589E1 = null;

    /* JADX INFO: renamed from: F1 */
    public C13245e[] f74590F1 = null;

    /* JADX INFO: renamed from: G1 */
    public int[] f74591G1 = null;

    /* JADX INFO: renamed from: I1 */
    public int f74593I1 = 0;

    /* JADX INFO: renamed from: e1.g$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public int f74610a;

        /* JADX INFO: renamed from: d */
        public C13244d f74613d;

        /* JADX INFO: renamed from: e */
        public C13244d f74614e;

        /* JADX INFO: renamed from: f */
        public C13244d f74615f;

        /* JADX INFO: renamed from: g */
        public C13244d f74616g;

        /* JADX INFO: renamed from: h */
        public int f74617h;

        /* JADX INFO: renamed from: i */
        public int f74618i;

        /* JADX INFO: renamed from: j */
        public int f74619j;

        /* JADX INFO: renamed from: k */
        public int f74620k;

        /* JADX INFO: renamed from: q */
        public int f74626q;

        /* JADX INFO: renamed from: b */
        public C13245e f74611b = null;

        /* JADX INFO: renamed from: c */
        public int f74612c = 0;

        /* JADX INFO: renamed from: l */
        public int f74621l = 0;

        /* JADX INFO: renamed from: m */
        public int f74622m = 0;

        /* JADX INFO: renamed from: n */
        public int f74623n = 0;

        /* JADX INFO: renamed from: o */
        public int f74624o = 0;

        /* JADX INFO: renamed from: p */
        public int f74625p = 0;

        public a(int i10, C13244d c13244d, C13244d c13244d2, C13244d c13244d3, C13244d c13244d4, int i11) {
            this.f74617h = 0;
            this.f74618i = 0;
            this.f74619j = 0;
            this.f74620k = 0;
            this.f74626q = 0;
            this.f74610a = i10;
            this.f74613d = c13244d;
            this.f74614e = c13244d2;
            this.f74615f = c13244d3;
            this.f74616g = c13244d4;
            this.f74617h = C13247g.this.m71299E1();
            this.f74618i = C13247g.this.m71301G1();
            this.f74619j = C13247g.this.m71300F1();
            this.f74620k = C13247g.this.m71298D1();
            this.f74626q = i11;
        }

        /* JADX INFO: renamed from: b */
        public void m71269b(C13245e c13245e) {
            int i10 = this.f74610a;
            C13247g c13247g = C13247g.this;
            if (i10 == 0) {
                int iM71258q2 = c13247g.m71258q2(c13245e, this.f74626q);
                if (c13245e.m71072C() == C13245e.b.MATCH_CONSTRAINT) {
                    this.f74625p++;
                    iM71258q2 = 0;
                }
                this.f74621l += iM71258q2 + (c13245e.m71114X() != 8 ? C13247g.this.f74606w1 : 0);
                int iM71257p2 = C13247g.this.m71257p2(c13245e, this.f74626q);
                if (this.f74611b == null || this.f74612c < iM71257p2) {
                    this.f74611b = c13245e;
                    this.f74612c = iM71257p2;
                    this.f74622m = iM71257p2;
                }
            } else {
                int iM71258q3 = c13247g.m71258q2(c13245e, this.f74626q);
                int iM71257p3 = C13247g.this.m71257p2(c13245e, this.f74626q);
                if (c13245e.m71110V() == C13245e.b.MATCH_CONSTRAINT) {
                    this.f74625p++;
                    iM71257p3 = 0;
                }
                this.f74622m += iM71257p3 + (c13245e.m71114X() != 8 ? C13247g.this.f74607x1 : 0);
                if (this.f74611b == null || this.f74612c < iM71258q3) {
                    this.f74611b = c13245e;
                    this.f74612c = iM71258q3;
                    this.f74621l = iM71258q3;
                }
            }
            this.f74624o++;
        }

        /* JADX INFO: renamed from: c */
        public void m71270c() {
            this.f74612c = 0;
            this.f74611b = null;
            this.f74621l = 0;
            this.f74622m = 0;
            this.f74623n = 0;
            this.f74624o = 0;
            this.f74625p = 0;
        }

        /* JADX WARN: Code duplicated, block: B:86:0x0144 A[PHI: r3 r11
          0x0144: PHI (r3v43 int) = (r3v41 int), (r3v45 int) binds: [B:91:0x015d, B:85:0x0142] A[DONT_GENERATE, DONT_INLINE]
          0x0144: PHI (r11v55 float) = (r11v53 float), (r11v58 float) binds: [B:91:0x015d, B:85:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: d */
        public void m71271d(boolean z10, int i10, boolean z11) {
            C13245e c13245e;
            int i11;
            char c10;
            int i12 = this.f74624o;
            for (int i13 = 0; i13 < i12 && this.f74623n + i13 < C13247g.this.f74593I1; i13++) {
                C13245e c13245e2 = C13247g.this.f74592H1[this.f74623n + i13];
                if (c13245e2 != null) {
                    c13245e2.m71181x0();
                }
            }
            if (i12 == 0 || this.f74611b == null) {
                return;
            }
            boolean z12 = z11 && i10 == 0;
            int i14 = -1;
            int i15 = -1;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = z10 ? (i12 - 1) - i16 : i16;
                if (this.f74623n + i17 >= C13247g.this.f74593I1) {
                    break;
                }
                C13245e c13245e3 = C13247g.this.f74592H1[this.f74623n + i17];
                if (c13245e3 != null && c13245e3.m71114X() == 0) {
                    if (i14 == -1) {
                        i14 = i16;
                    }
                    i15 = i16;
                }
            }
            int i18 = this.f74610a;
            C13245e c13245e4 = this.f74611b;
            C13245e c13245e5 = null;
            if (i18 != 0) {
                c13245e4.m71105S0(C13247g.this.f74594k1);
                int i19 = this.f74617h;
                if (i10 > 0) {
                    i19 += C13247g.this.f74606w1;
                }
                if (z10) {
                    c13245e4.f74487S.m71046a(this.f74615f, i19);
                    if (z11) {
                        c13245e4.f74483Q.m71046a(this.f74613d, this.f74619j);
                    }
                    if (i10 > 0) {
                        this.f74615f.f74434d.f74483Q.m71046a(c13245e4.f74487S, 0);
                    }
                } else {
                    c13245e4.f74483Q.m71046a(this.f74613d, i19);
                    if (z11) {
                        c13245e4.f74487S.m71046a(this.f74615f, this.f74619j);
                    }
                    if (i10 > 0) {
                        this.f74613d.f74434d.f74487S.m71046a(c13245e4.f74483Q, 0);
                    }
                }
                for (int i20 = 0; i20 < i12 && this.f74623n + i20 < C13247g.this.f74593I1; i20++) {
                    C13245e c13245e6 = C13247g.this.f74592H1[this.f74623n + i20];
                    if (c13245e6 != null) {
                        if (i20 == 0) {
                            c13245e6.m71148l(c13245e6.f74485R, this.f74614e, this.f74618i);
                            int i21 = C13247g.this.f74595l1;
                            float f10 = C13247g.this.f74601r1;
                            if (this.f74623n == 0 && C13247g.this.f74597n1 != -1) {
                                i21 = C13247g.this.f74597n1;
                                f10 = C13247g.this.f74603t1;
                            } else if (z11 && C13247g.this.f74599p1 != -1) {
                                i21 = C13247g.this.f74599p1;
                                f10 = C13247g.this.f74605v1;
                            }
                            c13245e6.m71144j1(i21);
                            c13245e6.m71141i1(f10);
                        }
                        if (i20 == i12 - 1) {
                            c13245e6.m71148l(c13245e6.f74489T, this.f74616g, this.f74620k);
                        }
                        if (c13245e5 != null) {
                            c13245e6.f74485R.m71046a(c13245e5.f74489T, C13247g.this.f74607x1);
                            if (i20 == i14) {
                                c13245e6.f74485R.m71066u(this.f74618i);
                            }
                            c13245e5.f74489T.m71046a(c13245e6.f74485R, 0);
                            if (i20 == i15 + 1) {
                                c13245e5.f74489T.m71066u(this.f74620k);
                            }
                        }
                        if (c13245e6 != c13245e4) {
                            C13247g c13247g = C13247g.this;
                            if (z10) {
                                int i22 = c13247g.f74608y1;
                                if (i22 == 0) {
                                    c13245e6.f74487S.m71046a(c13245e4.f74487S, 0);
                                } else if (i22 == 1) {
                                    c13245e6.f74483Q.m71046a(c13245e4.f74483Q, 0);
                                } else if (i22 == 2) {
                                    c13245e6.f74483Q.m71046a(c13245e4.f74483Q, 0);
                                    c13245e6.f74487S.m71046a(c13245e4.f74487S, 0);
                                }
                            } else {
                                int i23 = c13247g.f74608y1;
                                if (i23 == 0) {
                                    c13245e6.f74483Q.m71046a(c13245e4.f74483Q, 0);
                                } else if (i23 == 1) {
                                    c13245e6.f74487S.m71046a(c13245e4.f74487S, 0);
                                } else if (i23 == 2) {
                                    C13244d c13244d = c13245e6.f74483Q;
                                    if (z12) {
                                        c13244d.m71046a(this.f74613d, this.f74617h);
                                        c13245e6.f74487S.m71046a(this.f74615f, this.f74619j);
                                    } else {
                                        c13244d.m71046a(c13245e4.f74483Q, 0);
                                        c13245e6.f74487S.m71046a(c13245e4.f74487S, 0);
                                    }
                                }
                            }
                        }
                        c13245e5 = c13245e6;
                    }
                }
                return;
            }
            c13245e4.m71144j1(C13247g.this.f74595l1);
            int i24 = this.f74618i;
            if (i10 > 0) {
                i24 += C13247g.this.f74607x1;
            }
            c13245e4.f74485R.m71046a(this.f74614e, i24);
            if (z11) {
                c13245e4.f74489T.m71046a(this.f74616g, this.f74620k);
            }
            if (i10 > 0) {
                this.f74614e.f74434d.f74489T.m71046a(c13245e4.f74485R, 0);
            }
            char c11 = 3;
            if (C13247g.this.f74609z1 != 3 || c13245e4.m71122b0()) {
                c13245e = c13245e4;
                break;
            }
            int i25 = 0;
            while (true) {
                if (i25 < i12) {
                    int i26 = z10 ? (i12 - 1) - i25 : i25;
                    if (this.f74623n + i26 < C13247g.this.f74593I1) {
                        c13245e = C13247g.this.f74592H1[this.f74623n + i26];
                        if (c13245e.m71122b0()) {
                            break;
                        } else {
                            i25++;
                        }
                    }
                }
                c13245e = c13245e4;
                break;
            }
            int i27 = 0;
            while (i27 < i12) {
                int i28 = z10 ? (i12 - 1) - i27 : i27;
                if (this.f74623n + i28 >= C13247g.this.f74593I1) {
                    return;
                }
                C13245e c13245e7 = C13247g.this.f74592H1[this.f74623n + i28];
                if (c13245e7 == null) {
                    c13245e7 = c13245e5;
                    c10 = c11;
                } else {
                    if (i27 == 0) {
                        i11 = 1;
                        c13245e7.m71148l(c13245e7.f74483Q, this.f74613d, this.f74617h);
                    } else {
                        i11 = 1;
                    }
                    if (i28 == 0) {
                        int i29 = C13247g.this.f74594k1;
                        float f11 = C13247g.this.f74600q1;
                        if (z10) {
                            f11 = 1.0f - f11;
                        }
                        if (this.f74623n == 0 && C13247g.this.f74596m1 != -1) {
                            i29 = C13247g.this.f74596m1;
                            f11 = C13247g.this.f74602s1;
                            if (z10) {
                                f11 = 1.0f - f11;
                            }
                        } else if (z11 && C13247g.this.f74598o1 != -1) {
                            i29 = C13247g.this.f74598o1;
                            f11 = C13247g.this.f74604u1;
                            if (z10) {
                                f11 = 1.0f - f11;
                            }
                        }
                        c13245e7.m71105S0(i29);
                        c13245e7.m71103R0(f11);
                    }
                    if (i27 == i12 - 1) {
                        c13245e7.m71148l(c13245e7.f74487S, this.f74615f, this.f74619j);
                    }
                    if (c13245e5 != null) {
                        c13245e7.f74483Q.m71046a(c13245e5.f74487S, C13247g.this.f74606w1);
                        if (i27 == i14) {
                            c13245e7.f74483Q.m71066u(this.f74617h);
                        }
                        c13245e5.f74487S.m71046a(c13245e7.f74483Q, 0);
                        if (i27 == i15 + 1) {
                            c13245e5.f74487S.m71066u(this.f74619j);
                        }
                    }
                    if (c13245e7 != c13245e4) {
                        c10 = 3;
                        if (C13247g.this.f74609z1 == 3 && c13245e.m71122b0() && c13245e7 != c13245e && c13245e7.m71122b0()) {
                            c13245e7.f74491U.m71046a(c13245e.f74491U, 0);
                        } else {
                            int i30 = C13247g.this.f74609z1;
                            if (i30 == 0) {
                                c13245e7.f74485R.m71046a(c13245e4.f74485R, 0);
                            } else if (i30 != i11) {
                                C13244d c13244d2 = c13245e7.f74485R;
                                if (z12) {
                                    c13244d2.m71046a(this.f74614e, this.f74618i);
                                    c13245e7.f74489T.m71046a(this.f74616g, this.f74620k);
                                } else {
                                    c13244d2.m71046a(c13245e4.f74485R, 0);
                                    c13245e7.f74489T.m71046a(c13245e4.f74489T, 0);
                                }
                            } else {
                                c13245e7.f74489T.m71046a(c13245e4.f74489T, 0);
                            }
                        }
                    } else {
                        c10 = 3;
                    }
                }
                i27++;
                c11 = c10;
                c13245e5 = c13245e7;
            }
        }

        /* JADX INFO: renamed from: e */
        public int m71272e() {
            int i10 = this.f74610a;
            int i11 = this.f74622m;
            return i10 == 1 ? i11 - C13247g.this.f74607x1 : i11;
        }

        /* JADX INFO: renamed from: f */
        public int m71273f() {
            int i10 = this.f74610a;
            int i11 = this.f74621l;
            return i10 == 0 ? i11 - C13247g.this.f74606w1 : i11;
        }

        /* JADX INFO: renamed from: g */
        public void m71274g(int i10) {
            int i11 = this.f74625p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f74624o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12 && this.f74623n + i14 < C13247g.this.f74593I1; i14++) {
                C13245e c13245e = C13247g.this.f74592H1[this.f74623n + i14];
                if (this.f74610a == 0) {
                    if (c13245e != null && c13245e.m71072C() == C13245e.b.MATCH_CONSTRAINT && c13245e.f74541w == 0) {
                        C13247g.this.m71302I1(c13245e, C13245e.b.FIXED, i13, c13245e.m71110V(), c13245e.m71184z());
                    }
                } else if (c13245e != null && c13245e.m71110V() == C13245e.b.MATCH_CONSTRAINT && c13245e.f74543x == 0) {
                    int i15 = i13;
                    C13247g.this.m71302I1(c13245e, c13245e.m71072C(), c13245e.m71116Y(), C13245e.b.FIXED, i15);
                    i13 = i15;
                }
            }
            m71275h();
        }

        /* JADX INFO: renamed from: h */
        public final void m71275h() {
            this.f74621l = 0;
            this.f74622m = 0;
            this.f74611b = null;
            this.f74612c = 0;
            int i10 = this.f74624o;
            for (int i11 = 0; i11 < i10 && this.f74623n + i11 < C13247g.this.f74593I1; i11++) {
                C13245e c13245e = C13247g.this.f74592H1[this.f74623n + i11];
                if (this.f74610a == 0) {
                    int iM71116Y = c13245e.m71116Y();
                    int i12 = C13247g.this.f74606w1;
                    if (c13245e.m71114X() == 8) {
                        i12 = 0;
                    }
                    this.f74621l += iM71116Y + i12;
                    int iM71257p2 = C13247g.this.m71257p2(c13245e, this.f74626q);
                    if (this.f74611b == null || this.f74612c < iM71257p2) {
                        this.f74611b = c13245e;
                        this.f74612c = iM71257p2;
                        this.f74622m = iM71257p2;
                    }
                } else {
                    int iM71258q2 = C13247g.this.m71258q2(c13245e, this.f74626q);
                    int iM71257p3 = C13247g.this.m71257p2(c13245e, this.f74626q);
                    int i13 = C13247g.this.f74607x1;
                    if (c13245e.m71114X() == 8) {
                        i13 = 0;
                    }
                    this.f74622m += iM71257p3 + i13;
                    if (this.f74611b == null || this.f74612c < iM71258q2) {
                        this.f74611b = c13245e;
                        this.f74612c = iM71258q2;
                        this.f74621l = iM71258q2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public void m71276i(int i10) {
            this.f74623n = i10;
        }

        /* JADX INFO: renamed from: j */
        public void m71277j(int i10, C13244d c13244d, C13244d c13244d2, C13244d c13244d3, C13244d c13244d4, int i11, int i12, int i13, int i14, int i15) {
            this.f74610a = i10;
            this.f74613d = c13244d;
            this.f74614e = c13244d2;
            this.f74615f = c13244d3;
            this.f74616g = c13244d4;
            this.f74617h = i11;
            this.f74618i = i12;
            this.f74619j = i13;
            this.f74620k = i14;
            this.f74626q = i15;
        }
    }

    /* JADX INFO: renamed from: A2 */
    public void m71241A2(float f10) {
        this.f74600q1 = f10;
    }

    /* JADX INFO: renamed from: B2 */
    public void m71242B2(int i10) {
        this.f74606w1 = i10;
    }

    /* JADX INFO: renamed from: C2 */
    public void m71243C2(int i10) {
        this.f74594k1 = i10;
    }

    /* JADX INFO: renamed from: D2 */
    public void m71244D2(float f10) {
        this.f74604u1 = f10;
    }

    /* JADX INFO: renamed from: E2 */
    public void m71245E2(int i10) {
        this.f74598o1 = i10;
    }

    /* JADX INFO: renamed from: F2 */
    public void m71246F2(float f10) {
        this.f74605v1 = f10;
    }

    /* JADX INFO: renamed from: G2 */
    public void m71247G2(int i10) {
        this.f74599p1 = i10;
    }

    @Override // p294e1.C13253m
    /* JADX INFO: renamed from: H1 */
    public void mo71248H1(int i10, int i11, int i12, int i13) {
        int i14;
        if (this.f74638W0 > 0 && !m71303J1()) {
            m71306M1(0, 0);
            m71305L1(false);
            return;
        }
        int iM71299E1 = m71299E1();
        int iM71300F1 = m71300F1();
        int iM71301G1 = m71301G1();
        int iM71298D1 = m71298D1();
        int[] iArr = new int[2];
        int i15 = (i11 - iM71299E1) - iM71300F1;
        int i16 = this.f74587C1;
        if (i16 == 1) {
            i15 = (i13 - iM71301G1) - iM71298D1;
        }
        int i17 = i15;
        int i18 = this.f74594k1;
        if (i16 == 0) {
            if (i18 == -1) {
                this.f74594k1 = 0;
            }
            if (this.f74595l1 == -1) {
                this.f74595l1 = 0;
            }
        } else {
            if (i18 == -1) {
                this.f74594k1 = 0;
            }
            if (this.f74595l1 == -1) {
                this.f74595l1 = 0;
            }
        }
        C13245e[] c13245eArr = this.f74637V0;
        int i19 = 0;
        int i20 = 0;
        while (true) {
            i14 = this.f74638W0;
            if (i19 >= i14) {
                break;
            }
            if (this.f74637V0[i19].m71114X() == 8) {
                i20++;
            }
            i19++;
        }
        if (i20 > 0) {
            c13245eArr = new C13245e[i14 - i20];
            int i21 = 0;
            i14 = 0;
            while (i21 < this.f74638W0) {
                C13245e c13245e = this.f74637V0[i21];
                C13245e[] c13245eArr2 = c13245eArr;
                if (c13245e.m71114X() != 8) {
                    c13245eArr2[i14] = c13245e;
                    i14++;
                }
                i21++;
                c13245eArr = c13245eArr2;
            }
        }
        int i22 = i14;
        this.f74592H1 = c13245eArr;
        this.f74593I1 = i22;
        int i23 = this.f74585A1;
        if (i23 == 0) {
            m71262u2(c13245eArr, i22, this.f74587C1, i17, iArr);
        } else if (i23 == 1) {
            m71260s2(c13245eArr, i22, this.f74587C1, i17, iArr);
        } else if (i23 == 2) {
            m71259r2(c13245eArr, i22, this.f74587C1, i17, iArr);
        } else if (i23 == 3) {
            m71261t2(c13245eArr, i22, this.f74587C1, i17, iArr);
        }
        int iMin = iArr[0] + iM71299E1 + iM71300F1;
        int iMin2 = iArr[1] + iM71301G1 + iM71298D1;
        if (i10 == 1073741824) {
            iMin = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i11);
        } else if (i10 != 0) {
            iMin = 0;
        }
        if (i12 == 1073741824) {
            iMin2 = i13;
        } else if (i12 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i13);
        } else if (i12 != 0) {
            iMin2 = 0;
        }
        m71306M1(iMin, iMin2);
        m71160p1(iMin);
        m71101Q0(iMin2);
        m71305L1(this.f74638W0 > 0);
    }

    /* JADX INFO: renamed from: H2 */
    public void m71249H2(int i10) {
        this.f74586B1 = i10;
    }

    /* JADX INFO: renamed from: I2 */
    public void m71250I2(int i10) {
        this.f74587C1 = i10;
    }

    /* JADX INFO: renamed from: J2 */
    public void m71251J2(int i10) {
        this.f74609z1 = i10;
    }

    /* JADX INFO: renamed from: K2 */
    public void m71252K2(float f10) {
        this.f74601r1 = f10;
    }

    /* JADX INFO: renamed from: L2 */
    public void m71253L2(int i10) {
        this.f74607x1 = i10;
    }

    /* JADX INFO: renamed from: M2 */
    public void m71254M2(int i10) {
        this.f74595l1 = i10;
    }

    /* JADX INFO: renamed from: N2 */
    public void m71255N2(int i10) {
        this.f74585A1 = i10;
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: g */
    public void mo71034g(C1450d c1450d, boolean z10) {
        super.mo71034g(c1450d, z10);
        boolean z11 = m71092M() != null && ((C13246f) m71092M()).m71209V1();
        int i10 = this.f74585A1;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = this.f74588D1.size();
                int i11 = 0;
                while (i11 < size) {
                    this.f74588D1.get(i11).m71271d(z11, i11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2) {
                m71256o2(z11);
            } else if (i10 == 3) {
                int size2 = this.f74588D1.size();
                int i12 = 0;
                while (i12 < size2) {
                    this.f74588D1.get(i12).m71271d(z11, i12, i12 == size2 + (-1));
                    i12++;
                }
            }
        } else if (this.f74588D1.size() > 0) {
            this.f74588D1.get(0).m71271d(z11, 0, true);
        }
        m71305L1(false);
    }

    @Override // p294e1.C13250j, p294e1.C13245e
    /* JADX INFO: renamed from: n */
    public void mo71036n(C13245e c13245e, HashMap<C13245e, C13245e> map) {
        super.mo71036n(c13245e, map);
        C13247g c13247g = (C13247g) c13245e;
        this.f74594k1 = c13247g.f74594k1;
        this.f74595l1 = c13247g.f74595l1;
        this.f74596m1 = c13247g.f74596m1;
        this.f74597n1 = c13247g.f74597n1;
        this.f74598o1 = c13247g.f74598o1;
        this.f74599p1 = c13247g.f74599p1;
        this.f74600q1 = c13247g.f74600q1;
        this.f74601r1 = c13247g.f74601r1;
        this.f74602s1 = c13247g.f74602s1;
        this.f74603t1 = c13247g.f74603t1;
        this.f74604u1 = c13247g.f74604u1;
        this.f74605v1 = c13247g.f74605v1;
        this.f74606w1 = c13247g.f74606w1;
        this.f74607x1 = c13247g.f74607x1;
        this.f74608y1 = c13247g.f74608y1;
        this.f74609z1 = c13247g.f74609z1;
        this.f74585A1 = c13247g.f74585A1;
        this.f74586B1 = c13247g.f74586B1;
        this.f74587C1 = c13247g.f74587C1;
    }

    /* JADX INFO: renamed from: o2 */
    public final void m71256o2(boolean z10) {
        C13245e c13245e;
        float f10;
        int i10;
        if (this.f74591G1 == null || this.f74590F1 == null || this.f74589E1 == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f74593I1; i11++) {
            this.f74592H1[i11].m71181x0();
        }
        int[] iArr = this.f74591G1;
        int i12 = iArr[0];
        int i13 = iArr[1];
        float f11 = this.f74600q1;
        C13245e c13245e2 = null;
        int i14 = 0;
        while (i14 < i12) {
            if (z10) {
                i10 = (i12 - i14) - 1;
                f10 = 1.0f - this.f74600q1;
            } else {
                f10 = f11;
                i10 = i14;
            }
            C13245e c13245e3 = this.f74590F1[i10];
            if (c13245e3 != null && c13245e3.m71114X() != 8) {
                if (i14 == 0) {
                    c13245e3.m71148l(c13245e3.f74483Q, this.f74483Q, m71299E1());
                    c13245e3.m71105S0(this.f74594k1);
                    c13245e3.m71103R0(f10);
                }
                if (i14 == i12 - 1) {
                    c13245e3.m71148l(c13245e3.f74487S, this.f74487S, m71300F1());
                }
                if (i14 > 0 && c13245e2 != null) {
                    c13245e3.m71148l(c13245e3.f74483Q, c13245e2.f74487S, this.f74606w1);
                    c13245e2.m71148l(c13245e2.f74487S, c13245e3.f74483Q, 0);
                }
                c13245e2 = c13245e3;
            }
            i14++;
            f11 = f10;
        }
        for (int i15 = 0; i15 < i13; i15++) {
            C13245e c13245e4 = this.f74589E1[i15];
            if (c13245e4 != null && c13245e4.m71114X() != 8) {
                if (i15 == 0) {
                    c13245e4.m71148l(c13245e4.f74485R, this.f74485R, m71301G1());
                    c13245e4.m71144j1(this.f74595l1);
                    c13245e4.m71141i1(this.f74601r1);
                }
                if (i15 == i13 - 1) {
                    c13245e4.m71148l(c13245e4.f74489T, this.f74489T, m71298D1());
                }
                if (i15 > 0 && c13245e2 != null) {
                    c13245e4.m71148l(c13245e4.f74485R, c13245e2.f74489T, this.f74607x1);
                    c13245e2.m71148l(c13245e2.f74489T, c13245e4.f74485R, 0);
                }
                c13245e2 = c13245e4;
            }
        }
        for (int i16 = 0; i16 < i12; i16++) {
            for (int i17 = 0; i17 < i13; i17++) {
                int i18 = (i17 * i12) + i16;
                if (this.f74587C1 == 1) {
                    i18 = (i16 * i13) + i17;
                }
                C13245e[] c13245eArr = this.f74592H1;
                if (i18 < c13245eArr.length && (c13245e = c13245eArr[i18]) != null && c13245e.m71114X() != 8) {
                    C13245e c13245e5 = this.f74590F1[i16];
                    C13245e c13245e6 = this.f74589E1[i17];
                    if (c13245e != c13245e5) {
                        c13245e.m71148l(c13245e.f74483Q, c13245e5.f74483Q, 0);
                        c13245e.m71148l(c13245e.f74487S, c13245e5.f74487S, 0);
                    }
                    if (c13245e != c13245e6) {
                        c13245e.m71148l(c13245e.f74485R, c13245e6.f74485R, 0);
                        c13245e.m71148l(c13245e.f74489T, c13245e6.f74489T, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: p2 */
    public final int m71257p2(C13245e c13245e, int i10) {
        C13245e c13245e2;
        if (c13245e == null) {
            return 0;
        }
        if (c13245e.m71110V() == C13245e.b.MATCH_CONSTRAINT) {
            int i11 = c13245e.f74543x;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (c13245e.f74459E * i10);
                if (i12 != c13245e.m71184z()) {
                    c13245e.m71128d1(true);
                    m71302I1(c13245e, c13245e.m71072C(), c13245e.m71116Y(), C13245e.b.FIXED, i12);
                }
                return i12;
            }
            c13245e2 = c13245e;
            if (i11 == 1) {
                return c13245e2.m71184z();
            }
            if (i11 == 3) {
                return (int) ((c13245e2.m71116Y() * c13245e2.f74508f0) + 0.5f);
            }
        } else {
            c13245e2 = c13245e;
        }
        return c13245e2.m71184z();
    }

    /* JADX INFO: renamed from: q2 */
    public final int m71258q2(C13245e c13245e, int i10) {
        C13245e c13245e2;
        if (c13245e == null) {
            return 0;
        }
        if (c13245e.m71072C() == C13245e.b.MATCH_CONSTRAINT) {
            int i11 = c13245e.f74541w;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (c13245e.f74453B * i10);
                if (i12 != c13245e.m71116Y()) {
                    c13245e.m71128d1(true);
                    m71302I1(c13245e, C13245e.b.FIXED, i12, c13245e.m71110V(), c13245e.m71184z());
                }
                return i12;
            }
            c13245e2 = c13245e;
            if (i11 == 1) {
                return c13245e2.m71116Y();
            }
            if (i11 == 3) {
                return (int) ((c13245e2.m71184z() * c13245e2.f74508f0) + 0.5f);
            }
        } else {
            c13245e2 = c13245e;
        }
        return c13245e2.m71116Y();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x010d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0057 A[ADDED_TO_REGION, EDGE_INSN: B:117:0x0057->B:40:0x0057 BREAK  A[LOOP:1: B:42:0x005a->B:122:0x005a], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0057 A[ADDED_TO_REGION, EDGE_INSN: B:120:0x0057->B:40:0x0057 BREAK  A[LOOP:1: B:42:0x005a->B:122:0x005a], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x00d1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x005e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0068  */
    /* JADX WARN: Code duplicated, block: B:48:0x0076  */
    /* JADX WARN: Code duplicated, block: B:52:0x007e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0086  */
    /* JADX WARN: Code duplicated, block: B:59:0x008e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0095  */
    /* JADX WARN: Code duplicated, block: B:64:0x0098  */
    /* JADX WARN: Code duplicated, block: B:66:0x009d  */
    /* JADX WARN: Code duplicated, block: B:70:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:87:0x00db  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:95:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x00fa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x010b -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x010d -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x0113 -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x0115 -> B:40:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:97:0x00f8
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: r2 */
    public final void m71259r2(p294e1.C13245e[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p294e1.C13247g.m71259r2(e1.e[], int, int, int, int[]):void");
    }

    /* JADX INFO: renamed from: s2 */
    public final void m71260s2(C13245e[] c13245eArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        C13247g c13247g;
        int i14;
        C13244d c13244d;
        int i15;
        C13247g c13247g2 = this;
        if (i10 == 0) {
            return;
        }
        c13247g2.f74588D1.clear();
        int i16 = i12;
        a aVar = c13247g2.new a(i11, c13247g2.f74483Q, c13247g2.f74485R, c13247g2.f74487S, c13247g2.f74489T, i16);
        c13247g2.f74588D1.add(aVar);
        if (i11 == 0) {
            i13 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i18 < i10) {
                C13245e c13245e = c13245eArr[i18];
                int iM71258q2 = c13247g2.m71258q2(c13245e, i16);
                if (c13245e.m71072C() == C13245e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i19 = i13;
                boolean z10 = (i17 == i16 || (c13247g2.f74606w1 + i17) + iM71258q2 > i16) && aVar.f74611b != null;
                if (!z10 && i18 > 0 && (i15 = c13247g2.f74586B1) > 0 && i18 % i15 == 0) {
                    z10 = true;
                }
                if (z10) {
                    aVar = c13247g2.new a(i11, c13247g2.f74483Q, c13247g2.f74485R, c13247g2.f74487S, c13247g2.f74489T, i16);
                    aVar.m71276i(i18);
                    c13247g2.f74588D1.add(aVar);
                } else {
                    if (i18 > 0) {
                        i17 += c13247g2.f74606w1 + iM71258q2;
                    }
                    aVar.m71269b(c13245e);
                    i18++;
                    i13 = i19;
                }
                i17 = iM71258q2;
                aVar.m71269b(c13245e);
                i18++;
                i13 = i19;
            }
        } else {
            i13 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i21 < i10) {
                C13245e c13245e2 = c13245eArr[i21];
                int iM71257p2 = c13247g2.m71257p2(c13245e2, i16);
                if (c13245e2.m71110V() == C13245e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i22 = i13;
                boolean z11 = (i20 == i16 || (c13247g2.f74607x1 + i20) + iM71257p2 > i16) && aVar.f74611b != null;
                if (!z11 && i21 > 0 && (i14 = c13247g2.f74586B1) > 0 && i21 % i14 == 0) {
                    z11 = true;
                }
                if (z11) {
                    aVar = c13247g2.new a(i11, c13247g2.f74483Q, c13247g2.f74485R, c13247g2.f74487S, c13247g2.f74489T, i16);
                    c13247g = c13247g2;
                    aVar.m71276i(i21);
                    c13247g.f74588D1.add(aVar);
                } else {
                    c13247g = c13247g2;
                    if (i21 > 0) {
                        i20 += c13247g.f74607x1 + iM71257p2;
                    }
                    aVar.m71269b(c13245e2);
                    i21++;
                    i16 = i12;
                    i13 = i22;
                    c13247g2 = c13247g;
                }
                i20 = iM71257p2;
                aVar.m71269b(c13245e2);
                i21++;
                i16 = i12;
                i13 = i22;
                c13247g2 = c13247g;
            }
        }
        C13247g c13247g3 = c13247g2;
        int size = c13247g3.f74588D1.size();
        C13244d c13244d2 = c13247g3.f74483Q;
        C13244d c13244d3 = c13247g3.f74485R;
        C13244d c13244d4 = c13247g3.f74487S;
        C13244d c13244d5 = c13247g3.f74489T;
        int iM71299E1 = c13247g3.m71299E1();
        int iM71301G1 = c13247g3.m71301G1();
        int iM71300F1 = c13247g3.m71300F1();
        int iM71298D1 = c13247g3.m71298D1();
        C13245e.b bVarM71072C = c13247g3.m71072C();
        C13245e.b bVar = C13245e.b.WRAP_CONTENT;
        boolean z12 = bVarM71072C == bVar || c13247g3.m71110V() == bVar;
        if (i13 > 0 && z12) {
            for (int i23 = 0; i23 < size; i23++) {
                a aVar2 = c13247g3.f74588D1.get(i23);
                if (i11 == 0) {
                    aVar2.m71274g(i12 - aVar2.m71273f());
                } else {
                    aVar2.m71274g(i12 - aVar2.m71272e());
                }
            }
        }
        C13244d c13244d6 = c13244d2;
        int iM71298D2 = iM71298D1;
        int i24 = 0;
        int iM71300F2 = iM71300F1;
        int i25 = iM71301G1;
        int i26 = iM71299E1;
        C13244d c13244d7 = c13244d5;
        C13244d c13244d8 = c13244d4;
        C13244d c13244d9 = c13244d3;
        int i27 = 0;
        for (int i28 = 0; i28 < size; i28++) {
            a aVar3 = c13247g3.f74588D1.get(i28);
            if (i11 == 0) {
                if (i28 < size - 1) {
                    c13244d7 = c13247g3.f74588D1.get(i28 + 1).f74611b.f74485R;
                    iM71298D2 = 0;
                } else {
                    c13244d7 = c13247g3.f74489T;
                    iM71298D2 = c13247g3.m71298D1();
                }
                C13244d c13244d10 = aVar3.f74611b.f74489T;
                int i29 = i27;
                aVar3.m71277j(i11, c13244d6, c13244d9, c13244d8, c13244d7, i26, i25, iM71300F2, iM71298D2, i12);
                int iMax = Math.max(i24, aVar3.m71273f());
                int iM71272e = aVar3.m71272e() + i29;
                if (i28 > 0) {
                    iM71272e += c13247g3.f74607x1;
                }
                i27 = iM71272e;
                i24 = iMax;
                c13244d9 = c13244d10;
                i25 = 0;
            } else {
                int i30 = i24;
                int i31 = i27;
                if (i28 < size - 1) {
                    c13244d = c13247g3.f74588D1.get(i28 + 1).f74611b.f74483Q;
                    iM71300F2 = 0;
                } else {
                    c13244d = c13247g3.f74487S;
                    iM71300F2 = c13247g3.m71300F1();
                }
                c13244d8 = c13244d;
                C13244d c13244d11 = aVar3.f74611b.f74487S;
                aVar3.m71277j(i11, c13244d6, c13244d9, c13244d8, c13244d7, i26, i25, iM71300F2, iM71298D2, i12);
                int iM71273f = aVar3.m71273f() + i30;
                int iMax2 = Math.max(i31, aVar3.m71272e());
                if (i28 > 0) {
                    iM71273f += c13247g3.f74606w1;
                }
                int i32 = iM71273f;
                i27 = iMax2;
                i24 = i32;
                i26 = 0;
                c13244d6 = c13244d11;
            }
        }
        iArr[0] = i24;
        iArr[1] = i27;
    }

    /* JADX INFO: renamed from: t2 */
    public final void m71261t2(C13245e[] c13245eArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        C13247g c13247g;
        int i14;
        C13244d c13244d;
        int i15;
        C13247g c13247g2 = this;
        if (i10 == 0) {
            return;
        }
        c13247g2.f74588D1.clear();
        int i16 = i12;
        a aVar = c13247g2.new a(i11, c13247g2.f74483Q, c13247g2.f74485R, c13247g2.f74487S, c13247g2.f74489T, i16);
        c13247g2.f74588D1.add(aVar);
        boolean z10 = true;
        if (i11 == 0) {
            int i17 = 0;
            i13 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i19 < i10) {
                i17++;
                C13245e c13245e = c13245eArr[i19];
                int iM71258q2 = c13247g2.m71258q2(c13245e, i16);
                if (c13245e.m71072C() == C13245e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i20 = i13;
                boolean z11 = (i18 == i16 || (c13247g2.f74606w1 + i18) + iM71258q2 > i16) && aVar.f74611b != null;
                if (!z11 && i19 > 0 && (i15 = c13247g2.f74586B1) > 0 && i17 > i15) {
                    z11 = true;
                }
                if (z11) {
                    aVar = c13247g2.new a(i11, c13247g2.f74483Q, c13247g2.f74485R, c13247g2.f74487S, c13247g2.f74489T, i16);
                    aVar.m71276i(i19);
                    c13247g2.f74588D1.add(aVar);
                    i17 = 1;
                } else {
                    if (i19 > 0) {
                        i18 += c13247g2.f74606w1 + iM71258q2;
                    }
                    aVar.m71269b(c13245e);
                    i19++;
                    i13 = i20;
                }
                i18 = iM71258q2;
                aVar.m71269b(c13245e);
                i19++;
                i13 = i20;
            }
        } else {
            int i21 = 0;
            i13 = 0;
            int i22 = 0;
            int i23 = 0;
            while (i23 < i10) {
                i21++;
                C13245e c13245e2 = c13245eArr[i23];
                int iM71257p2 = c13247g2.m71257p2(c13245e2, i16);
                if (c13245e2.m71110V() == C13245e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i24 = i13;
                boolean z12 = (i22 == i16 || (c13247g2.f74607x1 + i22) + iM71257p2 > i16) && aVar.f74611b != null;
                if (!z12 && i23 > 0 && (i14 = c13247g2.f74586B1) > 0 && i21 > i14) {
                    z12 = true;
                }
                if (z12) {
                    aVar = c13247g2.new a(i11, c13247g2.f74483Q, c13247g2.f74485R, c13247g2.f74487S, c13247g2.f74489T, i16);
                    c13247g = c13247g2;
                    aVar.m71276i(i23);
                    c13247g.f74588D1.add(aVar);
                    i21 = 1;
                } else {
                    c13247g = c13247g2;
                    if (i23 > 0) {
                        i22 += c13247g.f74607x1 + iM71257p2;
                    }
                    aVar.m71269b(c13245e2);
                    i23++;
                    i16 = i12;
                    i13 = i24;
                    c13247g2 = c13247g;
                }
                i22 = iM71257p2;
                aVar.m71269b(c13245e2);
                i23++;
                i16 = i12;
                i13 = i24;
                c13247g2 = c13247g;
            }
        }
        C13247g c13247g3 = c13247g2;
        int size = c13247g3.f74588D1.size();
        C13244d c13244d2 = c13247g3.f74483Q;
        C13244d c13244d3 = c13247g3.f74485R;
        C13244d c13244d4 = c13247g3.f74487S;
        C13244d c13244d5 = c13247g3.f74489T;
        int iM71299E1 = c13247g3.m71299E1();
        int iM71301G1 = c13247g3.m71301G1();
        int iM71300F1 = c13247g3.m71300F1();
        int iM71298D1 = c13247g3.m71298D1();
        C13245e.b bVarM71072C = c13247g3.m71072C();
        C13245e.b bVar = C13245e.b.WRAP_CONTENT;
        boolean z13 = bVarM71072C == bVar || c13247g3.m71110V() == bVar;
        if (i13 > 0 && z13) {
            for (int i25 = 0; i25 < size; i25++) {
                a aVar2 = c13247g3.f74588D1.get(i25);
                if (i11 == 0) {
                    aVar2.m71274g(i12 - aVar2.m71273f());
                } else {
                    aVar2.m71274g(i12 - aVar2.m71272e());
                }
            }
        }
        C13244d c13244d6 = c13244d3;
        int iM71298D2 = iM71298D1;
        int i26 = 0;
        int i27 = 0;
        int iM71300F2 = iM71300F1;
        int i28 = iM71301G1;
        int i29 = iM71299E1;
        C13244d c13244d7 = c13244d5;
        C13244d c13244d8 = c13244d4;
        C13244d c13244d9 = c13244d2;
        int i30 = 0;
        while (i27 < size) {
            a aVar3 = c13247g3.f74588D1.get(i27);
            if (i11 == 0) {
                if (i27 < size - 1) {
                    c13244d7 = c13247g3.f74588D1.get(i27 + 1).f74611b.f74485R;
                    iM71298D2 = 0;
                } else {
                    c13244d7 = c13247g3.f74489T;
                    iM71298D2 = c13247g3.m71298D1();
                }
                C13244d c13244d10 = aVar3.f74611b.f74489T;
                int i31 = i26;
                aVar3.m71277j(i11, c13244d9, c13244d6, c13244d8, c13244d7, i29, i28, iM71300F2, iM71298D2, i12);
                int iMax = Math.max(i30, aVar3.m71273f());
                int iM71272e = aVar3.m71272e() + i31;
                if (i27 > 0) {
                    iM71272e += c13247g3.f74607x1;
                }
                i26 = iM71272e;
                i30 = iMax;
                c13244d6 = c13244d10;
                i28 = 0;
            } else {
                int i32 = i26;
                int i33 = i30;
                if (i27 < size - 1) {
                    c13244d = c13247g3.f74588D1.get(i27 + 1).f74611b.f74483Q;
                    iM71300F2 = 0;
                } else {
                    c13244d = c13247g3.f74487S;
                    iM71300F2 = c13247g3.m71300F1();
                }
                c13244d8 = c13244d;
                C13244d c13244d11 = aVar3.f74611b.f74487S;
                aVar3.m71277j(i11, c13244d9, c13244d6, c13244d8, c13244d7, i29, i28, iM71300F2, iM71298D2, i12);
                int iM71273f = aVar3.m71273f() + i33;
                int iMax2 = Math.max(i32, aVar3.m71272e());
                if (i27 > 0) {
                    iM71273f += c13247g3.f74606w1;
                }
                int i34 = iM71273f;
                i26 = iMax2;
                i30 = i34;
                i29 = 0;
                c13244d9 = c13244d11;
            }
            i27++;
            z10 = z10;
        }
        iArr[0] = i30;
        iArr[z10 ? 1 : 0] = i26;
    }

    /* JADX INFO: renamed from: u2 */
    public final void m71262u2(C13245e[] c13245eArr, int i10, int i11, int i12, int[] iArr) {
        a aVar;
        if (i10 == 0) {
            return;
        }
        if (this.f74588D1.size() == 0) {
            aVar = new a(i11, this.f74483Q, this.f74485R, this.f74487S, this.f74489T, i12);
            this.f74588D1.add(aVar);
        } else {
            a aVar2 = this.f74588D1.get(0);
            aVar2.m71270c();
            aVar2.m71277j(i11, this.f74483Q, this.f74485R, this.f74487S, this.f74489T, m71299E1(), m71301G1(), m71300F1(), m71298D1(), i12);
            aVar = aVar2;
        }
        for (int i13 = 0; i13 < i10; i13++) {
            aVar.m71269b(c13245eArr[i13]);
        }
        iArr[0] = aVar.m71273f();
        iArr[1] = aVar.m71272e();
    }

    /* JADX INFO: renamed from: v2 */
    public void m71263v2(float f10) {
        this.f74602s1 = f10;
    }

    /* JADX INFO: renamed from: w2 */
    public void m71264w2(int i10) {
        this.f74596m1 = i10;
    }

    /* JADX INFO: renamed from: x2 */
    public void m71265x2(float f10) {
        this.f74603t1 = f10;
    }

    /* JADX INFO: renamed from: y2 */
    public void m71266y2(int i10) {
        this.f74597n1 = i10;
    }

    /* JADX INFO: renamed from: z2 */
    public void m71267z2(int i10) {
        this.f74608y1 = i10;
    }
}
