package p004a3;

import android.os.Handler;
import androidx.media3.common.C1072a;
import p631t2.C18598a;
import p631t2.C18643w0;
import p745y2.C20434j;
import p745y2.C20440k;

/* JADX INFO: renamed from: a3.y */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0120y {

    /* JADX INFO: renamed from: a3.y$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Handler f475a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0120y f476b;

        public a(Handler handler, InterfaceC0120y interfaceC0120y) {
            this.f475a = interfaceC0120y != null ? (Handler) C18598a.m90016e(handler) : null;
            this.f476b = interfaceC0120y;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m570d(a aVar, C20434j c20434j) {
            aVar.getClass();
            c20434j.m96451c();
            ((InterfaceC0120y) C18643w0.m90423h(aVar.f476b)).mo565q(c20434j);
        }

        /* JADX INFO: renamed from: n */
        public void m580n(final Exception exc) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f320a.f476b)).mo561k(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: o */
        public void m581o(final int i10) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f316a.f476b)).onAudioSessionIdChanged(i10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m582p(final Exception exc) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f438a.f476b)).mo557a(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: q */
        public void m583q(final InterfaceC0122z.a aVar) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f310a.f476b)).mo564o(aVar);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: r */
        public void m584r(final InterfaceC0122z.a aVar) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f313a.f476b)).mo563n(aVar);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: s */
        public void m585s(final String str, final long j10, final long j11) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f444a.f476b)).mo559f(str, j10, j11);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: t */
        public void m586t(final String str) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f448a.f476b)).mo558e(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: u */
        public void m587u(final C20434j c20434j) {
            c20434j.m96451c();
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0120y.a.m570d(this.f450a, c20434j);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: v */
        public void m588v(final C20434j c20434j) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f304a.f476b)).mo566x(c20434j);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: w */
        public void m589w(final C1072a c1072a, final C20440k c20440k) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f440a.f476b)).mo556A(c1072a, c20440k);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: x */
        public void m590x(final long j10) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f453a.f476b)).mo560g(j10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: y */
        public void m591y(final boolean z10) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f473a.f476b)).onSkipSilenceEnabledChanged(z10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: z */
        public void m592z(final int i10, final long j10, final long j11) {
            Handler handler = this.f475a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: a3.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC0120y) C18643w0.m90423h(this.f469a.f476b)).mo562l(i10, j10, j11);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: A */
    default void mo556A(C1072a c1072a, C20440k c20440k) {
    }

    /* JADX INFO: renamed from: a */
    default void mo557a(Exception exc) {
    }

    /* JADX INFO: renamed from: e */
    default void mo558e(String str) {
    }

    /* JADX INFO: renamed from: f */
    default void mo559f(String str, long j10, long j11) {
    }

    /* JADX INFO: renamed from: g */
    default void mo560g(long j10) {
    }

    /* JADX INFO: renamed from: k */
    default void mo561k(Exception exc) {
    }

    /* JADX INFO: renamed from: l */
    default void mo562l(int i10, long j10, long j11) {
    }

    /* JADX INFO: renamed from: n */
    default void mo563n(InterfaceC0122z.a aVar) {
    }

    /* JADX INFO: renamed from: o */
    default void mo564o(InterfaceC0122z.a aVar) {
    }

    default void onAudioSessionIdChanged(int i10) {
    }

    default void onSkipSilenceEnabledChanged(boolean z10) {
    }

    /* JADX INFO: renamed from: q */
    default void mo565q(C20434j c20434j) {
    }

    /* JADX INFO: renamed from: x */
    default void mo566x(C20434j c20434j) {
    }
}
