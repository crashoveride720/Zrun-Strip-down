package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class CrashWhenTakingPhotoWithAutoFlashAEModeQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f2806a = Arrays.asList("SM-A3000", "SM-A3009", "SM-A300F", "SM-A300FU", "SM-A300G", "SM-A300H", "SM-A300M", "SM-A300X", "SM-A300XU", "SM-A300XZ", "SM-A300Y", "SM-A300YZ", "SM-J510FN", "5059X");

    /* JADX INFO: renamed from: c */
    public static boolean m2888c() {
        return f2806a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
