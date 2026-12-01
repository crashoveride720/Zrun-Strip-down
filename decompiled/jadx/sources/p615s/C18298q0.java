package p615s;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: s.q0 */
/* JADX INFO: loaded from: classes.dex */
public class C18298q0 extends C18296p0 {
    public C18298q0(Context context) {
        super(context);
    }

    @Override // p615s.C18296p0, p615s.C18302s0, p615s.C18294o0.b
    /* JADX INFO: renamed from: b */
    public CameraCharacteristics mo88871b(String str) throws C18277g {
        try {
            return this.f93498a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw C18277g.m88830e(e10);
        }
    }

    @Override // p615s.C18296p0, p615s.C18302s0, p615s.C18294o0.b
    /* JADX INFO: renamed from: d */
    public void mo88873d(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C18277g {
        try {
            this.f93498a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw C18277g.m88830e(e10);
        }
    }
}
