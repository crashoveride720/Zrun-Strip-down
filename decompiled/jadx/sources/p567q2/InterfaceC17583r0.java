package p567q2;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import androidx.media3.common.C1072a;
import java.util.List;
import java.util.concurrent.Executor;
import kg.AbstractC15407z;
import p631t2.InterfaceC18631q0;

/* JADX INFO: renamed from: q2.r0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC17583r0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC15407z<InterfaceC17574n> f89706a = AbstractC15407z.m79720D(new a());

    /* JADX INFO: renamed from: q2.r0$a */
    public class a implements InterfaceC17574n {
    }

    /* JADX INFO: renamed from: q2.r0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        InterfaceC17583r0 mo5537a(Context context, InterfaceC17570l interfaceC17570l, C17564i c17564i, boolean z10, Executor executor, c cVar) throws C17581q0;
    }

    /* JADX INFO: renamed from: q2.r0$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        default void mo5570a(long j10, boolean z10) {
        }

        /* JADX INFO: renamed from: b */
        default void mo5571b(C17581q0 c17581q0) {
        }

        /* JADX INFO: renamed from: c */
        default void mo5572c() {
        }

        /* JADX INFO: renamed from: d */
        default void mo5573d(int i10, int i11) {
        }

        /* JADX INFO: renamed from: e */
        default void mo5574e(float f10) {
        }

        /* JADX INFO: renamed from: f */
        default void mo5730f(int i10, C1072a c1072a, List<InterfaceC17574n> list) {
        }
    }

    /* JADX INFO: renamed from: a */
    void mo5515a(long j10);

    /* JADX INFO: renamed from: b */
    boolean mo5516b(Bitmap bitmap, InterfaceC18631q0 interfaceC18631q0);

    /* JADX INFO: renamed from: c */
    void mo5517c(C17567j0 c17567j0);

    /* JADX INFO: renamed from: d */
    Surface mo5518d();

    /* JADX INFO: renamed from: e */
    void mo5519e();

    /* JADX INFO: renamed from: f */
    void mo5520f();

    void flush();

    /* JADX INFO: renamed from: g */
    boolean mo5521g(int i10, long j10);

    /* JADX INFO: renamed from: h */
    void mo5522h(InterfaceC17551b0 interfaceC17551b0);

    /* JADX INFO: renamed from: i */
    void mo5523i(int i10, C1072a c1072a, List<InterfaceC17574n> list, long j10);

    /* JADX INFO: renamed from: j */
    boolean mo5524j();

    /* JADX INFO: renamed from: k */
    int mo5525k();

    void release();
}
