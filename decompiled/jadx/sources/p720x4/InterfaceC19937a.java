package p720x4;

import android.os.Looper;
import androidx.media3.common.C1072a;
import kg.AbstractC15348b0;

/* JADX INFO: renamed from: x4.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC19937a {

    /* JADX INFO: renamed from: x4.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f98844a;

        /* JADX INFO: renamed from: b */
        public final boolean f98845b;

        public a(int i10, boolean z10) {
            this.f98844a = i10;
            this.f98845b = z10;
        }
    }

    /* JADX INFO: renamed from: x4.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        InterfaceC19937a mo94570a(C20047z c20047z, Looper looper, c cVar, a aVar);
    }

    /* JADX INFO: renamed from: x4.a$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC19965f2 mo94571a(C1072a c1072a) throws C20013q1;

        /* JADX INFO: renamed from: b */
        boolean mo94572b(C1072a c1072a, int i10);

        /* JADX INFO: renamed from: c */
        void mo94573c(int i10);

        /* JADX INFO: renamed from: e */
        void mo94574e(long j10);

        /* JADX INFO: renamed from: f */
        void mo94575f(C20013q1 c20013q1);
    }

    /* JADX INFO: renamed from: d */
    int mo94568d(C19960e2 c19960e2);

    /* JADX INFO: renamed from: g */
    AbstractC15348b0<Integer, String> mo94569g();

    void release();

    void start();
}
