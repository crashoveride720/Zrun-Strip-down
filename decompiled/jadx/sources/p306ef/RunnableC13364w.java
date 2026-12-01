package p306ef;

/* JADX INFO: renamed from: ef.w */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC13364w implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC13350i f75185a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13365x f75186b;

    public RunnableC13364w(C13365x c13365x, AbstractC13350i abstractC13350i) {
        this.f75186b = c13365x;
        this.f75185a = abstractC13350i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f75186b.f75188b) {
            try {
                C13365x c13365x = this.f75186b;
                if (c13365x.f75189c != null) {
                    c13365x.f75189c.onSuccess(this.f75185a.mo71762j());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
