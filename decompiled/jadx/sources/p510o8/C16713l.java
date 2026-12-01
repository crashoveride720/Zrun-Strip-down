package p510o8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p302e9.InterfaceC13319j;
import p365h9.C14190e;
import p365h9.C14196k;
import p390i9.AbstractC14575c;
import p390i9.C14573a;
import p477m8.EnumC15919a;
import p477m8.InterfaceC15924f;
import p599r8.ExecutorServiceC18022a;
import p630t1.InterfaceC18591e;

/* JADX INFO: renamed from: o8.l */
/* JADX INFO: loaded from: classes3.dex */
public class C16713l<R> implements RunnableC16709h.b<R>, C14573a.f {

    /* JADX INFO: renamed from: z */
    public static final c f86814z = new c();

    /* JADX INFO: renamed from: a */
    public final e f86815a;

    /* JADX INFO: renamed from: b */
    public final AbstractC14575c f86816b;

    /* JADX INFO: renamed from: c */
    public final C16717p.a f86817c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18591e<C16713l<?>> f86818d;

    /* JADX INFO: renamed from: e */
    public final c f86819e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC16714m f86820f;

    /* JADX INFO: renamed from: g */
    public final ExecutorServiceC18022a f86821g;

    /* JADX INFO: renamed from: h */
    public final ExecutorServiceC18022a f86822h;

    /* JADX INFO: renamed from: i */
    public final ExecutorServiceC18022a f86823i;

    /* JADX INFO: renamed from: j */
    public final ExecutorServiceC18022a f86824j;

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f86825k;

    /* JADX INFO: renamed from: l */
    public InterfaceC15924f f86826l;

    /* JADX INFO: renamed from: m */
    public boolean f86827m;

    /* JADX INFO: renamed from: n */
    public boolean f86828n;

    /* JADX INFO: renamed from: o */
    public boolean f86829o;

    /* JADX INFO: renamed from: p */
    public boolean f86830p;

    /* JADX INFO: renamed from: q */
    public InterfaceC16723v<?> f86831q;

    /* JADX INFO: renamed from: r */
    public EnumC15919a f86832r;

    /* JADX INFO: renamed from: s */
    public boolean f86833s;

    /* JADX INFO: renamed from: t */
    public C16718q f86834t;

    /* JADX INFO: renamed from: u */
    public boolean f86835u;

    /* JADX INFO: renamed from: v */
    public C16717p<?> f86836v;

    /* JADX INFO: renamed from: w */
    public RunnableC16709h<R> f86837w;

    /* JADX INFO: renamed from: x */
    public volatile boolean f86838x;

    /* JADX INFO: renamed from: y */
    public boolean f86839y;

    /* JADX INFO: renamed from: o8.l$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13319j f86840a;

        public a(InterfaceC13319j interfaceC13319j) {
            this.f86840a = interfaceC13319j;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f86840a.mo71671f()) {
                synchronized (C16713l.this) {
                    try {
                        if (C16713l.this.f86815a.m83698g(this.f86840a)) {
                            C16713l.this.m83682f(this.f86840a);
                        }
                        C16713l.this.m83685i();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: o8.l$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13319j f86842a;

        public b(InterfaceC13319j interfaceC13319j) {
            this.f86842a = interfaceC13319j;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f86842a.mo71671f()) {
                synchronized (C16713l.this) {
                    try {
                        if (C16713l.this.f86815a.m83698g(this.f86842a)) {
                            C16713l.this.f86836v.m83703b();
                            C16713l.this.m83683g(this.f86842a);
                            C16713l.this.m83693r(this.f86842a);
                        }
                        C16713l.this.m83685i();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: o8.l$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public <R> C16717p<R> m83695a(InterfaceC16723v<R> interfaceC16723v, boolean z10, InterfaceC15924f interfaceC15924f, C16717p.a aVar) {
            return new C16717p<>(interfaceC16723v, z10, true, interfaceC15924f, aVar);
        }
    }

    /* JADX INFO: renamed from: o8.l$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13319j f86844a;

        /* JADX INFO: renamed from: b */
        public final Executor f86845b;

