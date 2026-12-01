package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import com.efs.sdk.base.core.util.NetworkUtil;
import p022b0.C1412r0;
import p022b0.InterfaceC1356d2;
import p022b0.InterfaceC1420t0;

/* JADX INFO: loaded from: classes.dex */
public final class ImageCaptureRotationOptionQuirk implements InterfaceC1356d2 {
    /* JADX INFO: renamed from: c */
    public static boolean m3119c() {
        String str = Build.FINGERPRINT;
        if (str.startsWith("generic") || str.startsWith(NetworkUtil.NETWORK_CLASS_UNKNOWN)) {
            return true;
        }
        String str2 = Build.MODEL;
        if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("Cuttlefish") || str2.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
            return true;
        }
        return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || Build.PRODUCT.equals("google_sdk") || Build.HARDWARE.contains("ranchu");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3120d() {
        m3119c();
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3121e() {
        return "HONOR".equalsIgnoreCase(Build.BRAND) && "STK-LX1".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3122f() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "SNE-LX1".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m3123h() {
        return m3122f() || m3121e() || m3120d();
    }

    /* JADX INFO: renamed from: g */
    public boolean m3124g(InterfaceC1420t0.a<?> aVar) {
        return aVar != C1412r0.f6487i;
    }
}
