package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public final class g23 implements zp1 {
    @Override // com.google.android.gms.internal.ads.zp1
    /* JADX INFO: renamed from: a */
    public final m12 mo49555a(Looper looper, Handler.Callback callback) {
        return new i43(new Handler(looper, callback));
    }

    @Override // com.google.android.gms.internal.ads.zp1
    /* JADX INFO: renamed from: k */
    public final long mo49556k() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.internal.ads.zp1
    /* JADX INFO: renamed from: p */
    public final long mo49557p() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.internal.ads.zp1
    public final long zzc() {
        return System.nanoTime();
    }
}
