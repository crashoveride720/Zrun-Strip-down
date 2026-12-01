package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.Binder;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC8669c;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h92 implements AbstractC8669c.a, AbstractC8669c.b {

    /* JADX INFO: renamed from: a */
    public final qq0 f49168a = new qq0();

    /* JADX INFO: renamed from: b */
    public final Object f49169b = new Object();

    /* JADX INFO: renamed from: c */
    public boolean f49170c = false;

    /* JADX INFO: renamed from: d */
    public boolean f49171d = false;

    /* JADX INFO: renamed from: e */
    public zzcch f49172e;

    /* JADX INFO: renamed from: f */
    public hl0 f49173f;

    /* JADX INFO: renamed from: b */
    public static void m50268b(Context context, InterfaceFutureC16850n interfaceFutureC16850n, Executor executor) {
        if (((Boolean) w50.f58921j.m53280e()).booleanValue() || ((Boolean) w50.f58919h.m53280e()).booleanValue()) {
            jf4.m51336s(interfaceFutureC16850n, new e92(context), executor);
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: X */
    public void mo45745X(int i10) {
        int i11 = C21183m1.f102850b;
        C0195o.m902a("Cannot connect to remote service, fallback to local instance.");
    }

    /* JADX INFO: renamed from: a */
    public final void m50269a() {
        synchronized (this.f49169b) {
            try {
                this.f49171d = true;
                if (this.f49173f.isConnected() || this.f49173f.isConnecting()) {
                    this.f49173f.disconnect();
                }
                Binder.flushPendingCommands();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: z0 */
    public void mo45746z0(ConnectionResult connectionResult) {
        int i10 = C21183m1.f102850b;
        C0195o.m902a("Disconnected from remote ad request service.");
        this.f49168a.m54792d(new y92(1));
    }
}
