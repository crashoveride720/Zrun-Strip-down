package com.google.android.gms.internal.ads;

import ae.C0182b;
import ae.C0195o;
import ae.C0198r;
import ae.C0199s;
import ae.InterfaceC0197q;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.concurrent.ExecutorService;
import p658ue.BinderC19072b;
import p680vd.C19327a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vz */
/* JADX INFO: loaded from: classes4.dex */
public final class C9582vz {

    /* JADX INFO: renamed from: a */
    public InterfaceC9206lw f58816a;

    /* JADX INFO: renamed from: b */
    public boolean f58817b;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f58818c;

    public C9582vz(final Context context) {
        ExecutorService executorService = C0182b.f758b;
        this.f58818c = executorService;
        executorService.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.rz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f44104r6)).booleanValue();
                Context context2 = context;
                C9582vz c9582vz = this.f55908a;
                if (zBooleanValue) {
                    try {
                        c9582vz.f58816a = (InterfaceC9206lw) C0199s.m915a(context2, "com.google.android.gms.ads.clearcut.DynamiteClearcutLogger", new InterfaceC0197q() { // from class: com.google.android.gms.internal.ads.sz
                            @Override // ae.InterfaceC0197q
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ Object mo914a(Object obj) {
                                return AbstractBinderC9168kw.m52054a6((IBinder) obj);
                            }
                        });
                        c9582vz.f58816a.mo51499H3(BinderC19072b.m92462n1(context2), "GMA_SDK");
                        c9582vz.f58817b = true;
                    } catch (C0198r | RemoteException | NullPointerException unused) {
                        C0195o.m902a("Cannot dynamite load clearcut");
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ExecutorService m57199a() {
        return this.f58818c;
    }

    public C9582vz() {
        this.f58818c = C0182b.f758b;
    }
}
