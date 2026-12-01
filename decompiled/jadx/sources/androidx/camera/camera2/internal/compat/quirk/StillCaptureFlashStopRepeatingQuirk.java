package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Locale;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class StillCaptureFlashStopRepeatingQuirk implements InterfaceC1356d2 {
    /* JADX INFO: renamed from: c */
    public static boolean m2975c() {
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return "SAMSUNG".equals(str.toUpperCase(locale)) && Build.MODEL.toUpperCase(locale).startsWith("SM-A716");
    }
}
