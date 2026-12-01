package p615s;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: s.w */
/* JADX INFO: loaded from: classes.dex */
public class C18309w extends C18310x {
    public C18309w(CameraCaptureSession cameraCaptureSession) {
        super(cameraCaptureSession, null);
    }

    @Override // p615s.C18310x, p615s.C18279h.a
    /* JADX INFO: renamed from: b */
    public int mo88837b(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f93514a.captureBurstRequests(list, executor, captureCallback);
    }

    @Override // p615s.C18310x, p615s.C18279h.a
    /* JADX INFO: renamed from: c */
    public int mo88838c(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f93514a.setSingleRepeatingRequest(captureRequest, executor, captureCallback);
    }
}
