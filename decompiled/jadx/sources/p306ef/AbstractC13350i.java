package p306ef;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ef.i */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC13350i<TResult> {
    /* JADX INFO: renamed from: a */
    public AbstractC13350i<TResult> mo71753a(Executor executor, InterfaceC13344d interfaceC13344d) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    /* JADX INFO: renamed from: b */
    public AbstractC13350i<TResult> mo71754b(InterfaceC13346e<TResult> interfaceC13346e) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    /* JADX INFO: renamed from: c */
    public AbstractC13350i<TResult> mo71755c(Executor executor, InterfaceC13346e<TResult> interfaceC13346e) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC13350i<TResult> mo71756d(Executor executor, InterfaceC13347f interfaceC13347f);

    /* JADX INFO: renamed from: e */
    public abstract AbstractC13350i<TResult> mo71757e(Executor executor, InterfaceC13348g<? super TResult> interfaceC13348g);

    /* JADX INFO: renamed from: f */
    public <TContinuationResult> AbstractC13350i<TContinuationResult> mo71758f(Executor executor, InterfaceC13340b<TResult, TContinuationResult> interfaceC13340b) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    /* JADX INFO: renamed from: g */
    public <TContinuationResult> AbstractC13350i<TContinuationResult> mo71759g(InterfaceC13340b<TResult, AbstractC13350i<TContinuationResult>> interfaceC13340b) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    /* JADX INFO: renamed from: h */
    public <TContinuationResult> AbstractC13350i<TContinuationResult> mo71760h(Executor executor, InterfaceC13340b<TResult, AbstractC13350i<TContinuationResult>> interfaceC13340b) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    /* JADX INFO: renamed from: i */
    public abstract Exception mo71761i();

    /* JADX INFO: renamed from: j */
    public abstract TResult mo71762j();

    /* JADX INFO: renamed from: k */
    public abstract boolean mo71763k();

    /* JADX INFO: renamed from: l */
    public abstract boolean mo71764l();

    /* JADX INFO: renamed from: m */
    public abstract boolean mo71765m();
}
