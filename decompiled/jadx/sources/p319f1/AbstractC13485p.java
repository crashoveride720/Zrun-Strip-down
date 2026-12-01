package p319f1;

import p294e1.C13244d;
import p294e1.C13245e;

/* JADX INFO: renamed from: f1.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13485p implements InterfaceC13473d {

    /* JADX INFO: renamed from: a */
    public int f75515a;

    /* JADX INFO: renamed from: b */
    public C13245e f75516b;

    /* JADX INFO: renamed from: c */
    public C13482m f75517c;

    /* JADX INFO: renamed from: d */
    public C13245e.b f75518d;

    /* JADX INFO: renamed from: e */
    public C13476g f75519e = new C13476g(this);

    /* JADX INFO: renamed from: f */
    public int f75520f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f75521g = false;

    /* JADX INFO: renamed from: h */
    public C13475f f75522h = new C13475f(this);

    /* JADX INFO: renamed from: i */
    public C13475f f75523i = new C13475f(this);

    /* JADX INFO: renamed from: j */
    public b f75524j = b.NONE;

    /* JADX INFO: renamed from: f1.p$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f75525a;

        static {
            int[] iArr = new int[C13244d.a.values().length];
            f75525a = iArr;
            try {
                iArr[C13244d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75525a[C13244d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f75525a[C13244d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f75525a[C13244d.a.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f75525a[C13244d.a.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: f1.p$b */
    public enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public AbstractC13485p(C13245e c13245e) {
        this.f75516b = c13245e;
    }

    @Override // p319f1.InterfaceC13473d
    /* JADX INFO: renamed from: a */
    public void mo72110a(InterfaceC13473d interfaceC13473d) {
    }

    /* JADX INFO: renamed from: b */
    public final void m72169b(C13475f c13475f, C13475f c13475f2, int i10) {
        c13475f.f75474l.add(c13475f2);
        c13475f.f75468f = i10;
        c13475f2.f75473k.add(c13475f);
    }

    /* JADX INFO: renamed from: c */
    public final void m72170c(C13475f c13475f, C13475f c13475f2, int i10, C13476g c13476g) {
        c13475f.f75474l.add(c13475f2);
        c13475f.f75474l.add(this.f75519e);
        c13475f.f75470h = i10;
        c13475f.f75471i = c13476g;
        c13475f2.f75473k.add(c13475f);
        c13476g.f75473k.add(c13475f);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo72111d();

    /* JADX INFO: renamed from: e */
    public abstract void mo72112e();

    /* JADX INFO: renamed from: f */
    public abstract void mo72113f();

    /* JADX INFO: renamed from: g */
    public final int m72171g(int i10, int i11) {
        C13245e c13245e = this.f75516b;
        if (i11 == 0) {
            int i12 = c13245e.f74451A;
            int iMax = Math.max(c13245e.f74547z, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            int i13 = c13245e.f74457D;
            int iMax2 = Math.max(c13245e.f74455C, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: h */
    public final C13475f m72172h(C13244d c13244d) {
        C13244d c13244d2 = c13244d.f74436f;
        if (c13244d2 == null) {
            return null;
        }
        C13245e c13245e = c13244d2.f74434d;
        int i10 = a.f75525a[c13244d2.f74435e.ordinal()];
        if (i10 == 1) {
            return c13245e.f74505e.f75522h;
        }
        if (i10 == 2) {
            return c13245e.f74505e.f75523i;
        }
        if (i10 == 3) {
            return c13245e.f74507f.f75522h;
        }
        if (i10 == 4) {
            return c13245e.f74507f.f75498k;
        }
        if (i10 != 5) {
            return null;
        }
        return c13245e.f74507f.f75523i;
    }

    /* JADX INFO: renamed from: i */
    public final C13475f m72173i(C13244d c13244d, int i10) {
        C13244d c13244d2 = c13244d.f74436f;
        if (c13244d2 == null) {
            return null;
        }
        C13245e c13245e = c13244d2.f74434d;
        AbstractC13485p abstractC13485p = i10 == 0 ? c13245e.f74505e : c13245e.f74507f;
        int i11 = a.f75525a[c13244d2.f74435e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return abstractC13485p.f75523i;
        }
        return abstractC13485p.f75522h;
    }

    /* JADX INFO: renamed from: j */
    public long mo72114j() {
        C13476g c13476g = this.f75519e;
        if (c13476g.f75472j) {
            return c13476g.f75469g;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k */
    public boolean m72174k() {
        return this.f75521g;
    }

    /* JADX INFO: renamed from: l */
    public final void m72175l(int i10, int i11) {
        int i12 = this.f75515a;
        if (i12 == 0) {
            this.f75519e.mo72135d(m72171g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f75519e.mo72135d(Math.min(m72171g(this.f75519e.f75484m, i10), i11));
            return;
        }
        if (i12 == 2) {
            C13245e c13245eM71092M = this.f75516b.m71092M();
            if (c13245eM71092M != null) {
                C13476g c13476g = (i10 == 0 ? c13245eM71092M.f74505e : c13245eM71092M.f74507f).f75519e;
                if (c13476g.f75472j) {
                    C13245e c13245e = this.f75516b;
                    this.f75519e.mo72135d(m72171g((int) ((c13476g.f75469g * (i10 == 0 ? c13245e.f74453B : c13245e.f74459E)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        C13245e c13245e2 = this.f75516b;
        AbstractC13485p abstractC13485p = c13245e2.f74505e;
        C13245e.b bVar = abstractC13485p.f75518d;
        C13245e.b bVar2 = C13245e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && abstractC13485p.f75515a == 3) {
            C13483n c13483n = c13245e2.f74507f;
            if (c13483n.f75518d == bVar2 && c13483n.f75515a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            abstractC13485p = c13245e2.f74507f;
        }
        if (abstractC13485p.f75519e.f75472j) {
            float fM71180x = c13245e2.m71180x();
            C13476g c13476g2 = abstractC13485p.f75519e;
            this.f75519e.mo72135d(i10 == 1 ? (int) ((c13476g2.f75469g / fM71180x) + 0.5f) : (int) ((fM71180x * c13476g2.f75469g) + 0.5f));
        }
    }

    /* JADX INFO: renamed from: m */
    public abstract boolean mo72115m();

    /* JADX INFO: renamed from: n */
    public void m72176n(InterfaceC13473d interfaceC13473d, C13244d c13244d, C13244d c13244d2, int i10) {
        C13475f c13475fM72172h = m72172h(c13244d);
        C13475f c13475fM72172h2 = m72172h(c13244d2);
        if (c13475fM72172h.f75472j && c13475fM72172h2.f75472j) {
            int iM71051f = c13475fM72172h.f75469g + c13244d.m71051f();
            int iM71051f2 = c13475fM72172h2.f75469g - c13244d2.m71051f();
            int i11 = iM71051f2 - iM71051f;
            if (!this.f75519e.f75472j && this.f75518d == C13245e.b.MATCH_CONSTRAINT) {
                m72175l(i10, i11);
            }
            C13476g c13476g = this.f75519e;
            if (c13476g.f75472j) {
                if (c13476g.f75469g == i11) {
                    this.f75522h.mo72135d(iM71051f);
                    this.f75523i.mo72135d(iM71051f2);
                    return;
                }
                C13245e c13245e = this.f75516b;
                float fM71068A = i10 == 0 ? c13245e.m71068A() : c13245e.m71106T();
                if (c13475fM72172h == c13475fM72172h2) {
                    iM71051f = c13475fM72172h.f75469g;
                    iM71051f2 = c13475fM72172h2.f75469g;
                    fM71068A = 0.5f;
                }
                this.f75522h.mo72135d((int) (iM71051f + 0.5f + (((iM71051f2 - iM71051f) - this.f75519e.f75469g) * fM71068A)));
                this.f75523i.mo72135d(this.f75522h.f75469g + this.f75519e.f75469g);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m72177o(InterfaceC13473d interfaceC13473d) {
    }

    /* JADX INFO: renamed from: p */
    public void m72178p(InterfaceC13473d interfaceC13473d) {
    }
}
