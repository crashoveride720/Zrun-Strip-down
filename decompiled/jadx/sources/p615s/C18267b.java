package p615s;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;

/* JADX INFO: renamed from: s.b */
/* JADX INFO: loaded from: classes.dex */
public class C18267b {
    /* JADX INFO: renamed from: a */
    public static void m88809a(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession, Surface surface) {
        stateCallback.onSurfacePrepared(cameraCaptureSession, surface);
    }
}
