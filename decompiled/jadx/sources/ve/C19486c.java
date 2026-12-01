package ve;

import android.os.Process;

/* JADX INFO: renamed from: ve.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C19486c extends Thread {
    public C19486c(ThreadGroup threadGroup, String str) {
        super(threadGroup, "GmsDynamite");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(19);
        synchronized (this) {
            while (true) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }
}
