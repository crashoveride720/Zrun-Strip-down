package p745y2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;
import p631t2.C18642w;
import p631t2.InterfaceC18614i;
import p631t2.InterfaceC18634s;

/* JADX INFO: renamed from: y2.p4 */
/* JADX INFO: loaded from: classes.dex */
public final class C20475p4 {

    /* JADX INFO: renamed from: a */
    public final a f100858a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18634s f100859b;

    /* JADX INFO: renamed from: c */
    public boolean f100860c;

    /* JADX INFO: renamed from: d */
    public boolean f100861d;

    /* JADX INFO: renamed from: y2.p4$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f100862a;

        /* JADX INFO: renamed from: b */
        public PowerManager.WakeLock f100863b;

        public a(Context context) {
            this.f100862a = context;
        }

        @SuppressLint({"WakelockTimeout"})
        /* JADX INFO: renamed from: a */
        public void m96549a(boolean z10, boolean z11) {
            if (z10 && this.f100863b == null) {
                PowerManager powerManager = (PowerManager) this.f100862a.getSystemService("power");
                if (powerManager == null) {
                    C18642w.m90344i("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.f100863b = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
            PowerManager.WakeLock wakeLock = this.f100863b;
            if (wakeLock == null) {
                return;
            }
            if (z10 && z11) {
                wakeLock.acquire();
            } else {
                wakeLock.release();
            }
        }
    }

    public C20475p4(Context context, Looper looper, InterfaceC18614i interfaceC18614i) {
        this.f100858a = new a(context.getApplicationContext());
        this.f100859b = interfaceC18614i.mo90080d(looper, null);
    }

    /* JADX INFO: renamed from: c */
    public void m96547c(final boolean z10) {
        if (this.f100860c == z10) {
            return;
        }
        this.f100860c = z10;
        final boolean z11 = this.f100861d;
        this.f100859b.mo90197g(new Runnable() { // from class: y2.o4
            @Override // java.lang.Runnable
            public final void run() {
                this.f100829a.f100858a.m96549a(z10, z11);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public void m96548d(final boolean z10) {
        if (this.f100861d == z10) {
            return;
        }
        this.f100861d = z10;
        if (this.f100860c) {
            this.f100859b.mo90197g(new Runnable() { // from class: y2.n4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f100806a.f100858a.m96549a(true, z10);
                }
            });
        }
    }
}
