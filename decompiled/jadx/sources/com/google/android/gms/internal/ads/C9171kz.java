package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.AbstractC8669c;
import java.io.IOException;
import java.util.Objects;
import p518og.InterfaceFutureC16850n;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.kz */
/* JADX INFO: loaded from: classes4.dex */
public final class C9171kz implements AbstractC8669c.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zzbic f51727a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ qq0 f51728b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9246mz f51729c;

    public C9171kz(C9246mz c9246mz, zzbic zzbicVar, qq0 qq0Var) {
        this.f51727a = zzbicVar;
        this.f51728b = qq0Var;
        Objects.requireNonNull(c9246mz);
        this.f51729c = c9246mz;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: P */
    public final void mo45744P(Bundle bundle) {
        C9246mz c9246mz = this.f51729c;
        synchronized (c9246mz.m53203f()) {
            try {
                if (c9246mz.m53201d()) {
                    return;
                }
                c9246mz.m53202e(true);
                final C8874cz c8874czM53200c = c9246mz.m53200c();
                if (c8874czM53200c == null) {
                    return;
                }
                tf4 tf4Var = kq0.f51517a;
                final zzbic zzbicVar = this.f51727a;
                final qq0 qq0Var = this.f51728b;
                final InterfaceFutureC16850n interfaceFutureC16850nSubmit = tf4Var.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.jz
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        qq0 qq0Var2 = qq0Var;
                        C8874cz c8874cz = c8874czM53200c;
                        C9171kz c9171kz = this.f51034a;
                        try {
                            C8948ez c8948ezM47988f0 = c8874cz.m47988f0();
                            boolean zM47987e0 = c8874cz.m47987e0();
                            zzbic zzbicVar2 = zzbicVar;
                            zzbhz zzbhzVarM48987b2 = zM47987e0 ? c8948ezM47988f0.m48987b2(zzbicVar2) : c8948ezM47988f0.m48986R1(zzbicVar2);
                            if (!zzbhzVarM48987b2.zza()) {
                                qq0Var2.m54792d(new RuntimeException("No entry contents."));
                                c9171kz.f51729c.m53199b();
                                return;
                            }
                            C9061hz c9061hz = new C9061hz(c9171kz, zzbhzVarM48987b2.zzb(), 1);
                            int i10 = c9061hz.read();
                            if (i10 == -1) {
                                throw new IOException("Unable to read from cache.");
                            }
                            c9061hz.unread(i10);
                            qq0Var2.m54791c(C9321oz.m54048a(c9061hz, zzbhzVarM48987b2.zzd(), zzbhzVarM48987b2.zzg(), zzbhzVarM48987b2.zzf(), zzbhzVarM48987b2.zze()));
                        } catch (RemoteException e10) {
                            e = e10;
                            int i11 = C21183m1.f102850b;
                            C0195o.m905d("Unable to obtain a cache service instance.", e);
                            qq0Var2.m54792d(e);
                            c9171kz.f51729c.m53199b();
                        } catch (IOException e11) {
                            e = e11;
                            int i12 = C21183m1.f102850b;
                            C0195o.m905d("Unable to obtain a cache service instance.", e);
                            qq0Var2.m54792d(e);
                            c9171kz.f51729c.m53199b();
                        }
                    }
                });
                qq0Var.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.iz
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        if (qq0Var.isCancelled()) {
                            interfaceFutureC16850nSubmit.cancel(true);
                        }
                    }
                }, kq0.f51524h);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: X */
    public final void mo45745X(int i10) {
    }
}
