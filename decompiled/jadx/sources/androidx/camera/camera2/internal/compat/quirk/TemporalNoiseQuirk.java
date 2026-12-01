package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import p615s.C18268b0;

/* JADX INFO: loaded from: classes.dex */
public class TemporalNoiseQuirk implements CaptureIntentPreviewQuirk {
    /* JADX INFO: renamed from: c */
    public static boolean m2976c() {
        return "Pixel 8".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2977d(C18268b0 c18268b0) {
        return m2976c() && ((Integer) c18268b0.m88811a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
