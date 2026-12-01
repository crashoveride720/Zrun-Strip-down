package p306ef;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ef.r */
/* JADX INFO: loaded from: classes4.dex */
public final class C13359r implements InterfaceC13366y {

    /* JADX INFO: renamed from: a */
    public final Executor f75172a;

    /* JADX INFO: renamed from: b */
    public final Object f75173b = new Object();

    /* JADX INFO: renamed from: c */
    public InterfaceC13344d f75174c;

    public C13359r(Executor executor, InterfaceC13344d interfaceC13344d) {
        this.f75172a = executor;
        this.f75174c = interfaceC13344d;
    }

    @Override // p306ef.InterfaceC13366y
    /* JADX INFO: renamed from: c */
    public final void mo71786c(AbstractC13350i abstractC13350i) {
        if (abstractC13350i.mo71763k()) {
            synchronized (this.f75173b) {
                try {
                    if (this.f75174c == null) {
                        return;
                    }
                    this.f75172a.execute(new RunnableC13358q(this));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
