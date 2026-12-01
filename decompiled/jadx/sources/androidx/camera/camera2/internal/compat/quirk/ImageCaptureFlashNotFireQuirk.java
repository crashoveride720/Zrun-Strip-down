package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p615s.C18268b0;

/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureFlashNotFireQuirk implements UseTorchAsFlashQuirk {

    /* JADX INFO: renamed from: a */
    public static final List<String> f2817a = Arrays.asList("itel w6004");

    /* JADX INFO: renamed from: b */
    public static final List<String> f2818b = Arrays.asList("sm-j700f", "sm-j710f");

    /* JADX INFO: renamed from: c */
    public static boolean m2934c(C18268b0 c18268b0) {
        List<String> list = f2818b;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        return (list.contains(str.toLowerCase(locale)) && ((Integer) c18268b0.m88811a(CameraCharacteristics.LENS_FACING)).intValue() == 0) || f2817a.contains(str.toLowerCase(locale));
    }
}
