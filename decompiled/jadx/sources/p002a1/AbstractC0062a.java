package p002a1;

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
import p407j6.C14774a;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: renamed from: a1.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0062a<V> implements InterfaceFutureC16850n<V> {

    /* JADX INFO: renamed from: d */
    public static final boolean f156d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", SpeechSynthesizer.PARAM_CLOSE_UPLOG));

    /* JADX INFO: renamed from: e */
    public static final Logger f157e = Logger.getLogger(AbstractC0062a.class.getName());

    /* JADX INFO: renamed from: f */
    public static final b f158f;

    /* JADX INFO: renamed from: g */
    public static final Object f159g;

    /* JADX INFO: renamed from: a */
    public volatile Object f160a;

    /* JADX INFO: renamed from: b */
    public volatile e f161b;

    /* JADX INFO: renamed from: c */
    public volatile i f162c;

    /* JADX INFO: renamed from: a1.a$b */
    public static abstract class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo253a(AbstractC0062a<?> abstractC0062a, e eVar, e eVar2);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo254b(AbstractC0062a<?> abstractC0062a, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo255c(AbstractC0062a<?> abstractC0062a, i iVar, i iVar2);

        /* JADX INFO: renamed from: d */
        public abstract void mo256d(i iVar, i iVar2);

        /* JADX INFO: renamed from: e */
        public abstract void mo257e(i iVar, Thread thread);
    }

    /* JADX INFO: renamed from: a1.a$c */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final c f163c;

        /* JADX INFO: renamed from: d */
        public static final c f164d;

        /* JADX INFO: renamed from: a */
        public final boolean f165a;

        /* JADX INFO: renamed from: b */
        public final Throwable f166b;

        static {
            if (AbstractC0062a.f156d) {
                f164d = null;
                f163c = null;
            } else {
                f164d = new c(false, null);
                f163c = new c(true, null);
            }
        }

        public c(boolean z10, Throwable th2) {
            this.f165a = z10;
            this.f166b = th2;
        }
    }

    /* JADX INFO: renamed from: a1.a$d */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f167b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a */
        public final Throwable f168a;

        /* JADX INFO: renamed from: a1.a$d$a */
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
            this.f168a = (Throwable) AbstractC0062a.m237d(th2);
        }
    }

    /* JADX INFO: renamed from: a1.a$e */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f169d = new e(null, null);

        /* JADX INFO: renamed from: a */
        public final Runnable f170a;

        /* JADX INFO: renamed from: b */
        public final Executor f171b;

        /* JADX INFO: renamed from: c */
        public e f172c;

        public e(Runnable runnable, Executor executor) {
            this.f170a = runnable;
            this.f171b = executor;
        }
    }

    /* JADX INFO: renamed from: a1.a$f */
    public static final class f extends b {

        /* JADX INFO: renamed from: a */
        public final AtomicReferenceFieldUpdater<i, Thread> f173a;

        /* JADX INFO: renamed from: b */
        public final AtomicReferenceFieldUpdater<i, i> f174b;

        /* JADX INFO: renamed from: c */
        public final AtomicReferenceFieldUpdater<AbstractC0062a, i> f175c;

        /* JADX INFO: renamed from: d */
        public final AtomicReferenceFieldUpdater<AbstractC0062a, e> f176d;

        /* JADX INFO: renamed from: e */
        public final AtomicReferenceFieldUpdater<AbstractC0062a, Object> f177e;

        public f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractC0062a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractC0062a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractC0062a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f173a = atomicReferenceFieldUpdater;
            this.f174b = atomicReferenceFieldUpdater2;
            this.f175c = atomicReferenceFieldUpdater3;
            this.f176d = atomicReferenceFieldUpdater4;
            this.f177e = atomicReferenceFieldUpdater5;
        }

        @Override // p002a1.AbstractC0062a.b
        /* JADX INFO: renamed from: a */
        public boolean mo253a(AbstractC0062a<?> abstractC0062a, e eVar, e eVar2) {
            return C0063b.m260a(this.f176d, abstractC0062a, eVar, eVar2);
        }

        @Override // p002a1.AbstractC0062a.b
        /* JADX INFO: renamed from: b */
        public boolean mo254b(AbstractC0062a<?> abstractC0062a, Object obj, Object obj2) {
            return C0063b.m260a(this.f177e, abstractC0062a, obj, obj2);
        }

        @Override // p002a1.AbstractC0062a.b
        /* JADX INFO: renamed from: c */
        public boolean mo255c(AbstractC0062a<?> abstractC0062a, i iVar, i iVar2) {
            return C0063b.m260a(this.f175c, abstractC0062a, iVar, iVar2);
        }

        @Override // p002a1.AbstractC0062a.b
        /* JADX INFO: renamed from: d */
        public void mo256d(i iVar, i iVar2) {
            this.f174b.lazySet(iVar, iVar2);
        }

        @Override // p002a1.AbstractC0062a.b
        /* JADX INFO: renamed from: e */
        public void mo257e(i iVar, Thread thread) {
            this.f173a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: renamed from: a1.a$g */
    public static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final AbstractC0062a<V> f178a;

        /* JADX INFO: renamed from: b */
        public final InterfaceFutureC16850n<? extends V> f179b;
    }

    /* JADX INFO: renamed from: a1.a$h */
    public static final class h extends b {
        public h() {
            super();
        }

        @Override // p002a1.AbstractC0062a.b
        /* JADX INFO: renamed from: a */
        public boolean mo253a(AbstractC0062a<?> abstractC0062a, e eVar, e eVar2) {
            synchronized (abstractC0062a) {
                try {
                    if (abstractC0062a.f161b != eVar) {
                        return false;
                    }
                    abstractC0062a.f161b = eVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p002a1.AbstractC0062a.b
        /* JADX INFO: renamed from: b */
        public boolean mo254b(AbstractC0062a<?> abstractC0062a, Object obj, Object obj2) {
            synchronized (abstractC0062a) {
                try {
                    if (abstractC0062a.f160a != obj) {
                        return false;
                    }
                    abstractC0062a.f160a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p002a1.AbstractC0062a.b
        /* JADX INFO: renamed from: c */
        public boolean mo255c(AbstractC0062a<?> abstractC0062a, i iVar, i iVar2) {
            synchronized (abstractC0062a) {
                try {
                    if (abstractC0062a.f162c != iVar) {
                        return false;
                    }
                    abstractC0062a.f162c = iVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p002a1.AbstractC0062a.b
        /* JADX INFO: renamed from: d */
        public void mo256d(i iVar, i iVar2) {
            iVar.f182b = iVar2;
        }

        @Override // p002a1.AbstractC0062a.b
        /* JADX INFO: renamed from: e */
        public void mo257e(i iVar, Thread thread) {
            iVar.f181a = thread;
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, C11807bt.f67018aB), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0062a.class, i.class, C11807bt.f67028aL), AtomicReferenceFieldUpdater.newUpdater(AbstractC0062a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC0062a.class, Object.class, C11807bt.f67018aB));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            hVar = new h();
        }
        f158f = hVar;
        if (th != null) {
            f157e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f159g = new Object();
    }

    /* JADX INFO: renamed from: a */
    private void m235a(StringBuilder sb2) {
        try {
            Object objM242k = m242k(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(m252r(objM242k));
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
    private static CancellationException m236c(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    /* JADX INFO: renamed from: d */
    public static <T> T m237d(T t10) {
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
    public static void m238g(AbstractC0062a<?> abstractC0062a) {
        e eVar = null;
        while (true) {
            abstractC0062a.m243n();
            abstractC0062a.m244b();
            e eVarM246f = abstractC0062a.m246f(eVar);
            while (eVarM246f != null) {
                eVar = eVarM246f.f172c;
                Runnable runnable = eVarM246f.f170a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    abstractC0062a = gVar.f178a;
                    if (abstractC0062a.f160a == gVar) {
                        if (f158f.mo254b(abstractC0062a, gVar, m241j(gVar.f179b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    m239h(runnable, eVarM246f.f171b);
                }
                eVarM246f = eVar;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m239h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f157e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    private V m240i(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m236c("Task was cancelled.", ((c) obj).f166b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f168a);
        }
        if (obj == f159g) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: j */
    public static Object m241j(InterfaceFutureC16850n<?> interfaceFutureC16850n) {
        if (interfaceFutureC16850n instanceof AbstractC0062a) {
            Object obj = ((AbstractC0062a) interfaceFutureC16850n).f160a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f165a) {
                return cVar.f166b != null ? new c(false, cVar.f166b) : c.f164d;
            }
            return obj;
        }
        boolean zIsCancelled = interfaceFutureC16850n.isCancelled();
        if ((!f156d) && zIsCancelled) {
            return c.f164d;
        }
        try {
            Object objM242k = m242k(interfaceFutureC16850n);
            return objM242k == null ? f159g : objM242k;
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
    public static <V> V m242k(Future<V> future) throws ExecutionException {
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
    private void m243n() {
        i iVar;
        do {
            iVar = this.f162c;
        } while (!f158f.mo255c(this, iVar, i.f180c));
        while (iVar != null) {
            iVar.m259b();
            iVar = iVar.f182b;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m244b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f160a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f156d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f163c : c.f164d;
        }
        AbstractC0062a<V> abstractC0062a = this;
        boolean z11 = false;
        while (true) {
            if (f158f.mo254b(abstractC0062a, obj, cVar)) {
                if (z10) {
                    abstractC0062a.m247l();
                }
                m238g(abstractC0062a);
                if (obj instanceof g) {
                    InterfaceFutureC16850n<? extends V> interfaceFutureC16850n = ((g) obj).f179b;
                    if (interfaceFutureC16850n instanceof AbstractC0062a) {
                        abstractC0062a = (AbstractC0062a) interfaceFutureC16850n;
                        obj = abstractC0062a.f160a;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        interfaceFutureC16850n.cancel(z10);
                    }
                }
                return true;
            }
            obj = abstractC0062a.f160a;
            if (!(obj instanceof g)) {
                return z11;
            }
        }
    }

    @Override // p518og.InterfaceFutureC16850n
    /* JADX INFO: renamed from: e */
    public final void mo245e(Runnable runnable, Executor executor) {
        m237d(runnable);
        m237d(executor);
        e eVar = this.f161b;
        if (eVar != e.f169d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f172c = eVar;
                if (f158f.mo253a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f161b;
                }
            } while (eVar != e.f169d);
        }
        m239h(runnable, executor);
    }

    /* JADX INFO: renamed from: f */
    public final e m246f(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f161b;
        } while (!f158f.mo253a(this, eVar2, e.f169d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f172c;
            eVar4.f172c = eVar3;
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
        Object obj = this.f160a;
        if ((obj != null) && (!(obj instanceof g))) {
            return m240i(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f162c;
            if (iVar != i.f180c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.m258a(iVar);
                    if (f158f.mo255c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m249o(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f160a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return m240i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m249o(iVar2);
                        break;
                    }
                    iVar = this.f162c;
                    if (iVar == i.f180c) {
                    }
                }
            }
            return m240i(this.f160a);
        }
        while (nanos > 0) {
            Object obj3 = this.f160a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return m240i(obj3);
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
        return this.f160a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f160a;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX INFO: renamed from: l */
    public void m247l() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public String mo248m() {
        Object obj = this.f160a;
        if (obj instanceof g) {
            return "setFuture=[" + m252r(((g) obj).f179b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: o */
    public final void m249o(i iVar) {
        iVar.f181a = null;
        while (true) {
            i iVar2 = this.f162c;
            if (iVar2 == i.f180c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f182b;
                if (iVar2.f181a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f182b = iVar4;
                    if (iVar3.f181a == null) {
                    }
                } else if (!f158f.mo255c(this, iVar2, iVar4)) {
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
    public boolean mo250p(V v10) {
        if (v10 == null) {
            v10 = (V) f159g;
        }
        if (!f158f.mo254b(this, null, v10)) {
            return false;
        }
        m238g(this);
        return true;
    }

    /* JADX INFO: renamed from: q */
    public boolean mo251q(Throwable th2) {
        if (!f158f.mo254b(this, null, new d((Throwable) m237d(th2)))) {
            return false;
        }
        m238g(this);
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final String m252r(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    public String toString() {
        String strMo248m;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m235a(sb2);
        } else {
            try {
                strMo248m = mo248m();
            } catch (RuntimeException e10) {
                strMo248m = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strMo248m != null && !strMo248m.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strMo248m);
                sb2.append("]");
            } else if (isDone()) {
                m235a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a1.a$i */
    public static final class i {

        /* JADX INFO: renamed from: c */
        public static final i f180c = new i(false);

        /* JADX INFO: renamed from: a */
        public volatile Thread f181a;

        /* JADX INFO: renamed from: b */
        public volatile i f182b;

        public i() {
            AbstractC0062a.f158f.mo257e(this, Thread.currentThread());
        }

        /* JADX INFO: renamed from: a */
        public void m258a(i iVar) {
            AbstractC0062a.f158f.mo256d(this, iVar);
        }

        /* JADX INFO: renamed from: b */
        public void m259b() {
            Thread thread = this.f181a;
            if (thread != null) {
                this.f181a = null;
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
            Object obj2 = this.f160a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return m240i(obj2);
            }
            i iVar = this.f162c;
            if (iVar != i.f180c) {
                i iVar2 = new i();
                do {
                    iVar2.m258a(iVar);
                    if (f158f.mo255c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f160a;
                            } else {
                                m249o(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return m240i(obj);
                    }
                    iVar = this.f162c;
                } while (iVar != i.f180c);
            }
            return m240i(this.f160a);
        }
        throw new InterruptedException();
    }
}
