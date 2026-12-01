package md;

import android.os.Handler;
import android.os.SystemClock;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.C18822o1;
import p701wb.C19690e;
import p701wb.C19694i;

/* JADX INFO: renamed from: md.x */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC15975x {

    /* JADX INFO: renamed from: md.x$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Handler f84637a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC15975x f84638b;

        public a(Handler handler, InterfaceC15975x interfaceC15975x) {
            this.f84637a = interfaceC15975x != null ? (Handler) C15678a.m80393e(handler) : null;
            this.f84638b = interfaceC15975x;
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m81574c(a aVar, C19690e c19690e) {
            aVar.getClass();
            c19690e.m94187c();
            ((InterfaceC15975x) C15703m0.m80634j(aVar.f84638b)).mo81563c(c19690e);
        }

        /* JADX INFO: renamed from: i */
        public static /* synthetic */ void m81580i(a aVar, C18822o1 c18822o1, C19694i c19694i) {
            ((InterfaceC15975x) C15703m0.m80634j(aVar.f84638b)).m81571z(c18822o1);
            ((InterfaceC15975x) C15703m0.m80634j(aVar.f84638b)).mo81569n(c18822o1, c19694i);
        }

        /* JADX INFO: renamed from: k */
        public void m81582k(final String str, final long j10, final long j11) {
            Handler handler = this.f84637a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: md.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15975x) C15703m0.m80634j(this.f84625a.f84638b)).mo81564d(str, j10, j11);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m81583l(final String str) {
            Handler handler = this.f84637a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: md.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15975x) C15703m0.m80634j(this.f84619a.f84638b)).mo81562b(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m81584m(final C19690e c19690e) {
            c19690e.m94187c();
            Handler handler = this.f84637a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: md.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC15975x.a.m81574c(this.f84621a, c19690e);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m81585n(final int i10, final long j10) {
            Handler handler = this.f84637a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: md.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15975x) C15703m0.m80634j(this.f84613a.f84638b)).mo81566i(i10, j10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: o */
        public void m81586o(final C19690e c19690e) {
            Handler handler = this.f84637a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: md.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15975x) C15703m0.m80634j(this.f84629a.f84638b)).mo81570x(c19690e);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m81587p(final C18822o1 c18822o1, final C19694i c19694i) {
            Handler handler = this.f84637a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: md.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC15975x.a.m81580i(this.f84631a, c18822o1, c19694i);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: q */
        public void m81588q(final Object obj) {
            if (this.f84637a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f84637a.post(new Runnable() { // from class: md.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15975x) C15703m0.m80634j(this.f84616a.f84638b)).mo81567j(obj, jElapsedRealtime);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: r */
        public void m81589r(final long j10, final int i10) {
            Handler handler = this.f84637a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: md.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15975x) C15703m0.m80634j(this.f84634a.f84638b)).mo81568m(j10, i10);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: s */
        public void m81590s(final Exception exc) {
            Handler handler = this.f84637a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: md.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15975x) C15703m0.m80634j(this.f84623a.f84638b)).mo81565h(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: t */
        public void m81591t(final C15977z c15977z) {
            Handler handler = this.f84637a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: md.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC15975x) C15703m0.m80634j(this.f84611a.f84638b)).onVideoSizeChanged(c15977z);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: b */
    default void mo81562b(String str) {
    }

    /* JADX INFO: renamed from: c */
    default void mo81563c(C19690e c19690e) {
    }

    /* JADX INFO: renamed from: d */
    default void mo81564d(String str, long j10, long j11) {
    }

    /* JADX INFO: renamed from: h */
    default void mo81565h(Exception exc) {
    }

    /* JADX INFO: renamed from: i */
    default void mo81566i(int i10, long j10) {
    }

    /* JADX INFO: renamed from: j */
    default void mo81567j(Object obj, long j10) {
    }

    /* JADX INFO: renamed from: m */
    default void mo81568m(long j10, int i10) {
    }

    /* JADX INFO: renamed from: n */
    default void mo81569n(C18822o1 c18822o1, C19694i c19694i) {
    }

    default void onVideoSizeChanged(C15977z c15977z) {
    }

    /* JADX INFO: renamed from: x */
    default void mo81570x(C19690e c19690e) {
    }

    @Deprecated
    /* JADX INFO: renamed from: z */
    default void m81571z(C18822o1 c18822o1) {
    }
}
