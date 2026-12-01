package p590r;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import p615s.C18277g;
import p615s.C18294o0;
import p742y.C20295f1;

/* JADX INFO: renamed from: r.o2 */
/* JADX INFO: loaded from: classes.dex */
public final class C17893o2 {
    /* JADX INFO: renamed from: a */
    public static boolean m87409a(C18294o0 c18294o0, String str) throws C20295f1 {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) c18294o0.m88859c(str).m88811a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (C18277g e10) {
            throw new C20295f1(C17911r2.m87426a(e10));
        }
    }
}
