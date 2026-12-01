package p518og;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.p065d.C3573d;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.internal.ads.yd4;
import com.umeng.analytics.pro.C11807bt;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p002a1.C0063b;
import p278d8.C13026c;
import p407j6.C14774a;
import p416jg.C14892o;
import p416jg.C14896s;
import pg.AbstractC17459a;
import pg.C17460b;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: og.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16837a<V> extends AbstractC17459a implements InterfaceFutureC16850n<V> {

    /* JADX INFO: renamed from: d */
    public static final boolean f87211d;

    /* JADX INFO: renamed from: e */
    public static final C16849m f87212e;

    /* JADX INFO: renamed from: f */
    public static final b f87213f;

    /* JADX INFO: renamed from: g */
    public static final Object f87214g;

    /* JADX INFO: renamed from: a */
    public volatile Object f87215a;

    /* JADX INFO: renamed from: b */
    public volatile e f87216b;

    /* JADX INFO: renamed from: c */
    public volatile l f87217c;

    /* JADX INFO: renamed from: og.a$b */
    public static abstract class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo84177a(AbstractC16837a<?> abstractC16837a, e eVar, e eVar2);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo84178b(AbstractC16837a<?> abstractC16837a, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo84179c(AbstractC16837a<?> abstractC16837a, l lVar, l lVar2);

        /* JADX INFO: renamed from: d */
        public abstract e mo84180d(AbstractC16837a<?> abstractC16837a, e eVar);

        /* JADX INFO: renamed from: e */
        public abstract l mo84181e(AbstractC16837a<?> abstractC16837a, l lVar);

        /* JADX INFO: renamed from: f */
        public abstract void mo84182f(l lVar, l lVar2);

        /* JADX INFO: renamed from: g */
        public abstract void mo84183g(l lVar, Thread thread);
    }

    /* JADX INFO: renamed from: og.a$c */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final c f87218c;

        /* JADX INFO: renamed from: d */
        public static final c f87219d;

        /* JADX INFO: renamed from: a */
        public final boolean f87220a;

        /* JADX INFO: renamed from: b */
        public final Throwable f87221b;

        static {
            if (AbstractC16837a.f87211d) {
                f87219d = null;
                f87218c = null;
            } else {
                f87219d = new c(false, null);
                f87218c = new c(true, null);
            }
        }

        public c(boolean z10, Throwable th2) {
            this.f87220a = z10;
            this.f87221b = th2;
        }
    }

    /* JADX INFO: renamed from: og.a$d */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f87222b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a */
        public final Throwable f87223a;

        /* JADX INFO: renamed from: og.a$d$a */
        public class a extends Throwable {
            public a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public d(Throwable th2) {
            this.f87223a = (Throwable) C14892o.m77294l(th2);
        }
    }

    /* JADX INFO: renamed from: og.a$f */
    public static final class f extends b {

        /* JADX INFO: renamed from: a */
        public final AtomicReferenceFieldUpdater<l, Thread> f87228a;

        /* JADX INFO: renamed from: b */
        public final AtomicReferenceFieldUpdater<l, l> f87229b;

        /* JADX INFO: renamed from: c */
        public final AtomicReferenceFieldUpdater<? super AbstractC16837a<?>, l> f87230c;

        /* JADX INFO: renamed from: d */
        public final AtomicReferenceFieldUpdater<? super AbstractC16837a<?>, e> f87231d;

        /* JADX INFO: renamed from: e */
        public final AtomicReferenceFieldUpdater<? super AbstractC16837a<?>, Object> f87232e;

        public f(AtomicReferenceFieldUpdater<l, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<l, l> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<? super AbstractC16837a<?>, l> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<? super AbstractC16837a<?>, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<? super AbstractC16837a<?>, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f87228a = atomicReferenceFieldUpdater;
            this.f87229b = atomicReferenceFieldUpdater2;
            this.f87230c = atomicReferenceFieldUpdater3;
            this.f87231d = atomicReferenceFieldUpdater4;
            this.f87232e = atomicReferenceFieldUpdater5;
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: a */
        public boolean mo84177a(AbstractC16837a<?> abstractC16837a, e eVar, e eVar2) {
            return C0063b.m260a(this.f87231d, abstractC16837a, eVar, eVar2);
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: b */
        public boolean mo84178b(AbstractC16837a<?> abstractC16837a, Object obj, Object obj2) {
            return C0063b.m260a(this.f87232e, abstractC16837a, obj, obj2);
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: c */
        public boolean mo84179c(AbstractC16837a<?> abstractC16837a, l lVar, l lVar2) {
            return C0063b.m260a(this.f87230c, abstractC16837a, lVar, lVar2);
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: d */
        public e mo84180d(AbstractC16837a<?> abstractC16837a, e eVar) {
            return this.f87231d.getAndSet(abstractC16837a, eVar);
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: e */
        public l mo84181e(AbstractC16837a<?> abstractC16837a, l lVar) {
            return this.f87230c.getAndSet(abstractC16837a, lVar);
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: f */
        public void mo84182f(l lVar, l lVar2) {
            this.f87229b.lazySet(lVar, lVar2);
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: g */
        public void mo84183g(l lVar, Thread thread) {
            this.f87228a.lazySet(lVar, thread);
        }
    }

    /* JADX INFO: renamed from: og.a$g */
    public static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final AbstractC16837a<V> f87233a;

        /* JADX INFO: renamed from: b */
        public final InterfaceFutureC16850n<? extends V> f87234b;
    }

    /* JADX INFO: renamed from: og.a$h */
    public static final class h extends b {
        public h() {
            super();
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: a */
        public boolean mo84177a(AbstractC16837a<?> abstractC16837a, e eVar, e eVar2) {
            synchronized (abstractC16837a) {
                try {
                    if (abstractC16837a.f87216b != eVar) {
                        return false;
                    }
                    abstractC16837a.f87216b = eVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: b */
        public boolean mo84178b(AbstractC16837a<?> abstractC16837a, Object obj, Object obj2) {
            synchronized (abstractC16837a) {
                try {
                    if (abstractC16837a.f87215a != obj) {
                        return false;
                    }
                    abstractC16837a.f87215a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: c */
        public boolean mo84179c(AbstractC16837a<?> abstractC16837a, l lVar, l lVar2) {
            synchronized (abstractC16837a) {
                try {
                    if (abstractC16837a.f87217c != lVar) {
                        return false;
                    }
                    abstractC16837a.f87217c = lVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: d */
        public e mo84180d(AbstractC16837a<?> abstractC16837a, e eVar) {
            e eVar2;
            synchronized (abstractC16837a) {
                try {
                    eVar2 = abstractC16837a.f87216b;
                    if (eVar2 != eVar) {
                        abstractC16837a.f87216b = eVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return eVar2;
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: e */
        public l mo84181e(AbstractC16837a<?> abstractC16837a, l lVar) {
            l lVar2;
            synchronized (abstractC16837a) {
                try {
                    lVar2 = abstractC16837a.f87217c;
                    if (lVar2 != lVar) {
                        abstractC16837a.f87217c = lVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return lVar2;
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: f */
        public void mo84182f(l lVar, l lVar2) {
            lVar.f87243b = lVar2;
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: g */
        public void mo84183g(l lVar, Thread thread) {
            lVar.f87242a = thread;
        }
    }

    /* JADX INFO: renamed from: og.a$i */
    public interface i<V> extends InterfaceFutureC16850n<V> {
    }

    /* JADX INFO: renamed from: og.a$k */
    public static final class k extends b {

        /* JADX INFO: renamed from: a */
        public static final Unsafe f87235a;

        /* JADX INFO: renamed from: b */
        public static final long f87236b;

        /* JADX INFO: renamed from: c */
        public static final long f87237c;

        /* JADX INFO: renamed from: d */
        public static final long f87238d;

        /* JADX INFO: renamed from: e */
        public static final long f87239e;

        /* JADX INFO: renamed from: f */
        public static final long f87240f;

        /* JADX INFO: renamed from: og.a$k$a */
        public class a implements PrivilegedExceptionAction<Unsafe> {
            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws Exception {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    unsafe = (Unsafe) AccessController.doPrivileged(new a());
                }
                try {
                    f87237c = unsafe.objectFieldOffset(AbstractC16837a.class.getDeclaredField(C11807bt.f67028aL));
                    f87236b = unsafe.objectFieldOffset(AbstractC16837a.class.getDeclaredField("b"));
                    f87238d = unsafe.objectFieldOffset(AbstractC16837a.class.getDeclaredField(C11807bt.f67018aB));
                    f87239e = unsafe.objectFieldOffset(l.class.getDeclaredField(C11807bt.f67018aB));
                    f87240f = unsafe.objectFieldOffset(l.class.getDeclaredField("b"));
                    f87235a = unsafe;
                } catch (NoSuchFieldException e10) {
                    C3573d.m15456a(e10);
                }
            } catch (PrivilegedActionException e11) {
                C13026c.m70180a("Could not initialize intrinsics", e11.getCause());
            }
        }

        public k() {
            super();
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: a */
        public boolean mo84177a(AbstractC16837a<?> abstractC16837a, e eVar, e eVar2) {
            return yd4.m58205a(f87235a, abstractC16837a, f87236b, eVar, eVar2);
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: b */
        public boolean mo84178b(AbstractC16837a<?> abstractC16837a, Object obj, Object obj2) {
            return yd4.m58205a(f87235a, abstractC16837a, f87238d, obj, obj2);
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: c */
        public boolean mo84179c(AbstractC16837a<?> abstractC16837a, l lVar, l lVar2) {
            return yd4.m58205a(f87235a, abstractC16837a, f87237c, lVar, lVar2);
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: d */
        public e mo84180d(AbstractC16837a<?> abstractC16837a, e eVar) {
            e eVar2;
            do {
                eVar2 = abstractC16837a.f87216b;
                if (eVar == eVar2) {
                    break;
                }
            } while (!mo84177a(abstractC16837a, eVar2, eVar));
            return eVar2;
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: e */
        public l mo84181e(AbstractC16837a<?> abstractC16837a, l lVar) {
            l lVar2;
            do {
                lVar2 = abstractC16837a.f87217c;
                if (lVar == lVar2) {
                    break;
                }
            } while (!mo84179c(abstractC16837a, lVar2, lVar));
            return lVar2;
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: f */
        public void mo84182f(l lVar, l lVar2) {
            f87235a.putObject(lVar, f87240f, lVar2);
        }

        @Override // p518og.AbstractC16837a.b
        /* JADX INFO: renamed from: g */
        public void mo84183g(l lVar, Thread thread) {
            f87235a.putObject(lVar, f87239e, thread);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Error] */
    /* JADX WARN: Type inference failed for: r5v0, types: [og.a$a] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    static {
        boolean z10;
        Throwable th2;
        b fVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", SpeechSynthesizer.PARAM_CLOSE_UPLOG));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f87211d = z10;
        f87212e = new C16849m(AbstractC16837a.class);
        ?? r10 = 0;
        r10 = 0;
        try {
            fVar = new k();
            th2 = null;
        } catch (Error | Exception e10) {
            th2 = e10;
            try {
                fVar = new f(AtomicReferenceFieldUpdater.newUpdater(l.class, Thread.class, C11807bt.f67018aB), AtomicReferenceFieldUpdater.newUpdater(l.class, l.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC16837a.class, l.class, C11807bt.f67028aL), AtomicReferenceFieldUpdater.newUpdater(AbstractC16837a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC16837a.class, Object.class, C11807bt.f67018aB));
            } catch (Error | Exception e11) {
                h hVar = new h();
                r10 = e11;
                fVar = hVar;
            }
        }
        f87213f = fVar;
        if (r10 != 0) {
            C16849m c16849m = f87212e;
            Logger loggerM84204a = c16849m.m84204a();
            Level level = Level.SEVERE;
            loggerM84204a.log(level, "UnsafeAtomicHelper is broken!", th2);
            c16849m.m84204a().log(level, "SafeAtomicHelper is broken!", r10);
        }
        f87214g = new Object();
    }

    /* JADX INFO: renamed from: o */
    public static CancellationException m84157o(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: q */
    public static void m84158q(AbstractC16837a<?> abstractC16837a, boolean z10) {
        e eVar = null;
        while (true) {
            abstractC16837a.m84174x();
            if (z10) {
                abstractC16837a.m84172v();
                z10 = false;
            }
            abstractC16837a.mo84167l();
            e eVarM84170p = abstractC16837a.m84170p(eVar);
            while (eVarM84170p != null) {
                eVar = eVarM84170p.f87227c;
                Runnable runnable = eVarM84170p.f87225a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof g) {
                    g gVar = (g) runnable2;
                    abstractC16837a = gVar.f87233a;
                    if (abstractC16837a.f87215a == gVar) {
                        if (f87213f.mo84178b(abstractC16837a, gVar, m84160t(gVar.f87234b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = eVarM84170p.f87226b;
                    Objects.requireNonNull(executor);
                    m84159r(runnable2, executor);
                }
                eVarM84170p = eVar;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m84159r(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f87212e.m84204a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    private static Object m84160t(InterfaceFutureC16850n<?> interfaceFutureC16850n) {
        Throwable thM85405a;
        if (interfaceFutureC16850n instanceof i) {
            Object cVar = ((AbstractC16837a) interfaceFutureC16850n).f87215a;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f87220a) {
                    cVar = cVar2.f87221b != null ? new c(false, cVar2.f87221b) : c.f87219d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((interfaceFutureC16850n instanceof AbstractC17459a) && (thM85405a = C17460b.m85405a((AbstractC17459a) interfaceFutureC16850n)) != null) {
            return new d(thM85405a);
        }
        boolean zIsCancelled = interfaceFutureC16850n.isCancelled();
        if ((!f87211d) && zIsCancelled) {
            c cVar3 = c.f87219d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object objM84161u = m84161u(interfaceFutureC16850n);
            if (!zIsCancelled) {
                return objM84161u == null ? f87214g : objM84161u;
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + interfaceFutureC16850n));
        } catch (Error | Exception e10) {
            return new d(e10);
        } catch (CancellationException e11) {
            if (zIsCancelled) {
                return new c(false, e11);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC16850n, e11));
        } catch (ExecutionException e12) {
            if (!zIsCancelled) {
                return new d(e12.getCause());
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + interfaceFutureC16850n, e12));
        }
    }

    /* JADX INFO: renamed from: u */
    private static <V> V m84161u(Future<V> future) throws ExecutionException {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v10;
    }

    /* JADX INFO: renamed from: A */
    public boolean mo84162A(Throwable th2) {
        if (!f87213f.mo84178b(this, null, new d((Throwable) C14892o.m77294l(th2)))) {
            return false;
        }
        m84158q(this, false);
        return true;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m84163B() {
        Object obj = this.f87215a;
        return (obj instanceof c) && ((c) obj).f87220a;
    }

    @Override // pg.AbstractC17459a
    /* JADX INFO: renamed from: a */
    public final Throwable mo84164a() {
        if (!(this instanceof i)) {
            return null;
        }
        Object obj = this.f87215a;
        if (obj instanceof d) {
            return ((d) obj).f87223a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f87215a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f87211d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f87218c : c.f87219d;
            Objects.requireNonNull(cVar);
        }
        AbstractC16837a<V> abstractC16837a = this;
        boolean z11 = false;
        while (true) {
            if (f87213f.mo84178b(abstractC16837a, obj, cVar)) {
                m84158q(abstractC16837a, z10);
                if (obj instanceof g) {
                    InterfaceFutureC16850n<? extends V> interfaceFutureC16850n = ((g) obj).f87234b;
                    if (interfaceFutureC16850n instanceof i) {
                        abstractC16837a = (AbstractC16837a) interfaceFutureC16850n;
                        obj = abstractC16837a.f87215a;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        interfaceFutureC16850n.cancel(z10);
                    }
                }
                return true;
            }
            obj = abstractC16837a.f87215a;
            if (!(obj instanceof g)) {
                return z11;
            }
        }
    }

    @Override // p518og.InterfaceFutureC16850n
    /* JADX INFO: renamed from: e */
    public void mo245e(Runnable runnable, Executor executor) {
        e eVar;
        C14892o.m77295m(runnable, "Runnable was null.");
        C14892o.m77295m(executor, "Executor was null.");
        if (!isDone() && (eVar = this.f87216b) != e.f87224d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f87227c = eVar;
                if (f87213f.mo84177a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f87216b;
                }
            } while (eVar != e.f87224d);
        }
        m84159r(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f87215a;
        if ((obj != null) && (!(obj instanceof g))) {
            return m84171s(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            l lVar = this.f87217c;
            if (lVar != l.f87241c) {
                l lVar2 = new l();
                while (true) {
                    lVar2.m84185a(lVar);
                    if (f87213f.mo84179c(this, lVar, lVar2)) {
                        do {
                            C16855s.m84214a(this, nanos);
                            if (Thread.interrupted()) {
                                m84175y(lVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f87215a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return m84171s(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m84175y(lVar2);
                        break;
                    }
                    lVar = this.f87217c;
                    if (lVar == l.f87241c) {
                    }
                }
            }
            Object obj3 = this.f87215a;
            Objects.requireNonNull(obj3);
            return m84171s(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f87215a;
            if ((obj4 != null) && (!(obj4 instanceof g))) {
                return m84171s(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z10) {
                    strConcat3 = strConcat3.concat(SystemInfoUtil.COMMA);
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z10) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        C14774a.m76580a(strConcat, string);
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f87215a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f87215a;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX INFO: renamed from: j */
    public final void m84165j(StringBuilder sb2) {
        try {
            Object objM84161u = m84161u(this);
            sb2.append("SUCCESS, result=[");
            m84168m(sb2, objM84161u);
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m84166k(StringBuilder sb2) {
        String strM77318a;
        int length = sb2.length();
        sb2.append("PENDING");
        Object obj = this.f87215a;
        if (obj instanceof g) {
            sb2.append(", setFuture=[");
            m84169n(sb2, ((g) obj).f87234b);
            sb2.append("]");
        } else {
            try {
                strM77318a = C14896s.m77318a(mo84173w());
            } catch (Exception | StackOverflowError e10) {
                strM77318a = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strM77318a != null) {
                sb2.append(", info=[");
                sb2.append(strM77318a);
                sb2.append("]");
            }
        }
        if (isDone()) {
            sb2.delete(length, sb2.length());
            m84165j(sb2);
        }
    }

    /* JADX INFO: renamed from: l */
    public void mo84167l() {
    }

    /* JADX INFO: renamed from: m */
    public final void m84168m(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m84169n(StringBuilder sb2, Object obj) {
        try {
            if (obj == this) {
                sb2.append("this future");
            } else {
                sb2.append(obj);
            }
        } catch (Exception e10) {
            e = e10;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        } catch (StackOverflowError e11) {
            e = e11;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        }
    }

    /* JADX INFO: renamed from: p */
    public final e m84170p(e eVar) {
        e eVar2 = eVar;
        e eVarMo84180d = f87213f.mo84180d(this, e.f87224d);
        while (eVarMo84180d != null) {
            e eVar3 = eVarMo84180d.f87227c;
            eVarMo84180d.f87227c = eVar2;
            eVar2 = eVarMo84180d;
            eVarMo84180d = eVar3;
        }
        return eVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public final V m84171s(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m84157o("Task was cancelled.", ((c) obj).f87221b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f87223a);
        }
        return obj == f87214g ? (V) C16854r.m84213b() : obj;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m84165j(sb2);
        } else {
            m84166k(sb2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: v */
    public void m84172v() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public String mo84173w() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: x */
    public final void m84174x() {
        for (l lVarMo84181e = f87213f.mo84181e(this, l.f87241c); lVarMo84181e != null; lVarMo84181e = lVarMo84181e.f87243b) {
            lVarMo84181e.m84186b();
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m84175y(l lVar) {
        lVar.f87242a = null;
        while (true) {
            l lVar2 = this.f87217c;
            if (lVar2 == l.f87241c) {
                return;
            }
            l lVar3 = null;
            while (lVar2 != null) {
                l lVar4 = lVar2.f87243b;
                if (lVar2.f87242a != null) {
                    lVar3 = lVar2;
                } else if (lVar3 != null) {
                    lVar3.f87243b = lVar4;
                    if (lVar3.f87242a == null) {
                    }
                } else if (!f87213f.mo84179c(this, lVar2, lVar4)) {
                }
                lVar2 = lVar4;
            }
            return;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: z */
    public boolean mo84176z(V v10) {
        if (v10 == null) {
            v10 = (V) f87214g;
        }
        if (!f87213f.mo84178b(this, null, v10)) {
            return false;
        }
        m84158q(this, false);
        return true;
    }

    /* JADX INFO: renamed from: og.a$j */
    public static abstract class j<V> extends AbstractC16837a<V> implements i<V> {
        @Override // p518og.AbstractC16837a, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            return super.cancel(z10);
        }

        @Override // p518og.AbstractC16837a, p518og.InterfaceFutureC16850n
        /* JADX INFO: renamed from: e */
        public final void mo245e(Runnable runnable, Executor executor) {
            super.mo245e(runnable, executor);
        }

        @Override // p518og.AbstractC16837a, java.util.concurrent.Future
        public final V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // p518og.AbstractC16837a, java.util.concurrent.Future
        public boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // p518og.AbstractC16837a, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // p518og.AbstractC16837a, java.util.concurrent.Future
        public final V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j10, timeUnit);
        }
    }

    /* JADX INFO: renamed from: og.a$e */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f87224d = new e();

        /* JADX INFO: renamed from: a */
        public final Runnable f87225a;

        /* JADX INFO: renamed from: b */
        public final Executor f87226b;

        /* JADX INFO: renamed from: c */
        public e f87227c;

        public e() {
            this.f87225a = null;
            this.f87226b = null;
        }

        public e(Runnable runnable, Executor executor) {
            this.f87225a = runnable;
            this.f87226b = executor;
        }
    }

    /* JADX INFO: renamed from: og.a$l */
    public static final class l {

        /* JADX INFO: renamed from: c */
        public static final l f87241c = new l(false);

        /* JADX INFO: renamed from: a */
        public volatile Thread f87242a;

        /* JADX INFO: renamed from: b */
        public volatile l f87243b;

        public l() {
            AbstractC16837a.f87213f.mo84183g(this, Thread.currentThread());
        }

        /* JADX INFO: renamed from: a */
        public void m84185a(l lVar) {
            AbstractC16837a.f87213f.mo84182f(this, lVar);
        }

        /* JADX INFO: renamed from: b */
        public void m84186b() {
            Thread thread = this.f87242a;
            if (thread != null) {
                this.f87242a = null;
                LockSupport.unpark(thread);
            }
        }

        public l(boolean z10) {
        }
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f87215a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return m84171s(obj2);
            }
            l lVar = this.f87217c;
            if (lVar != l.f87241c) {
                l lVar2 = new l();
                do {
                    lVar2.m84185a(lVar);
                    if (f87213f.mo84179c(this, lVar, lVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f87215a;
                            } else {
                                m84175y(lVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return m84171s(obj);
                    }
                    lVar = this.f87217c;
                } while (lVar != l.f87241c);
            }
            Object obj3 = this.f87215a;
            Objects.requireNonNull(obj3);
            return m84171s(obj3);
        }
        throw new InterruptedException();
    }
}
