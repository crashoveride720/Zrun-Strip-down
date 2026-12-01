package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC8669c;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class bk3 implements AbstractC8669c.a, AbstractC8669c.b {

    /* JADX INFO: renamed from: a */
    public final yk3 f44504a;

    /* JADX INFO: renamed from: b */
    public final String f44505b;

    /* JADX INFO: renamed from: c */
    public final String f44506c;

    /* JADX INFO: renamed from: d */
    public final LinkedBlockingQueue f44507d;

    /* JADX INFO: renamed from: e */
    public final HandlerThread f44508e;

    public bk3(Context context, String str, String str2) {
        this.f44505b = str;
        this.f44506c = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.f44508e = handlerThread;
        handlerThread.start();
        yk3 yk3Var = new yk3(context, handlerThread.getLooper(), this, this, 9200000);
        this.f44504a = yk3Var;
        this.f44507d = new LinkedBlockingQueue();
        yk3Var.m45729l();
    }

    /* JADX INFO: renamed from: c */
    public static C9572vp m47034c() {
        C9497to c9497toM57061o1 = C9572vp.m57061o1();
        c9497toM57061o1.m56278y0(PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID);
        return (C9572vp) c9497toM57061o1.m48133v();
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: P */
    public final void mo45744P(Bundle bundle) {
        bl3 bl3VarM47037d = m47037d();
        if (bl3VarM47037d != null) {
            try {
                try {
                    this.f44507d.put(bl3VarM47037d.m47061R1(new zzgbb(this.f44505b, this.f44506c)).zza());
                } catch (Throwable unused) {
                    this.f44507d.put(m47034c());
                }
            } catch (InterruptedException unused2) {
            } finally {
                m47036b();
                this.f44508e.quit();
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.a
    /* JADX INFO: renamed from: X */
    public final void mo45745X(int i10) {
        try {
            this.f44507d.put(m47034c());
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final C9572vp m47035a(int i10) {
        C9572vp c9572vp;
        try {
            c9572vp = (C9572vp) this.f44507d.poll(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            c9572vp = null;
        }
        return c9572vp == null ? m47034c() : c9572vp;
    }

    /* JADX INFO: renamed from: b */
    public final void m47036b() {
        yk3 yk3Var = this.f44504a;
        if (yk3Var != null) {
            if (yk3Var.isConnected() || yk3Var.isConnecting()) {
                yk3Var.disconnect();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final bl3 m47037d() {
        try {
            return this.f44504a.m58269e0();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c.b
    /* JADX INFO: renamed from: z0 */
    public final void mo45746z0(ConnectionResult connectionResult) {
        try {
            this.f44507d.put(m47034c());
        } catch (InterruptedException unused) {
        }
    }
}
