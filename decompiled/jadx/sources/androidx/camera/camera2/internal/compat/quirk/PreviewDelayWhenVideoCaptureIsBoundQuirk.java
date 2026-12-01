package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class PreviewDelayWhenVideoCaptureIsBoundQuirk implements CaptureIntentPreviewQuirk, InterfaceC1356d2 {
    /* JADX INFO: renamed from: c */
    public static boolean m2961c() {
        return "Huawei".equalsIgnoreCase(Build.MANUFACTURER);
    }
}
