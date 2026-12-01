package p428k3;

import android.view.Surface;
import androidx.media3.common.C1072a;
import java.util.List;
import java.util.concurrent.Executor;
import p567q2.C17587t0;
import p567q2.InterfaceC17574n;
import p631t2.C18617j0;

/* JADX INFO: renamed from: k3.m0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC15216m0 {

    /* JADX INFO: renamed from: k3.m0$a */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final a f82157a = new C21729a();

        /* JADX INFO: renamed from: k3.m0$a$a, reason: collision with other inner class name */
        public class C21729a implements a {
        }

        /* JADX INFO: renamed from: a */
        default void mo78580a(c cVar) {
        }

        /* JADX INFO: renamed from: c */
        default void mo78581c(C17587t0 c17587t0) {
        }

        /* JADX INFO: renamed from: f */
        default void mo78582f() {
        }

        /* JADX INFO: renamed from: i */
        default void mo78583i() {
        }

        /* JADX INFO: renamed from: j */
        default void mo78584j() {
        }
    }

    /* JADX INFO: renamed from: k3.m0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo78585a();

        void render(long j10);
    }

    /* JADX INFO: renamed from: k3.m0$c */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: a */
        public final C1072a f82158a;

        public c(Throwable th2, C1072a c1072a) {
            super(th2);
            this.f82158a = c1072a;
        }
    }

    /* JADX INFO: renamed from: A */
    void mo78472A(boolean z10);

    /* JADX INFO: renamed from: a */
    boolean mo78473a();

    /* JADX INFO: renamed from: d */
    Surface mo78474d();

    /* JADX INFO: renamed from: e */
    void mo78475e();

    /* JADX INFO: renamed from: g */
    void mo78476g();

    /* JADX INFO: renamed from: h */
    void mo78477h(long j10, long j11) throws c;

    boolean isInitialized();

    /* JADX INFO: renamed from: k */
    void mo78478k(int i10, C1072a c1072a, long j10, int i11, List<InterfaceC17574n> list);

    /* JADX INFO: renamed from: l */
    void mo78479l(long j10);

    /* JADX INFO: renamed from: m */
    boolean mo78480m(long j10, b bVar);

    /* JADX INFO: renamed from: n */
    void mo78481n(Surface surface, C18617j0 c18617j0);

    /* JADX INFO: renamed from: o */
    void mo78482o(List<InterfaceC17574n> list);

    /* JADX INFO: renamed from: p */
    void mo78483p(a aVar, Executor executor);

    /* JADX INFO: renamed from: q */
    boolean mo78484q(boolean z10);

    /* JADX INFO: renamed from: r */
    void mo78485r(InterfaceC15225v interfaceC15225v);

    void release();

    /* JADX INFO: renamed from: s */
    boolean mo78486s(C1072a c1072a) throws c;

    /* JADX INFO: renamed from: t */
    void mo78487t();

    /* JADX INFO: renamed from: u */
    void mo78488u();

    /* JADX INFO: renamed from: v */
    void mo78489v();

    /* JADX INFO: renamed from: w */
    void mo78490w(int i10);

    /* JADX INFO: renamed from: x */
    void mo78491x(float f10);

    /* JADX INFO: renamed from: y */
    void mo78492y();

    /* JADX INFO: renamed from: z */
    void mo78493z(boolean z10);
}
