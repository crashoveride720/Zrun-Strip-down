package p438kd;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import p456ld.C15678a;

/* JADX INFO: renamed from: kd.e */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC15300e {

    /* JADX INFO: renamed from: kd.e$a */
    public interface a {

        /* JADX INFO: renamed from: kd.e$a$a, reason: collision with other inner class name */
        public static final class C21731a {

            /* JADX INFO: renamed from: a */
            public final CopyOnWriteArrayList<C21732a> f82718a = new CopyOnWriteArrayList<>();

            /* JADX INFO: renamed from: kd.e$a$a$a, reason: collision with other inner class name */
            public static final class C21732a {

                /* JADX INFO: renamed from: a */
                public final Handler f82719a;

                /* JADX INFO: renamed from: b */
                public final a f82720b;

                /* JADX INFO: renamed from: c */
                public boolean f82721c;

                public C21732a(Handler handler, a aVar) {
                    this.f82719a = handler;
                    this.f82720b = aVar;
                }

                /* JADX INFO: renamed from: d */
                public void m79168d() {
                    this.f82721c = true;
                }
            }

            /* JADX INFO: renamed from: b */
            public void m79162b(Handler handler, a aVar) {
                C15678a.m80393e(handler);
                C15678a.m80393e(aVar);
                m79164d(aVar);
                this.f82718a.add(new C21732a(handler, aVar));
            }

            /* JADX INFO: renamed from: c */
            public void m79163c(int i10, long j10, long j11) {
                final int i11;
                final long j12;
                final long j13;
                for (final C21732a c21732a : this.f82718a) {
                    if (c21732a.f82721c) {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                    } else {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                        c21732a.f82719a.post(new Runnable() { // from class: kd.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                c21732a.f82720b.mo79160p(i11, j12, j13);
                            }
                        });
                    }
                    i10 = i11;
                    j10 = j12;
                    j11 = j13;
                }
            }

            /* JADX INFO: renamed from: d */
            public void m79164d(a aVar) {
                for (C21732a c21732a : this.f82718a) {
                    if (c21732a.f82720b == aVar) {
                        c21732a.m79168d();
                        this.f82718a.remove(c21732a);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: p */
        void mo79160p(int i10, long j10, long j11);
    }

    /* JADX INFO: renamed from: a */
    InterfaceC15313k0 mo79157a();

    /* JADX INFO: renamed from: b */
    void mo79158b(Handler handler, a aVar);

    /* JADX INFO: renamed from: e */
    void mo79159e(a aVar);
}
