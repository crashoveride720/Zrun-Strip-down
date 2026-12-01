package p615s;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: renamed from: s.d */
/* JADX INFO: loaded from: classes.dex */
public class C18271d {
    /* JADX INFO: renamed from: a */
    public static void m88824a(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession) {
        stateCallback.onCaptureQueueEmpty(cameraCaptureSession);
    }
}
