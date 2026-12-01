package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.b3 */
/* JADX INFO: loaded from: classes4.dex */
public final class HandlerThreadC8806b3 extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public gx1 f43321a;

    /* JADX INFO: renamed from: b */
    public Handler f43322b;

    /* JADX INFO: renamed from: c */
    public Error f43323c;

    /* JADX INFO: renamed from: d */
    public RuntimeException f43324d;

    /* JADX INFO: renamed from: e */
    public zzadw f43325e;

    public HandlerThreadC8806b3() {
        super("ExoPlayer:PlaceholderSurface");
    }

    /* JADX INFO: renamed from: a */
    public final zzadw m46804a(int i10) {
        boolean z10;
        start();
        this.f43322b = new Handler(getLooper(), this);
        this.f43321a = new gx1(this.f43322b, null);
        synchronized (this) {
            z10 = false;
            this.f43322b.obtainMessage(1, i10, 0).sendToTarget();
            while (this.f43325e == null && this.f43324d == null && this.f43323c == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.f43324d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = this.f43323c;
        if (error != null) {
            throw error;
        }
        zzadw zzadwVar = this.f43325e;
        zzadwVar.getClass();
        return zzadwVar;
    }

    /* JADX INFO: renamed from: b */
    public final void m46805b() {
        Handler handler = this.f43322b;
        handler.getClass();
        handler.sendEmptyMessage(2);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        try {
            if (i10 == 1) {
                try {
                    int i11 = message.arg1;
                    gx1 gx1Var = this.f43321a;
                    if (gx1Var == null) {
                        throw null;
                    }
                    gx1Var.m50079a(i11);
                    this.f43325e = new zzadw(this, this.f43321a.m50081c(), i11 != 0, null);
                    synchronized (this) {
                        notify();
                    }
                } catch (hy1 e10) {
                    t82.m56038f("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f43324d = new IllegalStateException(e10);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    t82.m56038f("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f43323c = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    t82.m56038f("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.f43324d = e12;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i10 == 2) {
                try {
                    gx1 gx1Var2 = this.f43321a;
                    if (gx1Var2 == null) {
                        throw null;
                    }
                    gx1Var2.m50080b();
                    return true;
                } catch (Throwable th2) {
                    try {
                        t82.m56038f("PlaceholderSurface", "Failed to release placeholder surface", th2);
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th3) {
            synchronized (this) {
                notify();
                throw th3;
            }
        }
    }
}
