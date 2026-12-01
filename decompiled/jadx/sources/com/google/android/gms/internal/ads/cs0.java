package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import java.util.concurrent.TimeUnit;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class cs0 {

    /* JADX INFO: renamed from: b */
    public long f45492b;

    /* JADX INFO: renamed from: a */
    public final long f45491a = TimeUnit.MILLISECONDS.toNanos(((Long) C19327a0.m93451c().m58502d(b40.f44206x0)).longValue());

    /* JADX INFO: renamed from: c */
    public boolean f45493c = true;

    /* JADX INFO: renamed from: a */
    public final void m47913a() {
        this.f45493c = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m47914b(SurfaceTexture surfaceTexture, final mr0 mr0Var) {
        if (mr0Var == null) {
            return;
        }
        long timestamp = surfaceTexture.getTimestamp();
        if (!this.f45493c) {
            long j10 = timestamp - this.f45492b;
            if (Math.abs(j10) < this.f45491a) {
                return;
            }
        }
        this.f45493c = false;
        this.f45492b = timestamp;
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.bs0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                mr0Var.mo53076L0();
            }
        });
    }
}
