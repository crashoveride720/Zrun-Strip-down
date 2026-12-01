package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class ExtensionDisabledQuirk implements InterfaceC1356d2 {
    /* JADX INFO: renamed from: c */
    public static boolean m3140c() {
        return "motorola".equalsIgnoreCase(Build.BRAND);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3141d() {
        return "google".equalsIgnoreCase(Build.BRAND) && "redfin".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3142e() {
        return "realme".equalsIgnoreCase(Build.BRAND);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3143f() {
        return m3141d() || m3140c() || m3142e();
    }
}
