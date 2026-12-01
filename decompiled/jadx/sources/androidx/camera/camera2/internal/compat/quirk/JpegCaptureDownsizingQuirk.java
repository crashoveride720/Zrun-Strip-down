package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p615s.C18268b0;

/* JADX INFO: loaded from: classes.dex */
public class JpegCaptureDownsizingQuirk implements SoftwareJpegEncodingPreferredQuirk {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f2825a = new HashSet(Arrays.asList("redmi note 8 pro"));

    /* JADX INFO: renamed from: c */
    public static boolean m2953c(C18268b0 c18268b0) {
        return f2825a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) c18268b0.m88811a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
