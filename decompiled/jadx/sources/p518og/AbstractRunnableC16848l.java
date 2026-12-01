package p518og;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: og.l */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRunnableC16848l<T> extends AtomicReference<Runnable> implements Runnable {

    /* JADX INFO: renamed from: a */
    public static final Runnable f87249a;

    /* JADX INFO: renamed from: b */
    public static final Runnable f87250b;

    /* JADX INFO: renamed from: og.l$b */
    public static final class b extends AbstractOwnableSynchronizer implements Runnable {

        /* JADX INFO: renamed from: a */
        public final AbstractRunnableC16848l<?> f87251a;

        public b(AbstractRunnableC16848l<?> abstractRunnableC16848l) {
            this.f87251a = abstractRunnableC16848l;
        }

        /* JADX INFO: renamed from: b */
        public final void m84203b(Thread thread) {
            super.setExclusiveOwnerThread(thread);
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return this.f87251a.toString();
        }
    }

    /* JADX INFO: renamed from: og.l$c */
    public static final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    static {
        f87249a = new c();
        f87250b = new c();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo84195a(Throwable th2);

    /* JADX INFO: renamed from: b */
    public abstract void mo84196b(T t10);

    /* JADX INFO: renamed from: c */
    public final void m84197c() {
        Runnable runnable = get();
        if (runnable instanceof Thread) {
            b bVar = new b();
            bVar.m84203b(Thread.currentThread());
            if (compareAndSet(runnable, bVar)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (getAndSet(f87249a) == f87250b) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo84198d();

    /* JADX INFO: renamed from: e */
    public abstract T mo84199e() throws Exception;

    /* JADX INFO: renamed from: f */
    public abstract String mo84200f();

    /* JADX INFO: renamed from: g */
    public final void m84201g(Thread thread) {
        Runnable runnable = get();
        b bVar = null;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            boolean z11 = runnable instanceof b;
            if (!z11 && runnable != f87250b) {
                break;
            }
            if (z11) {
                bVar = (b) runnable;
            }
            i10++;
            if (i10 > 1000) {
                Runnable runnable2 = f87250b;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    z10 = Thread.interrupted() || z10;
                    LockSupport.park(bVar);
                }
            } else {
                Thread.yield();
            }
            runnable = get();
        }
        if (z10) {
            thread.interrupt();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objMo84199e = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zMo84198d = mo84198d();
            if (!zMo84198d) {
                try {
                    objMo84199e = mo84199e();
                } catch (Throwable th2) {
                    try {
                        C16856t.m84215a(th2);
                        if (!compareAndSet(threadCurrentThread, f87249a)) {
                            m84201g(threadCurrentThread);
                        }
                        if (zMo84198d) {
                            return;
                        }
                        mo84195a(th2);
                        return;
                    } catch (Throwable th3) {
                        if (!compareAndSet(threadCurrentThread, f87249a)) {
                            m84201g(threadCurrentThread);
                        }
                        if (!zMo84198d) {
                            mo84196b(C16854r.m84212a(null));
                        }
                        throw th3;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, f87249a)) {
                m84201g(threadCurrentThread);
            }
            if (zMo84198d) {
                return;
            }
            mo84196b(C16854r.m84212a(objMo84199e));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = get();
        if (runnable == f87249a) {
            str = "running=[DONE]";
        } else if (runnable instanceof b) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return str + ", " + mo84200f();
    }
}
