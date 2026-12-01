package p590r;

import android.hardware.camera2.CaptureRequest;
import java.util.concurrent.Executor;
import p002a1.C0064c;
import p022b0.InterfaceC1420t0;
import p564q.C17527a;
import p615s.C18268b0;
import p742y.InterfaceC20321m;

/* JADX INFO: renamed from: r.j3 */
/* JADX INFO: loaded from: classes.dex */
public class C17864j3 {

    /* JADX INFO: renamed from: a */
    public final C17932v f91840a;

    /* JADX INFO: renamed from: b */
    public final C17870k3 f91841b;

    /* JADX INFO: renamed from: c */
    public final Executor f91842c;

    /* JADX INFO: renamed from: d */
    public boolean f91843d = false;

    /* JADX INFO: renamed from: e */
    public C0064c.a<Integer> f91844e;

    /* JADX INFO: renamed from: f */
    public C17932v.c f91845f;

    public C17864j3(C17932v c17932v, C18268b0 c18268b0, Executor executor) {
        this.f91840a = c17932v;
        this.f91841b = new C17870k3(c18268b0, 0);
        this.f91842c = executor;
    }

    /* JADX INFO: renamed from: a */
    public final void m87304a() {
        C0064c.a<Integer> aVar = this.f91844e;
        if (aVar != null) {
            aVar.m267f(new InterfaceC20321m.a("Cancelled by another setExposureCompensationIndex()"));
            this.f91844e = null;
        }
        C17932v.c cVar = this.f91845f;
        if (cVar != null) {
            this.f91840a.m87517R(cVar);
            this.f91845f = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m87305b(boolean z10) {
        if (z10 == this.f91843d) {
            return;
        }
        this.f91843d = z10;
        if (z10) {
            return;
        }
        this.f91841b.m87308b(0);
        m87304a();
    }

    /* JADX INFO: renamed from: c */
    public void m87306c(C17527a.a aVar) {
        aVar.m85558g(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f91841b.m87307a()), InterfaceC1420t0.c.REQUIRED);
    }
}
