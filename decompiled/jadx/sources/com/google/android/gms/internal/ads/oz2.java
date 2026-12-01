package com.google.android.gms.internal.ads;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class oz2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final wp0 f54132a;

    /* JADX INFO: renamed from: b */
    public final boolean f54133b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f54134c;

    /* JADX INFO: renamed from: d */
    public final tf4 f54135d;

    /* JADX INFO: renamed from: e */
    public final int f54136e;

    public oz2(wp0 wp0Var, boolean z10, mp0 mp0Var, tf4 tf4Var, String str, ScheduledExecutorService scheduledExecutorService, int i10) {
        this.f54132a = wp0Var;
        this.f54133b = z10;
        this.f54135d = tf4Var;
        this.f54134c = scheduledExecutorService;
        this.f54136e = i10;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ pz2 m54063a(Exception exc) {
        this.f54132a.m57511l(exc, "TrustlessTokenSignal");
        return new pz2(null);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43980k8)).booleanValue() && this.f54133b) {
            return jf4.m51318a(new pz2(null));
        }
        if (!Arrays.asList(((String) C19327a0.m93451c().m58502d(b40.f44016m8)).split(SystemInfoUtil.COMMA)).contains(String.valueOf(this.f54136e))) {
            return jf4.m51318a(new pz2(null));
        }
        InterfaceFutureC16850n interfaceFutureC16850nM51318a = jf4.m51318a(null);
        tf4 tf4Var = this.f54135d;
        return jf4.m51324g(jf4.m51326i(jf4.m51328k(interfaceFutureC16850nM51318a, new x54() { // from class: com.google.android.gms.internal.ads.nz2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return new pz2((String) obj);
            }
        }, tf4Var), ((Long) u60.f57788b.m53280e()).longValue(), TimeUnit.MILLISECONDS, this.f54134c), Exception.class, new x54() { // from class: com.google.android.gms.internal.ads.mz2
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f52935a.m54063a((Exception) obj);
            }
        }, tf4Var);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 50;
    }
}
