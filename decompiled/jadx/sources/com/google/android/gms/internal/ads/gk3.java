package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC8669c;

/* JADX INFO: loaded from: classes4.dex */
public final class gk3 implements AbstractC8669c.a, AbstractC8669c.b {

    /* JADX INFO: renamed from: a */
    public final yk3 f48392a;

    /* JADX INFO: renamed from: b */
    public final sk3 f48393b;

    /* JADX INFO: renamed from: c */
    public final Object f48394c = new Object();

    /* JADX INFO: renamed from: d */
    public boolean f48395d = false;

    /* JADX INFO: renamed from: e */
    public boolean f48396e = false;

    public gk3(Context context, Looper looper, sk3 sk3Var) {
        this.f48393b = sk3Var;
        this.f48392a = new yk3(context, looper, this, this, 12800000);
    }

    /* JADX INFO: renamed from: b */
    private final void m49752b() {
        synchronized (this.f48394c) {
            try {
                yk3 yk3Var = this.f48392a;
                if (yk3Var.isConnected() || yk3Var.isConnecting()) {
                    yk3Var.disconnect();
                }
                Binder.flushPendingCommands();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: P */
    public final void mo45744P(Bundle bundle) {
        synchronized (this.f48394c) {
            try {
                if (this.f48396e) {
                    return;
                }
                this.f48396e = true;
                try {
                    this.f48392a.m58269e0().m47062b2(new zzgay(this.f48393b.m51687e()));
                } catch (Exception unused) {
                } finally {
                    m49752b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: X */
    public final void mo45745X(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final void m49753a() {
        synchronized (this.f48394c) {
            try {
                if (!this.f48395d) {
                    this.f48395d = true;
                    this.f48392a.m45729l();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.b
    /* JADX INFO: renamed from: z0 */
    public final void mo45746z0(ConnectionResult connectionResult) {
    }
}
