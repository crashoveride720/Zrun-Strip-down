package com.google.android.gms.internal.ads;

import android.os.Binder;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class ka2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f51269a;

    /* JADX INFO: renamed from: b */
    public final n92 f51270b;

    /* JADX INFO: renamed from: c */
    public final lh5 f51271c;

    public ka2(tf4 tf4Var, n92 n92Var, lh5 lh5Var) {
        this.f51269a = tf4Var;
        this.f51270b = n92Var;
        this.f51271c = lh5Var;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m51750a(final zzcch zzcchVar) {
        pe4 pe4Var = new pe4() { // from class: com.google.android.gms.internal.ads.ea2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                String str = new String(oc4.m53798a((InputStream) obj), StandardCharsets.UTF_8);
                zzcch zzcchVar2 = zzcchVar;
                zzcchVar2.zzj = str;
                return jf4.m51318a(zzcchVar2);
            }
        };
        final n92 n92Var = this.f51270b;
        Objects.requireNonNull(n92Var);
        return m51756g(zzcchVar, new aa2() { // from class: com.google.android.gms.internal.ads.ba2
            @Override // com.google.android.gms.internal.ads.aa2
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46126a(zzcch zzcchVar2) {
                return n92Var.m53319c(zzcchVar2);
            }
        }, new aa2() { // from class: com.google.android.gms.internal.ads.fa2
            @Override // com.google.android.gms.internal.ads.aa2
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46126a(zzcch zzcchVar2) {
                return this.f47444a.m51753d(zzcchVar2);
            }
        }, pe4Var);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m51751b(zzcch zzcchVar) {
        return m51756g(zzcchVar, new aa2() { // from class: com.google.android.gms.internal.ads.ha2
            @Override // com.google.android.gms.internal.ads.aa2
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46126a(zzcch zzcchVar2) {
                return this.f49180a.m51754e(zzcchVar2);
            }
        }, new aa2() { // from class: com.google.android.gms.internal.ads.ia2
            @Override // com.google.android.gms.internal.ads.aa2
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46126a(zzcch zzcchVar2) {
                return this.f49817a.m51755f(zzcchVar2);
            }
        }, new pe4() { // from class: com.google.android.gms.internal.ads.ga2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return jf4.m51318a(null);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m51752c(aa2 aa2Var, zzcch zzcchVar, pe4 pe4Var, y92 y92Var) {
        return jf4.m51327j(aa2Var.mo46126a(zzcchVar), pe4Var, this.f51269a);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceFutureC16850n m51753d(zzcch zzcchVar) {
        return ((qb2) this.f51271c.m52294p()).m54651b6(zzcchVar, Binder.getCallingUid());
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceFutureC16850n m51754e(zzcch zzcchVar) {
        return this.f51270b.m53320d(zzcchVar.zzh);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceFutureC16850n m51755f(zzcch zzcchVar) {
        return ((qb2) this.f51271c.m52294p()).m54652c6(zzcchVar.zzh);
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceFutureC16850n m51756g(final zzcch zzcchVar, aa2 aa2Var, final aa2 aa2Var2, final pe4 pe4Var) {
        InterfaceFutureC16850n interfaceFutureC16850nM51325h;
        String str = zzcchVar.zzd;
        C19070s.m92441g();
        if (C21148d2.m98822f(str)) {
            interfaceFutureC16850nM51325h = jf4.m51320c(new y92(1));
        } else {
            interfaceFutureC16850nM51325h = jf4.m51325h(aa2Var.mo46126a(zzcchVar), ExecutionException.class, new pe4() { // from class: com.google.android.gms.internal.ads.ja2
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                    Throwable cause = (ExecutionException) obj;
                    if (cause.getCause() != null) {
                        cause = cause.getCause();
                    }
                    return jf4.m51320c(cause);
                }
            }, this.f51269a);
        }
        tf4 tf4Var = this.f51269a;
        return (ze4) jf4.m51325h((ze4) jf4.m51327j((ze4) jf4.m51327j(ze4.m58686C(interfaceFutureC16850nM51325h), new pe4() { // from class: com.google.android.gms.internal.ads.ca2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return jf4.m51318a(((z92) obj).m58563a());
            }
        }, tf4Var), pe4Var, tf4Var), y92.class, new pe4() { // from class: com.google.android.gms.internal.ads.da2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f45786a.m51752c(aa2Var2, zzcchVar, pe4Var, (y92) obj);
            }
        }, tf4Var);
    }
}
