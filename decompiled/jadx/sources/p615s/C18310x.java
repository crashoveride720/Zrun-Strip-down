package p615s;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.Executor;
import p630t1.C18595i;

/* JADX INFO: renamed from: s.x */
/* JADX INFO: loaded from: classes.dex */
public class C18310x implements C18279h.a {

    /* JADX INFO: renamed from: a */
    public final CameraCaptureSession f93514a;

    /* JADX INFO: renamed from: b */
    public final Object f93515b;

    /* JADX INFO: renamed from: s.x$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Handler f93516a;

        public a(Handler handler) {
            this.f93516a = handler;
        }
    }

    public C18310x(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.f93514a = (CameraCaptureSession) C18595i.m90007g(cameraCaptureSession);
        this.f93515b = obj;
    }

    /* JADX INFO: renamed from: d */
    public static C18279h.a m88891d(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new C18310x(cameraCaptureSession, new a(handler));
    }

    @Override // p615s.C18279h.a
    /* JADX INFO: renamed from: a */
    public CameraCaptureSession mo88836a() {
        return this.f93514a;
    }

    @Override // p615s.C18279h.a
    /* JADX INFO: renamed from: b */
    public int mo88837b(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f93514a.captureBurst(list, new C18279h.b(executor, captureCallback), ((a) this.f93515b).f93516a);
    }

    @Override // p615s.C18279h.a
    /* JADX INFO: renamed from: c */
    public int mo88838c(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f93514a.setRepeatingRequest(captureRequest, new C18279h.b(executor, captureCallback), ((a) this.f93515b).f93516a);
    }
}
