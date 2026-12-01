package p766yo;

import bo.InterfaceC2018i;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15521p;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.f2 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C20840f2 {

    /* JADX INFO: renamed from: yo.f2$a */
    public /* synthetic */ class a extends C15521p implements InterfaceC16567l<Throwable, C20221e0> {
        public a(Object obj) {
            super(1, obj, AbstractC20845g2.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m97830i(Throwable th2) {
            ((AbstractC20845g2) this.receiver).mo97767w(th2);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m97830i(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC20920y m97819a(InterfaceC20820b2 interfaceC20820b2) {
        return new C20830d2(interfaceC20820b2);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20920y m97820b(InterfaceC20820b2 interfaceC20820b2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC20820b2 = null;
        }
        return C20835e2.m97807a(interfaceC20820b2);
    }

    /* JADX INFO: renamed from: c */
    public static final void m97821c(InterfaceC2018i interfaceC2018i, CancellationException cancellationException) {
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) interfaceC2018i.mo6504j(InterfaceC20820b2.f102024q1);
        if (interfaceC20820b2 != null) {
            interfaceC20820b2.mo7028e(cancellationException);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m97822d(InterfaceC2018i interfaceC2018i, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        C20835e2.m97809c(interfaceC2018i, cancellationException);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC20844g1 m97823e(InterfaceC20820b2 interfaceC20820b2, InterfaceC20844g1 interfaceC20844g1) {
        return m97828j(interfaceC20820b2, false, new C20854i1(interfaceC20844g1), 1, null);
    }

    /* JADX INFO: renamed from: f */
    public static final void m97824f(InterfaceC2018i interfaceC2018i) {
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) interfaceC2018i.mo6504j(InterfaceC20820b2.f102024q1);
        if (interfaceC20820b2 != null) {
            C20835e2.m97813g(interfaceC20820b2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m97825g(InterfaceC20820b2 interfaceC20820b2) {
        if (!interfaceC20820b2.isActive()) {
            throw interfaceC20820b2.mo76747F();
        }
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC20820b2 m97826h(InterfaceC2018i interfaceC2018i) {
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) interfaceC2018i.mo6504j(InterfaceC20820b2.f102024q1);
        if (interfaceC20820b2 != null) {
            return interfaceC20820b2;
        }
        C20850h2.m97858a("Current context doesn't contain Job in it: ", interfaceC2018i);
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC20844g1 m97827i(InterfaceC20820b2 interfaceC20820b2, boolean z10, AbstractC20845g2 abstractC20845g2) {
        return interfaceC20820b2 instanceof C20855i2 ? ((C20855i2) interfaceC20820b2).m97904j0(z10, abstractC20845g2) : interfaceC20820b2.mo76752x0(abstractC20845g2.mo97766v(), z10, new a(abstractC20845g2));
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ InterfaceC20844g1 m97828j(InterfaceC20820b2 interfaceC20820b2, boolean z10, AbstractC20845g2 abstractC20845g2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return C20835e2.m97815i(interfaceC20820b2, z10, abstractC20845g2);
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m97829k(InterfaceC2018i interfaceC2018i) {
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) interfaceC2018i.mo6504j(InterfaceC20820b2.f102024q1);
        if (interfaceC20820b2 != null) {
            return interfaceC20820b2.isActive();
        }
        return true;
    }
}
