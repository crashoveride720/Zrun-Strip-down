package p590r;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import p615s.C18268b0;

/* JADX INFO: renamed from: r.z4 */
/* JADX INFO: loaded from: classes.dex */
public final class C17961z4 {
    /* JADX INFO: renamed from: a */
    public static boolean m87569a(C18268b0 c18268b0) {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 33 && (iArr = (int[]) c18268b0.m88811a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) != null && iArr.length != 0) {
            for (int i10 : iArr) {
                if (i10 == 2) {
                    return true;
                }
            }
        }
        return false;
    }
}
