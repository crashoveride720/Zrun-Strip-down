package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class j82 {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f50668a;

    /* JADX INFO: renamed from: b */
    public final tf4 f50669b;

    /* JADX INFO: renamed from: c */
    public final tf4 f50670c;

    /* JADX INFO: renamed from: d */
    public final j92 f50671d;

    /* JADX INFO: renamed from: e */
    public final lh5 f50672e;

    public j82(ScheduledExecutorService scheduledExecutorService, tf4 tf4Var, tf4 tf4Var2, j92 j92Var, lh5 lh5Var) {
        this.f50668a = scheduledExecutorService;
        this.f50669b = tf4Var;
        this.f50670c = tf4Var2;
        this.f50671d = j92Var;
        this.f50672e = lh5Var;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m51132a(final zzcch zzcchVar) {
        InterfaceFutureC16850n interfaceFutureC16850nSubmit;
        String str = zzcchVar.zzd;
        C19070s.m92441g();
        if (C21148d2.m98822f(str)) {
            interfaceFutureC16850nSubmit = jf4.m51320c(new y92(1));
        } else {
            interfaceFutureC16850nSubmit = (((Boolean) C19327a0.m93451c().m58502d(b40.f43529K8)).booleanValue() || ((Boolean) q60.f54832a.m53280e()).booleanValue()) ? this.f50670c.submit(new Callable() { // from class: com.google.android.gms.internal.ads.g82
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f48224a.m51134c(zzcchVar);
                }
            }) : this.f50671d.m51204c(zzcchVar);
        }
        final int callingUid = Binder.getCallingUid();
        return (ze4) jf4.m51325h((ze4) jf4.m51326i(ze4.m58686C(interfaceFutureC16850nSubmit), ((Integer) C19327a0.m93451c().m58502d(b40.f43629Q6)).intValue(), TimeUnit.SECONDS, this.f50668a), Throwable.class, new pe4() { // from class: com.google.android.gms.internal.ads.i82
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f49782a.m51133b(zzcchVar, callingUid, (Throwable) obj);
            }
        }, this.f50669b);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceFutureC16850n m51133b(final zzcch zzcchVar, int i10, Throwable th2) {
        Bundle bundle;
        if (zzcchVar != null && (bundle = zzcchVar.zzm) != null) {
            bundle.putBoolean("ls", true);
        }
        return jf4.m51327j(((qb2) this.f50672e.m52294p()).m54653d6(zzcchVar, i10), new pe4() { // from class: com.google.android.gms.internal.ads.h82
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return jf4.m51318a(new z92((InputStream) obj, zzcchVar));
            }
        }, this.f50669b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ z92 m51134c(zzcch zzcchVar) {
        return (z92) this.f50671d.m51204c(zzcchVar).get(((Integer) C19327a0.m93451c().m58502d(b40.f43629Q6)).intValue(), TimeUnit.SECONDS);
    }
}
