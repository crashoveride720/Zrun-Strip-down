package sd;

import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: sd.c */
/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class C18460c extends Thread {

    /* JADX INFO: renamed from: a */
    public final WeakReference<C18458a> f94157a;

    /* JADX INFO: renamed from: b */
    public final long f94158b;

    /* JADX INFO: renamed from: c */
    public final CountDownLatch f94159c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d */
    public boolean f94160d = false;

    public C18460c(C18458a c18458a, long j10) {
        this.f94157a = new WeakReference<>(c18458a);
        this.f94158b = j10;
        start();
    }

    /* JADX INFO: renamed from: a */
    public final void m89613a() {
        C18458a c18458a = this.f94157a.get();
        if (c18458a != null) {
            c18458a.m89606d();
            this.f94160d = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f94159c.await(this.f94158b, TimeUnit.MILLISECONDS)) {
                return;
            }
            m89613a();
        } catch (InterruptedException unused) {
            m89613a();
        }
    }
}
