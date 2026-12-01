package p590r;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import p002a1.C0064c;
import p022b0.InterfaceC1420t0;
import p564q.C17527a;
import p615s.C18268b0;
import p628t.C18548b;
import p742y.InterfaceC20321m;

/* JADX INFO: renamed from: r.c */
/* JADX INFO: loaded from: classes.dex */
public final class C17811c implements C17810b5.b {

    /* JADX INFO: renamed from: a */
    public final C18268b0 f91668a;

    /* JADX INFO: renamed from: b */
    public final Range<Float> f91669b;

    /* JADX INFO: renamed from: d */
    public C0064c.a<Void> f91671d;

    /* JADX INFO: renamed from: f */
    public boolean f91673f;

    /* JADX INFO: renamed from: c */
    public float f91670c = 1.0f;

    /* JADX INFO: renamed from: e */
    public float f91672e = 1.0f;

    public C17811c(C18268b0 c18268b0) {
        this.f91673f = false;
        this.f91668a = c18268b0;
        this.f91669b = (Range) c18268b0.m88811a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        this.f91673f = c18268b0.m88814d();
    }

    @Override // p590r.C17810b5.b
    /* JADX INFO: renamed from: a */
    public void mo87120a(TotalCaptureResult totalCaptureResult) {
        if (this.f91671d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f10 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f10 == null) {
                return;
            }
            if (this.f91672e == f10.floatValue()) {
                this.f91671d.m264c(null);
                this.f91671d = null;
            }
        }
    }

    @Override // p590r.C17810b5.b
    /* JADX INFO: renamed from: b */
    public void mo87121b(C17527a.a aVar) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(this.f91670c);
        InterfaceC1420t0.c cVar = InterfaceC1420t0.c.REQUIRED;
        aVar.m85558g(key, fValueOf, cVar);
        if (this.f91673f) {
            C18548b.m89924a(aVar, cVar);
        }
    }

    @Override // p590r.C17810b5.b
    /* JADX INFO: renamed from: c */
    public float mo87122c() {
        return ((Float) this.f91669b.getLower()).floatValue();
    }

    @Override // p590r.C17810b5.b
    /* JADX INFO: renamed from: d */
    public void mo87123d() {
        this.f91670c = 1.0f;
        C0064c.a<Void> aVar = this.f91671d;
        if (aVar != null) {
            aVar.m267f(new InterfaceC20321m.a("Camera is not active."));
            this.f91671d = null;
        }
    }

    @Override // p590r.C17810b5.b
    /* JADX INFO: renamed from: e */
    public float mo87124e() {
        return ((Float) this.f91669b.getUpper()).floatValue();
    }
}
