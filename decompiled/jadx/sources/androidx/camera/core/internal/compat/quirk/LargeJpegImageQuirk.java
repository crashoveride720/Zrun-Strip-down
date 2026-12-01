package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public final class LargeJpegImageQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f2916a = new HashSet(Arrays.asList("SM-A520F", "SM-A520L", "SM-A520K", "SM-A520S", "SM-A520X", "SM-A520W", "SM-A525F", "SM-A525M", "SM-A705F", "SM-A705FN", "SM-A705GM", "SM-A705MN", "SM-A7050", "SM-A705W", "SM-A705YN", "SM-A705U", "SM-A715F", "SM-A715F/DS", "SM-A715F/DSM", "SM-A715F/DSN", "SM-A715W", "SM-A715X", "SM-A725F", "SM-A725M", "SM-M515F", "SM-M515F/DSN", "SM-G930T", "SM-G930V", "SM-S901B", "SM-S901B/DS", "SM-S906B"));

    /* JADX INFO: renamed from: b */
    public static final Set<String> f2917b = new HashSet(Arrays.asList("V2244A", "V2045", "V2046"));

    /* JADX INFO: renamed from: c */
    public static boolean m3130c() {
        return "Samsung".equalsIgnoreCase(Build.BRAND);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m3131d() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f2916a.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3132e() {
        return "Vivo".equalsIgnoreCase(Build.BRAND) && f2917b.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3133f() {
        return m3130c() || m3132e();
    }

    /* JADX INFO: renamed from: g */
    public boolean m3134g(byte[] bArr) {
        return m3131d() || m3132e() || bArr.length > 10000000;
    }
}
