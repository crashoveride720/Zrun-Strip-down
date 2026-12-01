package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import p022b0.InterfaceC1356d2;
import p615s.C18268b0;

/* JADX INFO: loaded from: classes.dex */
public class LegacyCameraSurfaceCleanupQuirk implements InterfaceC1356d2 {
    /* JADX INFO: renamed from: c */
    public static boolean m2956c(C18268b0 c18268b0) {
        Integer num = (Integer) c18268b0.m88811a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2957d(C18268b0 c18268b0) {
        return Build.VERSION.SDK_INT < 29 && m2956c(c18268b0);
    }
}
