package p590r;

import android.hardware.camera2.CameraCaptureSession;
import com.baidu.p057b.C3582i;
import p022b0.AbstractC1391m;

/* JADX INFO: renamed from: r.t2 */
/* JADX INFO: loaded from: classes.dex */
public final class C17923t2 extends AbstractC1391m {

    /* JADX INFO: renamed from: a */
    public final CameraCaptureSession.CaptureCallback f92071a;

    public C17923t2(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback != null) {
            this.f92071a = captureCallback;
        } else {
            C3582i.m15514a("captureCallback is null");
            throw null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static C17923t2 m87473f(CameraCaptureSession.CaptureCallback captureCallback) {
        return new C17923t2(captureCallback);
    }

    /* JADX INFO: renamed from: g */
    public CameraCaptureSession.CaptureCallback m87474g() {
        return this.f92071a;
    }
}
