package p306ef;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ef.t */
/* JADX INFO: loaded from: classes4.dex */
public final class C13361t implements InterfaceC13366y {

    /* JADX INFO: renamed from: a */
    public final Executor f75177a;

    /* JADX INFO: renamed from: b */
    public final Object f75178b = new Object();

    /* JADX INFO: renamed from: c */
    public InterfaceC13346e f75179c;

    public C13361t(Executor executor, InterfaceC13346e interfaceC13346e) {
        this.f75177a = executor;
        this.f75179c = interfaceC13346e;
    }

    @Override // p306ef.InterfaceC13366y
    /* JADX INFO: renamed from: c */
    public final void mo71786c(AbstractC13350i abstractC13350i) {
        synchronized (this.f75178b) {
            try {
                if (this.f75179c == null) {
                    return;
                }
                this.f75177a.execute(new RunnableC13360s(this, abstractC13350i));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
