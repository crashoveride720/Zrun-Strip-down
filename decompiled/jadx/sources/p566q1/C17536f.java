package p566q1;

import android.os.CancellationSignal;

/* JADX INFO: renamed from: q1.f */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C17536f {

    /* JADX INFO: renamed from: a */
    public boolean f89348a;

    /* JADX INFO: renamed from: b */
    public a f89349b;

    /* JADX INFO: renamed from: c */
    public Object f89350c;

    /* JADX INFO: renamed from: d */
    public boolean f89351d;

    /* JADX INFO: renamed from: q1.f$a */
    public interface a {
        void onCancel();
    }

    /* JADX INFO: renamed from: a */
    public void m85573a() {
        synchronized (this) {
            try {
                if (this.f89348a) {
                    return;
                }
                this.f89348a = true;
                this.f89351d = true;
                a aVar = this.f89349b;
                Object obj = this.f89350c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th2) {
                        synchronized (this) {
                            this.f89351d = false;
                            notifyAll();
                            throw th2;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f89351d = false;
                    notifyAll();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m85574b(a aVar) {
        synchronized (this) {
            try {
                m85575c();
                if (this.f89349b == aVar) {
                    return;
                }
                this.f89349b = aVar;
                if (this.f89348a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m85575c() {
        while (this.f89351d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
