package p745y2;

import android.os.HandlerThread;
import android.os.Looper;
import p631t2.C18598a;

/* JADX INFO: renamed from: y2.t3 */
/* JADX INFO: loaded from: classes.dex */
public final class C20498t3 {

    /* JADX INFO: renamed from: a */
    public final Object f101065a;

    /* JADX INFO: renamed from: b */
    public Looper f101066b;

    /* JADX INFO: renamed from: c */
    public HandlerThread f101067c;

    /* JADX INFO: renamed from: d */
    public int f101068d;

    public C20498t3(Looper looper) {
        this.f101065a = new Object();
        this.f101066b = looper;
        this.f101067c = null;
        this.f101068d = 0;
    }

    /* JADX INFO: renamed from: a */
    public Looper m96795a() {
        Looper looper;
        synchronized (this.f101065a) {
            try {
                if (this.f101066b == null) {
                    C18598a.m90018g(this.f101068d == 0 && this.f101067c == null);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    this.f101067c = handlerThread;
                    handlerThread.start();
                    this.f101066b = this.f101067c.getLooper();
                }
                this.f101068d++;
                looper = this.f101066b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return looper;
    }

    /* JADX INFO: renamed from: b */
    public void m96796b() {
        HandlerThread handlerThread;
        synchronized (this.f101065a) {
            try {
                C18598a.m90018g(this.f101068d > 0);
                int i10 = this.f101068d - 1;
                this.f101068d = i10;
                if (i10 == 0 && (handlerThread = this.f101067c) != null) {
                    handlerThread.quit();
                    this.f101067c = null;
                    this.f101066b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C20498t3() {
        this(null);
    }
}
