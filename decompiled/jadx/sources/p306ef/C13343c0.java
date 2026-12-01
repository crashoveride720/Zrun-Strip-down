package p306ef;

import com.google.android.gms.common.internal.C8690k;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ef.c0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C13343c0<TResult> extends AbstractC13350i<TResult> {

    /* JADX INFO: renamed from: a */
    public final Object f75150a = new Object();

    /* JADX INFO: renamed from: b */
    public final C13367z f75151b = new C13367z();

    /* JADX INFO: renamed from: c */
    public boolean f75152c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f75153d;

    /* JADX INFO: renamed from: e */
    public Object f75154e;

    /* JADX INFO: renamed from: f */
    public Exception f75155f;

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: a */
    public final AbstractC13350i<TResult> mo71753a(Executor executor, InterfaceC13344d interfaceC13344d) {
        this.f75151b.m71797a(new C13359r(executor, interfaceC13344d));
        m71774v();
        return this;
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: b */
    public final AbstractC13350i<TResult> mo71754b(InterfaceC13346e<TResult> interfaceC13346e) {
        this.f75151b.m71797a(new C13361t(C13352k.f75159a, interfaceC13346e));
        m71774v();
        return this;
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: c */
    public final AbstractC13350i<TResult> mo71755c(Executor executor, InterfaceC13346e<TResult> interfaceC13346e) {
        this.f75151b.m71797a(new C13361t(executor, interfaceC13346e));
        m71774v();
        return this;
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: d */
    public final AbstractC13350i<TResult> mo71756d(Executor executor, InterfaceC13347f interfaceC13347f) {
        this.f75151b.m71797a(new C13363v(executor, interfaceC13347f));
        m71774v();
        return this;
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: e */
    public final AbstractC13350i<TResult> mo71757e(Executor executor, InterfaceC13348g<? super TResult> interfaceC13348g) {
        this.f75151b.m71797a(new C13365x(executor, interfaceC13348g));
        m71774v();
        return this;
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: f */
    public final <TContinuationResult> AbstractC13350i<TContinuationResult> mo71758f(Executor executor, InterfaceC13340b<TResult, TContinuationResult> interfaceC13340b) {
        C13343c0 c13343c0 = new C13343c0();
        this.f75151b.m71797a(new C13355n(executor, interfaceC13340b, c13343c0));
        m71774v();
        return c13343c0;
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: g */
    public final <TContinuationResult> AbstractC13350i<TContinuationResult> mo71759g(InterfaceC13340b<TResult, AbstractC13350i<TContinuationResult>> interfaceC13340b) {
        return mo71760h(C13352k.f75159a, interfaceC13340b);
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: h */
    public final <TContinuationResult> AbstractC13350i<TContinuationResult> mo71760h(Executor executor, InterfaceC13340b<TResult, AbstractC13350i<TContinuationResult>> interfaceC13340b) {
        C13343c0 c13343c0 = new C13343c0();
        this.f75151b.m71797a(new C13357p(executor, interfaceC13340b, c13343c0));
        m71774v();
        return c13343c0;
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: i */
    public final Exception mo71761i() {
        Exception exc;
        synchronized (this.f75150a) {
            exc = this.f75155f;
        }
        return exc;
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: j */
    public final TResult mo71762j() {
        TResult tresult;
        synchronized (this.f75150a) {
            try {
                m71771s();
                m71772t();
                Exception exc = this.f75155f;
                if (exc != null) {
                    throw new C13349h(exc);
                }
                tresult = (TResult) this.f75154e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: k */
    public final boolean mo71763k() {
        return this.f75153d;
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: l */
    public final boolean mo71764l() {
        boolean z10;
        synchronized (this.f75150a) {
            z10 = this.f75152c;
        }
        return z10;
    }

    @Override // p306ef.AbstractC13350i
    /* JADX INFO: renamed from: m */
    public final boolean mo71765m() {
        boolean z10;
        synchronized (this.f75150a) {
            try {
                z10 = false;
                if (this.f75152c && !this.f75153d && this.f75155f == null) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: n */
    public final void m71766n(Exception exc) {
        C8690k.m45798j(exc, "Exception must not be null");
        synchronized (this.f75150a) {
            m71773u();
            this.f75152c = true;
            this.f75155f = exc;
        }
        this.f75151b.m71798b(this);
    }

    /* JADX INFO: renamed from: o */
    public final void m71767o(Object obj) {
        synchronized (this.f75150a) {
            m71773u();
            this.f75152c = true;
            this.f75154e = obj;
        }
        this.f75151b.m71798b(this);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m71768p() {
        synchronized (this.f75150a) {
            try {
                if (this.f75152c) {
                    return false;
                }
                this.f75152c = true;
                this.f75153d = true;
                this.f75151b.m71798b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m71769q(Exception exc) {
        C8690k.m45798j(exc, "Exception must not be null");
        synchronized (this.f75150a) {
            try {
                if (this.f75152c) {
                    return false;
                }
                this.f75152c = true;
                this.f75155f = exc;
                this.f75151b.m71798b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final boolean m71770r(Object obj) {
        synchronized (this.f75150a) {
            try {
                if (this.f75152c) {
                    return false;
                }
                this.f75152c = true;
                this.f75154e = obj;
                this.f75151b.m71798b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m71771s() {
        C8690k.m45800l(this.f75152c, "Task is not yet complete");
    }

    /* JADX INFO: renamed from: t */
    public final void m71772t() {
        if (this.f75153d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m71773u() {
        if (this.f75152c) {
            throw C13342c.m71752a(this);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m71774v() {
        synchronized (this.f75150a) {
            try {
                if (this.f75152c) {
                    this.f75151b.m71798b(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
