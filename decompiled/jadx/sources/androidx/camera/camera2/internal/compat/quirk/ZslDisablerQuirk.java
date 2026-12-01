package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class ZslDisablerQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f2833a = Arrays.asList("SM-F936", "SM-S901U", "SM-S908U", "SM-S908U1");

    /* JADX INFO: renamed from: b */
    public static final List<String> f2834b = Arrays.asList("MI 8");

    /* JADX INFO: renamed from: c */
    public static boolean m2993c(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m2994d() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && m2993c(f2833a);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2995e() {
        return "xiaomi".equalsIgnoreCase(Build.BRAND) && m2993c(f2834b);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m2996f() {
        return m2994d() || m2995e();
    }
}
