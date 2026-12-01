package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class fv2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final ww2 f47751a;

    /* JADX INFO: renamed from: b */
    public final long f47752b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f47753c;

    public fv2(ww2 ww2Var, long j10, ScheduledExecutorService scheduledExecutorService) {
        this.f47751a = ww2Var;
        this.f47752b = j10;
        this.f47753c = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceFutureC16850n m49452a(Throwable th2) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43975k3)).booleanValue()) {
            ww2 ww2Var = this.f47751a;
            wp0 wp0VarM92446l = C19070s.m92446l();
            int iMo46736p = ww2Var.mo46736p();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iMo46736p).length() + 22);
            sb2.append("OptionalSignalTimeout:");
            sb2.append(iMo46736p);
            wp0VarM92446l.m57511l(th2, sb2.toString());
        }
        return jf4.m51318a(null);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        InterfaceFutureC16850n interfaceFutureC16850nMo46735k = this.f47751a.mo46735k();
        TimeUnit timeUnit = ((Boolean) C19327a0.m93451c().m58502d(b40.f44011m3)).booleanValue() ? TimeUnit.MICROSECONDS : TimeUnit.MILLISECONDS;
        long j10 = this.f47752b;
        if (j10 > 0) {
            interfaceFutureC16850nMo46735k = jf4.m51326i(interfaceFutureC16850nMo46735k, j10, timeUnit, this.f47753c);
        }
        return jf4.m51325h(interfaceFutureC16850nMo46735k, Throwable.class, new pe4() { // from class: com.google.android.gms.internal.ads.ev2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f47146a.m49452a((Throwable) obj);
            }
        }, kq0.f51524h);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return this.f47751a.mo46736p();
    }
}
