package p615s;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: renamed from: s.z */
/* JADX INFO: loaded from: classes.dex */
public class C18312z implements C18268b0.a {

    /* JADX INFO: renamed from: a */
    public final CameraCharacteristics f93517a;

    public C18312z(CameraCharacteristics cameraCharacteristics) {
        this.f93517a = cameraCharacteristics;
    }

    @Override // p615s.C18268b0.a
    /* JADX INFO: renamed from: a */
    public <T> T mo88815a(CameraCharacteristics.Key<T> key) {
        return (T) this.f93517a.get(key);
    }
}
