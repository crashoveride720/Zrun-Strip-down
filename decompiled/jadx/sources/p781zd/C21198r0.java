package p781zd;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.internal.ads.tm3;

/* JADX INFO: renamed from: zd.r0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21198r0 {

    /* JADX INFO: renamed from: a */
    public HandlerThread f102862a = null;

    /* JADX INFO: renamed from: b */
    public Handler f102863b = null;

    /* JADX INFO: renamed from: c */
    public int f102864c = 0;

    /* JADX INFO: renamed from: d */
    public final Object f102865d = new Object();

    /* JADX INFO: renamed from: a */
    public final Looper m98966a() {
        Looper looper;
        Object obj = this.f102865d;
        synchronized (obj) {
            try {
                int i10 = this.f102864c;
                HandlerThread handlerThread = this.f102862a;
                if (i10 != 0) {
                    C8690k.m45798j(handlerThread, "Invalid state: handlerThread should already been initialized.");
                } else if (handlerThread == null) {
                    C21183m1.m98902k("Starting the looper thread.");
                    HandlerThread handlerThread2 = new HandlerThread("LooperProvider");
                    this.f102862a = handlerThread2;
                    handlerThread2.start();
                    this.f102863b = new tm3(this.f102862a.getLooper());
                    C21183m1.m98902k("Looper thread started.");
                } else {
                    C21183m1.m98902k("Resuming the looper thread");
                    obj.notifyAll();
                }
                this.f102864c++;
                looper = this.f102862a.getLooper();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return looper;
    }

    /* JADX INFO: renamed from: b */
    public final Handler m98967b() {
        return this.f102863b;
    }
}
