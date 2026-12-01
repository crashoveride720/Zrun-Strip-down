package p294e1;

import java.util.HashMap;
import p023b1.C1450d;
import p023b1.C1455i;

/* JADX INFO: renamed from: e1.h */
/* JADX INFO: loaded from: classes.dex */
public class C13248h extends C13245e {

    /* JADX INFO: renamed from: V0 */
    public float f74628V0 = -1.0f;

    /* JADX INFO: renamed from: W0 */
    public int f74629W0 = -1;

    /* JADX INFO: renamed from: X0 */
    public int f74630X0 = -1;

    /* JADX INFO: renamed from: Y0 */
    public boolean f74631Y0 = true;

    /* JADX INFO: renamed from: Z0 */
    public C13244d f74632Z0 = this.f74485R;

    /* JADX INFO: renamed from: a1 */
    public int f74633a1 = 0;

    /* JADX INFO: renamed from: b1 */
    public int f74634b1 = 0;

    /* JADX INFO: renamed from: c1 */
    public boolean f74635c1;

    /* JADX INFO: renamed from: e1.h$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f74636a;

        static {
            int[] iArr = new int[C13244d.a.values().length];
            f74636a = iArr;
            try {
                iArr[C13244d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74636a[C13244d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74636a[C13244d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74636a[C13244d.a.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f74636a[C13244d.a.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f74636a[C13244d.a.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f74636a[C13244d.a.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f74636a[C13244d.a.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f74636a[C13244d.a.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C13248h() {
        this.f74496Z.clear();
        this.f74496Z.add(this.f74632Z0);
        int length = this.f74495Y.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f74495Y[i10] = this.f74632Z0;
        }
    }

    /* JADX INFO: renamed from: A1 */
    public float m71278A1() {
        return this.f74628V0;
    }

    /* JADX INFO: renamed from: B1 */
    public void m71279B1(int i10) {
        this.f74632Z0.m71065t(i10);
        this.f74635c1 = true;
    }

    /* JADX INFO: renamed from: C1 */
    public void m71280C1(int i10) {
        if (i10 > -1) {
            this.f74628V0 = -1.0f;
            this.f74629W0 = i10;
            this.f74630X0 = -1;
        }
    }

    /* JADX INFO: renamed from: D1 */
    public void m71281D1(int i10) {
        if (i10 > -1) {
            this.f74628V0 = -1.0f;
            this.f74629W0 = -1;
            this.f74630X0 = i10;
        }
    }

    /* JADX INFO: renamed from: E1 */
    public void m71282E1(float f10) {
        if (f10 > -1.0f) {
            this.f74628V0 = f10;
            this.f74629W0 = -1;
            this.f74630X0 = -1;
        }
    }

