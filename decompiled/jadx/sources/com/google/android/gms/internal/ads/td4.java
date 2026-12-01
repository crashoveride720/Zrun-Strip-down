package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public abstract class td4<V> extends be4<V> {
    /* JADX INFO: renamed from: A */
    public static void m56096A(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            Logger loggerM55114a = be4.f44419e.m55114a();
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
            sb2.append("RuntimeException while executing runnable ");
            sb2.append(strValueOf);
            sb2.append(" with executor ");
            sb2.append(strValueOf2);
            loggerM55114a.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", sb2.toString(), (Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: B */
    public static Object m56097B(Object obj) {
        return obj == null ? be4.f44418d : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public static Object m56098o(InterfaceFutureC16850n interfaceFutureC16850n) {
        Throwable thMo54263a;
        if (interfaceFutureC16850n instanceof rd4) {
            Object nd4Var = ((td4) interfaceFutureC16850n).f44422a;
            if (nd4Var instanceof nd4) {
                nd4 nd4Var2 = (nd4) nd4Var;
                if (nd4Var2.f53272a) {
                    Throwable th2 = nd4Var2.f53273b;
                    nd4Var = th2 != null ? new nd4(false, th2) : nd4.f53271d;
                }
            }
            Objects.requireNonNull(nd4Var);
            return nd4Var;
        }
        if ((interfaceFutureC16850n instanceof pg4) && (thMo54263a = ((pg4) interfaceFutureC16850n).mo54263a()) != null) {
            return new pd4(thMo54263a);
        }
        boolean zIsCancelled = interfaceFutureC16850n.isCancelled();
        if ((!be4.f44420f) && zIsCancelled) {
            nd4 nd4Var3 = nd4.f53271d;
            Objects.requireNonNull(nd4Var3);
            return nd4Var3;
        }
        try {
            Object objM56099p = m56099p(interfaceFutureC16850n);
            if (!zIsCancelled) {
                return m56097B(objM56099p);
            }
            String strValueOf = String.valueOf(interfaceFutureC16850n);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 84);
            sb2.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb2.append(strValueOf);
            return new nd4(false, new IllegalArgumentException(sb2.toString()));
        } catch (Error | Exception e10) {
            return new pd4(e10);
        } catch (CancellationException e11) {
            return !zIsCancelled ? new pd4(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(interfaceFutureC16850n)), e11)) : new nd4(false, e11);
        } catch (ExecutionException e12) {
            return zIsCancelled ? new nd4(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC16850n)), e12)) : new pd4(e12.getCause());
        }
    }

    /* JADX INFO: renamed from: p */
    public static Object m56099p(Future future) throws ExecutionException {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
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
        return obj;
    }

    /* JADX INFO: renamed from: q */
    public static Object m56100q(Object obj) throws ExecutionException {
        if (obj instanceof nd4) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((nd4) obj).f53273b);
            throw cancellationException;
        }
        if (obj instanceof pd4) {
            throw new ExecutionException(((pd4) obj).f54429a);
        }
        if (obj == be4.f44418d) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m56101r(Object obj) {
        return !(obj instanceof od4);
    }

    /* JADX INFO: renamed from: y */
    public static void m56104y(td4 td4Var, boolean z10) {
        qd4 qd4Var = null;
        while (true) {
            td4Var.m46937g();
            if (z10) {
                td4Var.mo56105s();
            }
            td4Var.mo49701m();
            qd4 qd4Var2 = qd4Var;
            qd4 qd4VarM46936d = td4Var.m46936d(qd4.f54919d);
            qd4 qd4Var3 = qd4Var2;
            while (qd4VarM46936d != null) {
                qd4 qd4Var4 = qd4VarM46936d.f54922c;
                qd4VarM46936d.f54922c = qd4Var3;
                qd4Var3 = qd4VarM46936d;
                qd4VarM46936d = qd4Var4;
            }
            while (qd4Var3 != null) {
                Runnable runnable = qd4Var3.f54920a;
                qd4Var = qd4Var3.f54922c;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof od4) {
                    od4 od4Var = (od4) runnable2;
                    td4Var = od4Var.f53818a;
                    if (td4Var.f44422a == od4Var && be4.m46932f(td4Var, od4Var, m56098o(od4Var.f53819b))) {
                        z10 = false;
                    }
                } else {
                    Executor executor = qd4Var3.f54921b;
                    Objects.requireNonNull(executor);
                    m56096A(runnable2, executor);
                }
                qd4Var3 = qd4Var;
            }
            return;
        }
    }

    @Override // com.google.android.gms.internal.ads.pg4
    /* JADX INFO: renamed from: a */
    public final Throwable mo54263a() {
        if (!(this instanceof rd4)) {
            return null;
        }
        Object obj = this.f44422a;
        if (obj instanceof pd4) {
            return ((pd4) obj).f54429a;
        }
        return null;
    }

    public boolean cancel(boolean z10) {
        nd4 nd4Var;
        Object obj = this.f44422a;
        if (!(obj instanceof od4) && !(obj == null)) {
            return false;
        }
        if (be4.f44420f) {
            nd4Var = new nd4(z10, new CancellationException("Future.cancel() was called."));
        } else {
            nd4Var = z10 ? nd4.f53270c : nd4.f53271d;
            Objects.requireNonNull(nd4Var);
        }
        td4<V> td4Var = this;
        boolean z11 = false;
        while (true) {
            if (be4.m46932f(td4Var, obj, nd4Var)) {
                m56104y(td4Var, z10);
                if (obj instanceof od4) {
                    InterfaceFutureC16850n<? extends V> interfaceFutureC16850n = ((od4) obj).f53819b;
                    if (interfaceFutureC16850n instanceof rd4) {
                        td4Var = (td4) interfaceFutureC16850n;
                        obj = td4Var.f44422a;
                        if (!(obj == null) && !(obj instanceof od4)) {
                            return true;
                        }
                        z11 = true;
                    } else {
                        interfaceFutureC16850n.cancel(z10);
                    }
                }
                return true;
            }
            obj = td4Var.f44422a;
            if (m56101r(obj)) {
                return z11;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo245e(Runnable runnable, Executor executor) {
        qd4 qd4Var;
        g64.m49639j(runnable, "Runnable was null.");
        g64.m49639j(executor, "Executor was null.");
        if (!isDone() && (qd4Var = this.f44423b) != qd4.f54919d) {
            qd4 qd4Var2 = new qd4(runnable, executor);
            do {
                qd4Var2.f54922c = qd4Var;
                if (m46935c(qd4Var, qd4Var2)) {
                    return;
                } else {
                    qd4Var = this.f44423b;
                }
            } while (qd4Var != qd4.f54919d);
        }
        m56096A(runnable, executor);
    }

    public Object get() throws ExecutionException, InterruptedException {
        return m46939i();
    }

    public boolean isCancelled() {
        return this.f44422a instanceof nd4;
    }

    public boolean isDone() {
        Object obj = this.f44422a;
        return (obj != null) & m56101r(obj);
    }

    /* JADX INFO: renamed from: k */
    public boolean mo49719k(Object obj) {
        if (!be4.m46932f(this, null, m56097B(obj))) {
            return false;
        }
        m56104y(this, false);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo49720l(Throwable th2) {
        if (!be4.m46932f(this, null, new pd4(th2))) {
            return false;
        }
        m56104y(this, false);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public void mo49701m() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public String mo49702n() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb2 = new StringBuilder(String.valueOf(delay).length() + 21);
        sb2.append("remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: s */
    public void mo56105s() {
    }

    /* JADX INFO: renamed from: t */
    public final boolean m56106t() {
        Object obj = this.f44422a;
        return (obj instanceof nd4) && ((nd4) obj).f53272a;
    }

    public String toString() {
        String strConcat;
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
            m56109z(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f44422a;
            if (obj instanceof od4) {
                sb2.append(", setFuture=[");
                InterfaceFutureC16850n<? extends V> interfaceFutureC16850n = ((od4) obj).f53819b;
                try {
                    if (interfaceFutureC16850n == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(interfaceFutureC16850n);
                    }
                } catch (Throwable th2) {
                    bg4.m46971b(th2);
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(th2.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    strConcat = y64.m58146b(mo49702n());
                } catch (Throwable th3) {
                    bg4.m46971b(th3);
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th3.getClass()));
                }
                if (strConcat != null) {
                    sb2.append(", info=[");
                    sb2.append(strConcat);
                    sb2.append("]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                m56109z(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m56107u(InterfaceFutureC16850n interfaceFutureC16850n) {
        pd4 pd4Var;
        interfaceFutureC16850n.getClass();
        Object obj = this.f44422a;
        if (obj == null) {
            if (interfaceFutureC16850n.isDone()) {
                if (!be4.m46932f(this, null, m56098o(interfaceFutureC16850n))) {
                    return false;
                }
                m56104y(this, false);
                return true;
            }
            od4 od4Var = new od4(this, interfaceFutureC16850n);
            if (be4.m46932f(this, null, od4Var)) {
                try {
                    interfaceFutureC16850n.mo245e(od4Var, we4.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        pd4Var = new pd4(th2);
                    } catch (Error | Exception unused) {
                        pd4Var = pd4.f54428b;
                    }
                    be4.m46932f(this, od4Var, pd4Var);
                }
                return true;
            }
            obj = this.f44422a;
        }
        if (obj instanceof nd4) {
            interfaceFutureC16850n.cancel(((nd4) obj).f53272a);
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public final void m56108v(Future future) {
        if ((future != null) && isCancelled()) {
            future.cancel(m56106t());
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m56109z(StringBuilder sb2) {
        try {
            Object objM56099p = m56099p(this);
            sb2.append("SUCCESS, result=[");
            if (objM56099p == null) {
                sb2.append("null");
            } else if (objM56099p == this) {
                sb2.append("this future");
            } else {
                sb2.append(objM56099p.getClass().getName());
                sb2.append("@");
                sb2.append(Integer.toHexString(System.identityHashCode(objM56099p)));
            }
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

    public Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m46938h(j10, timeUnit);
    }
}
