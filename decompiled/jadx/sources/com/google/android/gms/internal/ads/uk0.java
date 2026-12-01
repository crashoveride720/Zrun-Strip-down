package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import ke.AbstractC15331b;
import p515od.EnumC16748c;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19356e3;
import p680vd.C19447t4;
import p680vd.C19465w4;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes4.dex */
public final class uk0 {

    /* JADX INFO: renamed from: e */
    public static gp0 f57974e;

    /* JADX INFO: renamed from: a */
    public final Context f57975a;

    /* JADX INFO: renamed from: b */
    public final EnumC16748c f57976b;

    /* JADX INFO: renamed from: c */
    public final C19356e3 f57977c;

    /* JADX INFO: renamed from: d */
    public final String f57978d;

    public uk0(Context context, EnumC16748c enumC16748c, C19356e3 c19356e3, String str) {
        this.f57975a = context;
        this.f57976b = enumC16748c;
        this.f57977c = c19356e3;
        this.f57978d = str;
    }

    /* JADX INFO: renamed from: a */
    public static gp0 m56614a(Context context) {
        gp0 gp0Var;
        synchronized (uk0.class) {
            try {
                if (f57974e == null) {
                    f57974e = C19466x.m93623b().m93604i(context, new ig0());
                }
                gp0Var = f57974e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gp0Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m56615b(AbstractC15331b abstractC15331b) {
        zzm zzmVarM93621a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = this.f57975a;
        gp0 gp0VarM56614a = m56614a(context);
        if (gp0VarM56614a == null) {
            abstractC15331b.mo49056a("Internal Error, query info generator is null.");
            return;
        }
        InterfaceC19071a interfaceC19071aM92462n1 = BinderC19072b.m92462n1(context);
        C19356e3 c19356e3 = this.f57977c;
        if (c19356e3 == null) {
            C19447t4 c19447t4 = new C19447t4();
            c19447t4.m93593i(jCurrentTimeMillis);
            zzmVarM93621a = c19447t4.m93585a();
        } else {
            c19356e3.m93522o(jCurrentTimeMillis);
            zzmVarM93621a = C19465w4.f97903a.m93621a(context, c19356e3);
        }
        try {
            gp0VarM56614a.mo48803k1(interfaceC19071aM92462n1, new zzcfu(this.f57978d, this.f57976b.name(), null, zzmVarM93621a), new tk0(this, abstractC15331b));
        } catch (RemoteException unused) {
            abstractC15331b.mo49056a("Internal Error.");
        }
    }
}
