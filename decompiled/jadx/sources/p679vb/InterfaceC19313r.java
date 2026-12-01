package p679vb;

import android.os.Handler;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.C18822o1;
import p701wb.C19690e;
import p701wb.C19694i;

/* JADX INFO: renamed from: vb.r */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC19313r {

    /* JADX INFO: renamed from: vb.r$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Handler f97583a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC19313r f97584b;

        public a(Handler handler, InterfaceC19313r interfaceC19313r) {
            this.f97583a = interfaceC19313r != null ? (Handler) C15678a.m80393e(handler) : null;
            this.f97584b = interfaceC19313r;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m93288d(a aVar, C18822o1 c18822o1, C19694i c19694i) {
            ((InterfaceC19313r) C15703m0.m80634j(aVar.f97584b)).m93284B(c18822o1);
            ((InterfaceC19313r) C15703m0.m80634j(aVar.f97584b)).mo91777o(c18822o1, c19694i);
        }

        /* JADX INFO: renamed from: i */
        public static /* synthetic */ void m93293i(a aVar, C19690e c19690e) {
            aVar.getClass();
            c19690e.m94187c();
            ((InterfaceC19313r) C15703m0.m80634j(aVar.f97584b)).mo91778t(c19690e);
        }

        /* JADX INFO: renamed from: k */
        public void m93295k(final Exception exc) {
            Handler handler = this.f97583a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: vb.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC19313r) C15703m0.m80634j(this.f97542a.f97584b)).mo91775k(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m93296l(final Exception exc) {
            Handler handler = this.f97583a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: vb.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC19313r) C15703m0.m80634j(this.f97575a.f97584b)).mo91771a(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m93297m(final String str, final long j10, final long j11) {
            Handler handler = this.f97583a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: vb.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC19313r) C15703m0.m80634j(this.f97516a.f97584b)).mo91773f(str, j10, j11);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m93298n(final String str) {
            Handler handler = this.f97583a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: vb.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC19313r) C15703m0.m80634j(this.f97502a.f97584b)).mo91772e(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: o */
        public void m93299o(final C19690e c19690e) {
            c19690e.m94187c();
            Handler handler = this.f97583a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: vb.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC19313r.a.m93293i(this.f97570a, c19690e);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m93300p(final C19690e c19690e) {
            Handler handler = this.f97583a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: vb.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC19313r) C15703m0.m80634j(this.f97568a.f97584b)).mo91779u(c19690e);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: q */
        public void m93301q(final C18822o1 c18822o1, final C19694i c19694i) {
            Handler handler = this.f97583a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: vb.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC19313r.a.m93288d(this.f97572a, c18822o1, c19694i);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: r */
        public void m93302r(final long j10) {
            Handler handler = this.f97583a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: vb.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC19313r) C15703m0.m80634j(this.f97559a.f97584b)).mo91774g(j10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: s */
        public void m93303s(final boolean z10) {
            Handler handler = this.f97583a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: vb.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC19313r) C15703m0.m80634j(this.f97581a.f97584b)).onSkipSilenceEnabledChanged(z10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: t */
        public void m93304t(final int i10, final long j10, final long j11) {
            Handler handler = this.f97583a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: vb.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC19313r) C15703m0.m80634j(this.f97577a.f97584b)).mo91776l(i10, j10, j11);
                    }
                });
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: B */
    default void m93284B(C18822o1 c18822o1) {
    }

    /* JADX INFO: renamed from: a */
    default void mo91771a(Exception exc) {
    }

    /* JADX INFO: renamed from: e */
    default void mo91772e(String str) {
    }

    /* JADX INFO: renamed from: f */
    default void mo91773f(String str, long j10, long j11) {
    }

    /* JADX INFO: renamed from: g */
    default void mo91774g(long j10) {
    }

    /* JADX INFO: renamed from: k */
    default void mo91775k(Exception exc) {
    }

    /* JADX INFO: renamed from: l */
    default void mo91776l(int i10, long j10, long j11) {
    }

    /* JADX INFO: renamed from: o */
    default void mo91777o(C18822o1 c18822o1, C19694i c19694i) {
    }

    default void onSkipSilenceEnabledChanged(boolean z10) {
    }

    /* JADX INFO: renamed from: t */
    default void mo91778t(C19690e c19690e) {
    }

    /* JADX INFO: renamed from: u */
    default void mo91779u(C19690e c19690e) {
    }
}
