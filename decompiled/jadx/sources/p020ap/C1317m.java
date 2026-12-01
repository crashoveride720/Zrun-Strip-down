package p020ap;

import bo.InterfaceC2018i;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import no.InterfaceC16567l;
import p290dp.AbstractC13179b0;
import p290dp.C13218x;
import p739xn.C20221e0;
import p766yo.C20850h2;
import p766yo.InterfaceC20861j3;

/* JADX INFO: renamed from: ap.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C1317m<E> extends AbstractC13179b0<C1317m<E>> {

    /* JADX INFO: renamed from: e */
    public final C1309e<E> f6206e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicReferenceArray f6207f;

    public C1317m(long j10, C1317m<E> c1317m, C1309e<E> c1309e, int i10) {
        super(j10, c1317m, i10);
        this.f6206e = c1309e;
        this.f6207f = new AtomicReferenceArray(C1310f.f6179b * 2);
    }

    /* JADX INFO: renamed from: A */
    public final E m7121A(int i10) {
        return (E) m7134z().get(i10 * 2);
    }

    /* JADX INFO: renamed from: B */
    public final Object m7122B(int i10) {
        return m7134z().get((i10 * 2) + 1);
    }

    /* JADX INFO: renamed from: C */
    public final void m7123C(int i10, boolean z10) {
        if (z10) {
            m7133y().m7038j1((this.f74279c * ((long) C1310f.f6179b)) + ((long) i10));
        }
        m70824t();
    }

    /* JADX INFO: renamed from: D */
    public final E m7124D(int i10) {
        E eM7121A = m7121A(i10);
        m7131w(i10);
        return eM7121A;
    }

    /* JADX INFO: renamed from: E */
    public final void m7125E(int i10, Object obj) {
        m7134z().set(i10 * 2, obj);
    }

    /* JADX INFO: renamed from: F */
    public final void m7126F(int i10, Object obj) {
        m7134z().set((i10 * 2) + 1, obj);
    }

    /* JADX INFO: renamed from: G */
    public final void m7127G(int i10, E e10) {
        m7125E(i10, e10);
    }

    @Override // p290dp.AbstractC13179b0
    /* JADX INFO: renamed from: r */
    public int mo7128r() {
        return C1310f.f6179b;
    }

    @Override // p290dp.AbstractC13179b0
    /* JADX INFO: renamed from: s */
    public void mo7129s(int i10, Throwable th2, InterfaceC2018i interfaceC2018i) throws IllegalAccessException, InvocationTargetException {
        InterfaceC16567l<E, C20221e0> interfaceC16567l;
        InterfaceC16567l<E, C20221e0> interfaceC16567l2;
        int i11 = C1310f.f6179b;
        boolean z10 = i10 >= i11;
        if (z10) {
            i10 -= i11;
        }
        E eM7121A = m7121A(i10);
        while (true) {
            Object objM7122B = m7122B(i10);
            if ((objM7122B instanceof InterfaceC20861j3) || (objM7122B instanceof C1305a0)) {
                if (m7130v(i10, objM7122B, z10 ? C1310f.f6187j : C1310f.f6188k)) {
                    m7131w(i10);
                    m7123C(i10, !z10);
                    if (!z10 || (interfaceC16567l = m7133y().f6163b) == null) {
                        return;
                    }
                    C13218x.m70974a(interfaceC16567l, eM7121A, interfaceC2018i);
                    return;
                }
            } else {
                if (objM7122B == C1310f.f6187j || objM7122B == C1310f.f6188k) {
                    break;
                }
                if (objM7122B != C1310f.f6184g && objM7122B != C1310f.f6183f) {
                    if (objM7122B == C1310f.f6186i || objM7122B == C1310f.f6181d || objM7122B == C1310f.m7097z()) {
                        return;
                    }
                    C20850h2.m97858a("unexpected state: ", objM7122B);
                    return;
                }
            }
        }
        m7131w(i10);
        if (!z10 || (interfaceC16567l2 = m7133y().f6163b) == null) {
            return;
        }
        C13218x.m70974a(interfaceC16567l2, eM7121A, interfaceC2018i);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m7130v(int i10, Object obj, Object obj2) {
        return C1316l.m7120a(m7134z(), (i10 * 2) + 1, obj, obj2);
    }

    /* JADX INFO: renamed from: w */
    public final void m7131w(int i10) {
        m7125E(i10, null);
    }

    /* JADX INFO: renamed from: x */
    public final Object m7132x(int i10, Object obj) {
        return m7134z().getAndSet((i10 * 2) + 1, obj);
    }

    /* JADX INFO: renamed from: y */
    public final C1309e<E> m7133y() {
        C1309e<E> c1309e = this.f6206e;
        c1309e.getClass();
        return c1309e;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ AtomicReferenceArray m7134z() {
        return this.f6207f;
    }
}
