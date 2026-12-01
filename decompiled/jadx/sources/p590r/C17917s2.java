package p590r;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import com.baidu.p057b.C3582i;
import p022b0.AbstractC1391m;
import p022b0.C1399o;
import p022b0.C1434w2;
import p630t1.C18595i;

/* JADX INFO: renamed from: r.s2 */
/* JADX INFO: loaded from: classes.dex */
public final class C17917s2 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a */
    public final AbstractC1391m f92056a;

    public C17917s2(AbstractC1391m abstractC1391m) {
        if (abstractC1391m != null) {
            this.f92056a = abstractC1391m;
        } else {
            C3582i.m15514a("cameraCaptureCallback is null");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m87454a(CaptureRequest captureRequest) {
        Integer num;
        if ((captureRequest.getTag() instanceof C1434w2) && (num = (Integer) ((C1434w2) captureRequest.getTag()).m7620d("CAPTURE_CONFIG_ID_KEY")) != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        C1434w2 c1434w2M7618b;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            C18595i.m90002b(tag instanceof C1434w2, "The tagBundle object from the CaptureResult is not a TagBundle object.");
            c1434w2M7618b = (C1434w2) tag;
        } else {
            c1434w2M7618b = C1434w2.m7618b();
        }
        this.f92056a.mo3109b(m87454a(captureRequest), new C17846h(c1434w2M7618b, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.f92056a.mo7405c(m87454a(captureRequest), new C1399o(C1399o.a.ERROR));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        this.f92056a.mo189e(m87454a(captureRequest));
    }
}
