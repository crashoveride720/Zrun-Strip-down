package p567q2;

import java.util.List;
import kg.AbstractC15407z;

/* JADX INFO: renamed from: q2.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC17560g implements InterfaceC17561g0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC17569k0.c f89447a = new AbstractC17569k0.c();

    /* JADX INFO: renamed from: E */
    public final int m85652E() {
        AbstractC17569k0 abstractC17569k0Mo85676m = mo85676m();
        if (abstractC17569k0Mo85676m.m85736q()) {
            return -1;
        }
        return abstractC17569k0Mo85676m.mo72529l(mo85681t(), m85653F(), mo85683v());
    }

    /* JADX INFO: renamed from: F */
    public final int m85653F() {
        int iMo85682u = mo85682u();
        if (iMo85682u == 1) {
            return 0;
        }
        return iMo85682u;
    }

    /* JADX INFO: renamed from: G */
    public final void m85654G(List<C17590w> list) {
        mo85684y(list, true);
    }

    /* JADX INFO: renamed from: e */
    public final long m85655e() {
        AbstractC17569k0 abstractC17569k0Mo85676m = mo85676m();
        if (abstractC17569k0Mo85676m.m85736q()) {
            return -9223372036854775807L;
        }
        return abstractC17569k0Mo85676m.m85735n(mo85681t(), this.f89447a).m85761d();
    }

    /* JADX INFO: renamed from: g */
    public final int m85656g() {
        AbstractC17569k0 abstractC17569k0Mo85676m = mo85676m();
        if (abstractC17569k0Mo85676m.m85736q()) {
            return -1;
        }
        return abstractC17569k0Mo85676m.mo72527e(mo85681t(), m85653F(), mo85683v());
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: i */
    public final boolean mo85657i() {
        return m85656g() != -1;
    }

    @Override // p567q2.InterfaceC17561g0
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && mo85677n() && mo85675l() == 0;
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: k */
    public final boolean mo85658k() {
        AbstractC17569k0 abstractC17569k0Mo85676m = mo85676m();
        return !abstractC17569k0Mo85676m.m85736q() && abstractC17569k0Mo85676m.m85735n(mo85681t(), this.f89447a).f89545i;
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: p */
    public final boolean mo85659p() {
        return m85652E() != -1;
    }

    @Override // p567q2.InterfaceC17561g0
    public final void pause() {
        mo85673h(false);
    }

    @Override // p567q2.InterfaceC17561g0
    public final void play() {
        mo85673h(true);
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: s */
    public final boolean mo85660s() {
        AbstractC17569k0 abstractC17569k0Mo85676m = mo85676m();
        return !abstractC17569k0Mo85676m.m85736q() && abstractC17569k0Mo85676m.m85735n(mo85681t(), this.f89447a).f89544h;
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: w */
    public final boolean mo85661w() {
        AbstractC17569k0 abstractC17569k0Mo85676m = mo85676m();
        return !abstractC17569k0Mo85676m.m85736q() && abstractC17569k0Mo85676m.m85735n(mo85681t(), this.f89447a).m85763f();
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: x */
    public final void mo85662x() {
        mo85664A(0, Integer.MAX_VALUE);
    }

    @Override // p567q2.InterfaceC17561g0
    /* JADX INFO: renamed from: z */
    public final void mo85663z(C17590w c17590w) {
        m85654G(AbstractC15407z.m79720D(c17590w));
    }
}
