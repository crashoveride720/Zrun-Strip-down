package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;
import p577qd.AbstractC17654a;
import p680vd.C19356e3;
import p680vd.C19454v;
import p680vd.C19465w4;
import p680vd.C19466x;
import p680vd.InterfaceC19449u0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ty */
/* JADX INFO: loaded from: classes4.dex */
public final class C9507ty {

    /* JADX INFO: renamed from: a */
    public InterfaceC19449u0 f57447a;

    /* JADX INFO: renamed from: b */
    public final Context f57448b;

    /* JADX INFO: renamed from: c */
    public final String f57449c;

    /* JADX INFO: renamed from: d */
    public final C19356e3 f57450d;

    /* JADX INFO: renamed from: e */
    public final AbstractC17654a.a f57451e;

    /* JADX INFO: renamed from: f */
    public final ig0 f57452f = new ig0();

    /* JADX INFO: renamed from: g */
    public final C19465w4 f57453g = C19465w4.f97903a;

    public C9507ty(Context context, String str, C19356e3 c19356e3, AbstractC17654a.a aVar) {
        this.f57448b = context;
        this.f57449c = str;
        this.f57450d = c19356e3;
        this.f57451e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m56356a() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzr zzrVarZzd = zzr.zzd();
            C19454v c19454vM93623b = C19466x.m93623b();
            Context context = this.f57448b;
            String str = this.f57449c;
            InterfaceC19449u0 interfaceC19449u0M93596a = c19454vM93623b.m93596a(context, zzrVarZzd, str, this.f57452f);
            this.f57447a = interfaceC19449u0M93596a;
            if (interfaceC19449u0M93596a != null) {
                C19356e3 c19356e3 = this.f57450d;
                c19356e3.m93522o(jCurrentTimeMillis);
                this.f57447a.mo47537k2(new BinderC9023gy(this.f57451e, str));
                this.f57447a.mo47507E2(this.f57453g.m93621a(context, c19356e3));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }
}
