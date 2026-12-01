package p308ei;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: renamed from: ei.k */
/* JADX INFO: loaded from: classes4.dex */
public class C13380k {

    /* JADX INFO: renamed from: e */
    public static C13380k f75268e;

    /* JADX INFO: renamed from: a */
    public Handler f75269a;

    /* JADX INFO: renamed from: b */
    public HandlerThread f75270b;

    /* JADX INFO: renamed from: c */
    public int f75271c = 0;

    /* JADX INFO: renamed from: d */
    public final Object f75272d = new Object();

    /* JADX INFO: renamed from: d */
    public static C13380k m71889d() {
        if (f75268e == null) {
            f75268e = new C13380k();
        }
        return f75268e;
    }

    /* JADX INFO: renamed from: a */
    public final void m71890a() {
        synchronized (this.f75272d) {
            try {
                if (this.f75269a == null) {
                    if (this.f75271c <= 0) {
                        throw new IllegalStateException("CameraThread is not open");
                    }
                    HandlerThread handlerThread = new HandlerThread("CameraThread");
                    this.f75270b = handlerThread;
                    handlerThread.start();
                    this.f75269a = new Handler(this.f75270b.getLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m71891b() {
        synchronized (this.f75272d) {
            try {
                int i10 = this.f75271c - 1;
                this.f75271c = i10;
                if (i10 == 0) {
                    m71894f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m71892c(Runnable runnable) {
        synchronized (this.f75272d) {
            m71890a();
            this.f75269a.post(runnable);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m71893e(Runnable runnable) {
        synchronized (this.f75272d) {
            this.f75271c++;
            m71892c(runnable);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m71894f() {
        synchronized (this.f75272d) {
            this.f75270b.quit();
            this.f75270b = null;
            this.f75269a = null;
        }
    }
}
