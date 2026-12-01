package p766yo;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import no.InterfaceC16571p;

/* JADX INFO: renamed from: yo.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20812a<T> extends C20855i2 implements InterfaceC20820b2, InterfaceC2014e<T>, InterfaceC20877n0 {

    /* JADX INFO: renamed from: c */
    public final InterfaceC2018i f102018c;

    public AbstractC20812a(InterfaceC2018i interfaceC2018i, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            m97902h0((InterfaceC20820b2) interfaceC2018i.mo6504j(InterfaceC20820b2.f102024q1));
        }
        this.f102018c = interfaceC2018i.mo6503f1(this);
    }

    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: I */
    public String mo97754I() {
        return C20893r0.m98038a(this) + " was cancelled";
    }

    /* JADX INFO: renamed from: R0 */
    public void mo70814R0(Object obj) {
        mo70817y(obj);
    }

    /* JADX INFO: renamed from: S0 */
    public void mo7143S0(Throwable th2, boolean z10) {
    }

    /* JADX INFO: renamed from: T0 */
    public void mo7144T0(T t10) {
    }

    /* JADX INFO: renamed from: U0 */
    public final <R> void m97755U0(EnumC20885p0 enumC20885p0, R r10, InterfaceC16571p<? super R, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p) {
        enumC20885p0.m98032b(interfaceC16571p, r10, this);
    }

    @Override // p766yo.InterfaceC20877n0
    /* JADX INFO: renamed from: Z */
    public InterfaceC2018i mo5312Z() {
        return this.f102018c;
    }

    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: g0 */
    public final void mo97756g0(Throwable th2) {
        C20868l0.m97957a(this.f102018c, th2);
    }

    @Override // bo.InterfaceC2014e
    public final InterfaceC2018i getContext() {
        return this.f102018c;
    }

    @Override // p766yo.C20855i2, p766yo.InterfaceC20820b2
    public boolean isActive() {
        return super.isActive();
    }

    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: r0 */
    public String mo97757r0() {
        String strM97852e = C20848h0.m97852e(this.f102018c);
        if (strM97852e == null) {
            return super.mo97757r0();
        }
        return "\"" + strM97852e + "\":" + super.mo97757r0();
    }

    @Override // bo.InterfaceC2014e
    public final void resumeWith(Object obj) {
        Object objM97909q0 = m97909q0(C20823c0.m97785b(obj));
        if (objM97909q0 == C20860j2.f102072b) {
            return;
        }
        mo70814R0(objM97909q0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p766yo.C20855i2
    /* JADX INFO: renamed from: w0 */
    public final void mo97758w0(Object obj) {
        if (!(obj instanceof C20813a0)) {
            mo7144T0(obj);
        } else {
            C20813a0 c20813a0 = (C20813a0) obj;
            mo7143S0(c20813a0.f102020a, c20813a0.m97760a());
        }
    }
}
