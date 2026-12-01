package p640tb;

/* JADX INFO: renamed from: tb.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18770e implements InterfaceC18838r2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC18809l3.d f95331a = new AbstractC18809l3.d();

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: B */
    public final boolean mo91057B(int i10) {
        return mo91525I().m91561c(i10);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: F */
    public final void mo91058F() {
        if (mo91547m().m91354u() || mo91539b()) {
            return;
        }
        if (mo91070i()) {
            m91067e0();
        } else if (mo91074w() && mo91071k()) {
            m91065c0();
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: U */
    public final void mo91059U() {
        m91068f0(mo91531P());
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: V */
    public final void mo91060V() {
        m91068f0(-mo91537X());
    }

    /* JADX INFO: renamed from: Y */
    public final long m91061Y() {
        AbstractC18809l3 abstractC18809l3Mo91547m = mo91547m();
        if (abstractC18809l3Mo91547m.m91354u()) {
            return -9223372036854775807L;
        }
        return abstractC18809l3Mo91547m.m91353r(mo91552t(), this.f95331a).m91385f();
    }

    /* JADX INFO: renamed from: Z */
    public final int m91062Z() {
        AbstractC18809l3 abstractC18809l3Mo91547m = mo91547m();
        if (abstractC18809l3Mo91547m.m91354u()) {
            return -1;
        }
        return abstractC18809l3Mo91547m.mo88171i(mo91552t(), m91064b0(), mo91554v());
    }

    /* JADX INFO: renamed from: a0 */
    public final int m91063a0() {
        AbstractC18809l3 abstractC18809l3Mo91547m = mo91547m();
        if (abstractC18809l3Mo91547m.m91354u()) {
            return -1;
        }
        return abstractC18809l3Mo91547m.mo88173p(mo91552t(), m91064b0(), mo91554v());
    }

    /* JADX INFO: renamed from: b0 */
    public final int m91064b0() {
        int iMo91553u = mo91553u();
        if (iMo91553u == 1) {
            return 0;
        }
        return iMo91553u;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m91065c0() {
        m91066d0(mo91552t());
    }

    /* JADX INFO: renamed from: d0 */
    public final void m91066d0(int i10) {
        mo91524H(i10, -9223372036854775807L);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m91067e0() {
        int iM91062Z = m91062Z();
        if (iM91062Z != -1) {
            m91066d0(iM91062Z);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m91068f0(long j10) {
        long currentPosition = getCurrentPosition() + j10;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        seekTo(Math.max(currentPosition, 0L));
    }

    /* JADX INFO: renamed from: g0 */
    public final void m91069g0() {
        int iM91063a0 = m91063a0();
        if (iM91063a0 != -1) {
            m91066d0(iM91063a0);
        }
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: i */
    public final boolean mo91070i() {
        return m91062Z() != -1;
    }

    @Override // p640tb.InterfaceC18838r2
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && mo91548n() && mo91546l() == 0;
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: k */
    public final boolean mo91071k() {
        AbstractC18809l3 abstractC18809l3Mo91547m = mo91547m();
        return !abstractC18809l3Mo91547m.m91354u() && abstractC18809l3Mo91547m.m91353r(mo91552t(), this.f95331a).f95562i;
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: p */
    public final boolean mo91072p() {
        return m91063a0() != -1;
    }

    @Override // p640tb.InterfaceC18838r2
    public final void pause() {
        mo91544h(false);
    }

    @Override // p640tb.InterfaceC18838r2
    public final void play() {
        mo91544h(true);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: s */
    public final boolean mo91073s() {
        AbstractC18809l3 abstractC18809l3Mo91547m = mo91547m();
        return !abstractC18809l3Mo91547m.m91354u() && abstractC18809l3Mo91547m.m91353r(mo91552t(), this.f95331a).f95561h;
    }

    @Override // p640tb.InterfaceC18838r2
    public final void seekTo(long j10) {
        mo91524H(mo91552t(), j10);
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: w */
    public final boolean mo91074w() {
        AbstractC18809l3 abstractC18809l3Mo91547m = mo91547m();
        return !abstractC18809l3Mo91547m.m91354u() && abstractC18809l3Mo91547m.m91353r(mo91552t(), this.f95331a).m91386g();
    }

    @Override // p640tb.InterfaceC18838r2
    /* JADX INFO: renamed from: z */
    public final void mo91075z() {
        if (mo91547m().m91354u() || mo91539b()) {
            return;
        }
        boolean zMo91072p = mo91072p();
        if (mo91074w() && !mo91073s()) {
            if (zMo91072p) {
                m91069g0();
            }
        } else if (!zMo91072p || getCurrentPosition() > mo91527L()) {
            seekTo(0L);
        } else {
            m91069g0();
        }
    }
}
