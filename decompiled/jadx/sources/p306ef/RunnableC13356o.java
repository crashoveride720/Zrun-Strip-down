package p306ef;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ef.o */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC13356o implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC13350i f75166a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13357p f75167b;

    public RunnableC13356o(C13357p c13357p, AbstractC13350i abstractC13350i) {
        this.f75167b = c13357p;
        this.f75166a = abstractC13350i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC13350i abstractC13350i = (AbstractC13350i) this.f75167b.f75169b.mo54717a(this.f75166a);
            C13357p c13357p = this.f75167b;
            if (abstractC13350i == null) {
                c13357p.mo50750a(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = C13352k.f75160b;
            abstractC13350i.mo71757e(executor, c13357p);
            abstractC13350i.mo71756d(executor, this.f75167b);
            abstractC13350i.mo71753a(executor, this.f75167b);
        } catch (C13349h e10) {
            boolean z10 = e10.getCause() instanceof Exception;
            C13357p c13357p2 = this.f75167b;
            if (z10) {
                c13357p2.f75170c.m71766n((Exception) e10.getCause());
            } else {
                c13357p2.f75170c.m71766n(e10);
            }
        } catch (Exception e11) {
            this.f75167b.f75170c.m71766n(e11);
        }
    }
}
