package p399ip;

import java.util.List;
import jp.C15114a;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15539e;
import kotlin.reflect.InterfaceC15546l;
import mp.C16255b2;
import mp.C16317o;
import mp.InterfaceC16250a2;
import mp.InterfaceC16344t2;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p563pp.C17523d;

/* JADX INFO: renamed from: ip.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C14692s {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC16344t2<? extends Object> f80227a = C16317o.m82364a(new InterfaceC16567l() { // from class: ip.m
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C14692s.m76322a((InterfaceC15538d) obj);
        }
    });

    /* JADX INFO: renamed from: b */
    public static final InterfaceC16344t2<Object> f80228b = C16317o.m82364a(new InterfaceC16567l() { // from class: ip.n
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C14692s.m76323b((InterfaceC15538d) obj);
        }
    });

    /* JADX INFO: renamed from: c */
    public static final InterfaceC16250a2<? extends Object> f80229c = C16317o.m82365b(new InterfaceC16571p() { // from class: ip.o
        @Override // no.InterfaceC16571p
        public final Object invoke(Object obj, Object obj2) {
            return C14692s.m76326e((InterfaceC15538d) obj, (List) obj2);
        }
    });

    /* JADX INFO: renamed from: d */
    public static final InterfaceC16250a2<Object> f80230d = C16317o.m82365b(new InterfaceC16571p() { // from class: ip.p
        @Override // no.InterfaceC16571p
        public final Object invoke(Object obj, Object obj2) {
            return C14692s.m76325d((InterfaceC15538d) obj, (List) obj2);
        }
    });

    /* JADX INFO: renamed from: a */
    public static InterfaceC14675b m76322a(InterfaceC15538d interfaceC15538d) {
        interfaceC15538d.getClass();
        InterfaceC14675b interfaceC14675bM76333d = C14693t.m76333d(interfaceC15538d);
        if (interfaceC14675bM76333d != null) {
            return interfaceC14675bM76333d;
        }
        if (C16255b2.m82215l(interfaceC15538d)) {
            return new C14680g(interfaceC15538d);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC14675b m76323b(InterfaceC15538d interfaceC15538d) {
        InterfaceC14675b interfaceC14675bM78173t;
        interfaceC15538d.getClass();
        InterfaceC14675b interfaceC14675bM76333d = C14693t.m76333d(interfaceC15538d);
        if (interfaceC14675bM76333d == null) {
            interfaceC14675bM76333d = C16255b2.m82215l(interfaceC15538d) ? new C14680g(interfaceC15538d) : null;
        }
        if (interfaceC14675bM76333d == null || (interfaceC14675bM78173t = C15114a.m78173t(interfaceC14675bM76333d)) == null) {
            return null;
        }
        return interfaceC14675bM78173t;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC15539e m76324c(List list) {
        return ((InterfaceC15546l) list.get(0)).mo79933e();
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC14675b m76325d(InterfaceC15538d interfaceC15538d, final List list) {
        InterfaceC14675b interfaceC14675bM78173t;
        interfaceC15538d.getClass();
        list.getClass();
        List<InterfaceC14675b<Object>> listM76335f = C14693t.m76335f(C17523d.m85543a(), list, true);
        listM76335f.getClass();
        InterfaceC14675b<? extends Object> interfaceC14675bM76331b = C14693t.m76331b(interfaceC15538d, listM76335f, new InterfaceC16556a() { // from class: ip.r
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C14692s.m76327f(list);
            }
        });
        if (interfaceC14675bM76331b == null || (interfaceC14675bM78173t = C15114a.m78173t(interfaceC14675bM76331b)) == null) {
            return null;
        }
        return interfaceC14675bM78173t;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC14675b m76326e(InterfaceC15538d interfaceC15538d, final List list) {
        interfaceC15538d.getClass();
        list.getClass();
        List<InterfaceC14675b<Object>> listM76335f = C14693t.m76335f(C17523d.m85543a(), list, true);
        listM76335f.getClass();
        return C14693t.m76331b(interfaceC15538d, listM76335f, new InterfaceC16556a() { // from class: ip.q
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C14692s.m76324c(list);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC15539e m76327f(List list) {
        return ((InterfaceC15546l) list.get(0)).mo79933e();
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC14675b<Object> m76328g(InterfaceC15538d<Object> interfaceC15538d, boolean z10) {
        interfaceC15538d.getClass();
        if (z10) {
            return f80228b.mo82423a(interfaceC15538d);
        }
        InterfaceC14675b<? extends Object> interfaceC14675bMo82423a = f80227a.mo82423a(interfaceC15538d);
        if (interfaceC14675bMo82423a != null) {
            return interfaceC14675bMo82423a;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final Object m76329h(InterfaceC15538d<Object> interfaceC15538d, List<? extends InterfaceC15546l> list, boolean z10) {
        interfaceC15538d.getClass();
        list.getClass();
        return !z10 ? f80229c.mo82165a(interfaceC15538d, list) : f80230d.mo82165a(interfaceC15538d, list);
    }
}
