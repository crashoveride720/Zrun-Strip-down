package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class j92 extends h92 {

    /* JADX INFO: renamed from: g */
    public final Context f50686g;

    /* JADX INFO: renamed from: h */
    public final Executor f50687h;

    public j92(Context context, Executor executor) {
        this.f50686g = context;
        this.f50687h = executor;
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
                        this.f49173f.m50380e0().mo53506A3(this.f49172e, ((Boolean) C19327a0.m93451c().m58502d(b40.f43808af)).booleanValue() ? new g92(this.f49168a, this.f49172e) : new f92(this));
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.f49168a.m54792d(new y92(1));
                    } catch (Throwable th2) {
                        C19070s.m92446l().m57511l(th2, "RemoteSignalsClientTask.onConnected");
                        this.f49168a.m54792d(new y92(1));
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n m51204c(zzcch zzcchVar) {
        synchronized (this.f49169b) {
            try {
                if (this.f49170c) {
                    return this.f49168a;
                }
                this.f49170c = true;
                this.f49172e = zzcchVar;
                this.f49173f.m45729l();
                qq0 qq0Var = this.f49168a;
                qq0Var.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.i92
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f49795a.m50269a();
                    }
                }, kq0.f51524h);
                h92.m50268b(this.f50686g, qq0Var, this.f50687h);
                return qq0Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
