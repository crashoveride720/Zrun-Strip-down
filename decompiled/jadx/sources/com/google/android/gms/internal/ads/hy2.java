package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import ne.C16465c;
import p306ef.C13353l;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class hy2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final wp0 f49535a;

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f49536b;

    /* JADX INFO: renamed from: c */
    public final tf4 f49537c;

    public hy2(String str, C9544uy c9544uy, wp0 wp0Var, ScheduledExecutorService scheduledExecutorService, tf4 tf4Var) {
        this.f49535a = wp0Var;
        this.f49536b = scheduledExecutorService;
        this.f49537c = tf4Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ iy2 m50482a(Exception exc) {
        this.f49535a.m57511l(exc, "AppSetIdInfoGmscoreSignal");
        return new iy2(null, -1);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43815b4)).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43905g4)).booleanValue()) {
                InterfaceFutureC16850n interfaceFutureC16850nM46401a = ap3.m46401a(C13353l.m71783c(null), null);
                tf4 tf4Var = this.f49537c;
                InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(interfaceFutureC16850nM46401a, new pe4() { // from class: com.google.android.gms.internal.ads.gy2
                    @Override // com.google.android.gms.internal.ads.pe4
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                        C16465c c16465c = (C16465c) obj;
                        return c16465c == null ? jf4.m51318a(new iy2(null, -1)) : jf4.m51318a(new iy2(c16465c.m82766a(), c16465c.m82767b()));
                    }
                }, tf4Var);
                if (((Boolean) r50.f55369a.m53280e()).booleanValue()) {
                    interfaceFutureC16850nM51327j = jf4.m51326i(interfaceFutureC16850nM51327j, ((Long) r50.f55370b.m53280e()).longValue(), TimeUnit.MILLISECONDS, this.f49536b);
                }
                return jf4.m51324g(interfaceFutureC16850nM51327j, Exception.class, new x54() { // from class: com.google.android.gms.internal.ads.fy2
                    @Override // com.google.android.gms.internal.ads.x54
                    public final /* synthetic */ Object apply(Object obj) {
                        return this.f47789a.m50482a((Exception) obj);
                    }
                }, tf4Var);
            }
        }
        return jf4.m51318a(new iy2(null, -1));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 43;
    }
}
