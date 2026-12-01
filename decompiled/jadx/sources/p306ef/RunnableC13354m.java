package p306ef;

/* JADX INFO: renamed from: ef.m */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC13354m implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC13350i f75161a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13355n f75162b;

    public RunnableC13354m(C13355n c13355n, AbstractC13350i abstractC13350i) {
        this.f75162b = c13355n;
        this.f75161a = abstractC13350i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zMo71763k = this.f75161a.mo71763k();
        C13355n c13355n = this.f75162b;
        if (zMo71763k) {
            c13355n.f75165c.m71768p();
            return;
        }
        try {
            this.f75162b.f75165c.m71767o(c13355n.f75164b.mo54717a(this.f75161a));
        } catch (C13349h e10) {
            boolean z10 = e10.getCause() instanceof Exception;
            C13355n c13355n2 = this.f75162b;
            if (z10) {
                c13355n2.f75165c.m71766n((Exception) e10.getCause());
            } else {
                c13355n2.f75165c.m71766n(e10);
            }
        } catch (Exception e11) {
            this.f75162b.f75165c.m71766n(e11);
        }
    }
}
