package p615s;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import java.util.Set;

/* JADX INFO: renamed from: s.r0 */
/* JADX INFO: loaded from: classes.dex */
public class C18300r0 extends C18298q0 {
    public C18300r0(Context context) {
        super(context);
    }

    @Override // p615s.C18302s0, p615s.C18294o0.b
    /* JADX INFO: renamed from: c */
    public Set<Set<String>> mo88872c() throws C18277g {
        try {
            return this.f93498a.getConcurrentCameraIds();
        } catch (CameraAccessException e10) {
            throw C18277g.m88830e(e10);
        }
    }
}
