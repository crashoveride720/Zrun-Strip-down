package p319f1;

import com.zijun.voicelib.llm.LlmConfig;
import p294e1.C13244d;
import p294e1.C13245e;
import p294e1.InterfaceC13249i;

/* JADX INFO: renamed from: f1.n */
/* JADX INFO: loaded from: classes.dex */
public class C13483n extends AbstractC13485p {

    /* JADX INFO: renamed from: k */
    public C13475f f75498k;

    /* JADX INFO: renamed from: l */
    public C13476g f75499l;

    /* JADX INFO: renamed from: f1.n$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f75500a;

        static {
            int[] iArr = new int[AbstractC13485p.b.values().length];
            f75500a = iArr;
            try {
                iArr[AbstractC13485p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75500a[AbstractC13485p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f75500a[AbstractC13485p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C13483n(C13245e c13245e) {
        super(c13245e);
        C13475f c13475f = new C13475f(this);
        this.f75498k = c13475f;
        this.f75499l = null;
        this.f75522h.f75467e = C13475f.a.TOP;
        this.f75523i.f75467e = C13475f.a.BOTTOM;
        c13475f.f75467e = C13475f.a.BASELINE;
        this.f75520f = 1;
    }

    @Override // p319f1.AbstractC13485p, p319f1.InterfaceC13473d
    /* JADX INFO: renamed from: a */
    public void mo72110a(InterfaceC13473d interfaceC13473d) {
        float f10;
        float fM71180x;
        float fM71180x2;
        int i10;
        int i11 = a.f75500a[this.f75524j.ordinal()];
        if (i11 == 1) {
            m72178p(interfaceC13473d);
        } else if (i11 == 2) {
            m72177o(interfaceC13473d);
        } else if (i11 == 3) {
            C13245e c13245e = this.f75516b;
            m72176n(interfaceC13473d, c13245e.f74485R, c13245e.f74489T, 1);
            return;
        }
        C13476g c13476g = this.f75519e;
        if (c13476g.f75465c && !c13476g.f75472j && this.f75518d == C13245e.b.MATCH_CONSTRAINT) {
            C13245e c13245e2 = this.f75516b;
            int i12 = c13245e2.f74543x;
            if (i12 == 2) {
                C13245e c13245eM71092M = c13245e2.m71092M();
                if (c13245eM71092M != null) {
                    C13476g c13476g2 = c13245eM71092M.f74507f.f75519e;
                    if (c13476g2.f75472j) {
                        this.f75519e.mo72135d((int) ((c13476g2.f75469g * this.f75516b.f74459E) + 0.5f));
                    }
                }
            } else if (i12 == 3 && c13245e2.f74505e.f75519e.f75472j) {
                int iM71182y = c13245e2.m71182y();
                if (iM71182y != -1) {
                    if (iM71182y == 0) {
                        C13245e c13245e3 = this.f75516b;
                        fM71180x2 = c13245e3.f74505e.f75519e.f75469g * c13245e3.m71180x();
                        i10 = (int) (fM71180x2 + 0.5f);
                    } else if (iM71182y != 1) {
                        i10 = 0;
                    } else {
                        C13245e c13245e4 = this.f75516b;
                        f10 = c13245e4.f74505e.f75519e.f75469g;
                        fM71180x = c13245e4.m71180x();
                    }
                    this.f75519e.mo72135d(i10);
                } else {
                    C13245e c13245e5 = this.f75516b;
                    f10 = c13245e5.f74505e.f75519e.f75469g;
                    fM71180x = c13245e5.m71180x();
                }
                fM71180x2 = f10 / fM71180x;
                i10 = (int) (fM71180x2 + 0.5f);
                this.f75519e.mo72135d(i10);
            }
        }
        C13475f c13475f = this.f75522h;
        if (c13475f.f75465c) {
            C13475f c13475f2 = this.f75523i;
            if (c13475f2.f75465c) {
                if (c13475f.f75472j && c13475f2.f75472j && this.f75519e.f75472j) {
                    return;
                }
                if (!this.f75519e.f75472j && this.f75518d == C13245e.b.MATCH_CONSTRAINT) {
                    C13245e c13245e6 = this.f75516b;
                    if (c13245e6.f74541w == 0 && !c13245e6.m71152m0()) {
                        C13475f c13475f3 = this.f75522h.f75474l.get(0);
                        C13475f c13475f4 = this.f75523i.f75474l.get(0);
                        int i13 = c13475f3.f75469g;
                        C13475f c13475f5 = this.f75522h;
                        int i14 = i13 + c13475f5.f75468f;
                        int i15 = c13475f4.f75469g + this.f75523i.f75468f;
                        c13475f5.mo72135d(i14);
                        this.f75523i.mo72135d(i15);
                        this.f75519e.mo72135d(i15 - i14);
                        return;
                    }
                }
                if (!this.f75519e.f75472j && this.f75518d == C13245e.b.MATCH_CONSTRAINT && this.f75515a == 1 && this.f75522h.f75474l.size() > 0 && this.f75523i.f75474l.size() > 0) {
                    C13475f c13475f6 = this.f75522h.f75474l.get(0);
                    int i16 = (this.f75523i.f75474l.get(0).f75469g + this.f75523i.f75468f) - (c13475f6.f75469g + this.f75522h.f75468f);
                    C13476g c13476g3 = this.f75519e;
                    int i17 = c13476g3.f75484m;
                    if (i16 < i17) {
                        c13476g3.mo72135d(i16);
                    } else {
                        c13476g3.mo72135d(i17);
                    }
                }
                if (this.f75519e.f75472j && this.f75522h.f75474l.size() > 0 && this.f75523i.f75474l.size() > 0) {
                    C13475f c13475f7 = this.f75522h.f75474l.get(0);
                    C13475f c13475f8 = this.f75523i.f75474l.get(0);
                    int i18 = c13475f7.f75469g + this.f75522h.f75468f;
                    int i19 = c13475f8.f75469g + this.f75523i.f75468f;
                    float fM71106T = this.f75516b.m71106T();
                    if (c13475f7 == c13475f8) {
                        i18 = c13475f7.f75469g;
                        i19 = c13475f8.f75469g;
                        fM71106T = 0.5f;
                    }
                    this.f75522h.mo72135d((int) (i18 + 0.5f + (((i19 - i18) - this.f75519e.f75469g) * fM71106T)));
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
            this.f75519e.mo72135d(c13245e.m71184z());
        }
        if (!this.f75519e.f75472j) {
            this.f75518d = this.f75516b.m71110V();
            if (this.f75516b.m71122b0()) {
                this.f75499l = new C13470a(this);
            }
            C13245e.b bVar = this.f75518d;
            if (bVar != C13245e.b.MATCH_CONSTRAINT) {
                if (bVar == C13245e.b.MATCH_PARENT && (c13245eM71092M2 = this.f75516b.m71092M()) != null && c13245eM71092M2.m71110V() == C13245e.b.FIXED) {
                    int iM71184z = (c13245eM71092M2.m71184z() - this.f75516b.f74485R.m71051f()) - this.f75516b.f74489T.m71051f();
                    m72169b(this.f75522h, c13245eM71092M2.f74507f.f75522h, this.f75516b.f74485R.m71051f());
                    m72169b(this.f75523i, c13245eM71092M2.f74507f.f75523i, -this.f75516b.f74489T.m71051f());
                    this.f75519e.mo72135d(iM71184z);
                    return;
                }
                if (this.f75518d == C13245e.b.FIXED) {
                    this.f75519e.mo72135d(this.f75516b.m71184z());
                }
            }
        } else if (this.f75518d == C13245e.b.MATCH_PARENT && (c13245eM71092M = this.f75516b.m71092M()) != null && c13245eM71092M.m71110V() == C13245e.b.FIXED) {
            m72169b(this.f75522h, c13245eM71092M.f74507f.f75522h, this.f75516b.f74485R.m71051f());
            m72169b(this.f75523i, c13245eM71092M.f74507f.f75523i, -this.f75516b.f74489T.m71051f());
            return;
        }
        C13476g c13476g = this.f75519e;
        boolean z10 = c13476g.f75472j;
        if (z10) {
            C13245e c13245e2 = this.f75516b;
            if (c13245e2.f74497a) {
                C13244d[] c13244dArr = c13245e2.f74495Y;
                C13244d c13244d = c13244dArr[2];
                C13244d c13244d2 = c13244d.f74436f;
                if (c13244d2 != null && c13244dArr[3].f74436f != null) {
                    if (c13245e2.m71152m0()) {
                        this.f75522h.f75468f = this.f75516b.f74495Y[2].m71051f();
                        this.f75523i.f75468f = -this.f75516b.f74495Y[3].m71051f();
                    } else {
                        C13475f c13475fM72172h = m72172h(this.f75516b.f74495Y[2]);
                        if (c13475fM72172h != null) {
                            m72169b(this.f75522h, c13475fM72172h, this.f75516b.f74495Y[2].m71051f());
                        }
                        C13475f c13475fM72172h2 = m72172h(this.f75516b.f74495Y[3]);
                        if (c13475fM72172h2 != null) {
                            m72169b(this.f75523i, c13475fM72172h2, -this.f75516b.f74495Y[3].m71051f());
                        }
                        this.f75522h.f75464b = true;
                        this.f75523i.f75464b = true;
                    }
                    if (this.f75516b.m71122b0()) {
                        m72169b(this.f75498k, this.f75522h, this.f75516b.m71163r());
                        return;
                    }
                    return;
                }
                if (c13244d2 != null) {
                    C13475f c13475fM72172h3 = m72172h(c13244d);
                    if (c13475fM72172h3 != null) {
                        m72169b(this.f75522h, c13475fM72172h3, this.f75516b.f74495Y[2].m71051f());
                        m72169b(this.f75523i, this.f75522h, this.f75519e.f75469g);
                        if (this.f75516b.m71122b0()) {
                            m72169b(this.f75498k, this.f75522h, this.f75516b.m71163r());
                            return;
                        }
                        return;
                    }
                    return;
                }
                C13244d c13244d3 = c13244dArr[3];
                if (c13244d3.f74436f != null) {
                    C13475f c13475fM72172h4 = m72172h(c13244d3);
                    if (c13475fM72172h4 != null) {
                        m72169b(this.f75523i, c13475fM72172h4, -this.f75516b.f74495Y[3].m71051f());
                        m72169b(this.f75522h, this.f75523i, -this.f75519e.f75469g);
                    }
                    if (this.f75516b.m71122b0()) {
                        m72169b(this.f75498k, this.f75522h, this.f75516b.m71163r());
                        return;
                    }
                    return;
                }
                C13244d c13244d4 = c13244dArr[4];
                if (c13244d4.f74436f != null) {
                    C13475f c13475fM72172h5 = m72172h(c13244d4);
                    if (c13475fM72172h5 != null) {
                        m72169b(this.f75498k, c13475fM72172h5, 0);
                        m72169b(this.f75522h, this.f75498k, -this.f75516b.m71163r());
                        m72169b(this.f75523i, this.f75522h, this.f75519e.f75469g);
                        return;
                    }
                    return;
                }
                if ((c13245e2 instanceof InterfaceC13249i) || c13245e2.m71092M() == null || this.f75516b.mo71161q(C13244d.a.CENTER).f74436f != null) {
                    return;
                }
                m72169b(this.f75522h, this.f75516b.m71092M().f74507f.f75522h, this.f75516b.m71120a0());
                m72169b(this.f75523i, this.f75522h, this.f75519e.f75469g);
                if (this.f75516b.m71122b0()) {
                    m72169b(this.f75498k, this.f75522h, this.f75516b.m71163r());
                    return;
                }
                return;
            }
        }
        if (z10 || this.f75518d != C13245e.b.MATCH_CONSTRAINT) {
            c13476g.m72133b(this);
        } else {
            C13245e c13245e3 = this.f75516b;
            int i10 = c13245e3.f74543x;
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
            } else if (i10 == 3 && !c13245e3.m71152m0()) {
                C13245e c13245e4 = this.f75516b;
                if (c13245e4.f74541w != 3) {
                    C13476g c13476g4 = c13245e4.f74505e.f75519e;
                    this.f75519e.f75474l.add(c13476g4);
                    c13476g4.f75473k.add(this.f75519e);
                    C13476g c13476g5 = this.f75519e;
                    c13476g5.f75464b = true;
                    c13476g5.f75473k.add(this.f75522h);
                    this.f75519e.f75473k.add(this.f75523i);
                }
            }
        }
        C13245e c13245e5 = this.f75516b;
        C13244d[] c13244dArr2 = c13245e5.f74495Y;
        C13244d c13244d5 = c13244dArr2[2];
        C13244d c13244d6 = c13244d5.f74436f;
        if (c13244d6 != null && c13244dArr2[3].f74436f != null) {
            if (c13245e5.m71152m0()) {
                this.f75522h.f75468f = this.f75516b.f74495Y[2].m71051f();
                this.f75523i.f75468f = -this.f75516b.f74495Y[3].m71051f();
            } else {
                C13475f c13475fM72172h6 = m72172h(this.f75516b.f74495Y[2]);
                C13475f c13475fM72172h7 = m72172h(this.f75516b.f74495Y[3]);
                if (c13475fM72172h6 != null) {
                    c13475fM72172h6.m72133b(this);
                }
                if (c13475fM72172h7 != null) {
                    c13475fM72172h7.m72133b(this);
                }
                this.f75524j = AbstractC13485p.b.CENTER;
            }
            if (this.f75516b.m71122b0()) {
                m72170c(this.f75498k, this.f75522h, 1, this.f75499l);
            }
        } else if (c13244d6 != null) {
            C13475f c13475fM72172h8 = m72172h(c13244d5);
            if (c13475fM72172h8 != null) {
                m72169b(this.f75522h, c13475fM72172h8, this.f75516b.f74495Y[2].m71051f());
                m72170c(this.f75523i, this.f75522h, 1, this.f75519e);
                if (this.f75516b.m71122b0()) {
                    m72170c(this.f75498k, this.f75522h, 1, this.f75499l);
                }
                C13245e.b bVar2 = this.f75518d;
                C13245e.b bVar3 = C13245e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f75516b.m71180x() > LlmConfig.TEMPERATURE_MIN) {
                    C13481l c13481l = this.f75516b.f74505e;
                    if (c13481l.f75518d == bVar3) {
                        c13481l.f75519e.f75473k.add(this.f75519e);
                        this.f75519e.f75474l.add(this.f75516b.f74505e.f75519e);
                        this.f75519e.f75463a = this;
                    }
                }
            }
        } else {
            C13244d c13244d7 = c13244dArr2[3];
            if (c13244d7.f74436f != null) {
                C13475f c13475fM72172h9 = m72172h(c13244d7);
                if (c13475fM72172h9 != null) {
                    m72169b(this.f75523i, c13475fM72172h9, -this.f75516b.f74495Y[3].m71051f());
                    m72170c(this.f75522h, this.f75523i, -1, this.f75519e);
                    if (this.f75516b.m71122b0()) {
                        m72170c(this.f75498k, this.f75522h, 1, this.f75499l);
                    }
                }
            } else {
                C13244d c13244d8 = c13244dArr2[4];
                if (c13244d8.f74436f != null) {
                    C13475f c13475fM72172h10 = m72172h(c13244d8);
                    if (c13475fM72172h10 != null) {
                        m72169b(this.f75498k, c13475fM72172h10, 0);
                        m72170c(this.f75522h, this.f75498k, -1, this.f75499l);
                        m72170c(this.f75523i, this.f75522h, 1, this.f75519e);
                    }
                } else if (!(c13245e5 instanceof InterfaceC13249i) && c13245e5.m71092M() != null) {
                    m72169b(this.f75522h, this.f75516b.m71092M().f74507f.f75522h, this.f75516b.m71120a0());
                    m72170c(this.f75523i, this.f75522h, 1, this.f75519e);
                    if (this.f75516b.m71122b0()) {
                        m72170c(this.f75498k, this.f75522h, 1, this.f75499l);
                    }
                    C13245e.b bVar4 = this.f75518d;
                    C13245e.b bVar5 = C13245e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f75516b.m71180x() > LlmConfig.TEMPERATURE_MIN) {
                        C13481l c13481l2 = this.f75516b.f74505e;
                        if (c13481l2.f75518d == bVar5) {
                            c13481l2.f75519e.f75473k.add(this.f75519e);
                            this.f75519e.f75474l.add(this.f75516b.f74505e.f75519e);
                            this.f75519e.f75463a = this;
                        }
                    }
                }
            }
        }
        if (this.f75519e.f75474l.size() == 0) {
            this.f75519e.f75465c = true;
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: e */
    public void mo72112e() {
        C13475f c13475f = this.f75522h;
        if (c13475f.f75472j) {
            this.f75516b.m71168s1(c13475f.f75469g);
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: f */
    public void mo72113f() {
        this.f75517c = null;
        this.f75522h.m72134c();
        this.f75523i.m72134c();
        this.f75498k.m72134c();
        this.f75519e.m72134c();
        this.f75521g = false;
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: m */
    public boolean mo72115m() {
        return this.f75518d != C13245e.b.MATCH_CONSTRAINT || this.f75516b.f74543x == 0;
    }

    /* JADX INFO: renamed from: q */
    public void m72158q() {
        this.f75521g = false;
        this.f75522h.m72134c();
        this.f75522h.f75472j = false;
        this.f75523i.m72134c();
        this.f75523i.f75472j = false;
        this.f75498k.m72134c();
        this.f75498k.f75472j = false;
        this.f75519e.f75472j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f75516b.m71175v();
    }
}