    /* JADX INFO: renamed from: F1 */
    public void m71283F1(int i10) {
        if (this.f74633a1 == i10) {
            return;
        }
        this.f74633a1 = i10;
        this.f74496Z.clear();
        if (this.f74633a1 == 1) {
            this.f74632Z0 = this.f74483Q;
        } else {
            this.f74632Z0 = this.f74485R;
        }
        this.f74496Z.add(this.f74632Z0);
        int length = this.f74495Y.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f74495Y[i11] = this.f74632Z0;
        }
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: g */
    public void mo71034g(C1450d c1450d, boolean z10) {
        C13246f c13246f = (C13246f) m71092M();
        if (c13246f == null) {
            return;
        }
        C13244d c13244dMo71161q = c13246f.mo71161q(C13244d.a.LEFT);
        C13244d c13244dMo71161q2 = c13246f.mo71161q(C13244d.a.RIGHT);
        C13245e c13245e = this.f74502c0;
        boolean z11 = c13245e != null && c13245e.f74500b0[0] == C13245e.b.WRAP_CONTENT;
        if (this.f74633a1 == 0) {
            c13244dMo71161q = c13246f.mo71161q(C13244d.a.TOP);
            c13244dMo71161q2 = c13246f.mo71161q(C13244d.a.BOTTOM);
            C13245e c13245e2 = this.f74502c0;
            z11 = c13245e2 != null && c13245e2.f74500b0[1] == C13245e.b.WRAP_CONTENT;
        }
        if (this.f74635c1 && this.f74632Z0.m71059n()) {
            C1455i c1455iM7710q = c1450d.m7710q(this.f74632Z0);
            c1450d.m7699f(c1455iM7710q, this.f74632Z0.m71050e());
            if (this.f74629W0 != -1) {
                if (z11) {
                    c1450d.m7701h(c1450d.m7710q(c13244dMo71161q2), c1455iM7710q, 0, 5);
                }
            } else if (this.f74630X0 != -1 && z11) {
                C1455i c1455iM7710q2 = c1450d.m7710q(c13244dMo71161q2);
                c1450d.m7701h(c1455iM7710q, c1450d.m7710q(c13244dMo71161q), 0, 5);
                c1450d.m7701h(c1455iM7710q2, c1455iM7710q, 0, 5);
            }
            this.f74635c1 = false;
            return;
        }
        if (this.f74629W0 != -1) {
            C1455i c1455iM7710q3 = c1450d.m7710q(this.f74632Z0);
            c1450d.m7698e(c1455iM7710q3, c1450d.m7710q(c13244dMo71161q), this.f74629W0, 8);
            if (z11) {
                c1450d.m7701h(c1450d.m7710q(c13244dMo71161q2), c1455iM7710q3, 0, 5);
                return;
            }
            return;
        }
        if (this.f74630X0 == -1) {
            if (this.f74628V0 != -1.0f) {
                c1450d.m7697d(C1450d.m7687s(c1450d, c1450d.m7710q(this.f74632Z0), c1450d.m7710q(c13244dMo71161q2), this.f74628V0));
                return;
            }
            return;
        }
        C1455i c1455iM7710q4 = c1450d.m7710q(this.f74632Z0);
        C1455i c1455iM7710q5 = c1450d.m7710q(c13244dMo71161q2);
        c1450d.m7698e(c1455iM7710q4, c1455iM7710q5, -this.f74630X0, 8);
        if (z11) {
            c1450d.m7701h(c1455iM7710q4, c1450d.m7710q(c13244dMo71161q), 0, 5);
            c1450d.m7701h(c1455iM7710q5, c1455iM7710q4, 0, 5);
        }
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: h */
    public boolean mo71035h() {
        return true;
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: n */
    public void mo71036n(C13245e c13245e, HashMap<C13245e, C13245e> map) {
        super.mo71036n(c13245e, map);
        C13248h c13248h = (C13248h) c13245e;
        this.f74628V0 = c13248h.f74628V0;
        this.f74629W0 = c13248h.f74629W0;
        this.f74630X0 = c13248h.f74630X0;
        this.f74631Y0 = c13248h.f74631Y0;
        m71283F1(c13248h.f74633a1);
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: p0 */
    public boolean mo71037p0() {
        return this.f74635c1;
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: q */
    public C13244d mo71161q(C13244d.a aVar) {
        int i10 = a.f74636a[aVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (this.f74633a1 == 1) {
                return this.f74632Z0;
            }
            return null;
        }
        if ((i10 == 3 || i10 == 4) && this.f74633a1 == 0) {
            return this.f74632Z0;
        }
        return null;
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: q0 */
    public boolean mo71038q0() {
        return this.f74635c1;
    }

    @Override // p294e1.C13245e
    /* JADX INFO: renamed from: v1 */
    public void mo71177v1(C1450d c1450d, boolean z10) {
        if (m71092M() == null) {
            return;
        }
        int iM7716y = c1450d.m7716y(this.f74632Z0);
        if (this.f74633a1 == 1) {
            m71165r1(iM7716y);
            m71168s1(0);
            m71101Q0(m71092M().m71184z());
            m71160p1(0);
            return;
        }
        m71165r1(0);
        m71168s1(iM7716y);
        m71160p1(m71092M().m71116Y());
        m71101Q0(0);
    }

    /* JADX INFO: renamed from: w1 */
    public C13244d m71284w1() {
        return this.f74632Z0;
    }

    /* JADX INFO: renamed from: x1 */
    public int m71285x1() {
        return this.f74633a1;
    }

    /* JADX INFO: renamed from: y1 */
    public int m71286y1() {
        return this.f74629W0;
    }

    /* JADX INFO: renamed from: z1 */
    public int m71287z1() {
        return this.f74630X0;
    }
}
