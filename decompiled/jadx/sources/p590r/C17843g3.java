package p590r;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import p002a1.C0064c;
import p022b0.InterfaceC1420t0;
import p564q.C17527a;
import p615s.C18268b0;
import p742y.InterfaceC20321m;

/* JADX INFO: renamed from: r.g3 */
/* JADX INFO: loaded from: classes.dex */
public final class C17843g3 implements C17810b5.b {

    /* JADX INFO: renamed from: a */
    public final C18268b0 f91752a;

    /* JADX INFO: renamed from: c */
    public C0064c.a<Void> f91754c;

    /* JADX INFO: renamed from: b */
    public Rect f91753b = null;

    /* JADX INFO: renamed from: d */
    public Rect f91755d = null;

    public C17843g3(C18268b0 c18268b0) {
        this.f91752a = c18268b0;
    }

    @Override // p590r.C17810b5.b
    /* JADX INFO: renamed from: a */
    public void mo87120a(TotalCaptureResult totalCaptureResult) {
        if (this.f91754c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f91755d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.f91754c.m264c(null);
            this.f91754c = null;
            this.f91755d = null;
        }
    }

    @Override // p590r.C17810b5.b
    /* JADX INFO: renamed from: b */
    public void mo87121b(C17527a.a aVar) {
        Rect rect = this.f91753b;
        if (rect != null) {
            aVar.m85558g(CaptureRequest.SCALER_CROP_REGION, rect, InterfaceC1420t0.c.REQUIRED);
        }
    }

    @Override // p590r.C17810b5.b
    /* JADX INFO: renamed from: c */
    public float mo87122c() {
        return 1.0f;
    }

    @Override // p590r.C17810b5.b
    /* JADX INFO: renamed from: d */
    public void mo87123d() {
        this.f91755d = null;
        this.f91753b = null;
        C0064c.a<Void> aVar = this.f91754c;
        if (aVar != null) {
            aVar.m267f(new InterfaceC20321m.a("Camera is not active."));
            this.f91754c = null;
        }
    }

    @Override // p590r.C17810b5.b
    /* JADX INFO: renamed from: e */
    public float mo87124e() {
        Float f10 = (Float) this.f91752a.m88811a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 == null) {
            return 1.0f;
        }
        return f10.floatValue() < mo87122c() ? mo87122c() : f10.floatValue();
    }
}
