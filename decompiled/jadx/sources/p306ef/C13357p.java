package p306ef;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ef.p */
/* JADX INFO: loaded from: classes4.dex */
public final class C13357p<TResult, TContinuationResult> implements InterfaceC13348g<TContinuationResult>, InterfaceC13347f, InterfaceC13344d, InterfaceC13366y {

    /* JADX INFO: renamed from: a */
    public final Executor f75168a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13340b f75169b;

    /* JADX INFO: renamed from: c */
    public final C13343c0 f75170c;

    public C13357p(Executor executor, InterfaceC13340b interfaceC13340b, C13343c0 c13343c0) {
        this.f75168a = executor;
        this.f75169b = interfaceC13340b;
        this.f75170c = c13343c0;
    }

    @Override // p306ef.InterfaceC13347f
    /* JADX INFO: renamed from: a */
    public final void mo50750a(Exception exc) {
        this.f75170c.m71766n(exc);
    }

    @Override // p306ef.InterfaceC13344d
    /* JADX INFO: renamed from: b */
    public final void mo71775b() {
        this.f75170c.m71768p();
    }

    @Override // p306ef.InterfaceC13366y
    /* JADX INFO: renamed from: c */
    public final void mo71786c(AbstractC13350i abstractC13350i) {
        this.f75168a.execute(new RunnableC13356o(this, abstractC13350i));
    }

    @Override // p306ef.InterfaceC13348g
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f75170c.m71767o(tcontinuationresult);
    }
}
