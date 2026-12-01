package p428k3;

import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.C1072a;
import p567q2.C17587t0;
import p631t2.C18598a;
import p631t2.C18643w0;
import p745y2.C20434j;
import p745y2.C20440k;

/* JADX INFO: renamed from: k3.l0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC15214l0 {

    /* JADX INFO: renamed from: k3.l0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Handler f82155a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC15214l0 f82156b;

        public a(Handler handler, InterfaceC15214l0 interfaceC15214l0) {
            this.f82155a = interfaceC15214l0 != null ? (Handler) C18598a.m90016e(handler) : null;
            this.f82156b = interfaceC15214l0;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m78625d(a aVar, C20434j c20434j) {
            aVar.getClass();
            c20434j.m96451c();
            ((InterfaceC15214l0) C18643w0.m90423h(aVar.f82156b)).mo78619r(c20434j);
        }

        /* JADX INFO: renamed from: k */
        public void m78632k(final String str, final long j10, final long j11) {
            Handler handler = this.f82155a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: k3.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15214l0) C18643w0.m90423h(this.f82024a.f82156b)).mo78614d(str, j10, j11);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m78633l(final String str) {
            Handler handler = this.f82155a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: k3.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15214l0) C18643w0.m90423h(this.f82152a.f82156b)).mo78612b(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m78634m(final C20434j c20434j) {
            c20434j.m96451c();
            Handler handler = this.f82155a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: k3.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC15214l0.a.m78625d(this.f82078a, c20434j);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m78635n(final int i10, final long j10) {
            Handler handler = this.f82155a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: k3.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15214l0) C18643w0.m90423h(this.f82031a.f82156b)).mo78616i(i10, j10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: o */
        public void m78636o(final C20434j c20434j) {
            Handler handler = this.f82155a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: k3.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15214l0) C18643w0.m90423h(this.f82057a.f82156b)).mo78620t(c20434j);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m78637p(final C1072a c1072a, final C20440k c20440k) {
            Handler handler = this.f82155a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: k3.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15214l0) C18643w0.m90423h(this.f82073a.f82156b)).mo78621u(c1072a, c20440k);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: q */
        public void m78638q(final Object obj) {
            if (this.f82155a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f82155a.post(new Runnable() { // from class: k3.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15214l0) C18643w0.m90423h(this.f82045a.f82156b)).mo78617j(obj, jElapsedRealtime);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: r */
        public void m78639r(final long j10, final int i10) {
            Handler handler = this.f82155a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: k3.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15214l0) C18643w0.m90423h(this.f82049a.f82156b)).mo78618m(j10, i10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: s */
        public void m78640s(final Exception exc) {
            Handler handler = this.f82155a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: k3.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15214l0) C18643w0.m90423h(this.f82053a.f82156b)).mo78615h(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: t */
        public void m78641t(final C17587t0 c17587t0) {
            Handler handler = this.f82155a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: k3.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15214l0) C18643w0.m90423h(this.f82028a.f82156b)).mo78613c(c17587t0);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: b */
    default void mo78612b(String str) {
    }

    /* JADX INFO: renamed from: c */
    default void mo78613c(C17587t0 c17587t0) {
    }

    /* JADX INFO: renamed from: d */
    default void mo78614d(String str, long j10, long j11) {
    }

    /* JADX INFO: renamed from: h */
    default void mo78615h(Exception exc) {
    }

    /* JADX INFO: renamed from: i */
    default void mo78616i(int i10, long j10) {
    }

    /* JADX INFO: renamed from: j */
    default void mo78617j(Object obj, long j10) {
    }

    /* JADX INFO: renamed from: m */
    default void mo78618m(long j10, int i10) {
    }

    /* JADX INFO: renamed from: r */
    default void mo78619r(C20434j c20434j) {
    }

    /* JADX INFO: renamed from: t */
    default void mo78620t(C20434j c20434j) {
    }

    /* JADX INFO: renamed from: u */
    default void mo78621u(C1072a c1072a, C20440k c20440k) {
    }
}
