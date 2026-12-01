package p615s;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;
import p628t.C18563q;
import p630t1.C18595i;

/* JADX INFO: renamed from: s.j0 */
/* JADX INFO: loaded from: classes.dex */
public class C18284j0 extends C18282i0 {
    public C18284j0(CameraDevice cameraDevice) {
        super((CameraDevice) C18595i.m90007g(cameraDevice), null);
    }

    @Override // p615s.C18282i0, p615s.C18270c0.a
    /* JADX INFO: renamed from: a */
    public void mo88819a(C18563q c18563q) throws C18277g {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) c18563q.m89974j();
        C18595i.m90007g(sessionConfiguration);
        try {
            this.f93459a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e10) {
            throw C18277g.m88830e(e10);
        }
    }
}
