package p294e1;

import java.util.HashSet;
import p319f1.C13471b;

/* JADX INFO: renamed from: e1.m */
/* JADX INFO: loaded from: classes.dex */
public class C13253m extends C13250j {

    /* JADX INFO: renamed from: X0 */
    public int f74640X0 = 0;

    /* JADX INFO: renamed from: Y0 */
    public int f74641Y0 = 0;

    /* JADX INFO: renamed from: Z0 */
    public int f74642Z0 = 0;

    /* JADX INFO: renamed from: a1 */
    public int f74643a1 = 0;

    /* JADX INFO: renamed from: b1 */
    public int f74644b1 = 0;

    /* JADX INFO: renamed from: c1 */
    public int f74645c1 = 0;

    /* JADX INFO: renamed from: d1 */
    public int f74646d1 = 0;

    /* JADX INFO: renamed from: e1 */
    public int f74647e1 = 0;

    /* JADX INFO: renamed from: f1 */
    public boolean f74648f1 = false;

    /* JADX INFO: renamed from: g1 */
    public int f74649g1 = 0;

    /* JADX INFO: renamed from: h1 */
    public int f74650h1 = 0;

    /* JADX INFO: renamed from: i1 */
    public C13471b.a f74651i1 = new C13471b.a();

    /* JADX INFO: renamed from: j1 */
    public C13471b.b f74652j1 = null;

    /* JADX INFO: renamed from: A1 */
    public boolean m71295A1(HashSet<C13245e> hashSet) {
        for (int i10 = 0; i10 < this.f74638W0; i10++) {
            if (hashSet.contains(this.f74637V0[i10])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: B1 */
    public int m71296B1() {
        return this.f74650h1;
    }

    /* JADX INFO: renamed from: C1 */
    public int m71297C1() {
        return this.f74649g1;
    }

    /* JADX INFO: renamed from: D1 */
    public int m71298D1() {
        return this.f74641Y0;
    }

    /* JADX INFO: renamed from: E1 */
    public int m71299E1() {
        return this.f74646d1;
    }

    /* JADX INFO: renamed from: F1 */
    public int m71300F1() {
        return this.f74647e1;
    }

    /* JADX INFO: renamed from: G1 */
    public int m71301G1() {
        return this.f74640X0;
    }

    /* JADX INFO: renamed from: H1 */
    public void mo71248H1(int i10, int i11, int i12, int i13) {
    }

    /* JADX INFO: renamed from: I1 */
    public void m71302I1(C13245e c13245e, C13245e.b bVar, int i10, C13245e.b bVar2, int i11) {
        while (this.f74652j1 == null && m71092M() != null) {
            this.f74652j1 = ((C13246f) m71092M()).m71202O1();
        }
        C13471b.a aVar = this.f74651i1;
        aVar.f75442a = bVar;
        aVar.f75443b = bVar2;
        aVar.f75444c = i10;
        aVar.f75445d = i11;
        this.f74652j1.mo3531b(c13245e, aVar);
        c13245e.m71160p1(this.f74651i1.f75446e);
        c13245e.m71101Q0(this.f74651i1.f75447f);
        c13245e.m71099P0(this.f74651i1.f75449h);
        c13245e.m71079F0(this.f74651i1.f75448g);
    }

    /* JADX INFO: renamed from: J1 */
    public boolean m71303J1() {
        C13245e c13245e = this.f74502c0;
        C13471b.b bVarM71202O1 = c13245e != null ? ((C13246f) c13245e).m71202O1() : null;
        if (bVarM71202O1 == null) {
            return false;
        }
        for (int i10 = 0; i10 < this.f74638W0; i10++) {
            C13245e c13245e2 = this.f74637V0[i10];
            if (c13245e2 != null && !(c13245e2 instanceof C13248h)) {
                C13245e.b bVarM71178w = c13245e2.m71178w(0);
                C13245e.b bVarM71178w2 = c13245e2.m71178w(1);
                C13245e.b bVar = C13245e.b.MATCH_CONSTRAINT;
                if (bVarM71178w != bVar || c13245e2.f74541w == 1 || bVarM71178w2 != bVar || c13245e2.f74543x == 1) {
                    if (bVarM71178w == bVar) {
                        bVarM71178w = C13245e.b.WRAP_CONTENT;
                    }
                    if (bVarM71178w2 == bVar) {
                        bVarM71178w2 = C13245e.b.WRAP_CONTENT;
                    }
                    C13471b.a aVar = this.f74651i1;
                    aVar.f75442a = bVarM71178w;
                    aVar.f75443b = bVarM71178w2;
                    aVar.f75444c = c13245e2.m71116Y();
                    this.f74651i1.f75445d = c13245e2.m71184z();
                    bVarM71202O1.mo3531b(c13245e2, this.f74651i1);
                    c13245e2.m71160p1(this.f74651i1.f75446e);
                    c13245e2.m71101Q0(this.f74651i1.f75447f);
                    c13245e2.m71079F0(this.f74651i1.f75448g);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: K1 */
    public boolean m71304K1() {
        return this.f74648f1;
    }

    /* JADX INFO: renamed from: L1 */
    public void m71305L1(boolean z10) {
        this.f74648f1 = z10;
    }

    /* JADX INFO: renamed from: M1 */
    public void m71306M1(int i10, int i11) {
        this.f74649g1 = i10;
        this.f74650h1 = i11;
    }

    /* JADX INFO: renamed from: N1 */
    public void m71307N1(int i10) {
        this.f74642Z0 = i10;
        this.f74640X0 = i10;
        this.f74643a1 = i10;
        this.f74641Y0 = i10;
        this.f74644b1 = i10;
        this.f74645c1 = i10;
    }

    /* JADX INFO: renamed from: O1 */
    public void m71308O1(int i10) {
        this.f74641Y0 = i10;
    }

    /* JADX INFO: renamed from: P1 */
    public void m71309P1(int i10) {
        this.f74645c1 = i10;
    }

    /* JADX INFO: renamed from: Q1 */
    public void m71310Q1(int i10) {
        this.f74642Z0 = i10;
        this.f74646d1 = i10;
    }

    /* JADX INFO: renamed from: R1 */
    public void m71311R1(int i10) {
        this.f74643a1 = i10;
        this.f74647e1 = i10;
    }

    /* JADX INFO: renamed from: S1 */
    public void m71312S1(int i10) {
        this.f74644b1 = i10;
        this.f74646d1 = i10;
        this.f74647e1 = i10;
    }

    /* JADX INFO: renamed from: T1 */
    public void m71313T1(int i10) {
        this.f74640X0 = i10;
    }

    @Override // p294e1.C13250j, p294e1.InterfaceC13249i
    /* JADX INFO: renamed from: c */
    public void mo71290c(C13246f c13246f) {
        m71315z1();
    }

    /* JADX INFO: renamed from: y1 */
    public void m71314y1(boolean z10) {
        int i10 = this.f74644b1;
        if (i10 > 0 || this.f74645c1 > 0) {
            if (z10) {
                this.f74646d1 = this.f74645c1;
                this.f74647e1 = i10;
            } else {
                this.f74646d1 = i10;
                this.f74647e1 = this.f74645c1;
            }
        }
    }

    /* JADX INFO: renamed from: z1 */
    public void m71315z1() {
        for (int i10 = 0; i10 < this.f74638W0; i10++) {
            C13245e c13245e = this.f74637V0[i10];
            if (c13245e != null) {
                c13245e.m71119Z0(true);
            }
        }
    }
}
