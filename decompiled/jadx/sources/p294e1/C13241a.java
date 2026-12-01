package p294e1;

import java.util.HashMap;
import p023b1.C1450d;
import p023b1.C1455i;

/* JADX INFO: renamed from: e1.a */
/* JADX INFO: loaded from: classes.dex */
public class C13241a extends C13250j {

    /* JADX INFO: renamed from: X0 */
    public int f74405X0 = 0;

    /* JADX INFO: renamed from: Y0 */
    public boolean f74406Y0 = true;

    /* JADX INFO: renamed from: Z0 */
    public int f74407Z0 = 0;

    /* JADX INFO: renamed from: a1 */
    public boolean f74408a1 = false;

    /* JADX INFO: renamed from: A1 */
    public int m71027A1() {
        return this.f74405X0;
    }

    /* JADX INFO: renamed from: B1 */
    public int m71028B1() {
        return this.f74407Z0;
    }

    /* JADX INFO: renamed from: C1 */
    public int m71029C1() {
        int i10 = this.f74405X0;
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        return (i10 == 2 || i10 == 3) ? 1 : -1;
    }

    /* JADX INFO: renamed from: D1 */
    public void m71030D1() {
        for (int i10 = 0; i10 < this.f74638W0; i10++) {
            C13245e c13245e = this.f74637V0[i10];
            if (this.f74406Y0 || c13245e.mo71035h()) {
                int i11 = this.f74405X0;
                if (i11 == 0 || i11 == 1) {
                    c13245e.m71115X0(0, true);
                } else if (i11 == 2 || i11 == 3) {
                    c13245e.m71115X0(1, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: E1 */
    public void m71031E1(boolean z10) {
        this.f74406Y0 = z10;
    }

    /* JADX INFO: renamed from: F1 */
    public void m71032F1(int i10) {
        this.f74405X0 = i10;
    }

    /* JADX INFO: renamed from: G1 */
    public void m71033G1(int i10) {
        this.f74407Z0 = i10;
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: g */
    public void mo71034g(C1450d c1450d, boolean z10) {
        C13244d[] c13244dArr;
        boolean z11;
        int i10;
        int i11;
        int i12;
        C13244d[] c13244dArr2 = this.f74495Y;
        c13244dArr2[0] = this.f74483Q;
        c13244dArr2[2] = this.f74485R;
        c13244dArr2[1] = this.f74487S;
        c13244dArr2[3] = this.f74489T;
        int i13 = 0;
        while (true) {
            c13244dArr = this.f74495Y;
            if (i13 >= c13244dArr.length) {
                break;
            }
            C13244d c13244d = c13244dArr[i13];
            c13244d.f74439i = c1450d.m7710q(c13244d);
            i13++;
        }
        int i14 = this.f74405X0;
        if (i14 < 0 || i14 >= 4) {
            return;
        }
        C13244d c13244d2 = c13244dArr[i14];
        if (!this.f74408a1) {
            m71039y1();
        }
        if (this.f74408a1) {
            this.f74408a1 = false;
            int i15 = this.f74405X0;
            if (i15 == 0 || i15 == 1) {
                c1450d.m7699f(this.f74483Q.f74439i, this.f74512h0);
                c1450d.m7699f(this.f74487S.f74439i, this.f74512h0);
                return;
            } else {
                if (i15 == 2 || i15 == 3) {
                    c1450d.m7699f(this.f74485R.f74439i, this.f74514i0);
                    c1450d.m7699f(this.f74489T.f74439i, this.f74514i0);
                    return;
                }
                return;
            }
        }
        int i16 = 0;
        while (true) {
            if (i16 >= this.f74638W0) {
                z11 = false;
                break;
            }
            C13245e c13245e = this.f74637V0[i16];
            if ((this.f74406Y0 || c13245e.mo71035h()) && ((((i11 = this.f74405X0) == 0 || i11 == 1) && c13245e.m71072C() == C13245e.b.MATCH_CONSTRAINT && c13245e.f74483Q.f74436f != null && c13245e.f74487S.f74436f != null) || (((i12 = this.f74405X0) == 2 || i12 == 3) && c13245e.m71110V() == C13245e.b.MATCH_CONSTRAINT && c13245e.f74485R.f74436f != null && c13245e.f74489T.f74436f != null))) {
                z11 = true;
                break;
            }
            i16++;
        }
        boolean z12 = this.f74483Q.m71057l() || this.f74487S.m71057l();
        boolean z13 = this.f74485R.m71057l() || this.f74489T.m71057l();
        int i17 = !(!z11 && (((i10 = this.f74405X0) == 0 && z12) || ((i10 == 2 && z13) || ((i10 == 1 && z12) || (i10 == 3 && z13))))) ? 4 : 5;
        for (int i18 = 0; i18 < this.f74638W0; i18++) {
            C13245e c13245e2 = this.f74637V0[i18];
            if (this.f74406Y0 || c13245e2.mo71035h()) {
                C1455i c1455iM7710q = c1450d.m7710q(c13245e2.f74495Y[this.f74405X0]);
                C13244d[] c13244dArr3 = c13245e2.f74495Y;
                int i19 = this.f74405X0;
                C13244d c13244d3 = c13244dArr3[i19];
                c13244d3.f74439i = c1455iM7710q;
                C13244d c13244d4 = c13244d3.f74436f;
                int i20 = (c13244d4 == null || c13244d4.f74434d != this) ? 0 : c13244d3.f74437g;
                if (i19 == 0 || i19 == 2) {
                    c1450d.m7702i(c13244d2.f74439i, c1455iM7710q, this.f74407Z0 - i20, z11);
                } else {
                    c1450d.m7700g(c13244d2.f74439i, c1455iM7710q, this.f74407Z0 + i20, z11);
                }
                c1450d.m7698e(c13244d2.f74439i, c1455iM7710q, this.f74407Z0 + i20, i17);
            }
        }
        int i21 = this.f74405X0;
        if (i21 == 0) {
            c1450d.m7698e(this.f74487S.f74439i, this.f74483Q.f74439i, 0, 8);
            c1450d.m7698e(this.f74483Q.f74439i, this.f74502c0.f74487S.f74439i, 0, 4);
            c1450d.m7698e(this.f74483Q.f74439i, this.f74502c0.f74483Q.f74439i, 0, 0);
            return;
        }
        if (i21 == 1) {
            c1450d.m7698e(this.f74483Q.f74439i, this.f74487S.f74439i, 0, 8);
            c1450d.m7698e(this.f74483Q.f74439i, this.f74502c0.f74483Q.f74439i, 0, 4);
            c1450d.m7698e(this.f74483Q.f74439i, this.f74502c0.f74487S.f74439i, 0, 0);
        } else if (i21 == 2) {
            c1450d.m7698e(this.f74489T.f74439i, this.f74485R.f74439i, 0, 8);
            c1450d.m7698e(this.f74485R.f74439i, this.f74502c0.f74489T.f74439i, 0, 4);
            c1450d.m7698e(this.f74485R.f74439i, this.f74502c0.f74485R.f74439i, 0, 0);
        } else if (i21 == 3) {
            c1450d.m7698e(this.f74485R.f74439i, this.f74489T.f74439i, 0, 8);
            c1450d.m7698e(this.f74485R.f74439i, this.f74502c0.f74485R.f74439i, 0, 4);
            c1450d.m7698e(this.f74485R.f74439i, this.f74502c0.f74489T.f74439i, 0, 0);
        }
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: h */
    public boolean mo71035h() {
        return true;
    }

    @Override // p294e1.C13250j, p294e1.C13245e
    /* JADX INFO: renamed from: n */
    public void mo71036n(C13245e c13245e, HashMap<C13245e, C13245e> map) {
        super.mo71036n(c13245e, map);
        C13241a c13241a = (C13241a) c13245e;
        this.f74405X0 = c13241a.f74405X0;
        this.f74406Y0 = c13241a.f74406Y0;
        this.f74407Z0 = c13241a.f74407Z0;
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: p0 */
    public boolean mo71037p0() {
        return this.f74408a1;
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: q0 */
    public boolean mo71038q0() {
        return this.f74408a1;
    }

    @Override // p294e1.C13245e
    public String toString() {
        String strConcat = "[Barrier] " + m71175v() + " {";
        for (int i10 = 0; i10 < this.f74638W0; i10++) {
            C13245e c13245e = this.f74637V0[i10];
            if (i10 > 0) {
                strConcat = strConcat.concat(", ");
            }
            strConcat = strConcat + c13245e.m71175v();
        }
        return strConcat.concat("}");
    }

    /* JADX INFO: renamed from: y1 */
    public boolean m71039y1() {
        int i10;
        int i11;
        int i12;
        boolean z10 = true;
        int i13 = 0;
        while (true) {
            i10 = this.f74638W0;
            if (i13 >= i10) {
                break;
            }
            C13245e c13245e = this.f74637V0[i13];
            if ((this.f74406Y0 || c13245e.mo71035h()) && ((((i11 = this.f74405X0) == 0 || i11 == 1) && !c13245e.mo71037p0()) || (((i12 = this.f74405X0) == 2 || i12 == 3) && !c13245e.mo71038q0()))) {
                z10 = false;
            }
            i13++;
        }
        if (!z10 || i10 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i14 = 0; i14 < this.f74638W0; i14++) {
            C13245e c13245e2 = this.f74637V0[i14];
            if (this.f74406Y0 || c13245e2.mo71035h()) {
                if (!z11) {
                    int i15 = this.f74405X0;
                    if (i15 == 0) {
                        iMax = c13245e2.mo71161q(C13244d.a.LEFT).m71050e();
                    } else if (i15 == 1) {
                        iMax = c13245e2.mo71161q(C13244d.a.RIGHT).m71050e();
                    } else if (i15 == 2) {
                        iMax = c13245e2.mo71161q(C13244d.a.TOP).m71050e();
                    } else if (i15 == 3) {
                        iMax = c13245e2.mo71161q(C13244d.a.BOTTOM).m71050e();
                    }
                    z11 = true;
                }
                int i16 = this.f74405X0;
                if (i16 == 0) {
                    iMax = Math.min(iMax, c13245e2.mo71161q(C13244d.a.LEFT).m71050e());
                } else if (i16 == 1) {
                    iMax = Math.max(iMax, c13245e2.mo71161q(C13244d.a.RIGHT).m71050e());
                } else if (i16 == 2) {
                    iMax = Math.min(iMax, c13245e2.mo71161q(C13244d.a.TOP).m71050e());
                } else if (i16 == 3) {
                    iMax = Math.max(iMax, c13245e2.mo71161q(C13244d.a.BOTTOM).m71050e());
                }
            }
        }
        int i17 = iMax + this.f74407Z0;
        int i18 = this.f74405X0;
        if (i18 == 0 || i18 == 1) {
            m71089K0(i17, i17);
        } else {
            m71095N0(i17, i17);
        }
        this.f74408a1 = true;
        return true;
    }

    /* JADX INFO: renamed from: z1 */
    public boolean m71040z1() {
        return this.f74406Y0;
    }
}
