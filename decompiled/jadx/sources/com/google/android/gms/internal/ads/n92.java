package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class n92 extends h92 {

    /* JADX INFO: renamed from: g */
    public String f53201g;

    /* JADX INFO: renamed from: h */
    public int f53202h = 1;

    public n92(Context context) {
        this.f49173f = new hl0(context, C19070s.m92457w().m98966a(), this, this);
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: P */
    public final void mo45744P(Bundle bundle) {
        synchronized (this.f49169b) {
            try {
                if (!this.f49171d) {
                    this.f49171d = true;
                    try {
                        int i10 = this.f53202h;
                        if (i10 == 2) {
                            this.f49173f.m50380e0().mo53509n3(this.f49172e, ((Boolean) C19327a0.m93451c().m58502d(b40.f43808af)).booleanValue() ? new g92(this.f49168a, this.f49172e) : new f92(this));
                        } else if (i10 == 3) {
                            this.f49173f.m50380e0().mo53507H5(this.f53201g, ((Boolean) C19327a0.m93451c().m58502d(b40.f43808af)).booleanValue() ? new g92(this.f49168a, this.f49172e) : new f92(this));
                        } else {
                            this.f49168a.m54792d(new y92(1));
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.f49168a.m54792d(new y92(1));
                    } catch (Throwable th2) {
                        C19070s.m92446l().m57511l(th2, "RemoteUrlAndCacheKeyClientTask.onConnected");
                        this.f49168a.m54792d(new y92(1));
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n m53319c(zzcch zzcchVar) {
        synchronized (this.f49169b) {
            try {
                int i10 = this.f53202h;
                if (i10 != 1 && i10 != 2) {
                    return jf4.m51320c(new y92(2));
                }
                if (this.f49170c) {
                    return this.f49168a;
                }
                this.f53202h = 2;
                this.f49170c = true;
                this.f49172e = zzcchVar;
                this.f49173f.m45729l();
                qq0 qq0Var = this.f49168a;
                qq0Var.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.m92
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f52493a.m50269a();
                    }
                }, kq0.f51524h);
                return qq0Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceFutureC16850n m53320d(String str) {
        synchronized (this.f49169b) {
            try {
                int i10 = this.f53202h;
                if (i10 != 1 && i10 != 3) {
                    return jf4.m51320c(new y92(2));
                }
                if (this.f49170c) {
                    return this.f49168a;
                }
                this.f53202h = 3;
                this.f49170c = true;
                this.f53201g = str;
                this.f49173f.m45729l();
                qq0 qq0Var = this.f49168a;
                qq0Var.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.l92
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f51893a.m50269a();
                    }
                }, kq0.f51524h);
                return qq0Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.h92, com.google.android.gms.common.internal.AbstractC8669c.b
    /* JADX INFO: renamed from: z0 */
    public final void mo45746z0(ConnectionResult connectionResult) {
        int i10 = C21183m1.f102850b;
        C0195o.m902a("Cannot connect to remote service, fallback to local instance.");
        this.f49168a.m54792d(new y92(1));
    }
}
