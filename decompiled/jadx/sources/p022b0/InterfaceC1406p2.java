package p022b0;

import android.util.Size;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p742y.InterfaceC20336r;

/* JADX INFO: renamed from: b0.p2 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1406p2 {

    /* JADX INFO: renamed from: b0.p2$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        default void mo7505a(int i10) {
        }

        /* JADX INFO: renamed from: b */
        default void mo7506b(int i10) {
        }

        /* JADX INFO: renamed from: c */
        default void mo7507c(int i10, long j10) {
        }

        /* JADX INFO: renamed from: d */
        default void mo7508d(int i10) {
        }

        /* JADX INFO: renamed from: e */
        default void mo7509e(long j10, int i10, InterfaceC1431w interfaceC1431w) {
        }

        default void onCaptureProcessProgressed(int i10) {
        }

        default void onCaptureSequenceAborted(int i10) {
        }
    }

    /* JADX INFO: renamed from: a */
    void m7494a();

    /* JADX INFO: renamed from: b */
    void m7495b();

    /* JADX INFO: renamed from: c */
    int m7496c(boolean z10, C1434w2 c1434w2, a aVar);

    /* JADX INFO: renamed from: d */
    void m7497d();

    /* JADX INFO: renamed from: e */
    default Set<Integer> m7498e() {
        return Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: f */
    void m7499f(InterfaceC1420t0 interfaceC1420t0);

    /* JADX INFO: renamed from: g */
    C1398n2 m7500g(InterfaceC20336r interfaceC20336r, AbstractC1346b2 abstractC1346b2);

    /* JADX INFO: renamed from: h */
    void m7501h(InterfaceC1382j2 interfaceC1382j2);

    /* JADX INFO: renamed from: i */
    default Map<Integer, List<Size>> m7502i(Size size) {
        return Collections.EMPTY_MAP;
    }

    /* JADX INFO: renamed from: j */
    int m7503j(C1434w2 c1434w2, a aVar);

    /* JADX INFO: renamed from: k */
    default int m7504k(InterfaceC1420t0 interfaceC1420t0, C1434w2 c1434w2, a aVar) {
        return -1;
    }
}
