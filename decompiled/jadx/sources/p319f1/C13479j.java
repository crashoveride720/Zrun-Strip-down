package p319f1;

import p294e1.C13245e;
import p294e1.C13248h;

/* JADX INFO: renamed from: f1.j */
/* JADX INFO: loaded from: classes.dex */
public class C13479j extends AbstractC13485p {
    public C13479j(C13245e c13245e) {
        super(c13245e);
        c13245e.f74505e.mo72113f();
        c13245e.f74507f.mo72113f();
        this.f75520f = ((C13248h) c13245e).m71285x1();
    }

    @Override // p319f1.AbstractC13485p, p319f1.InterfaceC13473d
    /* JADX INFO: renamed from: a */
    public void mo72110a(InterfaceC13473d interfaceC13473d) {
        C13475f c13475f = this.f75522h;
        if (c13475f.f75465c && !c13475f.f75472j) {
            this.f75522h.mo72135d((int) ((c13475f.f75474l.get(0).f75469g * ((C13248h) this.f75516b).m71278A1()) + 0.5f));
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: d */
    public void mo72111d() {
        C13248h c13248h = (C13248h) this.f75516b;
        int iM71286y1 = c13248h.m71286y1();
        int iM71287z1 = c13248h.m71287z1();
        c13248h.m71278A1();
        if (c13248h.m71285x1() == 1) {
            if (iM71286y1 != -1) {
                this.f75522h.f75474l.add(this.f75516b.f74502c0.f74505e.f75522h);
                this.f75516b.f74502c0.f74505e.f75522h.f75473k.add(this.f75522h);
                this.f75522h.f75468f = iM71286y1;
            } else {
                C13475f c13475f = this.f75522h;
                if (iM71287z1 != -1) {
                    c13475f.f75474l.add(this.f75516b.f74502c0.f74505e.f75523i);
                    this.f75516b.f74502c0.f74505e.f75523i.f75473k.add(this.f75522h);
                    this.f75522h.f75468f = -iM71287z1;
                } else {
                    c13475f.f75464b = true;
                    c13475f.f75474l.add(this.f75516b.f74502c0.f74505e.f75523i);
                    this.f75516b.f74502c0.f74505e.f75523i.f75473k.add(this.f75522h);
                }
            }
            m72150q(this.f75516b.f74505e.f75522h);
            m72150q(this.f75516b.f74505e.f75523i);
            return;
        }
        if (iM71286y1 != -1) {
            this.f75522h.f75474l.add(this.f75516b.f74502c0.f74507f.f75522h);
            this.f75516b.f74502c0.f74507f.f75522h.f75473k.add(this.f75522h);
            this.f75522h.f75468f = iM71286y1;
        } else {
            C13475f c13475f2 = this.f75522h;
            if (iM71287z1 != -1) {
                c13475f2.f75474l.add(this.f75516b.f74502c0.f74507f.f75523i);
                this.f75516b.f74502c0.f74507f.f75523i.f75473k.add(this.f75522h);
                this.f75522h.f75468f = -iM71287z1;
            } else {
                c13475f2.f75464b = true;
                c13475f2.f75474l.add(this.f75516b.f74502c0.f74507f.f75523i);
                this.f75516b.f74502c0.f74507f.f75523i.f75473k.add(this.f75522h);
            }
        }
        m72150q(this.f75516b.f74507f.f75522h);
        m72150q(this.f75516b.f74507f.f75523i);
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: e */
    public void mo72112e() {
        int iM71285x1 = ((C13248h) this.f75516b).m71285x1();
        C13245e c13245e = this.f75516b;
        if (iM71285x1 == 1) {
            c13245e.m71165r1(this.f75522h.f75469g);
        } else {
            c13245e.m71168s1(this.f75522h.f75469g);
        }
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: f */
    public void mo72113f() {
        this.f75522h.m72134c();
    }

    @Override // p319f1.AbstractC13485p
    /* JADX INFO: renamed from: m */
    public boolean mo72115m() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final void m72150q(C13475f c13475f) {
        this.f75522h.f75473k.add(c13475f);
        c13475f.f75474l.add(this.f75522h);
    }
}
