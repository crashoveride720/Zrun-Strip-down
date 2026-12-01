package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class o72 {

    /* JADX INFO: renamed from: a */
    public final tf4 f53705a;

    /* JADX INFO: renamed from: b */
    public final tf4 f53706b;

    /* JADX INFO: renamed from: c */
    public final a92 f53707c;

    /* JADX INFO: renamed from: d */
    public final lh5 f53708d;

    public o72(tf4 tf4Var, tf4 tf4Var2, a92 a92Var, lh5 lh5Var) {
        this.f53705a = tf4Var;
        this.f53706b = tf4Var2;
        this.f53707c = a92Var;
        this.f53708d = lh5Var;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m53751a(final zzcch zzcchVar) {
        InterfaceFutureC16850n interfaceFutureC16850nM51325h;
        String str = zzcchVar.zzd;
        C19070s.m92441g();
        if (C21148d2.m98822f(str)) {
            interfaceFutureC16850nM51325h = jf4.m51320c(new y92(1));
        } else {
            interfaceFutureC16850nM51325h = jf4.m51325h(this.f53705a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.n72
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f53158a.m53752b(zzcchVar);
                }
            }), ExecutionException.class, new pe4() { // from class: com.google.android.gms.internal.ads.k72
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                    Throwable cause = (ExecutionException) obj;
                    if (cause.getCause() != null) {
                        cause = cause.getCause();
                    }
                    return jf4.m51320c(cause);
                }
            }, this.f53706b);
        }
        final int callingUid = Binder.getCallingUid();
        return jf4.m51325h(interfaceFutureC16850nM51325h, y92.class, new pe4() { // from class: com.google.android.gms.internal.ads.l72
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f51876a.m53753c(zzcchVar, callingUid, (y92) obj);
            }
        }, this.f53706b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z92 m53752b(zzcch zzcchVar) {
        return (z92) this.f53707c.m46113c(zzcchVar).get(((Integer) C19327a0.m93451c().m58502d(b40.f43629Q6)).intValue(), TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m53753c(final zzcch zzcchVar, int i10, y92 y92Var) {
        Bundle bundle;
        if (zzcchVar != null && (bundle = zzcchVar.zzm) != null) {
            bundle.putBoolean("ls", true);
        }
        return jf4.m51327j(((qb2) this.f53708d.m52294p()).m54650a6(zzcchVar, i10), new pe4() { // from class: com.google.android.gms.internal.ads.m72
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return jf4.m51318a(new z92((InputStream) obj, zzcchVar));
            }
        }, this.f53706b);
    }
}
