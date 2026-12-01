package p319f1;

import java.util.Iterator;
import p294e1.C13241a;
import p294e1.C13245e;

/* JADX INFO: renamed from: f1.k */
/* JADX INFO: loaded from: classes.dex */
public class C13480k extends AbstractC13485p {
    public C13480k(C13245e c13245e) {
        super(c13245e);
    }

    /* JADX INFO: renamed from: q */
    private void m72151q(C13475f c13475f) {
        this.f75522h.f75473k.add(c13475f);
        c13475f.f75474l.add(this.f75522h);
    }

    @Override // p319f1.AbstractC13485p, p319f1.InterfaceC13473d
    /* JADX INFO: renamed from: a */
    public void mo72110a(InterfaceC13473d interfaceC13473d) {
        C13241a c13241a = (C13241a) this.f75516b;
        int iM71027A1 = c13241a.m71027A1();
        Iterator<C13475f> it = this.f75522h.f75474l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = it.next().f75469g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (iM71027A1 == 0 || iM71027A1 == 2) {
            this.f75522h.mo72135d(i11 + c13241a.m71028B1());
        } else {
            this.f75522h.mo72135d(i10 + c13241a.m71028B1());
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: d */
    public void mo72111d() {
        C13245e c13245e = this.f75516b;
        if (c13245e instanceof C13241a) {
            this.f75522h.f75464b = true;
            C13241a c13241a = (C13241a) c13245e;
            int iM71027A1 = c13241a.m71027A1();
            boolean zM71040z1 = c13241a.m71040z1();
            int i10 = 0;
            if (iM71027A1 == 0) {
                this.f75522h.f75467e = C13475f.a.LEFT;
                while (i10 < c13241a.f74638W0) {
                    C13245e c13245e2 = c13241a.f74637V0[i10];
                    if (zM71040z1 || c13245e2.m71114X() != 8) {
                        C13475f c13475f = c13245e2.f74505e.f75522h;
                        c13475f.f75473k.add(this.f75522h);
                        this.f75522h.f75474l.add(c13475f);
                    }
                    i10++;
                }
                m72151q(this.f75516b.f74505e.f75522h);
                m72151q(this.f75516b.f74505e.f75523i);
                return;
            }
            if (iM71027A1 == 1) {
                this.f75522h.f75467e = C13475f.a.RIGHT;
                while (i10 < c13241a.f74638W0) {
                    C13245e c13245e3 = c13241a.f74637V0[i10];
                    if (zM71040z1 || c13245e3.m71114X() != 8) {
                        C13475f c13475f2 = c13245e3.f74505e.f75523i;
                        c13475f2.f75473k.add(this.f75522h);
                        this.f75522h.f75474l.add(c13475f2);
                    }
                    i10++;
                }
                m72151q(this.f75516b.f74505e.f75522h);
                m72151q(this.f75516b.f74505e.f75523i);
                return;
            }
            if (iM71027A1 == 2) {
                this.f75522h.f75467e = C13475f.a.TOP;
                while (i10 < c13241a.f74638W0) {
                    C13245e c13245e4 = c13241a.f74637V0[i10];
                    if (zM71040z1 || c13245e4.m71114X() != 8) {
                        C13475f c13475f3 = c13245e4.f74507f.f75522h;
                        c13475f3.f75473k.add(this.f75522h);
                        this.f75522h.f75474l.add(c13475f3);
                    }
                    i10++;
                }
                m72151q(this.f75516b.f74507f.f75522h);
                m72151q(this.f75516b.f74507f.f75523i);
                return;
            }
            if (iM71027A1 != 3) {
                return;
            }
            this.f75522h.f75467e = C13475f.a.BOTTOM;
            while (i10 < c13241a.f74638W0) {
                C13245e c13245e5 = c13241a.f74637V0[i10];
                if (zM71040z1 || c13245e5.m71114X() != 8) {
                    C13475f c13475f4 = c13245e5.f74507f.f75523i;
                    c13475f4.f75473k.add(this.f75522h);
                    this.f75522h.f75474l.add(c13475f4);
                }
                i10++;
            }
            m72151q(this.f75516b.f74507f.f75522h);
            m72151q(this.f75516b.f74507f.f75523i);
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: e */
    public void mo72112e() {
        C13245e c13245e = this.f75516b;
        if (c13245e instanceof C13241a) {
            int iM71027A1 = ((C13241a) c13245e).m71027A1();
            if (iM71027A1 == 0 || iM71027A1 == 1) {
                this.f75516b.m71165r1(this.f75522h.f75469g);
            } else {
                this.f75516b.m71168s1(this.f75522h.f75469g);
            }
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: f */
    public void mo72113f() {
        this.f75517c = null;
        this.f75522h.m72134c();
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: m */
    public boolean mo72115m() {
        return false;
    }
}
