package p590r;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p022b0.AbstractC1440y0;
import p022b0.C1374h2;
import p518og.InterfaceFutureC16850n;
import p615s.C18279h;
import p628t.C18557k;
import p628t.C18563q;

/* JADX INFO: renamed from: r.i4 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC17858i4 {

    /* JADX INFO: renamed from: r.i4$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        Executor mo87294c();

        /* JADX INFO: renamed from: i */
        InterfaceFutureC16850n<List<Surface>> mo87295i(List<AbstractC1440y0> list, long j10);

        /* JADX INFO: renamed from: m */
        InterfaceFutureC16850n<Void> mo87296m(CameraDevice cameraDevice, C18563q c18563q, List<AbstractC1440y0> list);

        /* JADX INFO: renamed from: n */
        C18563q mo87297n(int i10, List<C18557k> list, c cVar);

        boolean stop();
    }

    /* JADX INFO: renamed from: r.i4$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final Executor f91825a;

        /* JADX INFO: renamed from: b */
        public final ScheduledExecutorService f91826b;

        /* JADX INFO: renamed from: c */
        public final Handler f91827c;

        /* JADX INFO: renamed from: d */
        public final C17836f3 f91828d;

        /* JADX INFO: renamed from: e */
        public final C1374h2 f91829e;

        /* JADX INFO: renamed from: f */
        public final C1374h2 f91830f;

        public b(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, C17836f3 c17836f3, C1374h2 c1374h2, C1374h2 c1374h3) {
            this.f91825a = executor;
            this.f91826b = scheduledExecutorService;
            this.f91827c = handler;
            this.f91828d = c17836f3;
            this.f91829e = c1374h2;
            this.f91830f = c1374h3;
        }

        /* JADX INFO: renamed from: a */
        public a m87298a() {
            return new C17919s4(this.f91829e, this.f91830f, this.f91828d, this.f91825a, this.f91826b, this.f91827c);
        }
    }

    /* JADX INFO: renamed from: r.i4$c */
    public static abstract class c {
        /* JADX INFO: renamed from: o */
        public void mo87299o(InterfaceC17858i4 interfaceC17858i4) {
        }

        /* JADX INFO: renamed from: p */
        public void mo87300p(InterfaceC17858i4 interfaceC17858i4) {
        }

        /* JADX INFO: renamed from: q */
        public void mo87301q(InterfaceC17858i4 interfaceC17858i4) {
        }

        /* JADX INFO: renamed from: r */
        public void mo87109r(InterfaceC17858i4 interfaceC17858i4) {
        }

        /* JADX INFO: renamed from: s */
        public void mo87110s(InterfaceC17858i4 interfaceC17858i4) {
        }

        /* JADX INFO: renamed from: t */
        public void mo87111t(InterfaceC17858i4 interfaceC17858i4) {
        }

        /* JADX INFO: renamed from: u */
        public void mo87112u(InterfaceC17858i4 interfaceC17858i4) {
        }

        /* JADX INFO: renamed from: v */
        public void mo87302v(InterfaceC17858i4 interfaceC17858i4, Surface surface) {
        }
    }

    /* JADX INFO: renamed from: a */
    void mo87284a() throws CameraAccessException;

    /* JADX INFO: renamed from: b */
    void mo87285b() throws CameraAccessException;

    void close();

    /* JADX INFO: renamed from: d */
    c mo87286d();

    /* JADX INFO: renamed from: e */
    void mo87287e();

    /* JADX INFO: renamed from: f */
    void mo87288f(int i10);

    /* JADX INFO: renamed from: g */
    CameraDevice mo87289g();

    /* JADX INFO: renamed from: h */
    int mo87290h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    /* JADX INFO: renamed from: j */
    int mo87291j(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    /* JADX INFO: renamed from: k */
    C18279h mo87292k();

    /* JADX INFO: renamed from: l */
    InterfaceFutureC16850n<Void> mo87293l();
}
