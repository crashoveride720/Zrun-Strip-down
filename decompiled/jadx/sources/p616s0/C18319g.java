package p616s0;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p002a1.C0064c;
import p022b0.C1344b0;
import p022b0.C1355d1;
import p022b0.C1390l2;
import p022b0.InterfaceC1339a0;
import p022b0.InterfaceC1354d0;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1368g0;
import p022b0.InterfaceC1439y;
import p038c0.C2071e;
import p038c0.C2082p;
import p270d0.C12936a;
import p293e0.C13228d;
import p293e0.C13238n;
import p293e0.InterfaceC13225a;
import p293e0.InterfaceC13227c;
import p318f0.C13460f;
import p483n.InterfaceC16370a;
import p490n6.C16412h0;
import p518og.InterfaceFutureC16850n;
import p596r5.C17995a;
import p630t1.C18595i;
import p739xn.C20221e0;
import p742y.AbstractC20312j2;
import p742y.AbstractC20324n;
import p742y.C20274a0;
import p742y.C20278b0;
import p742y.C20299g1;
import p742y.C20316k2;
import p742y.C20339s;
import p742y.C20345u;
import p742y.InterfaceC20317l;
import p742y.InterfaceC20333q;
import p742y.InterfaceC20336r;
import p742y.InterfaceC20342t;
import p765yn.C20796n;
import p765yn.C20803r;
import p768z.InterfaceC20931a;

