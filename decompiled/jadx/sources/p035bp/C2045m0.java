package p035bp;

import bo.InterfaceC2018i;
import p020ap.EnumC1304a;
import p267cp.C12900t;
import p290dp.C13185e0;

/* JADX INFO: renamed from: bp.m0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2045m0 {

    /* JADX INFO: renamed from: a */
    public static final C13185e0 f9367a = new C13185e0("NONE");

    /* JADX INFO: renamed from: b */
    public static final C13185e0 f9368b = new C13185e0("PENDING");

    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC2058w<T> m8759a(T t10) {
        if (t10 == null) {
            t10 = (T) C12900t.f73137a;
        }
        return new C2043l0(t10);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC2026d<T> m8762d(InterfaceC2041k0<? extends T> interfaceC2041k0, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || enumC1304a != EnumC1304a.DROP_OLDEST) ? C2025c0.m8679e(interfaceC2041k0, interfaceC2018i, i10, enumC1304a) : interfaceC2041k0;
    }
}
