package p510o8;

import android.util.Log;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.bumptech.glide.C8202d;
import com.bumptech.glide.EnumC8205g;
import java.util.Map;
import java.util.concurrent.Executor;
import p302e9.InterfaceC13319j;
import p365h9.C14192g;
import p365h9.C14196k;
import p390i9.C14573a;
import p477m8.C15927i;
import p477m8.EnumC15919a;
import p477m8.InterfaceC15924f;
import p477m8.InterfaceC15931m;
import p490n6.C16412h0;
import p573q8.C17638b;
import p573q8.InterfaceC17637a;
import p573q8.InterfaceC17644h;
import p599r8.ExecutorServiceC18022a;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: o8.k */
/* JADX INFO: loaded from: classes3.dex */
public class C16712k implements InterfaceC16714m, InterfaceC17644h.a, C16717p.a {

    /* JADX INFO: renamed from: i */
    public static final boolean f86788i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a */
    public final C16720s f86789a;

    /* JADX INFO: renamed from: b */
    public final C16716o f86790b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17644h f86791c;

    /* JADX INFO: renamed from: d */
    public final b f86792d;

    /* JADX INFO: renamed from: e */
    public final C16726y f86793e;

    /* JADX INFO: renamed from: f */
    public final c f86794f;

    /* JADX INFO: renamed from: g */
    public final a f86795g;

    /* JADX INFO: renamed from: h */
    public final C16702a f86796h;

    /* JADX INFO: renamed from: o8.k$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final RunnableC16709h.e f86797a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18591e<RunnableC16709h<?>> f86798b = C14573a.m75872d(BNExpandConstraintLayout.MIN_DISTANCE, new C21751a());

        /* JADX INFO: renamed from: c */
        public int f86799c;

        /* JADX INFO: renamed from: o8.k$a$a, reason: collision with other inner class name */
        public class C21751a implements C14573a.d<RunnableC16709h<?>> {
            public C21751a() {
            }

