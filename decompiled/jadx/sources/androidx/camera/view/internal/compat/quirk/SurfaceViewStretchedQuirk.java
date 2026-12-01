package androidx.camera.view.internal.compat.quirk;

import android.os.Build;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class SurfaceViewStretchedQuirk implements InterfaceC1356d2 {
    /* JADX INFO: renamed from: c */
    public static boolean m3255c() {
        return "LENOVO".equalsIgnoreCase(Build.MANUFACTURER) && "Q706F".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3256d() {
        return "OPPO".equalsIgnoreCase(Build.MANUFACTURER) && "OP4E75L1".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3257e() {
        if (!"SAMSUNG".equalsIgnoreCase(Build.MANUFACTURER)) {
            return false;
        }
        String str = Build.DEVICE;
        return "F2Q".equalsIgnoreCase(str) || "Q2Q".equalsIgnoreCase(str);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3258f() {
        if (Build.VERSION.SDK_INT < 33) {
            return m3257e() || m3256d() || m3255c();
        }
        return false;
    }
}
