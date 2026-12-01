package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p022b0.InterfaceC1356d2;
import p615s.C18268b0;

/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureFailWithAutoFlashQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f2815a = Arrays.asList("sm-j700f", "sm-j710f");

    /* JADX INFO: renamed from: c */
    public static boolean m2922c(C18268b0 c18268b0) {
        return f2815a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) c18268b0.m88811a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
