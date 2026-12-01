package p306ef;

/* JADX INFO: renamed from: ef.s */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC13360s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC13350i f75175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13361t f75176b;

    public RunnableC13360s(C13361t c13361t, AbstractC13350i abstractC13350i) {
        this.f75176b = c13361t;
        this.f75175a = abstractC13350i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f75176b.f75178b) {
            try {
                C13361t c13361t = this.f75176b;
                if (c13361t.f75179c != null) {
                    c13361t.f75179c.mo58760a(this.f75175a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
