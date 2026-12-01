package p306ef;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ef.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C13355n implements InterfaceC13366y {

    /* JADX INFO: renamed from: a */
    public final Executor f75163a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13340b f75164b;

    /* JADX INFO: renamed from: c */
    public final C13343c0 f75165c;

    public C13355n(Executor executor, InterfaceC13340b interfaceC13340b, C13343c0 c13343c0) {
        this.f75163a = executor;
        this.f75164b = interfaceC13340b;
        this.f75165c = c13343c0;
    }

    @Override // p306ef.InterfaceC13366y
    /* JADX INFO: renamed from: c */
    public final void mo71786c(AbstractC13350i abstractC13350i) {
        this.f75163a.execute(new RunnableC13354m(this, abstractC13350i));
    }
}
