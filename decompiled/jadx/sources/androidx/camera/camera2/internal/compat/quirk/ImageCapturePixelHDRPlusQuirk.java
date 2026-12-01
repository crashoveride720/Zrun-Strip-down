package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class ImageCapturePixelHDRPlusQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f2819a = Arrays.asList("Pixel 2", "Pixel 2 XL", "Pixel 3", "Pixel 3 XL");

    /* JADX INFO: renamed from: c */
    public static boolean m2935c() {
        return f2819a.contains(Build.MODEL) && "Google".equals(Build.MANUFACTURER);
    }
}
