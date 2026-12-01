package p766yo;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import java.util.concurrent.CancellationException;
import no.InterfaceC16571p;
import p290dp.C13177a0;
import p290dp.C13184e;
import p314eo.C13437h;
import p315ep.C13444b;

/* JADX INFO: renamed from: yo.o0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20881o0 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC20877n0 m98017a(InterfaceC2018i interfaceC2018i) {
        if (interfaceC2018i.mo6504j(InterfaceC20820b2.f102024q1) == null) {
            interfaceC2018i = interfaceC2018i.mo6503f1(C20840f2.m97820b(null, 1, null));
        }
        return new C13184e(interfaceC2018i);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20877n0 m98018b() {
        return new C13184e(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97805c()));
    }

    /* JADX INFO: renamed from: c */
    public static final void m98019c(InterfaceC20877n0 interfaceC20877n0, CancellationException cancellationException) {
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20820b2.f102024q1);
        if (interfaceC20820b2 != null) {
            interfaceC20820b2.mo7028e(cancellationException);
        } else {
            C20850h2.m97858a("Scope cannot be cancelled because it does not have a job: ", interfaceC20877n0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m98020d(InterfaceC20877n0 interfaceC20877n0, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        m98019c(interfaceC20877n0, cancellationException);
    }

    /* JADX INFO: renamed from: e */
    public static final <R> Object m98021e(InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super R> interfaceC2014e) {
        C13177a0 c13177a0 = new C13177a0(interfaceC2014e.getContext(), interfaceC2014e);
        Object objM71981d = C13444b.m71981d(c13177a0, c13177a0, interfaceC16571p);
        if (objM71981d == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM71981d;
    }

    /* JADX INFO: renamed from: f */
    public static final void m98022f(InterfaceC20877n0 interfaceC20877n0) {
        C20835e2.m97812f(interfaceC20877n0.mo5312Z());
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m98023g(InterfaceC20877n0 interfaceC20877n0) {
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20820b2.f102024q1);
        if (interfaceC20820b2 != null) {
            return interfaceC20820b2.isActive();
        }
        return true;
    }
}
