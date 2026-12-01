package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class re3 {

    /* JADX INFO: renamed from: a */
    public final Context f55576a;

    /* JADX INFO: renamed from: b */
    public PowerManager.WakeLock f55577b;

    public re3(Context context) {
        this.f55576a = context;
    }

    @SuppressLint({"WakelockTimeout"})
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final synchronized void m55105b(boolean z10, boolean z11) {
        if (z10) {
            if (this.f55577b == null) {
                Context context = this.f55576a;
                if (context.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    t82.m56035c("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager == null) {
                    t82.m56035c("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.f55577b = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
        }
        PowerManager.WakeLock wakeLock = this.f55577b;
        if (wakeLock == null) {
            return;
        }
        if (sf3.m55647h(z10, z11)) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final synchronized void m55104a(AtomicBoolean atomicBoolean) {
        PowerManager.WakeLock wakeLock;
        if (!atomicBoolean.get() || (wakeLock = this.f55577b) == null) {
            return;
        }
        wakeLock.release();
    }
}