/* JADX INFO: renamed from: s0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C18319g implements InterfaceC20342t {

    /* JADX INFO: renamed from: i */
    public static final a f93537i = new a(null);

    /* JADX INFO: renamed from: j */
    public static final C18319g f93538j = new C18319g();

    /* JADX INFO: renamed from: a */
    public final Object f93539a = new Object();

    /* JADX INFO: renamed from: b */
    public C20278b0.b f93540b;

    /* JADX INFO: renamed from: c */
    public InterfaceFutureC16850n<C20274a0> f93541c;

    /* JADX INFO: renamed from: d */
    public InterfaceFutureC16850n<Void> f93542d;

    /* JADX INFO: renamed from: e */
    public final C18315c f93543e;

    /* JADX INFO: renamed from: f */
    public C20274a0 f93544f;

    /* JADX INFO: renamed from: g */
    public Context f93545g;

    /* JADX INFO: renamed from: h */
    public final Map<C13460f.b, C1390l2> f93546h;

    /* JADX INFO: renamed from: s0.g$b */
    public static final class b implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0064c.a<C20274a0> f93548a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20274a0 f93549b;

        public b(C0064c.a<C20274a0> aVar, C20274a0 c20274a0) {
            this.f93548a = aVar;
            this.f93549b = c20274a0;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            th2.getClass();
            this.f93548a.m267f(th2);
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f93548a.m264c(this.f93549b);
        }
    }

    /* JADX INFO: renamed from: s0.g$c */
    public static final class c extends AbstractC15528u implements InterfaceC16567l<Void, InterfaceFutureC16850n<Void>> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C20274a0 f93550f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C20274a0 c20274a0) {
            super(1);
            this.f93550f = c20274a0;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceFutureC16850n<Void> invoke(Void r10) {
            return this.f93550f.m95724i();
        }
    }

    public C18319g() {
        InterfaceFutureC16850n<Void> interfaceFutureC16850nM71009p = C13238n.m71009p(null);
        interfaceFutureC16850nM71009p.getClass();
        this.f93542d = interfaceFutureC16850nM71009p;
        this.f93543e = new C18315c();
        this.f93546h = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceFutureC16850n m88918a(InterfaceC16567l interfaceC16567l, Object obj) {
        interfaceC16567l.getClass();
        return (InterfaceFutureC16850n) interfaceC16567l.invoke(obj);
    }

    /* JADX INFO: renamed from: b */
    public static Object m88919b(C18319g c18319g, C20274a0 c20274a0, C0064c.a aVar) {
        c18319g.getClass();
        c20274a0.getClass();
        aVar.getClass();
        synchronized (c18319g.f93539a) {
            C13228d c13228dM70989a = C13228d.m70989a(c18319g.f93542d);
            final c cVar = new c(c20274a0);
            C13228d c13228dM70993f = c13228dM70989a.m70993f(new InterfaceC13225a() { // from class: s0.e
                @Override // p293e0.InterfaceC13225a
                public final InterfaceFutureC16850n apply(Object obj) {
                    return C18319g.m88918a(cVar, obj);
                }
            }, C12936a.m69824a());
            c13228dM70993f.getClass();
            C13238n.m71003j(c13228dM70993f, new b(aVar, c20274a0), C12936a.m69824a());
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        return "ProcessCameraProvider-initializeCameraX";
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC20317l m88931n(LifecycleOwner lifecycleOwner, C20345u c20345u, AbstractC20312j2... abstractC20312j2Arr) {
        lifecycleOwner.getClass();
        c20345u.getClass();
        abstractC20312j2Arr.getClass();
        C17995a.m87751a("CX:bindToLifecycle");
        try {
            if (m88935r() == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            m88938u(1);
            C20299g1 c20299g1 = C20299g1.f100125f;
            c20299g1.getClass();
            c20299g1.getClass();
            InterfaceC20317l interfaceC20317lM88932o = m88932o(lifecycleOwner, c20345u, null, c20299g1, c20299g1, null, C20803r.m97725l(), (AbstractC20312j2[]) Arrays.copyOf(abstractC20312j2Arr, abstractC20312j2Arr.length));
            C17995a.m87752b();
            return interfaceC20317lM88932o;
        } catch (Throwable th2) {
            C17995a.m87752b();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC20317l m88932o(LifecycleOwner lifecycleOwner, C20345u c20345u, C20345u c20345u2, C20299g1 c20299g1, C20299g1 c20299g2, C20316k2 c20316k2, List<? extends AbstractC20324n> list, AbstractC20312j2... abstractC20312j2Arr) {
        InterfaceC1368g0 interfaceC1368g0;
        C1390l2 c1390l2;
        lifecycleOwner.getClass();
        c20345u.getClass();
        c20299g1.getClass();
        c20299g2.getClass();
        list.getClass();
        abstractC20312j2Arr.getClass();
        C17995a.m87751a("CX:bindToLifecycle-internal");
        try {
            C2082p.m8933a();
            C20274a0 c20274a0 = this.f93544f;
            c20274a0.getClass();
            InterfaceC1368g0 interfaceC1368g0M95982e = c20345u.m95982e(c20274a0.m95722f().m7379a());
            interfaceC1368g0M95982e.getClass();
            interfaceC1368g0M95982e.mo7303p(true);
            InterfaceC20336r interfaceC20336rM88934q = m88934q(c20345u);
            interfaceC20336rM88934q.getClass();
            C1390l2 c1390l3 = (C1390l2) interfaceC20336rM88934q;
            if (c20345u2 != null) {
                C20274a0 c20274a1 = this.f93544f;
                c20274a1.getClass();
                InterfaceC1368g0 interfaceC1368g0M95982e2 = c20345u2.m95982e(c20274a1.m95722f().m7379a());
                interfaceC1368g0M95982e2.mo7303p(false);
                InterfaceC20336r interfaceC20336rM88934q2 = m88934q(c20345u2);
                interfaceC20336rM88934q2.getClass();
                interfaceC1368g0 = interfaceC1368g0M95982e2;
                c1390l2 = (C1390l2) interfaceC20336rM88934q2;
            } else {
                interfaceC1368g0 = null;
                c1390l2 = null;
            }
            C18314b c18314bM88905c = this.f93543e.m88905c(lifecycleOwner, C13460f.m72015B(c1390l3, c1390l2));
            Collection<C18314b> collectionM88907e = this.f93543e.m88907e();
            for (AbstractC20312j2 abstractC20312j2 : C20796n.m97663E(abstractC20312j2Arr)) {
                for (C18314b c18314b : collectionM88907e) {
                    c18314b.getClass();
                    C18314b c18314b2 = c18314b;
                    if (c18314b2.m88899t(abstractC20312j2) && !C15526s.m79938b(c18314b2, c18314bM88905c)) {
                        C15518n0 c15518n0 = C15518n0.f83341a;
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{abstractC20312j2}, 1)));
                    }
                }
            }
            if (c18314bM88905c == null) {
                C18315c c18315c = this.f93543e;
                C20274a0 c20274a2 = this.f93544f;
                c20274a2.getClass();
                InterfaceC20931a interfaceC20931aMo7265d = c20274a2.m95721e().mo7265d();
                C20274a0 c20274a3 = this.f93544f;
                c20274a3.getClass();
                InterfaceC1354d0 interfaceC1354d0M95720d = c20274a3.m95720d();
                C20274a0 c20274a4 = this.f93544f;
                c20274a4.getClass();
                c18314bM88905c = c18315c.m88904b(lifecycleOwner, new C13460f(interfaceC1368g0M95982e, interfaceC1368g0, c1390l3, c1390l2, c20299g1, c20299g2, interfaceC20931aMo7265d, interfaceC1354d0M95720d, c20274a4.m95723h()));
            }
            C18314b c18314b3 = c18314bM88905c;
            if (abstractC20312j2Arr.length == 0) {
                c18314b3.getClass();
            } else {
                C18315c c18315c2 = this.f93543e;
                c18314b3.getClass();
                List listM97728o = C20803r.m97728o(Arrays.copyOf(abstractC20312j2Arr, abstractC20312j2Arr.length));
                C20274a0 c20274a5 = this.f93544f;
                c20274a5.getClass();
                c18315c2.m88903a(c18314b3, c20316k2, list, listM97728o, c20274a5.m95721e().mo7265d());
            }
            C17995a.m87752b();
            return c18314b3;
        } catch (Throwable th2) {
            C17995a.m87752b();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC1439y m88933p(C20345u c20345u, InterfaceC20336r interfaceC20336r) {
        InterfaceC1439y interfaceC1439y = null;
        for (InterfaceC20333q interfaceC20333q : c20345u.m95980c()) {
            interfaceC20333q.getClass();
            InterfaceC20333q interfaceC20333q2 = interfaceC20333q;
            if (!C15526s.m79938b(interfaceC20333q2.m95969a(), InterfaceC20333q.f100301a)) {
                InterfaceC1339a0 interfaceC1339a0M7248a = C1355d1.m7248a(interfaceC20333q2.m95969a());
                Context context = this.f93545g;
                context.getClass();
                InterfaceC1439y interfaceC1439yMo7178b = interfaceC1339a0M7248a.mo7178b(interfaceC20336r, context);
                if (interfaceC1439yMo7178b == null) {
                    continue;
                } else {
                    if (interfaceC1439y != null) {
                        C16412h0.m82600a("Cannot apply multiple extended camera configs at the same time.");
                        return null;
                    }
                    interfaceC1439y = interfaceC1439yMo7178b;
                }
            }
        }
        return interfaceC1439y == null ? C1344b0.m7184a() : interfaceC1439y;
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC20336r m88934q(C20345u c20345u) {
        Object c1390l2;
        c20345u.getClass();
        C17995a.m87751a("CX:getCameraInfo");
        try {
            C20274a0 c20274a0 = this.f93544f;
            c20274a0.getClass();
            InterfaceC1364f0 interfaceC1364f0Mo7299k = c20345u.m95982e(c20274a0.m95722f().m7379a()).mo7299k();
            interfaceC1364f0Mo7299k.getClass();
            InterfaceC1439y interfaceC1439yM88933p = m88933p(c20345u, interfaceC1364f0Mo7299k);
            C13460f.b bVarM72060a = C13460f.b.m72060a(interfaceC1364f0Mo7299k.mo7276b(), interfaceC1439yM88933p.mo7185S());
            bVarM72060a.getClass();
            synchronized (this.f93539a) {
                try {
                    c1390l2 = this.f93546h.get(bVarM72060a);
                    if (c1390l2 == null) {
                        c1390l2 = new C1390l2(interfaceC1364f0Mo7299k, interfaceC1439yM88933p);
                        this.f93546h.put(bVarM72060a, c1390l2);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C1390l2 c1390l3 = (C1390l2) c1390l2;
            C17995a.m87752b();
            return c1390l3;
        } catch (Throwable th3) {
            C17995a.m87752b();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: r */
    public final int m88935r() {
        C20274a0 c20274a0 = this.f93544f;
        if (c20274a0 == null) {
            return 0;
        }
        c20274a0.getClass();
        return c20274a0.m95721e().mo7265d().mo94014b();
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceFutureC16850n<C20274a0> m88936s(Context context) {
        synchronized (this.f93539a) {
            InterfaceFutureC16850n<C20274a0> interfaceFutureC16850n = this.f93541c;
            if (interfaceFutureC16850n != null) {
                interfaceFutureC16850n.getClass();
                return interfaceFutureC16850n;
            }
            final C20274a0 c20274a0 = new C20274a0(context, this.f93540b);
            InterfaceFutureC16850n<C20274a0> interfaceFutureC16850nM261a = C0064c.m261a(new C0064c.c() { // from class: s0.d
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C18319g.m88919b(this.f93533a, c20274a0, aVar);
                }
            });
            this.f93541c = interfaceFutureC16850nM261a;
            interfaceFutureC16850nM261a.getClass();
            return interfaceFutureC16850nM261a;
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m88937t(C20345u c20345u) throws C20339s {
        boolean z10;
        c20345u.getClass();
        C17995a.m87751a("CX:hasCamera");
        try {
            C20274a0 c20274a0 = this.f93544f;
            c20274a0.getClass();
            c20345u.m95982e(c20274a0.m95722f().m7379a());
            z10 = true;
        } catch (IllegalArgumentException unused) {
            z10 = false;
        } finally {
            C17995a.m87752b();
        }
        return z10;
    }

    /* JADX INFO: renamed from: u */
    public final void m88938u(int i10) {
        C20274a0 c20274a0 = this.f93544f;
        if (c20274a0 == null) {
            return;
        }
        c20274a0.getClass();
        c20274a0.m95721e().mo7265d().mo94016d(i10);
    }

    /* JADX INFO: renamed from: v */
    public final void m88939v(C20274a0 c20274a0) {
        this.f93544f = c20274a0;
    }

    /* JADX INFO: renamed from: w */
    public final void m88940w(Context context) {
        this.f93545g = context;
    }

    /* JADX INFO: renamed from: x */
    public void m88941x() {
        C17995a.m87751a("CX:unbindAll");
        try {
            C2082p.m8933a();
            m88938u(0);
            this.f93543e.m88913k();
            C20221e0 c20221e0 = C20221e0.f100007a;
        } finally {
            C17995a.m87752b();
        }
    }

    /* JADX INFO: renamed from: s0.g$a */
    public static final class a {

        /* JADX INFO: renamed from: s0.g$a$a, reason: collision with other inner class name */
        public static final class C21772a extends AbstractC15528u implements InterfaceC16567l<C20274a0, C18319g> {

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ Context f93547f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21772a(Context context) {
                super(1);
                this.f93547f = context;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final C18319g invoke(C20274a0 c20274a0) {
                C18319g c18319g = C18319g.f93538j;
                c20274a0.getClass();
                c18319g.m88939v(c20274a0);
                C18319g c18319g2 = C18319g.f93538j;
                Context contextM8849a = C2071e.m8849a(this.f93547f);
                contextM8849a.getClass();
                c18319g2.m88940w(contextM8849a);
                return C18319g.f93538j;
            }
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static C18319g m88942a(InterfaceC16567l interfaceC16567l, Object obj) {
            interfaceC16567l.getClass();
            return (C18319g) interfaceC16567l.invoke(obj);
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceFutureC16850n<C18319g> m88943b(Context context) {
            context.getClass();
            C18595i.m90007g(context);
            InterfaceFutureC16850n interfaceFutureC16850nM88936s = C18319g.f93538j.m88936s(context);
            final C21772a c21772a = new C21772a(context);
            InterfaceFutureC16850n<C18319g> interfaceFutureC16850nM71017x = C13238n.m71017x(interfaceFutureC16850nM88936s, new InterfaceC16370a() { // from class: s0.f
                @Override // p483n.InterfaceC16370a
                public final Object apply(Object obj) {
                    return C18319g.a.m88942a(c21772a, obj);
                }
            }, C12936a.m69824a());
            interfaceFutureC16850nM71017x.getClass();
            return interfaceFutureC16850nM71017x;
        }

        public a() {
        }
    }
}
