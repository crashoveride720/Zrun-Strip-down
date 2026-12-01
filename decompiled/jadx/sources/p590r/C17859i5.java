package p590r;

import android.hardware.camera2.CameraCharacteristics;
import p615s.C18268b0;

/* JADX INFO: renamed from: r.i5 */
/* JADX INFO: loaded from: classes.dex */
public final class C17859i5 {
    /* JADX INFO: renamed from: a */
    public static boolean m87303a(C18268b0 c18268b0, int i10) {
        int[] iArr = (int[]) c18268b0.m88811a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
        }
        return false;
    }
}