        public d(InterfaceC13319j interfaceC13319j, Executor executor) {
            this.f86844a = interfaceC13319j;
            this.f86845b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f86844a.equals(((d) obj).f86844a);
            }
            return false;
        }

        public int hashCode() {
            return this.f86844a.hashCode();
        }
    }

    public C16713l(ExecutorServiceC18022a executorServiceC18022a, ExecutorServiceC18022a executorServiceC18022a2, ExecutorServiceC18022a executorServiceC18022a3, ExecutorServiceC18022a executorServiceC18022a4, InterfaceC16714m interfaceC16714m, C16717p.a aVar, InterfaceC18591e<C16713l<?>> interfaceC18591e, c cVar) {
        this.f86815a = new e();
        this.f86816b = AbstractC14575c.m75887a();
        this.f86825k = new AtomicInteger();
        this.f86821g = executorServiceC18022a;
        this.f86822h = executorServiceC18022a2;
        this.f86823i = executorServiceC18022a3;
        this.f86824j = executorServiceC18022a4;
        this.f86820f = interfaceC16714m;
        this.f86817c = aVar;
        this.f86818d = interfaceC18591e;
        this.f86819e = cVar;
    }

    /* JADX INFO: renamed from: q */
    private synchronized void m83680q() {
        if (this.f86826l == null) {
            throw new IllegalArgumentException();
        }
        this.f86815a.clear();
        this.f86826l = null;
        this.f86836v = null;
        this.f86831q = null;
        this.f86835u = false;
        this.f86838x = false;
        this.f86833s = false;
        this.f86839y = false;
        this.f86837w.m83638z(false);
        this.f86837w = null;
        this.f86834t = null;
        this.f86832r = null;
        this.f86818d.mo75878a(this);
    }

    @Override // p510o8.RunnableC16709h.b
    /* JADX INFO: renamed from: a */
    public void mo83639a(RunnableC16709h<?> runnableC16709h) {
        m83686j().execute(runnableC16709h);
    }

    @Override // p510o8.RunnableC16709h.b
    /* JADX INFO: renamed from: b */
    public void mo83640b(C16718q c16718q) {
        synchronized (this) {
            this.f86834t = c16718q;
        }
        m83690n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p510o8.RunnableC16709h.b
    /* JADX INFO: renamed from: c */
    public void mo83641c(InterfaceC16723v<R> interfaceC16723v, EnumC15919a enumC15919a, boolean z10) {
        synchronized (this) {
            this.f86831q = interfaceC16723v;
            this.f86832r = enumC15919a;
            this.f86839y = z10;
        }
        m83691o();
    }

    @Override // p390i9.C14573a.f
    /* JADX INFO: renamed from: d */
    public AbstractC14575c mo75880d() {
        return this.f86816b;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m83681e(InterfaceC13319j interfaceC13319j, Executor executor) {
        try {
            this.f86816b.mo75889c();
            this.f86815a.m83697e(interfaceC13319j, executor);
            if (this.f86833s) {
                m83687k(1);
                executor.execute(new b(interfaceC13319j));
            } else if (this.f86835u) {
                m83687k(1);
                executor.execute(new a(interfaceC13319j));
            } else {
                C14196k.m74653a(!this.f86838x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m83682f(InterfaceC13319j interfaceC13319j) {
        try {
            interfaceC13319j.mo71669b(this.f86834t);
        } catch (Throwable th2) {
            throw new C16703b(th2);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m83683g(InterfaceC13319j interfaceC13319j) {
        try {
            interfaceC13319j.mo71670c(this.f86836v, this.f86832r, this.f86839y);
        } catch (Throwable th2) {
            throw new C16703b(th2);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m83684h() {
        if (m83689m()) {
            return;
        }
        this.f86838x = true;
        this.f86837w.cancel();
        this.f86820f.mo83664b(this, this.f86826l);
    }

    /* JADX INFO: renamed from: i */
    public void m83685i() {
        C16717p<?> c16717p;
        synchronized (this) {
            try {
                this.f86816b.mo75889c();
                C14196k.m74653a(m83689m(), "Not yet complete!");
                int iDecrementAndGet = this.f86825k.decrementAndGet();
                C14196k.m74653a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    c16717p = this.f86836v;
                    m83680q();
                } else {
                    c16717p = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c16717p != null) {
            c16717p.m83707f();
        }
    }

    /* JADX INFO: renamed from: j */
    public final ExecutorServiceC18022a m83686j() {
        if (this.f86828n) {
            return this.f86823i;
        }
        return this.f86829o ? this.f86824j : this.f86822h;
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m83687k(int i10) {
        C16717p<?> c16717p;
        C14196k.m74653a(m83689m(), "Not yet complete!");
        if (this.f86825k.getAndAdd(i10) == 0 && (c16717p = this.f86836v) != null) {
            c16717p.m83703b();
        }
    }

    /* JADX INFO: renamed from: l */
    public synchronized C16713l<R> m83688l(InterfaceC15924f interfaceC15924f, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f86826l = interfaceC15924f;
        this.f86827m = z10;
        this.f86828n = z11;
        this.f86829o = z12;
        this.f86830p = z13;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m83689m() {
        return this.f86835u || this.f86833s || this.f86838x;
    }

    /* JADX INFO: renamed from: n */
    public void m83690n() {
        synchronized (this) {
            try {
                this.f86816b.mo75889c();
                if (this.f86838x) {
                    m83680q();
                    return;
                }
                if (this.f86815a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f86835u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f86835u = true;
                InterfaceC15924f interfaceC15924f = this.f86826l;
                e eVarM83699h = this.f86815a.m83699h();
                m83687k(eVarM83699h.size() + 1);
                this.f86820f.mo83663a(this, interfaceC15924f, null);
                for (d dVar : eVarM83699h) {
                    dVar.f86845b.execute(new a(dVar.f86844a));
                }
                m83685i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: o */
    public void m83691o() {
        synchronized (this) {
            try {
                this.f86816b.mo75889c();
                if (this.f86838x) {
                    this.f86831q.mo83702a();
                    m83680q();
                    return;
                }
                if (this.f86815a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f86833s) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f86836v = this.f86819e.m83695a(this.f86831q, this.f86827m, this.f86826l, this.f86817c);
                this.f86833s = true;
                e eVarM83699h = this.f86815a.m83699h();
                m83687k(eVarM83699h.size() + 1);
                this.f86820f.mo83663a(this, this.f86826l, this.f86836v);
                for (d dVar : eVarM83699h) {
                    dVar.f86845b.execute(new b(dVar.f86844a));
                }
                m83685i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean m83692p() {
        return this.f86830p;
    }

    /* JADX INFO: renamed from: r */
    public synchronized void m83693r(InterfaceC13319j interfaceC13319j) {
        try {
            this.f86816b.mo75889c();
            this.f86815a.m83700j(interfaceC13319j);
            if (this.f86815a.isEmpty()) {
                m83684h();
                if (this.f86833s || this.f86835u) {
                    if (this.f86825k.get() == 0) {
                        m83680q();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: s */
    public synchronized void m83694s(RunnableC16709h<R> runnableC16709h) {
        try {
            this.f86837w = runnableC16709h;
            (runnableC16709h.m83620G() ? this.f86821g : m83686j()).execute(runnableC16709h);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: o8.l$e */
    public static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: a */
        public final List<d> f86846a;

        public e() {
            this(new ArrayList(2));
        }

        /* JADX INFO: renamed from: i */
        public static d m83696i(InterfaceC13319j interfaceC13319j) {
            return new d(interfaceC13319j, C14190e.m74636a());
        }

        public void clear() {
            this.f86846a.clear();
        }

        /* JADX INFO: renamed from: e */
        public void m83697e(InterfaceC13319j interfaceC13319j, Executor executor) {
            this.f86846a.add(new d(interfaceC13319j, executor));
        }

        /* JADX INFO: renamed from: g */
        public boolean m83698g(InterfaceC13319j interfaceC13319j) {
            return this.f86846a.contains(m83696i(interfaceC13319j));
        }

        /* JADX INFO: renamed from: h */
        public e m83699h() {
            return new e(new ArrayList(this.f86846a));
        }

        public boolean isEmpty() {
            return this.f86846a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f86846a.iterator();
        }

        /* JADX INFO: renamed from: j */
        public void m83700j(InterfaceC13319j interfaceC13319j) {
            this.f86846a.remove(m83696i(interfaceC13319j));
        }

        public int size() {
            return this.f86846a.size();
        }

        public e(List<d> list) {
            this.f86846a = list;
        }
    }

    public C16713l(ExecutorServiceC18022a executorServiceC18022a, ExecutorServiceC18022a executorServiceC18022a2, ExecutorServiceC18022a executorServiceC18022a3, ExecutorServiceC18022a executorServiceC18022a4, InterfaceC16714m interfaceC16714m, C16717p.a aVar, InterfaceC18591e<C16713l<?>> interfaceC18591e) {
        this(executorServiceC18022a, executorServiceC18022a2, executorServiceC18022a3, executorServiceC18022a4, interfaceC16714m, aVar, interfaceC18591e, f86814z);
    }
}
