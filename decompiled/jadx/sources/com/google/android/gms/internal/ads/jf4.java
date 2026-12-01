package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class jf4 extends lf4 {
    /* JADX INFO: renamed from: a */
    public static InterfaceFutureC16850n m51318a(Object obj) {
        return obj == null ? nf4.f53319b : new nf4(obj);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceFutureC16850n m51319b() {
        return nf4.f53319b;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceFutureC16850n m51320c(Throwable th2) {
        th2.getClass();
        return new mf4(th2);
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceFutureC16850n m51321d(Callable callable, Executor executor) {
        mg4 mg4Var = new mg4(callable);
        executor.execute(mg4Var);
        return mg4Var;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceFutureC16850n m51322e(Runnable runnable, Executor executor) {
        mg4 mg4VarM52787D = mg4.m52787D(runnable, null);
        executor.execute(mg4VarM52787D);
        return mg4VarM52787D;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceFutureC16850n m51323f(oe4 oe4Var, Executor executor) {
        mg4 mg4Var = new mg4(oe4Var);
        executor.execute(mg4Var);
        return mg4Var;
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceFutureC16850n m51324g(InterfaceFutureC16850n interfaceFutureC16850n, Class cls, x54 x54Var, Executor executor) {
        int i10 = md4.f52568k;
        ld4 ld4Var = new ld4(interfaceFutureC16850n, cls, x54Var);
        interfaceFutureC16850n.mo245e(ld4Var, ag4.m46230e(executor, ld4Var));
        return ld4Var;
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceFutureC16850n m51325h(InterfaceFutureC16850n interfaceFutureC16850n, Class cls, pe4 pe4Var, Executor executor) {
        int i10 = md4.f52568k;
        kd4 kd4Var = new kd4(interfaceFutureC16850n, cls, pe4Var);
        interfaceFutureC16850n.mo245e(kd4Var, ag4.m46230e(executor, kd4Var));
        return kd4Var;
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceFutureC16850n m51326i(InterfaceFutureC16850n interfaceFutureC16850n, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return interfaceFutureC16850n.isDone() ? interfaceFutureC16850n : jg4.m51347D(interfaceFutureC16850n, j10, timeUnit, scheduledExecutorService);
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceFutureC16850n m51327j(InterfaceFutureC16850n interfaceFutureC16850n, pe4 pe4Var, Executor executor) {
        int i10 = ge4.f48297j;
        ee4 ee4Var = new ee4(interfaceFutureC16850n, pe4Var);
        interfaceFutureC16850n.mo245e(ee4Var, ag4.m46230e(executor, ee4Var));
        return ee4Var;
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceFutureC16850n m51328k(InterfaceFutureC16850n interfaceFutureC16850n, x54 x54Var, Executor executor) {
        int i10 = ge4.f48297j;
        fe4 fe4Var = new fe4(interfaceFutureC16850n, x54Var);
        interfaceFutureC16850n.mo245e(fe4Var, ag4.m46230e(executor, fe4Var));
        return fe4Var;
    }

    @SafeVarargs
    /* JADX INFO: renamed from: l */
    public static InterfaceFutureC16850n m51329l(InterfaceFutureC16850n... interfaceFutureC16850nArr) {
        return new qe4(m94.m52743z(interfaceFutureC16850nArr), true);
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceFutureC16850n m51330m(Iterable iterable) {
        dc4 dc4Var = m94.f52503b;
        return new qe4(m94.m52742y((Collection) iterable), true);
    }

    /* JADX INFO: renamed from: n */
    public static hf4 m51331n(Iterable iterable) {
        dc4 dc4Var = m94.f52503b;
        return new hf4(false, m94.m52742y((Collection) iterable), null);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: o */
    public static hf4 m51332o(InterfaceFutureC16850n... interfaceFutureC16850nArr) {
        return new hf4(true, m94.m52743z(interfaceFutureC16850nArr), null);
    }

    /* JADX INFO: renamed from: p */
    public static hf4 m51333p(Iterable iterable) {
        dc4 dc4Var = m94.f52503b;
        iterable.getClass();
        return new hf4(true, m94.m52742y((Collection) iterable), null);
    }

    /* JADX INFO: renamed from: q */
    public static InterfaceFutureC16850n m51334q(InterfaceFutureC16850n interfaceFutureC16850n) {
        if (interfaceFutureC16850n.isDone()) {
            return interfaceFutureC16850n;
        }
        if4 if4Var = new if4(interfaceFutureC16850n);
        interfaceFutureC16850n.mo245e(if4Var, we4.INSTANCE);
        return if4Var;
    }

    @SafeVarargs
    /* JADX INFO: renamed from: r */
    public static InterfaceFutureC16850n m51335r(InterfaceFutureC16850n... interfaceFutureC16850nArr) {
        return new qe4(m94.m52743z(interfaceFutureC16850nArr), false);
    }

    /* JADX INFO: renamed from: s */
    public static void m51336s(InterfaceFutureC16850n interfaceFutureC16850n, ff4 ff4Var, Executor executor) {
        ff4Var.getClass();
        interfaceFutureC16850n.mo245e(new gf4(interfaceFutureC16850n, ff4Var), executor);
    }

    /* JADX INFO: renamed from: t */
    public static Object m51337t(Future future) throws ExecutionException {
        if (future.isDone()) {
            return og4.m53881a(future);
        }
        C18248r0.m88772a(y64.m58148d("Future was expected to be done: %s", future));
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static Object m51338u(Future future) {
        try {
            return og4.m53881a(future);
        } catch (ExecutionException e10) {
            if (e10.getCause() instanceof Error) {
                throw new xe4((Error) e10.getCause());
            }
            throw new ng4(e10.getCause());
        }
    }
}
