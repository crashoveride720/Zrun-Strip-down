package p720x4;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import android.view.Surface;
import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import p692w2.C19652f;

/* JADX INFO: renamed from: x4.i */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC19977i {

    /* JADX INFO: renamed from: x4.i$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC19977i mo94767a(C1072a c1072a, LogSessionId logSessionId) throws C20013q1;

        /* JADX INFO: renamed from: b */
        InterfaceC19977i mo94768b(C1072a c1072a, Surface surface, boolean z10, LogSessionId logSessionId) throws C20013q1;
    }

    /* JADX INFO: renamed from: x4.i$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        default boolean mo94781a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        InterfaceC19977i mo94782b(C1072a c1072a, LogSessionId logSessionId) throws C20013q1;

        /* JADX INFO: renamed from: c */
        default boolean mo94783c() {
            return false;
        }

        /* JADX INFO: renamed from: d */
        InterfaceC19977i mo94784d(C1072a c1072a, LogSessionId logSessionId) throws C20013q1;
    }

    /* JADX INFO: renamed from: a */
    boolean mo94823a();

    /* JADX INFO: renamed from: b */
    C1072a mo94824b() throws C20013q1;

    /* JADX INFO: renamed from: c */
    C1072a mo94825c() throws C20013q1;

    /* JADX INFO: renamed from: d */
    Surface mo94826d();

    /* JADX INFO: renamed from: e */
    void mo94827e(C19652f c19652f) throws C20013q1;

    /* JADX INFO: renamed from: f */
    boolean mo94828f(C19652f c19652f) throws C20013q1;

    /* JADX INFO: renamed from: g */
    void mo94829g(long j10) throws C20013q1;

    String getName();

    /* JADX INFO: renamed from: h */
    MediaCodec.BufferInfo mo94830h() throws C20013q1;

    /* JADX INFO: renamed from: i */
    void mo94831i(boolean z10) throws C20013q1;

    /* JADX INFO: renamed from: j */
    void mo94832j() throws C20013q1;

    /* JADX INFO: renamed from: k */
    ByteBuffer mo94833k() throws C20013q1;

    /* JADX INFO: renamed from: l */
    default int mo94834l() {
        return 5;
    }

    /* JADX INFO: renamed from: m */
    C1072a mo94835m();

    void release();
}