            @Override // p390i9.C14573a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public RunnableC16709h<?> create() {
                a aVar = a.this;
                return new RunnableC16709h<>(aVar.f86797a, aVar.f86798b);
            }
        }

        public a(RunnableC16709h.e eVar) {
            this.f86797a = eVar;
        }

        /* JADX INFO: renamed from: a */
        public <R> RunnableC16709h<R> m83675a(C8202d c8202d, Object obj, C16715n c16715n, InterfaceC15924f interfaceC15924f, int i10, int i11, Class<?> cls, Class<R> cls2, EnumC8205g enumC8205g, AbstractC16711j abstractC16711j, Map<Class<?>, InterfaceC15931m<?>> map, boolean z10, boolean z11, boolean z12, C15927i c15927i, RunnableC16709h.b<R> bVar) {
            RunnableC16709h runnableC16709h = (RunnableC16709h) C14196k.m74656d(this.f86798b.mo75879b());
            int i12 = this.f86799c;
            this.f86799c = i12 + 1;
            return runnableC16709h.m83629q(c8202d, obj, c16715n, interfaceC15924f, i10, i11, cls, cls2, enumC8205g, abstractC16711j, map, z10, z11, z12, c15927i, bVar, i12);
        }
    }

    /* JADX INFO: renamed from: o8.k$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final ExecutorServiceC18022a f86801a;

        /* JADX INFO: renamed from: b */
        public final ExecutorServiceC18022a f86802b;

        /* JADX INFO: renamed from: c */
        public final ExecutorServiceC18022a f86803c;

        /* JADX INFO: renamed from: d */
        public final ExecutorServiceC18022a f86804d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC16714m f86805e;

        /* JADX INFO: renamed from: f */
        public final C16717p.a f86806f;

        /* JADX INFO: renamed from: g */
        public final InterfaceC18591e<C16713l<?>> f86807g = C14573a.m75872d(BNExpandConstraintLayout.MIN_DISTANCE, new a());

        /* JADX INFO: renamed from: o8.k$b$a */
        public class a implements C14573a.d<C16713l<?>> {
            public a() {
            }

            @Override // p390i9.C14573a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C16713l<?> create() {
                b bVar = b.this;
                return new C16713l<>(bVar.f86801a, bVar.f86802b, bVar.f86803c, bVar.f86804d, bVar.f86805e, bVar.f86806f, bVar.f86807g);
            }
        }

        public b(ExecutorServiceC18022a executorServiceC18022a, ExecutorServiceC18022a executorServiceC18022a2, ExecutorServiceC18022a executorServiceC18022a3, ExecutorServiceC18022a executorServiceC18022a4, InterfaceC16714m interfaceC16714m, C16717p.a aVar) {
            this.f86801a = executorServiceC18022a;
            this.f86802b = executorServiceC18022a2;
            this.f86803c = executorServiceC18022a3;
            this.f86804d = executorServiceC18022a4;
            this.f86805e = interfaceC16714m;
            this.f86806f = aVar;
        }

        /* JADX INFO: renamed from: a */
        public <R> C16713l<R> m83677a(InterfaceC15924f interfaceC15924f, boolean z10, boolean z11, boolean z12, boolean z13) {
            return ((C16713l) C14196k.m74656d(this.f86807g.mo75879b())).m83688l(interfaceC15924f, z10, z11, z12, z13);
        }
    }

    /* JADX INFO: renamed from: o8.k$c */
    public static class c implements RunnableC16709h.e {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17637a.a f86809a;

        /* JADX INFO: renamed from: b */
        public volatile InterfaceC17637a f86810b;

        public c(InterfaceC17637a.a aVar) {
            this.f86809a = aVar;
        }

        @Override // p510o8.RunnableC16709h.e
        /* JADX INFO: renamed from: a */
        public InterfaceC17637a mo83647a() {
            if (this.f86810b == null) {
                synchronized (this) {
                    try {
                        if (this.f86810b == null) {
                            this.f86810b = this.f86809a.build();
                        }
                        if (this.f86810b == null) {
                            this.f86810b = new C17638b();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.f86810b;
        }
    }

    /* JADX INFO: renamed from: o8.k$d */
    public class d {

        /* JADX INFO: renamed from: a */
        public final C16713l<?> f86811a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13319j f86812b;

        public d(InterfaceC13319j interfaceC13319j, C16713l<?> c16713l) {
            this.f86812b = interfaceC13319j;
            this.f86811a = c16713l;
        }

        /* JADX INFO: renamed from: a */
        public void m83679a() {
            synchronized (C16712k.this) {
                this.f86811a.m83693r(this.f86812b);
            }
        }
    }

    public C16712k(InterfaceC17644h interfaceC17644h, InterfaceC17637a.a aVar, ExecutorServiceC18022a executorServiceC18022a, ExecutorServiceC18022a executorServiceC18022a2, ExecutorServiceC18022a executorServiceC18022a3, ExecutorServiceC18022a executorServiceC18022a4, C16720s c16720s, C16716o c16716o, C16702a c16702a, b bVar, a aVar2, C16726y c16726y, boolean z10) {
        this.f86791c = interfaceC17644h;
        c cVar = new c(aVar);
        this.f86794f = cVar;
        C16702a c16702a2 = c16702a == null ? new C16702a(z10) : c16702a;
        this.f86796h = c16702a2;
        c16702a2.m83581f(this);
        this.f86790b = c16716o == null ? new C16716o() : c16716o;
        this.f86789a = c16720s == null ? new C16720s() : c16720s;
        this.f86792d = bVar == null ? new b(executorServiceC18022a, executorServiceC18022a2, executorServiceC18022a3, executorServiceC18022a4, this, this) : bVar;
        this.f86795g = aVar2 == null ? new a(cVar) : aVar2;
        this.f86793e = c16726y == null ? new C16726y() : c16726y;
        interfaceC17644h.mo86151e(this);
    }

    /* JADX INFO: renamed from: k */
    public static void m83662k(String str, long j10, InterfaceC15924f interfaceC15924f) {
        Log.v("Engine", str + " in " + C14192g.m74639a(j10) + "ms, key: " + interfaceC15924f);
    }

    @Override // p510o8.InterfaceC16714m
    /* JADX INFO: renamed from: a */
    public synchronized void mo83663a(C16713l<?> c16713l, InterfaceC15924f interfaceC15924f, C16717p<?> c16717p) {
        if (c16717p != null) {
            try {
                if (c16717p.m83706e()) {
                    this.f86796h.m83576a(interfaceC15924f, c16717p);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f86789a.m83724d(interfaceC15924f, c16713l);
    }

    @Override // p510o8.InterfaceC16714m
    /* JADX INFO: renamed from: b */
    public synchronized void mo83664b(C16713l<?> c16713l, InterfaceC15924f interfaceC15924f) {
        this.f86789a.m83724d(interfaceC15924f, c16713l);
    }

    @Override // p510o8.C16717p.a
    /* JADX INFO: renamed from: c */
    public void mo83665c(InterfaceC15924f interfaceC15924f, C16717p<?> c16717p) {
        this.f86796h.m83579d(interfaceC15924f);
        if (c16717p.m83706e()) {
            this.f86791c.mo86150d(interfaceC15924f, c16717p);
        } else {
            this.f86793e.m83734a(c16717p, false);
        }
    }

    @Override // p573q8.InterfaceC17644h.a
    /* JADX INFO: renamed from: d */
    public void mo83666d(InterfaceC16723v<?> interfaceC16723v) {
        this.f86793e.m83734a(interfaceC16723v, true);
    }

    /* JADX INFO: renamed from: e */
    public void m83667e() {
        this.f86794f.mo83647a().clear();
    }

    /* JADX INFO: renamed from: f */
    public final C16717p<?> m83668f(InterfaceC15924f interfaceC15924f) {
        InterfaceC16723v<?> interfaceC16723vMo86149c = this.f86791c.mo86149c(interfaceC15924f);
        if (interfaceC16723vMo86149c == null) {
            return null;
        }
        return interfaceC16723vMo86149c instanceof C16717p ? (C16717p) interfaceC16723vMo86149c : new C16717p<>(interfaceC16723vMo86149c, true, true, interfaceC15924f, this);
    }

    /* JADX INFO: renamed from: g */
    public <R> d m83669g(C8202d c8202d, Object obj, InterfaceC15924f interfaceC15924f, int i10, int i11, Class<?> cls, Class<R> cls2, EnumC8205g enumC8205g, AbstractC16711j abstractC16711j, Map<Class<?>, InterfaceC15931m<?>> map, boolean z10, boolean z11, C15927i c15927i, boolean z12, boolean z13, boolean z14, boolean z15, InterfaceC13319j interfaceC13319j, Executor executor) {
        long jM74640b = f86788i ? C14192g.m74640b() : 0L;
        C16715n c16715nM83701a = this.f86790b.m83701a(obj, interfaceC15924f, i10, i11, map, cls, cls2, c15927i);
        synchronized (this) {
            try {
                C16717p<?> c16717pM83672j = m83672j(c16715nM83701a, z12, jM74640b);
                if (c16717pM83672j == null) {
                    return m83674m(c8202d, obj, interfaceC15924f, i10, i11, cls, cls2, enumC8205g, abstractC16711j, map, z10, z11, c15927i, z12, z13, z14, z15, interfaceC13319j, executor, c16715nM83701a, jM74640b);
                }
                interfaceC13319j.mo71670c(c16717pM83672j, EnumC15919a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final C16717p<?> m83670h(InterfaceC15924f interfaceC15924f) {
        C16717p<?> c16717pM83580e = this.f86796h.m83580e(interfaceC15924f);
        if (c16717pM83580e != null) {
            c16717pM83580e.m83703b();
        }
        return c16717pM83580e;
    }

    /* JADX INFO: renamed from: i */
    public final C16717p<?> m83671i(InterfaceC15924f interfaceC15924f) {
        C16717p<?> c16717pM83668f = m83668f(interfaceC15924f);
        if (c16717pM83668f != null) {
            c16717pM83668f.m83703b();
            this.f86796h.m83576a(interfaceC15924f, c16717pM83668f);
        }
        return c16717pM83668f;
    }

    /* JADX INFO: renamed from: j */
    public final C16717p<?> m83672j(C16715n c16715n, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        C16717p<?> c16717pM83670h = m83670h(c16715n);
        if (c16717pM83670h != null) {
            if (f86788i) {
                m83662k("Loaded resource from active resources", j10, c16715n);
            }
            return c16717pM83670h;
        }
        C16717p<?> c16717pM83671i = m83671i(c16715n);
        if (c16717pM83671i == null) {
            return null;
        }
        if (f86788i) {
            m83662k("Loaded resource from cache", j10, c16715n);
        }
        return c16717pM83671i;
    }

    /* JADX INFO: renamed from: l */
    public void m83673l(InterfaceC16723v<?> interfaceC16723v) {
        if (interfaceC16723v instanceof C16717p) {
            ((C16717p) interfaceC16723v).m83707f();
        } else {
            C16412h0.m82600a("Cannot release anything but an EngineResource");
        }
    }

    /* JADX INFO: renamed from: m */
    public final <R> d m83674m(C8202d c8202d, Object obj, InterfaceC15924f interfaceC15924f, int i10, int i11, Class<?> cls, Class<R> cls2, EnumC8205g enumC8205g, AbstractC16711j abstractC16711j, Map<Class<?>, InterfaceC15931m<?>> map, boolean z10, boolean z11, C15927i c15927i, boolean z12, boolean z13, boolean z14, boolean z15, InterfaceC13319j interfaceC13319j, Executor executor, C16715n c16715n, long j10) {
        C16713l<?> c16713lM83721a = this.f86789a.m83721a(c16715n, z15);
        if (c16713lM83721a != null) {
            c16713lM83721a.m83681e(interfaceC13319j, executor);
            if (f86788i) {
                m83662k("Added to existing load", j10, c16715n);
            }
            return new d(interfaceC13319j, c16713lM83721a);
        }
        C16713l<R> c16713lM83677a = this.f86792d.m83677a(c16715n, z12, z13, z14, z15);
        RunnableC16709h<R> runnableC16709hM83675a = this.f86795g.m83675a(c8202d, obj, c16715n, interfaceC15924f, i10, i11, cls, cls2, enumC8205g, abstractC16711j, map, z10, z11, z15, c15927i, c16713lM83677a);
        this.f86789a.m83723c(c16715n, c16713lM83677a);
        c16713lM83677a.m83681e(interfaceC13319j, executor);
        c16713lM83677a.m83694s(runnableC16709hM83675a);
        if (f86788i) {
            m83662k("Started new load", j10, c16715n);
        }
        return new d(interfaceC13319j, c16713lM83677a);
    }

    public C16712k(InterfaceC17644h interfaceC17644h, InterfaceC17637a.a aVar, ExecutorServiceC18022a executorServiceC18022a, ExecutorServiceC18022a executorServiceC18022a2, ExecutorServiceC18022a executorServiceC18022a3, ExecutorServiceC18022a executorServiceC18022a4, boolean z10) {
        this(interfaceC17644h, aVar, executorServiceC18022a, executorServiceC18022a2, executorServiceC18022a3, executorServiceC18022a4, null, null, null, null, null, null, z10);
    }
}
