package p020ap;

import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15512k0;
import no.InterfaceC16567l;
import okhttp3.C16879c;
import p290dp.C13213s0;
import p290dp.C13218x;
import p614rp.C18254u0;
import p739xn.C20220e;
import p739xn.C20221e0;

/* JADX INFO: renamed from: ap.r */
/* JADX INFO: loaded from: classes5.dex */
public class C1322r<E> extends C1309e<E> {

    /* JADX INFO: renamed from: m */
    public final int f6208m;

    /* JADX INFO: renamed from: n */
    public final EnumC1304a f6209n;

    public C1322r(int i10, EnumC1304a enumC1304a, InterfaceC16567l<? super E, C20221e0> interfaceC16567l) {
        super(i10, interfaceC16567l);
        this.f6208m = i10;
        this.f6209n = enumC1304a;
        if (enumC1304a == EnumC1304a.SUSPEND) {
            C16879c.m84289a("This implementation does not support suspension for senders, use ", C15512k0.m79893b(C1309e.class).mo79884h(), " instead");
            throw null;
        }
        if (i10 >= 1) {
            return;
        }
        C18254u0.m88793a("Buffered channel capacity must be at least 1, but ", i10, " was specified");
        throw null;
    }

    /* JADX INFO: renamed from: k1 */
    public static /* synthetic */ <E> Object m7137k1(C1322r<E> c1322r, E e10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C13213s0 c13213s0M70976c;
        Object objM7139m1 = c1322r.m7139m1(e10, true);
        if (!(objM7139m1 instanceof C1315k.a)) {
            return C20221e0.f100007a;
        }
        C1315k.m7109e(objM7139m1);
        InterfaceC16567l<E, C20221e0> interfaceC16567l = c1322r.f6163b;
        if (interfaceC16567l == null || (c13213s0M70976c = C13218x.m70976c(interfaceC16567l, e10, null, 2, null)) == null) {
            throw c1322r.m7033g0();
        }
        C20220e.m95598a(c13213s0M70976c, c1322r.m7033g0());
        throw c13213s0M70976c;
    }

    @Override // p020ap.C1309e, p020ap.InterfaceC1328x
    /* JADX INFO: renamed from: a */
    public Object mo7021a(E e10) {
        return m7139m1(e10, false);
    }

    /* JADX INFO: renamed from: l1 */
    public final Object m7138l1(E e10, boolean z10) {
        InterfaceC16567l<E, C20221e0> interfaceC16567l;
        C13213s0 c13213s0M70976c;
        Object objMo7021a = super.mo7021a(e10);
        if (C1315k.m7114j(objMo7021a) || C1315k.m7112h(objMo7021a)) {
            return objMo7021a;
        }
        if (!z10 || (interfaceC16567l = this.f6163b) == null || (c13213s0M70976c = C13218x.m70976c(interfaceC16567l, e10, null, 2, null)) == null) {
            return C1315k.f6202b.m7119c(C20221e0.f100007a);
        }
        throw c13213s0M70976c;
    }

    /* JADX INFO: renamed from: m1 */
    public final Object m7139m1(E e10, boolean z10) {
        return this.f6209n == EnumC1304a.DROP_LATEST ? m7138l1(e10, z10) : m7022a1(e10);
    }

    @Override // p020ap.C1309e, p020ap.InterfaceC1328x
    /* JADX INFO: renamed from: t */
    public Object mo7048t(E e10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m7137k1(this, e10, interfaceC2014e);
    }

    @Override // p020ap.C1309e
    /* JADX INFO: renamed from: v0 */
    public boolean mo7051v0() {
        return this.f6209n == EnumC1304a.DROP_OLDEST;
    }
}
