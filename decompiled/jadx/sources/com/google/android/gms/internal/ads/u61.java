package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class u61 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f57789a;

    /* JADX INFO: renamed from: b */
    public final bi5 f57790b;

    /* JADX INFO: renamed from: c */
    public final bi5 f57791c;

    public u61(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f57789a = bi5Var;
        this.f57790b = bi5Var2;
        this.f57791c = bi5Var3;
    }

    /* JADX INFO: renamed from: b */
    public static u61 m56426b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new u61(bi5Var, bi5Var2, bi5Var3);
    }

    /* JADX INFO: renamed from: c */
    public static vh1 m56427c(ScheduledExecutorService scheduledExecutorService, InterfaceC18466e interfaceC18466e, j22 j22Var) {
        return new vh1(scheduledExecutorService, interfaceC18466e, j22Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final vh1 mo45900p() {
        return m56427c((ScheduledExecutorService) this.f57789a.mo45900p(), (InterfaceC18466e) this.f57790b.mo45900p(), (j22) this.f57791c.mo45900p());
    }
}
