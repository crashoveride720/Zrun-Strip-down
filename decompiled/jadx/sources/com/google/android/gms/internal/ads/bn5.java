package com.google.android.gms.internal.ads;

import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class bn5 {

    /* JADX INFO: renamed from: a */
    public final Object f44603a = new Object();

    /* JADX INFO: renamed from: b */
    public Looper f44604b = null;

    /* JADX INFO: renamed from: c */
    public HandlerThread f44605c = null;

    /* JADX INFO: renamed from: d */
    public int f44606d = 0;

    public bn5(Looper looper) {
    }

    /* JADX INFO: renamed from: a */
    public final Looper m47169a() {
        Looper looper;
        synchronized (this.f44603a) {
            try {
                if (this.f44604b == null) {
                    boolean z10 = false;
                    if (this.f44606d == 0 && this.f44605c == null) {
                        z10 = true;
                    }
                    g64.m49637h(z10);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    this.f44605c = handlerThread;
                    handlerThread.start();
                    this.f44604b = this.f44605c.getLooper();
                }
                this.f44606d++;
                looper = this.f44604b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return looper;
    }

    /* JADX INFO: renamed from: b */
    public final void m47170b() {
        HandlerThread handlerThread;
        synchronized (this.f44603a) {
            try {
                g64.m49637h(this.f44606d > 0);
                int i10 = this.f44606d - 1;
                this.f44606d = i10;
                if (i10 == 0 && (handlerThread = this.f44605c) != null) {
                    handlerThread.quit();
                    this.f44605c = null;
                    this.f44604b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
