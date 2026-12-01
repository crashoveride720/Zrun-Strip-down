package p035bp;

import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;

/* JADX INFO: renamed from: bp.m */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2044m {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC16567l<Object, Object> f9365a = new InterfaceC16567l() { // from class: bp.k
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C2044m.m8756d(obj);
        }
    };

    /* JADX INFO: renamed from: b */
    public static final InterfaceC16571p<Object, Object, Boolean> f9366b = new InterfaceC16571p() { // from class: bp.l
        @Override // no.InterfaceC16571p
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(C2044m.m8755c(obj, obj2));
        }
    };

    /* JADX INFO: renamed from: c */
    public static final boolean m8755c(Object obj, Object obj2) {
        return C15526s.m79938b(obj, obj2);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m8756d(Object obj) {
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC2026d<T> m8757e(InterfaceC2026d<? extends T> interfaceC2026d) {
        return interfaceC2026d instanceof InterfaceC2041k0 ? interfaceC2026d : m8758f(interfaceC2026d, f9365a, f9366b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static final <T> InterfaceC2026d<T> m8758f(InterfaceC2026d<? extends T> interfaceC2026d, InterfaceC16567l<? super T, ? extends Object> interfaceC16567l, InterfaceC16571p<Object, Object, Boolean> interfaceC16571p) {
        if (interfaceC2026d instanceof C2024c) {
            C2024c c2024c = (C2024c) interfaceC2026d;
            if (c2024c.f9306b == interfaceC16567l && c2024c.f9307c == interfaceC16571p) {
                return interfaceC2026d;
            }
        }
        return new C2024c(interfaceC2026d, interfaceC16567l, interfaceC16571p);
    }
}
