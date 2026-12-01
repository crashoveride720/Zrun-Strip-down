package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class lo2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n f52102a;

    /* JADX INFO: renamed from: b */
    public final Executor f52103b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f52104c;

    public lo2(InterfaceFutureC16850n interfaceFutureC16850n, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f52102a = interfaceFutureC16850n;
        this.f52103b = executor;
        this.f52104c = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f52102a;
        ko2 ko2Var = new pe4() { // from class: com.google.android.gms.internal.ads.ko2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return jf4.m51318a(new mo2((String) obj));
            }
        };
        Executor executor = this.f52103b;
        InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(interfaceFutureC16850n, ko2Var, executor);
        s30 s30Var = b40.f44130se;
        if (((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue() > 0) {
            interfaceFutureC16850nM51327j = jf4.m51326i(interfaceFutureC16850nM51327j, ((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue(), TimeUnit.MILLISECONDS, this.f52104c);
        }
        return jf4.m51325h(interfaceFutureC16850nM51327j, Throwable.class, new pe4() { // from class: com.google.android.gms.internal.ads.io2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return ((Throwable) obj) instanceof TimeoutException ? jf4.m51318a(new mo2(Integer.toString(17))) : jf4.m51318a(new mo2(null));
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 6;
    }
}
