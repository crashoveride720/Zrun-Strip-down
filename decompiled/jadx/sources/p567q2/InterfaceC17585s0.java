package p567q2;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import androidx.media3.common.C1072a;
import java.util.List;
import java.util.concurrent.Executor;
import p631t2.InterfaceC18631q0;

/* JADX INFO: renamed from: q2.s0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC17585s0 {

    /* JADX INFO: renamed from: q2.s0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC17585s0 mo5563a(Context context, C17564i c17564i, InterfaceC17570l interfaceC17570l, b bVar, Executor executor, long j10, boolean z10);
    }

    /* JADX INFO: renamed from: q2.s0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        default void mo78689a(long j10, boolean z10) {
        }

        /* JADX INFO: renamed from: b */
        default void mo78691b(C17581q0 c17581q0) {
        }

        /* JADX INFO: renamed from: c */
        default void mo78693c(long j10) {
        }

        /* JADX INFO: renamed from: d */
        default void mo78695d(int i10, int i11) {
        }

        /* JADX INFO: renamed from: e */
        default void mo78696e(float f10) {
        }
    }

    /* JADX INFO: renamed from: a */
    void mo5549a(long j10);

    /* JADX INFO: renamed from: b */
    void mo5550b() throws C17581q0;

    /* JADX INFO: renamed from: c */
    void mo5551c(C17567j0 c17567j0);

    /* JADX INFO: renamed from: d */
    boolean mo5552d(int i10);

    /* JADX INFO: renamed from: e */
    void mo5553e();

    /* JADX INFO: renamed from: f */
    void mo5554f(int i10, int i11, C1072a c1072a, List<InterfaceC17574n> list, long j10);

    void flush();

    /* JADX INFO: renamed from: g */
    void mo5555g(List<InterfaceC17574n> list);

    /* JADX INFO: renamed from: h */
    boolean mo5556h(int i10, Bitmap bitmap, InterfaceC18631q0 interfaceC18631q0);

    /* JADX INFO: renamed from: i */
    Surface mo5557i(int i10);

    /* JADX INFO: renamed from: j */
    boolean mo5558j();

    /* JADX INFO: renamed from: k */
    void mo5559k(InterfaceC17579p0 interfaceC17579p0);

    /* JADX INFO: renamed from: l */
    int mo5560l(int i10);

    /* JADX INFO: renamed from: m */
    void mo5561m(int i10) throws C17581q0;

    /* JADX INFO: renamed from: n */
    void mo5562n(int i10);

    void release();
}
