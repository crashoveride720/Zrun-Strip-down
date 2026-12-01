package p640tb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import p456ld.C15710s;

/* JADX INFO: renamed from: tb.r3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18839r3 {

    /* JADX INFO: renamed from: a */
    public final PowerManager f95728a;

    /* JADX INFO: renamed from: b */
    public PowerManager.WakeLock f95729b;

    /* JADX INFO: renamed from: c */
    public boolean f95730c;

    /* JADX INFO: renamed from: d */
    public boolean f95731d;

    public C18839r3(Context context) {
        this.f95728a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    /* JADX INFO: renamed from: a */
    public void m91572a(boolean z10) {
        if (z10 && this.f95729b == null) {
            PowerManager powerManager = this.f95728a;
            if (powerManager == null) {
                C15710s.m80717i("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f95729b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f95730c = z10;
        m91574c();
    }

    /* JADX INFO: renamed from: b */
    public void m91573b(boolean z10) {
        this.f95731d = z10;
        m91574c();
    }

    @SuppressLint({"WakelockTimeout"})
    /* JADX INFO: renamed from: c */
    public final void m91574c() {
        PowerManager.WakeLock wakeLock = this.f95729b;
        if (wakeLock == null) {
            return;
        }
        if (this.f95730c && this.f95731d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }
}
