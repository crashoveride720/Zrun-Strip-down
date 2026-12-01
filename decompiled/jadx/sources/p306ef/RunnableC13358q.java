package p306ef;

/* JADX INFO: renamed from: ef.q */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC13358q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13359r f75171a;

    public RunnableC13358q(C13359r c13359r) {
        this.f75171a = c13359r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f75171a.f75173b) {
            try {
                C13359r c13359r = this.f75171a;
                if (c13359r.f75174c != null) {
                    c13359r.f75174c.mo71775b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
