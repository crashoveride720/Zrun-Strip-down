package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.ConnectionResult;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class c92 extends h92 {

    /* JADX INFO: renamed from: g */
    public final Context f45183g;

    /* JADX INFO: renamed from: h */
    public final VersionInfoParcel f45184h;

    /* JADX INFO: renamed from: i */
    public final b92 f45185i;

    public c92(Context context, VersionInfoParcel versionInfoParcel, b92 b92Var, il0 il0Var) {
        this.f45183g = context;
        this.f45184h = versionInfoParcel;
        this.f45185i = b92Var;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: P */
    public final void mo45744P(Bundle bundle) {
        synchronized (this.f49169b) {
            if (!this.f49171d) {
                this.f49171d = true;
                try {
                    this.f49173f.m50380e0().mo53508K(this.f45184h.afmaVersion);
                    this.f45185i.mo46882k();
                } catch (RemoteException e10) {
                    this.f45185i.mo46881a(e10);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.h92, com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: X */
    public final void mo45745X(int i10) {
        int i11 = C21183m1.f102850b;
        C0195o.m902a("Cannot connect to remote service, fallback to local instance.");
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 33);
        sb2.append("Connection suspended with cause: ");
        sb2.append(i10);
        this.f45185i.mo46881a(new RemoteException(sb2.toString()));
    }

    /* JADX INFO: renamed from: c */
    public final void m47699c() {
        synchronized (this.f49169b) {
            try {
                if (this.f49170c) {
                    return;
                }
                this.f49170c = true;
                hl0 hl0Var = new hl0(this.f45183g, C19070s.m92457w().m98966a(), this, this);
                this.f49173f = hl0Var;
                hl0Var.m45729l();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.h92, com.google.android.gms.common.internal.AbstractC8669c.b
    /* JADX INFO: renamed from: z0 */
    public final void mo45746z0(ConnectionResult connectionResult) {
        super.mo45746z0(connectionResult);
        this.f45185i.mo46881a(new RemoteException("Connection failed: ".concat(String.valueOf(connectionResult.getErrorMessage()))));
    }
}
