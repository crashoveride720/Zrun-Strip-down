package p615s;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import java.util.List;
import p628t.C18556j;
import p628t.C18557k;
import p628t.C18563q;
import p630t1.C18595i;

/* JADX INFO: renamed from: s.i0 */
/* JADX INFO: loaded from: classes.dex */
public class C18282i0 extends C18280h0 {
    public C18282i0(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    /* JADX INFO: renamed from: e */
    public static C18282i0 m88853e(CameraDevice cameraDevice, Handler handler) {
        return new C18282i0(cameraDevice, new C18286k0.a(handler));
    }

    @Override // p615s.C18270c0.a
    /* JADX INFO: renamed from: a */
    public void mo88819a(C18563q c18563q) throws C18277g {
        C18286k0.m88855c(this.f93459a, c18563q);
        C18279h.c cVar = new C18279h.c(c18563q.m89967a(), c18563q.m89971e());
        List<C18557k> listM89969c = c18563q.m89969c();
        Handler handler = ((C18286k0.a) C18595i.m90007g((C18286k0.a) this.f93460b)).f93461a;
        C18556j c18556jM89968b = c18563q.m89968b();
        try {
            if (c18556jM89968b != null) {
                InputConfiguration inputConfiguration = (InputConfiguration) c18556jM89968b.m89942a();
                C18595i.m90007g(inputConfiguration);
                this.f93459a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, C18563q.m89965h(listM89969c), cVar, handler);
            } else {
                int iM89970d = c18563q.m89970d();
                CameraDevice cameraDevice = this.f93459a;
                if (iM89970d == 1) {
                    cameraDevice.createConstrainedHighSpeedCaptureSession(C18286k0.m88856d(listM89969c), cVar, handler);
                } else {
                    cameraDevice.createCaptureSessionByOutputConfigurations(C18563q.m89965h(listM89969c), cVar, handler);
                }
            }
        } catch (CameraAccessException e10) {
            throw C18277g.m88830e(e10);
        }
    }
}
