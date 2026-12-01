package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class jg4 extends ye4 {

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC16850n f50800h;

    /* JADX INFO: renamed from: i */
    public ScheduledFuture f50801i;

    public jg4(InterfaceFutureC16850n interfaceFutureC16850n) {
        interfaceFutureC16850n.getClass();
        this.f50800h = interfaceFutureC16850n;
    }

    /* JADX INFO: renamed from: D */
    public static InterfaceFutureC16850n m51347D(InterfaceFutureC16850n interfaceFutureC16850n, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        jg4 jg4Var = new jg4(interfaceFutureC16850n);
        hg4 hg4Var = new hg4(jg4Var);
        jg4Var.f50801i = scheduledExecutorService.schedule(hg4Var, j10, timeUnit);
        interfaceFutureC16850n.mo245e(hg4Var, we4.INSTANCE);
        return jg4Var;
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ InterfaceFutureC16850n m51348E() {
        return this.f50800h;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ ScheduledFuture m51349F() {
        return this.f50801i;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m51350G(ScheduledFuture scheduledFuture) {
        this.f50801i = null;
    }

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: m */
    public final void mo49701m() {
        m56108v(this.f50800h);
        ScheduledFuture scheduledFuture = this.f50801i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f50800h = null;
        this.f50801i = null;
    }

    @Override // com.google.android.gms.internal.ads.td4
    /* JADX INFO: renamed from: n */
    public final String mo49702n() {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f50800h;
        ScheduledFuture scheduledFuture = this.f50801i;
        if (interfaceFutureC16850n == null) {
            return null;
        }
        String string = interfaceFutureC16850n.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 14);
        sb2.append("inputFuture=[");
        sb2.append(string);
        sb2.append("]");
        String string2 = sb2.toString();
        if (scheduledFuture == null) {
            return string2;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return string2;
        }
        StringBuilder sb3 = new StringBuilder(string2.length() + 19 + String.valueOf(delay).length() + 4);
        sb3.append(string2);
        sb3.append(", remaining delay=[");
        sb3.append(delay);
        sb3.append(" ms]");
        return sb3.toString();
    }
}
