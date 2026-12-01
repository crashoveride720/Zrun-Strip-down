package p384i3;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import p631t2.C18598a;
import p671v2.InterfaceC19176a0;

/* JADX INFO: renamed from: i3.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC14466d {

    /* JADX INFO: renamed from: i3.d$a */
    public interface a {

        /* JADX INFO: renamed from: i3.d$a$a, reason: collision with other inner class name */
        public static final class C21714a {

            /* JADX INFO: renamed from: a */
            public final CopyOnWriteArrayList<C21715a> f79508a = new CopyOnWriteArrayList<>();

            /* JADX INFO: renamed from: i3.d$a$a$a, reason: collision with other inner class name */
            public static final class C21715a {

                /* JADX INFO: renamed from: a */
                public final Handler f79509a;

                /* JADX INFO: renamed from: b */
                public final a f79510b;

                /* JADX INFO: renamed from: c */
                public boolean f79511c;

                public C21715a(Handler handler, a aVar) {
                    this.f79509a = handler;
                    this.f79510b = aVar;
                }

                /* JADX INFO: renamed from: d */
                public void m75715d() {
                    this.f79511c = true;
                }
            }

            /* JADX INFO: renamed from: b */
            public void m75709b(Handler handler, a aVar) {
                C18598a.m90016e(handler);
                C18598a.m90016e(aVar);
                m75711d(aVar);
                this.f79508a.add(new C21715a(handler, aVar));
            }

            /* JADX INFO: renamed from: c */
            public void m75710c(int i10, long j10, long j11) {
                final int i11;
                final long j12;
                final long j13;
                for (final C21715a c21715a : this.f79508a) {
                    if (c21715a.f79511c) {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                    } else {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                        c21715a.f79509a.post(new Runnable() { // from class: i3.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                c21715a.f79510b.mo75707p(i11, j12, j13);
                            }
                        });
                    }
                    i10 = i11;
                    j10 = j12;
                    j11 = j13;
                }
            }

            /* JADX INFO: renamed from: d */
            public void m75711d(a aVar) {
                for (C21715a c21715a : this.f79508a) {
                    if (c21715a.f79510b == aVar) {
                        c21715a.m75715d();
                        this.f79508a.remove(c21715a);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: p */
        void mo75707p(int i10, long j10, long j11);
    }

    /* JADX INFO: renamed from: a */
    InterfaceC19176a0 mo75704a();

    /* JADX INFO: renamed from: e */
    void mo75705e(Handler handler, a aVar);

    /* JADX INFO: renamed from: g */
    void mo75706g(a aVar);
}
