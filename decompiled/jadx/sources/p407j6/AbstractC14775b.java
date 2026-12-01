package p407j6;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11807bt;
import java.util.Locale;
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
import p518og.InterfaceFutureC16850n;

/* JADX INFO: renamed from: j6.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC14775b<V> implements InterfaceFutureC16850n<V> {

    /* JADX INFO: renamed from: d */
    public static final boolean f80502d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", SpeechSynthesizer.PARAM_CLOSE_UPLOG));

    /* JADX INFO: renamed from: e */
    public static final Logger f80503e = Logger.getLogger(AbstractC14775b.class.getName());

    /* JADX INFO: renamed from: f */
    public static final b f80504f;

    /* JADX INFO: renamed from: g */
    public static final Object f80505g;

    /* JADX INFO: renamed from: a */
    public volatile Object f80506a;

    /* JADX INFO: renamed from: b */
    public volatile e f80507b;

    /* JADX INFO: renamed from: c */
    public volatile i f80508c;

    /* JADX INFO: renamed from: j6.b$b */
    public static abstract class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo76599a(AbstractC14775b<?> abstractC14775b, e eVar, e eVar2);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo76600b(AbstractC14775b<?> abstractC14775b, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo76601c(AbstractC14775b<?> abstractC14775b, i iVar, i iVar2);

        /* JADX INFO: renamed from: d */
        public abstract void mo76602d(i iVar, i iVar2);

        /* JADX INFO: renamed from: e */
        public abstract void mo76603e(i iVar, Thread thread);
    }

    /* JADX INFO: renamed from: j6.b$c */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final c f80509c;

        /* JADX INFO: renamed from: d */
        public static final c f80510d;

        /* JADX INFO: renamed from: a */
        public final boolean f80511a;

        /* JADX INFO: renamed from: b */
        public final Throwable f80512b;

        static {
            if (AbstractC14775b.f80502d) {
                f80510d = null;
                f80509c = null;
            } else {
                f80510d = new c(false, null);
                f80509c = new c(true, null);
            }
        }

        public c(boolean z10, Throwable th2) {
            this.f80511a = z10;
            this.f80512b = th2;
        }
    }

    /* JADX INFO: renamed from: j6.b$d */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f80513b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a */
        public final Throwable f80514a;

        /* JADX INFO: renamed from: j6.b$d$a */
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
            this.f80514a = (Throwable) AbstractC14775b.m76583d(th2);
        }
    }

    /* JADX INFO: renamed from: j6.b$e */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f80515d = new e(null, null);

        /* JADX INFO: renamed from: a */
        public final Runnable f80516a;

        /* JADX INFO: renamed from: b */
        public final Executor f80517b;

        /* JADX INFO: renamed from: c */
        public e f80518c;

        public e(Runnable runnable, Executor executor) {
            this.f80516a = runnable;
            this.f80517b = executor;
        }
    }

    /* JADX INFO: renamed from: j6.b$f */
    public static final class f extends b {

        /* JADX INFO: renamed from: a */
        public final AtomicReferenceFieldUpdater<i, Thread> f80519a;

        /* JADX INFO: renamed from: b */
        public final AtomicReferenceFieldUpdater<i, i> f80520b;

        /* JADX INFO: renamed from: c */
        public final AtomicReferenceFieldUpdater<AbstractC14775b, i> f80521c;

        /* JADX INFO: renamed from: d */
        public final AtomicReferenceFieldUpdater<AbstractC14775b, e> f80522d;

        /* JADX INFO: renamed from: e */
        public final AtomicReferenceFieldUpdater<AbstractC14775b, Object> f80523e;

        public f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractC14775b, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractC14775b, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractC14775b, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f80519a = atomicReferenceFieldUpdater;
            this.f80520b = atomicReferenceFieldUpdater2;
            this.f80521c = atomicReferenceFieldUpdater3;
            this.f80522d = atomicReferenceFieldUpdater4;
            this.f80523e = atomicReferenceFieldUpdater5;
        }

        @Override // p407j6.AbstractC14775b.b
        /* JADX INFO: renamed from: a */
        public boolean mo76599a(AbstractC14775b<?> abstractC14775b, e eVar, e eVar2) {
            return C0063b.m260a(this.f80522d, abstractC14775b, eVar, eVar2);
        }

        @Override // p407j6.AbstractC14775b.b
        /* JADX INFO: renamed from: b */
        public boolean mo76600b(AbstractC14775b<?> abstractC14775b, Object obj, Object obj2) {
            return C0063b.m260a(this.f80523e, abstractC14775b, obj, obj2);
        }

        @Override // p407j6.AbstractC14775b.b
        /* JADX INFO: renamed from: c */
        public boolean mo76601c(AbstractC14775b<?> abstractC14775b, i iVar, i iVar2) {
            return C0063b.m260a(this.f80521c, abstractC14775b, iVar, iVar2);
        }

        @Override // p407j6.AbstractC14775b.b
        /* JADX INFO: renamed from: d */
        public void mo76602d(i iVar, i iVar2) {
            this.f80520b.lazySet(iVar, iVar2);
        }

        @Override // p407j6.AbstractC14775b.b
        /* JADX INFO: renamed from: e */
        public void mo76603e(i iVar, Thread thread) {
            this.f80519a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: renamed from: j6.b$g */
    public static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final AbstractC14775b<V> f80524a;

        /* JADX INFO: renamed from: b */
        public final InterfaceFutureC16850n<? extends V> f80525b;

        public g(AbstractC14775b<V> abstractC14775b, InterfaceFutureC16850n<? extends V> interfaceFutureC16850n) {
            this.f80524a = abstractC14775b;
            this.f80525b = interfaceFutureC16850n;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f80524a.f80506a != this) {
                return;
            }
            if (AbstractC14775b.f80504f.mo76600b(this.f80524a, this, AbstractC14775b.m76587j(this.f80525b))) {
                AbstractC14775b.m76584g(this.f80524a);
            }
        }
    }

    /* JADX INFO: renamed from: j6.b$h */
    public static final class h extends b {
        public h() {
            super();
        }

        @Override // p407j6.AbstractC14775b.b
        /* JADX INFO: renamed from: a */
        public boolean mo76599a(AbstractC14775b<?> abstractC14775b, e eVar, e eVar2) {
            synchronized (abstractC14775b) {
                try {
                    if (abstractC14775b.f80507b != eVar) {
                        return false;
                    }
                    abstractC14775b.f80507b = eVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p407j6.AbstractC14775b.b
        /* JADX INFO: renamed from: b */
        public boolean mo76600b(AbstractC14775b<?> abstractC14775b, Object obj, Object obj2) {
            synchronized (abstractC14775b) {
                try {
                    if (abstractC14775b.f80506a != obj) {
                        return false;
                    }
                    abstractC14775b.f80506a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p407j6.AbstractC14775b.b
        /* JADX INFO: renamed from: c */
        public boolean mo76601c(AbstractC14775b<?> abstractC14775b, i iVar, i iVar2) {
            synchronized (abstractC14775b) {
                try {
                    if (abstractC14775b.f80508c != iVar) {
                        return false;
                    }
                    abstractC14775b.f80508c = iVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p407j6.AbstractC14775b.b
        /* JADX INFO: renamed from: d */
        public void mo76602d(i iVar, i iVar2) {
            iVar.f80528b = iVar2;
        }

        @Override // p407j6.AbstractC14775b.b
        /* JADX INFO: renamed from: e */
        public void mo76603e(i iVar, Thread thread) {
            iVar.f80527a = thread;
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, C11807bt.f67018aB), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC14775b.class, i.class, C11807bt.f67028aL), AtomicReferenceFieldUpdater.newUpdater(AbstractC14775b.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC14775b.class, Object.class, C11807bt.f67018aB));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            hVar = new h();
        }
        f80504f = hVar;
        if (th != null) {
            f80503e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f80505g = new Object();
    }

    /* JADX INFO: renamed from: a */
    private void m76581a(StringBuilder sb2) {
        try {
            Object objM76588k = m76588k(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(m76590s(objM76588k));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    /* JADX INFO: renamed from: c */
    private static CancellationException m76582c(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    /* JADX INFO: renamed from: d */
    public static <T> T m76583d(T t10) {
        t10.getClass();
        return t10;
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
    /* JADX INFO: renamed from: g */
    public static void m76584g(AbstractC14775b<?> abstractC14775b) {
        e eVar = null;
        while (true) {
            abstractC14775b.m76589n();
            abstractC14775b.m76591b();
            e eVarM76592f = abstractC14775b.m76592f(eVar);
            while (eVarM76592f != null) {
                eVar = eVarM76592f.f80518c;
                Runnable runnable = eVarM76592f.f80516a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    abstractC14775b = gVar.f80524a;
                    if (abstractC14775b.f80506a == gVar) {
                        if (f80504f.mo76600b(abstractC14775b, gVar, m76587j(gVar.f80525b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    m76585h(runnable, eVarM76592f.f80517b);
                }
                eVarM76592f = eVar;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m76585h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f80503e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    private V m76586i(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m76582c("Task was cancelled.", ((c) obj).f80512b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f80514a);
        }
        if (obj == f80505g) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: j */
    public static Object m76587j(InterfaceFutureC16850n<?> interfaceFutureC16850n) {
        if (interfaceFutureC16850n instanceof AbstractC14775b) {
            Object obj = ((AbstractC14775b) interfaceFutureC16850n).f80506a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f80511a) {
                return cVar.f80512b != null ? new c(false, cVar.f80512b) : c.f80510d;
            }
            return obj;
        }
        boolean zIsCancelled = interfaceFutureC16850n.isCancelled();
        if ((!f80502d) && zIsCancelled) {
            return c.f80510d;
        }
        try {
            Object objM76588k = m76588k(interfaceFutureC16850n);
            return objM76588k == null ? f80505g : objM76588k;
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC16850n, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th2) {
            return new d(th2);
        }
    }

    /* JADX INFO: renamed from: k */
    private static <V> V m76588k(Future<V> future) throws ExecutionException {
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

    /* JADX INFO: renamed from: n */
    private void m76589n() {
        i iVar;
        do {
            iVar = this.f80508c;
        } while (!f80504f.mo76601c(this, iVar, i.f80526c));
        while (iVar != null) {
            iVar.m76605b();
            iVar = iVar.f80528b;
        }
    }

    /* JADX INFO: renamed from: s */
    private String m76590s(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    /* JADX INFO: renamed from: b */
    public void m76591b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f80506a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f80502d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f80509c : c.f80510d;
        }
        AbstractC14775b<V> abstractC14775b = this;
        boolean z11 = false;
        while (true) {
            if (f80504f.mo76600b(abstractC14775b, obj, cVar)) {
                if (z10) {
                    abstractC14775b.m76593l();
                }
                m76584g(abstractC14775b);
                if (obj instanceof g) {
                    InterfaceFutureC16850n<? extends V> interfaceFutureC16850n = ((g) obj).f80525b;
                    if (interfaceFutureC16850n instanceof AbstractC14775b) {
                        abstractC14775b = (AbstractC14775b) interfaceFutureC16850n;
                        obj = abstractC14775b.f80506a;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        interfaceFutureC16850n.cancel(z10);
                    }
                }
                return true;
            }
            obj = abstractC14775b.f80506a;
            if (!(obj instanceof g)) {
                return z11;
            }
        }
    }

    @Override // p518og.InterfaceFutureC16850n
    /* JADX INFO: renamed from: e */
    public final void mo245e(Runnable runnable, Executor executor) {
        m76583d(runnable);
        m76583d(executor);
        e eVar = this.f80507b;
        if (eVar != e.f80515d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f80518c = eVar;
                if (f80504f.mo76599a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f80507b;
                }
            } while (eVar != e.f80515d);
        }
        m76585h(runnable, executor);
    }

    /* JADX INFO: renamed from: f */
    public final e m76592f(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f80507b;
        } while (!f80504f.mo76599a(this, eVar2, e.f80515d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f80518c;
            eVar4.f80518c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f80506a;
        if ((obj != null) && (!(obj instanceof g))) {
            return m76586i(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f80508c;
            if (iVar != i.f80526c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.m76604a(iVar);
                    if (f80504f.mo76601c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m76595o(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f80506a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return m76586i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m76595o(iVar2);
                        break;
                    }
                    iVar = this.f80508c;
                    if (iVar == i.f80526c) {
                    }
                }
            }
            return m76586i(this.f80506a);
        }
        while (nanos > 0) {
            Object obj3 = this.f80506a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return m76586i(obj3);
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
    public final boolean isCancelled() {
        return this.f80506a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f80506a;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX INFO: renamed from: l */
    public void m76593l() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public String m76594m() {
        Object obj = this.f80506a;
        if (obj instanceof g) {
            return "setFuture=[" + m76590s(((g) obj).f80525b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: o */
    public final void m76595o(i iVar) {
        iVar.f80527a = null;
        while (true) {
            i iVar2 = this.f80508c;
            if (iVar2 == i.f80526c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f80528b;
                if (iVar2.f80527a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f80528b = iVar4;
                    if (iVar3.f80527a == null) {
                    }
                } else if (!f80504f.mo76601c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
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
    /* JADX INFO: renamed from: p */
    public boolean mo76596p(V v10) {
        if (v10 == null) {
            v10 = (V) f80505g;
        }
        if (!f80504f.mo76600b(this, null, v10)) {
            return false;
        }
        m76584g(this);
        return true;
    }

    /* JADX INFO: renamed from: q */
    public boolean mo76597q(Throwable th2) {
        if (!f80504f.mo76600b(this, null, new d((Throwable) m76583d(th2)))) {
            return false;
        }
        m76584g(this);
        return true;
    }

    /* JADX INFO: renamed from: r */
    public boolean mo76598r(InterfaceFutureC16850n<? extends V> interfaceFutureC16850n) {
        d dVar;
        m76583d(interfaceFutureC16850n);
        Object obj = this.f80506a;
        if (obj == null) {
            if (interfaceFutureC16850n.isDone()) {
                if (!f80504f.mo76600b(this, null, m76587j(interfaceFutureC16850n))) {
                    return false;
                }
                m76584g(this);
                return true;
            }
            g gVar = new g(this, interfaceFutureC16850n);
            if (f80504f.mo76600b(this, null, gVar)) {
                try {
                    interfaceFutureC16850n.mo245e(gVar, EnumC14776c.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        dVar = new d(th2);
                    } catch (Throwable unused) {
                        dVar = d.f80513b;
                    }
                    f80504f.mo76600b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f80506a;
        }
        if (obj instanceof c) {
            interfaceFutureC16850n.cancel(((c) obj).f80511a);
        }
        return false;
    }

    public String toString() {
        String strM76594m;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m76581a(sb2);
        } else {
            try {
                strM76594m = m76594m();
            } catch (RuntimeException e10) {
                strM76594m = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strM76594m != null && !strM76594m.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strM76594m);
                sb2.append("]");
            } else if (isDone()) {
                m76581a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j6.b$i */
    public static final class i {

        /* JADX INFO: renamed from: c */
        public static final i f80526c = new i(false);

        /* JADX INFO: renamed from: a */
        public volatile Thread f80527a;

        /* JADX INFO: renamed from: b */
        public volatile i f80528b;

        public i() {
            AbstractC14775b.f80504f.mo76603e(this, Thread.currentThread());
        }

        /* JADX INFO: renamed from: a */
        public void m76604a(i iVar) {
            AbstractC14775b.f80504f.mo76602d(this, iVar);
        }

        /* JADX INFO: renamed from: b */
        public void m76605b() {
            Thread thread = this.f80527a;
            if (thread != null) {
                this.f80527a = null;
                LockSupport.unpark(thread);
            }
        }

        public i(boolean z10) {
        }
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f80506a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return m76586i(obj2);
            }
            i iVar = this.f80508c;
            if (iVar != i.f80526c) {
                i iVar2 = new i();
                do {
                    iVar2.m76604a(iVar);
                    if (f80504f.mo76601c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f80506a;
                            } else {
                                m76595o(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return m76586i(obj);
                    }
                    iVar = this.f80508c;
                } while (iVar != i.f80526c);
            }
            return m76586i(this.f80506a);
        }
        throw new InterruptedException();
    }
}
