package p319f1;

import p294e1.C13244d;
import p294e1.C13245e;
import p294e1.InterfaceC13249i;

/* JADX INFO: renamed from: f1.l */
/* JADX INFO: loaded from: classes.dex */
public class C13481l extends AbstractC13485p {

    /* JADX INFO: renamed from: k */
    public static int[] f75488k = new int[2];

    /* JADX INFO: renamed from: f1.l$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f75489a;

        static {
            int[] iArr = new int[AbstractC13485p.b.values().length];
            f75489a = iArr;
            try {
                iArr[AbstractC13485p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75489a[AbstractC13485p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f75489a[AbstractC13485p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C13481l(C13245e c13245e) {
        super(c13245e);
        this.f75522h.f75467e = C13475f.a.LEFT;
        this.f75523i.f75467e = C13475f.a.RIGHT;
        this.f75520f = 0;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // p319f1.AbstractC13485p, p319f1.InterfaceC13473d
    /* JADX INFO: renamed from: a */
    public void mo72110a(InterfaceC13473d interfaceC13473d) {
        int iM72171g;
        int i10;
        int iM72171g2;
        float f10;
        float fM71180x;
        float fM71180x2;
        int i11;
        int i12 = a.f75489a[this.f75524j.ordinal()];
        if (i12 == 1) {
            m72178p(interfaceC13473d);
        } else if (i12 == 2) {
            m72177o(interfaceC13473d);
        } else if (i12 == 3) {
            C13245e c13245e = this.f75516b;
            m72176n(interfaceC13473d, c13245e.f74483Q, c13245e.f74487S, 0);
            return;
        }
        if (!this.f75519e.f75472j && this.f75518d == C13245e.b.MATCH_CONSTRAINT) {
            C13245e c13245e2 = this.f75516b;
            int i13 = c13245e2.f74541w;
            if (i13 == 2) {
                C13245e c13245eM71092M = c13245e2.m71092M();
                if (c13245eM71092M != null) {
                    C13476g c13476g = c13245eM71092M.f74505e.f75519e;
                    if (c13476g.f75472j) {
                        this.f75519e.mo72135d((int) ((c13476g.f75469g * this.f75516b.f74453B) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = c13245e2.f74543x;
                if (i14 == 0 || i14 == 3) {
                    C13483n c13483n = c13245e2.f74507f;
                    C13475f c13475f = c13483n.f75522h;
                    C13475f c13475f2 = c13483n.f75523i;
                    boolean z10 = c13245e2.f74483Q.f74436f != null;
                    boolean z11 = c13245e2.f74485R.f74436f != null;
                    boolean z12 = c13245e2.f74487S.f74436f != null;
                    boolean z13 = c13245e2.f74489T.f74436f != null;
                    int iM71182y = c13245e2.m71182y();
                    if (z10 && z11 && z12 && z13) {
                        float fM71180x3 = this.f75516b.m71180x();
                        if (c13475f.f75472j && c13475f2.f75472j) {
                            C13475f c13475f3 = this.f75522h;
                            if (c13475f3.f75465c && this.f75523i.f75465c) {
                                m72152q(f75488k, this.f75522h.f75468f + c13475f3.f75474l.get(0).f75469g, this.f75523i.f75474l.get(0).f75469g - this.f75523i.f75468f, c13475f.f75468f + c13475f.f75469g, c13475f2.f75469g - c13475f2.f75468f, fM71180x3, iM71182y);
                                this.f75519e.mo72135d(f75488k[0]);
                                this.f75516b.f74507f.f75519e.mo72135d(f75488k[1]);
                                return;
                            }
                            return;
                        }
                        C13475f c13475f4 = this.f75522h;
                        if (c13475f4.f75472j) {
                            C13475f c13475f5 = this.f75523i;
                            if (c13475f5.f75472j) {
                                if (!c13475f.f75465c || !c13475f2.f75465c) {
                                    return;
                                }
                                m72152q(f75488k, c13475f4.f75469g + c13475f4.f75468f, c13475f5.f75469g - c13475f5.f75468f, c13475f.f75468f + c13475f.f75474l.get(0).f75469g, c13475f2.f75474l.get(0).f75469g - c13475f2.f75468f, fM71180x3, iM71182y);
                                this.f75519e.mo72135d(f75488k[0]);
                                this.f75516b.f74507f.f75519e.mo72135d(f75488k[1]);
                            }
                        }
                        C13475f c13475f6 = this.f75522h;
                        if (!c13475f6.f75465c || !this.f75523i.f75465c || !c13475f.f75465c || !c13475f2.f75465c) {
                            return;
                        }
                        m72152q(f75488k, this.f75522h.f75468f + c13475f6.f75474l.get(0).f75469g, this.f75523i.f75474l.get(0).f75469g - this.f75523i.f75468f, c13475f.f75468f + c13475f.f75474l.get(0).f75469g, c13475f2.f75474l.get(0).f75469g - c13475f2.f75468f, fM71180x3, iM71182y);
                        this.f75519e.mo72135d(f75488k[0]);
                        this.f75516b.f74507f.f75519e.mo72135d(f75488k[1]);
                    } else if (z10 && z12) {
                        if (!this.f75522h.f75465c || !this.f75523i.f75465c) {
                            return;
                        }
                        float fM71180x4 = this.f75516b.m71180x();
                        int i15 = this.f75522h.f75474l.get(0).f75469g + this.f75522h.f75468f;
                        int i16 = this.f75523i.f75474l.get(0).f75469g - this.f75523i.f75468f;
                        if (iM71182y == -1 || iM71182y == 0) {
                            int iM72171g3 = m72171g(i16 - i15, 0);
                            int i17 = (int) ((iM72171g3 * fM71180x4) + 0.5f);
                            int iM72171g4 = m72171g(i17, 1);
                            if (i17 != iM72171g4) {
                                iM72171g3 = (int) ((iM72171g4 / fM71180x4) + 0.5f);
                            }
                            this.f75519e.mo72135d(iM72171g3);
                            this.f75516b.f74507f.f75519e.mo72135d(iM72171g4);
                        } else if (iM71182y == 1) {
                            int iM72171g5 = m72171g(i16 - i15, 0);
                            int i18 = (int) ((iM72171g5 / fM71180x4) + 0.5f);
                            int iM72171g6 = m72171g(i18, 1);
                            if (i18 != iM72171g6) {
                                iM72171g5 = (int) ((iM72171g6 * fM71180x4) + 0.5f);
                            }
                            this.f75519e.mo72135d(iM72171g5);
                            this.f75516b.f74507f.f75519e.mo72135d(iM72171g6);
                        }
                    } else if (z11 && z13) {
                        if (!c13475f.f75465c || !c13475f2.f75465c) {
                            return;
                        }
                        float fM71180x5 = this.f75516b.m71180x();
                        int i19 = c13475f.f75474l.get(0).f75469g + c13475f.f75468f;
                        int i20 = c13475f2.f75474l.get(0).f75469g - c13475f2.f75468f;
                        if (iM71182y == -1) {
                            iM72171g = m72171g(i20 - i19, 1);
                            i10 = (int) ((iM72171g / fM71180x5) + 0.5f);
                            iM72171g2 = m72171g(i10, 0);
                            if (i10 != iM72171g2) {
                                iM72171g = (int) ((iM72171g2 * fM71180x5) + 0.5f);
                            }
                            this.f75519e.mo72135d(iM72171g2);
                            this.f75516b.f74507f.f75519e.mo72135d(iM72171g);
                        } else if (iM71182y == 0) {
                            int iM72171g7 = m72171g(i20 - i19, 1);
                            int i21 = (int) ((iM72171g7 * fM71180x5) + 0.5f);
                            int iM72171g8 = m72171g(i21, 0);
                            if (i21 != iM72171g8) {
                                iM72171g7 = (int) ((iM72171g8 / fM71180x5) + 0.5f);
                            }
                            this.f75519e.mo72135d(iM72171g8);
                            this.f75516b.f74507f.f75519e.mo72135d(iM72171g7);
                        } else if (iM71182y == 1) {
                            iM72171g = m72171g(i20 - i19, 1);
                            i10 = (int) ((iM72171g / fM71180x5) + 0.5f);
                            iM72171g2 = m72171g(i10, 0);
                            if (i10 != iM72171g2) {
                                iM72171g = (int) ((iM72171g2 * fM71180x5) + 0.5f);
                            }
                            this.f75519e.mo72135d(iM72171g2);
                            this.f75516b.f74507f.f75519e.mo72135d(iM72171g);
                        }
                    }
                } else {
                    int iM71182y2 = c13245e2.m71182y();
                    if (iM71182y2 != -1) {
                        if (iM71182y2 == 0) {
                            C13245e c13245e3 = this.f75516b;
                            fM71180x2 = c13245e3.f74507f.f75519e.f75469g / c13245e3.m71180x();
                            i11 = (int) (fM71180x2 + 0.5f);
                        } else if (iM71182y2 != 1) {
                            i11 = 0;
                        } else {
                            C13245e c13245e4 = this.f75516b;
                            f10 = c13245e4.f74507f.f75519e.f75469g;
                            fM71180x = c13245e4.m71180x();
                        }
                        this.f75519e.mo72135d(i11);
                    } else {
                        C13245e c13245e5 = this.f75516b;
                        f10 = c13245e5.f74507f.f75519e.f75469g;
                        fM71180x = c13245e5.m71180x();
                    }
                    fM71180x2 = f10 * fM71180x;
                    i11 = (int) (fM71180x2 + 0.5f);
                    this.f75519e.mo72135d(i11);
                }
            }
        }
        C13475f c13475f7 = this.f75522h;
        if (c13475f7.f75465c) {
            C13475f c13475f8 = this.f75523i;
            if (c13475f8.f75465c) {
                if (c13475f7.f75472j && c13475f8.f75472j && this.f75519e.f75472j) {
                    return;
                }
                if (!this.f75519e.f75472j && this.f75518d == C13245e.b.MATCH_CONSTRAINT) {
                    C13245e c13245e6 = this.f75516b;
                    if (c13245e6.f74541w == 0 && !c13245e6.m71146k0()) {
                        C13475f c13475f9 = this.f75522h.f75474l.get(0);
                        C13475f c13475f10 = this.f75523i.f75474l.get(0);
                        int i22 = c13475f9.f75469g;
                        C13475f c13475f11 = this.f75522h;
                        int i23 = i22 + c13475f11.f75468f;
                        int i24 = c13475f10.f75469g + this.f75523i.f75468f;
                        c13475f11.mo72135d(i23);
                        this.f75523i.mo72135d(i24);
                        this.f75519e.mo72135d(i24 - i23);
                        return;
                    }
                }
                if (!this.f75519e.f75472j && this.f75518d == C13245e.b.MATCH_CONSTRAINT && this.f75515a == 1 && this.f75522h.f75474l.size() > 0 && this.f75523i.f75474l.size() > 0) {
                    int iMin = Math.min((this.f75523i.f75474l.get(0).f75469g + this.f75523i.f75468f) - (this.f75522h.f75474l.get(0).f75469g + this.f75522h.f75468f), this.f75519e.f75484m);
                    C13245e c13245e7 = this.f75516b;
                    int i25 = c13245e7.f74451A;
                    int iMax = Math.max(c13245e7.f74547z, iMin);
                    if (i25 > 0) {
                        iMax = Math.min(i25, iMax);
                    }
                    this.f75519e.mo72135d(iMax);
                }
                if (this.f75519e.f75472j) {
                    C13475f c13475f12 = this.f75522h.f75474l.get(0);
                    C13475f c13475f13 = this.f75523i.f75474l.get(0);
                    int i26 = c13475f12.f75469g + this.f75522h.f75468f;
                    int i27 = c13475f13.f75469g + this.f75523i.f75468f;
                    float fM71068A = this.f75516b.m71068A();
                    if (c13475f12 == c13475f13) {
                        i26 = c13475f12.f75469g;
                        i27 = c13475f13.f75469g;
                        fM71068A = 0.5f;
                    }
                    this.f75522h.mo72135d((int) (i26 + 0.5f + (((i27 - i26) - this.f75519e.f75469g) * fM71068A)));
                    this.f75523i.mo72135d(this.f75522h.f75469g + this.f75519e.f75469g);
                }
            }
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: d */
    public void mo72111d() {
        C13245e c13245eM71092M;
        C13245e c13245eM71092M2;
        C13245e c13245e = this.f75516b;
        if (c13245e.f74497a) {
            this.f75519e.mo72135d(c13245e.m71116Y());
        }
        if (this.f75519e.f75472j) {
            C13245e.b bVar = this.f75518d;
            C13245e.b bVar2 = C13245e.b.MATCH_PARENT;
            if (bVar == bVar2 && (c13245eM71092M = this.f75516b.m71092M()) != null && (c13245eM71092M.m71072C() == C13245e.b.FIXED || c13245eM71092M.m71072C() == bVar2)) {
                m72169b(this.f75522h, c13245eM71092M.f74505e.f75522h, this.f75516b.f74483Q.m71051f());
                m72169b(this.f75523i, c13245eM71092M.f74505e.f75523i, -this.f75516b.f74487S.m71051f());
                return;
            }
        } else {
            C13245e.b bVarM71072C = this.f75516b.m71072C();
            this.f75518d = bVarM71072C;
            if (bVarM71072C != C13245e.b.MATCH_CONSTRAINT) {
                C13245e.b bVar3 = C13245e.b.MATCH_PARENT;
                if (bVarM71072C == bVar3 && (c13245eM71092M2 = this.f75516b.m71092M()) != null && (c13245eM71092M2.m71072C() == C13245e.b.FIXED || c13245eM71092M2.m71072C() == bVar3)) {
                    int iM71116Y = (c13245eM71092M2.m71116Y() - this.f75516b.f74483Q.m71051f()) - this.f75516b.f74487S.m71051f();
                    m72169b(this.f75522h, c13245eM71092M2.f74505e.f75522h, this.f75516b.f74483Q.m71051f());
                    m72169b(this.f75523i, c13245eM71092M2.f74505e.f75523i, -this.f75516b.f74487S.m71051f());
                    this.f75519e.mo72135d(iM71116Y);
                    return;
                }
                if (this.f75518d == C13245e.b.FIXED) {
                    this.f75519e.mo72135d(this.f75516b.m71116Y());
                }
            }
        }
        C13476g c13476g = this.f75519e;
        if (c13476g.f75472j) {
            C13245e c13245e2 = this.f75516b;
            if (c13245e2.f74497a) {
                C13244d[] c13244dArr = c13245e2.f74495Y;
                C13244d c13244d = c13244dArr[0];
                C13244d c13244d2 = c13244d.f74436f;
                if (c13244d2 != null && c13244dArr[1].f74436f != null) {
                    if (c13245e2.m71146k0()) {
                        this.f75522h.f75468f = this.f75516b.f74495Y[0].m71051f();
                        this.f75523i.f75468f = -this.f75516b.f74495Y[1].m71051f();
                        return;
                    }
                    C13475f c13475fM72172h = m72172h(this.f75516b.f74495Y[0]);
                    if (c13475fM72172h != null) {
                        m72169b(this.f75522h, c13475fM72172h, this.f75516b.f74495Y[0].m71051f());
                    }
                    C13475f c13475fM72172h2 = m72172h(this.f75516b.f74495Y[1]);
                    if (c13475fM72172h2 != null) {
                        m72169b(this.f75523i, c13475fM72172h2, -this.f75516b.f74495Y[1].m71051f());
                    }
                    this.f75522h.f75464b = true;
                    this.f75523i.f75464b = true;
                    return;
                }
                if (c13244d2 != null) {
                    C13475f c13475fM72172h3 = m72172h(c13244d);
                    if (c13475fM72172h3 != null) {
                        m72169b(this.f75522h, c13475fM72172h3, this.f75516b.f74495Y[0].m71051f());
                        m72169b(this.f75523i, this.f75522h, this.f75519e.f75469g);
                        return;
                    }
                    return;
                }
                C13244d c13244d3 = c13244dArr[1];
                if (c13244d3.f74436f != null) {
                    C13475f c13475fM72172h4 = m72172h(c13244d3);
                    if (c13475fM72172h4 != null) {
                        m72169b(this.f75523i, c13475fM72172h4, -this.f75516b.f74495Y[1].m71051f());
                        m72169b(this.f75522h, this.f75523i, -this.f75519e.f75469g);
                        return;
                    }
                    return;
                }
                if ((c13245e2 instanceof InterfaceC13249i) || c13245e2.m71092M() == null || this.f75516b.mo71161q(C13244d.a.CENTER).f74436f != null) {
                    return;
                }
                m72169b(this.f75522h, this.f75516b.m71092M().f74505e.f75522h, this.f75516b.m71118Z());
                m72169b(this.f75523i, this.f75522h, this.f75519e.f75469g);
                return;
            }
        }
        if (this.f75518d == C13245e.b.MATCH_CONSTRAINT) {
            C13245e c13245e3 = this.f75516b;
            int i10 = c13245e3.f74541w;
            if (i10 == 2) {
                C13245e c13245eM71092M3 = c13245e3.m71092M();
                if (c13245eM71092M3 != null) {
                    C13476g c13476g2 = c13245eM71092M3.f74507f.f75519e;
                    this.f75519e.f75474l.add(c13476g2);
                    c13476g2.f75473k.add(this.f75519e);
                    C13476g c13476g3 = this.f75519e;
                    c13476g3.f75464b = true;
                    c13476g3.f75473k.add(this.f75522h);
                    this.f75519e.f75473k.add(this.f75523i);
                }
            } else if (i10 == 3) {
                if (c13245e3.f74543x == 3) {
                    this.f75522h.f75463a = this;
                    this.f75523i.f75463a = this;
                    C13483n c13483n = c13245e3.f74507f;
                    c13483n.f75522h.f75463a = this;
                    c13483n.f75523i.f75463a = this;
                    c13476g.f75463a = this;
                    if (c13245e3.m71152m0()) {
                        this.f75519e.f75474l.add(this.f75516b.f74507f.f75519e);
                        this.f75516b.f74507f.f75519e.f75473k.add(this.f75519e);
                        C13483n c13483n2 = this.f75516b.f74507f;
                        c13483n2.f75519e.f75463a = this;
                        this.f75519e.f75474l.add(c13483n2.f75522h);
                        this.f75519e.f75474l.add(this.f75516b.f74507f.f75523i);
                        this.f75516b.f74507f.f75522h.f75473k.add(this.f75519e);
                        this.f75516b.f74507f.f75523i.f75473k.add(this.f75519e);
                    } else {
                        boolean zM71146k0 = this.f75516b.m71146k0();
                        C13245e c13245e4 = this.f75516b;
                        if (zM71146k0) {
                            c13245e4.f74507f.f75519e.f75474l.add(this.f75519e);
                            this.f75519e.f75473k.add(this.f75516b.f74507f.f75519e);
                        } else {
                            c13245e4.f74507f.f75519e.f75474l.add(this.f75519e);
                        }
                    }
                } else {
                    C13476g c13476g4 = c13245e3.f74507f.f75519e;
                    c13476g.f75474l.add(c13476g4);
                    c13476g4.f75473k.add(this.f75519e);
                    this.f75516b.f74507f.f75522h.f75473k.add(this.f75519e);
                    this.f75516b.f74507f.f75523i.f75473k.add(this.f75519e);
                    C13476g c13476g5 = this.f75519e;
                    c13476g5.f75464b = true;
                    c13476g5.f75473k.add(this.f75522h);
                    this.f75519e.f75473k.add(this.f75523i);
                    this.f75522h.f75474l.add(this.f75519e);
                    this.f75523i.f75474l.add(this.f75519e);
                }
            }
        }
        C13245e c13245e5 = this.f75516b;
        C13244d[] c13244dArr2 = c13245e5.f74495Y;
        C13244d c13244d4 = c13244dArr2[0];
        C13244d c13244d5 = c13244d4.f74436f;
        if (c13244d5 != null && c13244dArr2[1].f74436f != null) {
            if (c13245e5.m71146k0()) {
                this.f75522h.f75468f = this.f75516b.f74495Y[0].m71051f();
                this.f75523i.f75468f = -this.f75516b.f74495Y[1].m71051f();
                return;
            }
            C13475f c13475fM72172h5 = m72172h(this.f75516b.f74495Y[0]);
            C13475f c13475fM72172h6 = m72172h(this.f75516b.f74495Y[1]);
            if (c13475fM72172h5 != null) {
                c13475fM72172h5.m72133b(this);
            }
            if (c13475fM72172h6 != null) {
                c13475fM72172h6.m72133b(this);
            }
            this.f75524j = AbstractC13485p.b.CENTER;
            return;
        }
        if (c13244d5 != null) {
            C13475f c13475fM72172h7 = m72172h(c13244d4);
            if (c13475fM72172h7 != null) {
                m72169b(this.f75522h, c13475fM72172h7, this.f75516b.f74495Y[0].m71051f());
                m72170c(this.f75523i, this.f75522h, 1, this.f75519e);
                return;
            }
            return;
        }
        C13244d c13244d6 = c13244dArr2[1];
        if (c13244d6.f74436f != null) {
            C13475f c13475fM72172h8 = m72172h(c13244d6);
            if (c13475fM72172h8 != null) {
                m72169b(this.f75523i, c13475fM72172h8, -this.f75516b.f74495Y[1].m71051f());
                m72170c(this.f75522h, this.f75523i, -1, this.f75519e);
                return;
            }
            return;
        }
        if ((c13245e5 instanceof InterfaceC13249i) || c13245e5.m71092M() == null) {
            return;
        }
        m72169b(this.f75522h, this.f75516b.m71092M().f74505e.f75522h, this.f75516b.m71118Z());
        m72170c(this.f75523i, this.f75522h, 1, this.f75519e);
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: e */
    public void mo72112e() {
        C13475f c13475f = this.f75522h;
        if (c13475f.f75472j) {
            this.f75516b.m71165r1(c13475f.f75469g);
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: f */
    public void mo72113f() {
        this.f75517c = null;
        this.f75522h.m72134c();
        this.f75523i.m72134c();
        this.f75519e.m72134c();
        this.f75521g = false;
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: m */
    public boolean mo72115m() {
        return this.f75518d != C13245e.b.MATCH_CONSTRAINT || this.f75516b.f74541w == 0;
    }

    /* JADX INFO: renamed from: q */
    public final void m72152q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m72153r() {
        this.f75521g = false;
        this.f75522h.m72134c();
        this.f75522h.f75472j = false;
        this.f75523i.m72134c();
        this.f75523i.f75472j = false;
        this.f75519e.f75472j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f75516b.m71175v();
    }
}
