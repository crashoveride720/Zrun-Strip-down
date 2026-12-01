package p306ef;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ef.v */
/* JADX INFO: loaded from: classes4.dex */
public final class C13363v implements InterfaceC13366y {

    /* JADX INFO: renamed from: a */
    public final Executor f75182a;

    /* JADX INFO: renamed from: b */
    public final Object f75183b = new Object();

    /* JADX INFO: renamed from: c */
    public InterfaceC13347f f75184c;

    public C13363v(Executor executor, InterfaceC13347f interfaceC13347f) {
        this.f75182a = executor;
        this.f75184c = interfaceC13347f;
    }

    @Override // p306ef.InterfaceC13366y
    /* JADX INFO: renamed from: c */
    public final void mo71786c(AbstractC13350i abstractC13350i) {
        if (abstractC13350i.mo71765m() || abstractC13350i.mo71763k()) {
            return;
        }
        synchronized (this.f75183b) {
            try {
                if (this.f75184c == null) {
                    return;
                }
                this.f75182a.execute(new RunnableC13362u(this, abstractC13350i));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
