package p348g7;

import bo.InterfaceC2018i;
import java.io.Closeable;
import java.util.List;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15538d;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p029b7.C1524e;
import p029b7.C1525f;
import p029b7.C1534o;
import p029b7.C1536q;
import p272d2.C12946b;
import p490n6.AbstractC16415j;
import p490n6.C16410g0;
import p490n6.C16411h;
import p490n6.InterfaceC16420n;
import p508o6.InterfaceC16670j;
import p571q6.InterfaceC17610l;
import p635t6.C18698e;
import p635t6.InterfaceC18697d;
import p651u6.InterfaceC18967c;
import p739xn.C20232n;
import p765yn.C20802q;
import p766yo.AbstractC20858j0;

/* JADX INFO: renamed from: g7.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13882f0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC16567l<C1525f, InterfaceC16420n> f77190a = a.f77191a;

    /* JADX INFO: renamed from: g7.f0$a */
    public static final class a implements InterfaceC16567l {

        /* JADX INFO: renamed from: a */
        public static final a f77191a = new a();

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Void invoke(C1525f c1525f) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static List m73632a(InterfaceC16670j.a aVar) {
        return C20802q.m97718e(aVar);
    }

    /* JADX INFO: renamed from: b */
    public static List m73633b(C20232n c20232n) {
        return C20802q.m97718e(c20232n);
    }

    /* JADX INFO: renamed from: c */
    public static final C1524e m73634c(C1525f c1525f, Throwable th2) {
        InterfaceC16420n interfaceC16420nM8013a;
        if (!(th2 instanceof C1534o) || (interfaceC16420nM8013a = c1525f.m8014b()) == null) {
            interfaceC16420nM8013a = c1525f.m8013a();
        }
        return new C1524e(interfaceC16420nM8013a, c1525f, th2);
    }

    /* JADX INFO: renamed from: d */
    public static final C16411h.a m73635d(C16411h.a aVar, final InterfaceC16670j.a aVar2) {
        if (aVar2 != null) {
            aVar.m82598m().add(0, new InterfaceC16556a() { // from class: g7.e0
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C13882f0.m73632a(aVar2);
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: renamed from: e */
    public static final C16411h.a m73636e(C16411h.a aVar, final C20232n<? extends InterfaceC17610l.a<?>, ? extends InterfaceC15538d<?>> c20232n) {
        if (c20232n != null) {
            aVar.m82599n().add(0, new InterfaceC16556a() { // from class: g7.d0
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C13882f0.m73633b(c20232n);
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: renamed from: f */
    public static final void m73637f(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m73638g(AutoCloseable autoCloseable) {
        try {
            C12946b.m69853a(autoCloseable);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    public static final AbstractC20858j0 m73639h(InterfaceC2018i interfaceC2018i) {
        return (AbstractC20858j0) interfaceC2018i.mo6504j(AbstractC20858j0.f102069b);
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC16567l<C1525f, InterfaceC16420n> m73640i() {
        return f77190a;
    }

    /* JADX INFO: renamed from: j */
    public static final AbstractC16415j m73641j(InterfaceC18697d.a aVar) {
        return aVar instanceof C18698e ? ((C18698e) aVar).m90779d() : AbstractC16415j.f85770b;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m73642k(C16410g0 c16410g0) {
        return ((c16410g0.m82573c() != null && !C15526s.m79938b(c16410g0.m82573c(), "file")) || c16410g0.m82572b() == null || C13884g0.m73656h(c16410g0)) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m73643l(int i10) {
        return i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m73644m(InterfaceC18697d.a aVar) {
        return (aVar instanceof C18698e) && ((C18698e) aVar).m90780e();
    }

    /* JADX INFO: renamed from: n */
    public static final String m73645n(C16411h c16411h, Object obj, C1536q c1536q, InterfaceC13897t interfaceC13897t, String str) {
        List<C20232n<InterfaceC18967c<? extends Object>, InterfaceC15538d<? extends Object>>> listM82580f = c16411h.m82580f();
        int size = listM82580f.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            C20232n<InterfaceC18967c<? extends Object>, InterfaceC15538d<? extends Object>> c20232n = listM82580f.get(i10);
            InterfaceC18967c<? extends Object> interfaceC18967cM95606a = c20232n.m95606a();
            if (c20232n.m95607b().mo79882f(obj)) {
                interfaceC18967cM95606a.getClass();
                String strMo92168a = interfaceC18967cM95606a.mo92168a(obj, c1536q);
                if (strMo92168a != null) {
                    return strMo92168a;
                }
                z10 = true;
            }
        }
        if (!z10 && interfaceC13897t != null) {
            InterfaceC13897t.a aVar = InterfaceC13897t.a.Warn;
            if (interfaceC13897t.m73681a().compareTo(aVar) <= 0) {
                interfaceC13897t.m73682b(str, aVar, "No keyer is registered for data with type '" + C15512k0.m79893b(obj.getClass()).mo79884h() + "'. Register Keyer<" + C15512k0.m79893b(obj.getClass()).mo79884h() + "> in the component registry to cache the output image in the memory cache.", null);
            }
        }
        return null;
    }
}
