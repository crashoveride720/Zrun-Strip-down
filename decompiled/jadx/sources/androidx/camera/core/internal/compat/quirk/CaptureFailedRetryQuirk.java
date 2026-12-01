package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class CaptureFailedRetryQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final Set<Pair<String, String>> f2914a = new HashSet(Collections.singletonList(Pair.create("SAMSUNG", "SM-G981U1")));

    /* JADX INFO: renamed from: d */
    public static boolean m3117d() {
        String str = Build.BRAND;
        Locale locale = Locale.US;
        return f2914a.contains(Pair.create(str.toUpperCase(locale), Build.MODEL.toUpperCase(locale)));
    }

    /* JADX INFO: renamed from: c */
    public int m3118c() {
        return 1;
    }
}
