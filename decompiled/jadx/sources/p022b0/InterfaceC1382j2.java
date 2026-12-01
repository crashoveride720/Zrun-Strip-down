package p022b0;

import java.util.List;

/* JADX INFO: renamed from: b0.j2 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1382j2 {

    /* JADX INFO: renamed from: b0.j2$a */
    public interface a {
        default void onCaptureBufferLost(b bVar, long j10, int i10) {
        }

        default void onCaptureCompleted(b bVar, InterfaceC1431w interfaceC1431w) {
        }

        default void onCaptureFailed(b bVar, C1399o c1399o) {
        }

        default void onCaptureProgressed(b bVar, InterfaceC1431w interfaceC1431w) {
        }

        default void onCaptureSequenceAborted(int i10) {
        }

        default void onCaptureSequenceCompleted(int i10, long j10) {
        }

        default void onCaptureStarted(b bVar, long j10, long j11) {
        }
    }

    /* JADX INFO: renamed from: b0.j2$b */
    public interface b {
        InterfaceC1420t0 getParameters();

        List<Integer> getTargetOutputConfigIds();

        int getTemplateId();
    }

    /* JADX INFO: renamed from: a */
    void mo7371a();

    /* JADX INFO: renamed from: b */
    void mo7372b();

    /* JADX INFO: renamed from: c */
    int mo7373c(List<b> list, a aVar);

    /* JADX INFO: renamed from: d */
    int mo7374d(b bVar, a aVar);

    /* JADX INFO: renamed from: e */
    int mo7375e(b bVar, a aVar);
}
