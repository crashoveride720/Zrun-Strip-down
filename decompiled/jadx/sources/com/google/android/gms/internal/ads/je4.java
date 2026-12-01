package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public abstract class je4 extends ne4 {

    /* JADX INFO: renamed from: o */
    public static final rf4 f50767o = new rf4(je4.class);

    /* JADX INFO: renamed from: l */
    public h94 f50768l;

    /* JADX INFO: renamed from: m */
    public final boolean f50769m;

    /* JADX INFO: renamed from: n */
    public final boolean f50770n;

    public je4(h94 h94Var, boolean z10, boolean z11) {
        super(h94Var.size());
        this.f50768l = h94Var;
        this.f50769m = z10;
        this.f50770n = z11;
    }

    /* JADX INFO: renamed from: I */
    public static void m51283I(Throwable th2) {
        f50767o.m55114a().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", true != (th2 instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th2);
    }

    /* JADX INFO: renamed from: L */
    public static boolean m51284L(Set set, Throwable th2) {
        while (th2 != null) {
            if (!set.add(th2)) {
                return false;
            }
            th2 = th2.getCause();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ne4
    /* JADX INFO: renamed from: E */
    public final void mo51285E(Set set) {
        set.getClass();
        if (isCancelled()) {
            return;
        }
        Throwable thMo54263a = mo54263a();
        Objects.requireNonNull(thMo54263a);
        m51284L(set, thMo54263a);
    }

    /* JADX INFO: renamed from: F */
    public void mo51286F(int i10) {
        this.f50768l = null;
    }

    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final void m51294P(int i10, InterfaceFutureC16850n interfaceFutureC16850n) {
        try {
            if (interfaceFutureC16850n.isCancelled()) {
                this.f50768l = null;
                cancel(false);
            } else {
                m51289J(i10, interfaceFutureC16850n);
            }
        } finally {
            m51295Q(null);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m51288H(Throwable th2) {
        th2.getClass();
        if (this.f50769m && !mo49720l(th2) && m51284L(m53424C(), th2)) {
            m51283I(th2);
        } else if (th2 instanceof Error) {
            m51283I(th2);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m51289J(int i10, InterfaceFutureC16850n interfaceFutureC16850n) {
        try {
            mo51292N(i10, og4.m53881a(interfaceFutureC16850n));
        } catch (ExecutionException e10) {
            m51288H(e10.getCause());
        } catch (Throwable th2) {
            m51288H(th2);
        }
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void m51295Q(h94 h94Var) {
        int iM53425D = m53425D();
        int i10 = 0;
        g64.m49638i(iM53425D >= 0, "Less than 0 remaining futures");
        if (iM53425D == 0) {
            if (h94Var != null) {
                cc4 it = h94Var.iterator();
                while (it.hasNext()) {
                    InterfaceFutureC16850n interfaceFutureC16850n = (InterfaceFutureC16850n) it.next();
                    if (!interfaceFutureC16850n.isCancelled()) {
                        m51289J(i10, interfaceFutureC16850n);
                    }
                    i10++;
                }
            }
            this.f53292h = null;
            mo51293O();
            mo51286F(2);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m51291M() {
        Objects.requireNonNull(this.f50768l);
        if (this.f50768l.isEmpty()) {
            mo51293O();
            return;
        }
        boolean z10 = this.f50769m;
        h94 h94Var = this.f50768l;
        if (!z10) {
            final h94 h94Var2 = true != this.f50770n ? null : h94Var;
            Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.he4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f49229a.m51295Q(h94Var2);
                }
            };
            cc4 it = h94Var.iterator();
            while (it.hasNext()) {
                InterfaceFutureC16850n interfaceFutureC16850n = (InterfaceFutureC16850n) it.next();
                if (interfaceFutureC16850n.isDone()) {
                    m51295Q(h94Var2);
                } else {
                    interfaceFutureC16850n.mo245e(runnable, we4.INSTANCE);
                }
            }
            return;
        }
        cc4 it2 = h94Var.iterator();
        final int i10 = 0;
        while (it2.hasNext()) {
            final InterfaceFutureC16850n interfaceFutureC16850n2 = (InterfaceFutureC16850n) it2.next();
            int i11 = i10 + 1;
            if (interfaceFutureC16850n2.isDone()) {
                m51294P(i10, interfaceFutureC16850n2);
            } else {
                interfaceFutureC16850n2.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.ie4
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f49868a.m51294P(i10, interfaceFutureC16850n2);
                    }
                }, we4.INSTANCE);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: N */
    public abstract void mo51292N(int i10, Object obj);

    /* JADX INFO: renamed from: O */
    public abstract void mo51293O();

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: m */
    public final void mo49701m() {
        h94 h94Var = this.f50768l;
        mo51286F(1);
        if ((h94Var != null) && isCancelled()) {
            boolean zM56106t = m56106t();
            cc4 it = h94Var.iterator();
            while (it.hasNext()) {
                ((InterfaceFutureC16850n) it.next()).cancel(zM56106t);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: n */
    public final String mo49702n() {
        h94 h94Var = this.f50768l;
        return h94Var != null ? "futures=".concat(h94Var.toString()) : super.mo49702n();
    }
}
