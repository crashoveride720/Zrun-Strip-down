package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class RepeatingStreamConstraintForVideoRecordingQuirk implements InterfaceC1356d2 {
    /* JADX INFO: renamed from: c */
    public static boolean m2971c() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2972d() {
        return m2971c();
    }
}
