package p022b0;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import p038c0.C2080n;
import p484n0.C16373c;

/* JADX INFO: renamed from: b0.t0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1420t0 {

    /* JADX INFO: renamed from: b0.t0$a */
    public static abstract class a<T> {
        /* JADX INFO: renamed from: a */
        public static <T> a<T> m7581a(String str, Class<?> cls) {
            return m7582b(str, cls, null);
        }

        /* JADX INFO: renamed from: b */
        public static <T> a<T> m7582b(String str, Class<?> cls, Object obj) {
            return new C1353d(str, cls, obj);
        }

        /* JADX INFO: renamed from: c */
        public abstract String mo7242c();

        /* JADX INFO: renamed from: d */
        public abstract Object mo7243d();

        /* JADX INFO: renamed from: e */
        public abstract Class<T> mo7244e();
    }

    /* JADX INFO: renamed from: b0.t0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo7583a(a<?> aVar);
    }

    /* JADX INFO: renamed from: b0.t0$c */
    public enum c {
        ALWAYS_OVERRIDE,
        HIGH_PRIORITY_REQUIRED,
        REQUIRED,
        OPTIONAL
    }

    /* JADX INFO: renamed from: Q */
    static void m7578Q(C1425u1 c1425u1, InterfaceC1420t0 interfaceC1420t0, InterfaceC1420t0 interfaceC1420t1, a<?> aVar) {
        if (!Objects.equals(aVar, InterfaceC1385k1.f6393r)) {
            c1425u1.mo7585R(aVar, interfaceC1420t1.mo7349d(aVar), interfaceC1420t1.mo7351f(aVar));
            return;
        }
        C16373c c16373c = (C16373c) interfaceC1420t1.mo7353h(aVar, null);
        c1425u1.mo7585R(aVar, interfaceC1420t1.mo7349d(aVar), C2080n.m8931a((C16373c) interfaceC1420t0.mo7353h(aVar, null), c16373c));
    }

    /* JADX INFO: renamed from: U */
    static boolean m7579U(c cVar, c cVar2) {
        c cVar3 = c.REQUIRED;
        return cVar == cVar3 && cVar2 == cVar3;
    }

    /* JADX INFO: renamed from: z */
    static InterfaceC1420t0 m7580z(InterfaceC1420t0 interfaceC1420t0, InterfaceC1420t0 interfaceC1420t1) {
        if (interfaceC1420t0 == null && interfaceC1420t1 == null) {
            return C1445z1.m7645Z();
        }
        C1425u1 c1425u1M7594c0 = interfaceC1420t1 != null ? C1425u1.m7594c0(interfaceC1420t1) : C1425u1.m7593b0();
        if (interfaceC1420t0 != null) {
            Iterator<a<?>> it = interfaceC1420t0.mo7347a().iterator();
            while (it.hasNext()) {
                m7578Q(c1425u1M7594c0, interfaceC1420t1, interfaceC1420t0, it.next());
            }
        }
        return C1445z1.m7646a0(c1425u1M7594c0);
    }

    /* JADX INFO: renamed from: a */
    Set<a<?>> mo7347a();

    /* JADX INFO: renamed from: b */
    void mo7348b(String str, b bVar);

    /* JADX INFO: renamed from: d */
    c mo7349d(a<?> aVar);

    /* JADX INFO: renamed from: e */
    boolean mo7350e(a<?> aVar);

    /* JADX INFO: renamed from: f */
    <ValueT> ValueT mo7351f(a<ValueT> aVar);

    /* JADX INFO: renamed from: g */
    <ValueT> ValueT mo7352g(a<ValueT> aVar, c cVar);

    /* JADX INFO: renamed from: h */
    <ValueT> ValueT mo7353h(a<ValueT> aVar, ValueT valuet);

    /* JADX INFO: renamed from: i */
    Set<c> mo7354i(a<?> aVar);
}
