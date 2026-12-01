package p022b0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.LinkedHashSet;
import p742y.C20303h1;
import p742y.C20345u;

/* JADX INFO: renamed from: b0.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1404p0 {

    /* JADX INFO: renamed from: a */
    public static final C20345u f6466a = new C20345u.a().m95984b(2).m95983a();

    /* JADX INFO: renamed from: b0.p0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m7492a(Context context) {
            return context.getDeviceId();
        }
    }

    /* JADX INFO: renamed from: b0.p0$b */
    public static class b extends Exception {

        /* JADX INFO: renamed from: a */
        public int f6467a;

        public b(String str, int i10, Throwable th2) {
            super(str, th2);
            this.f6467a = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m7493a() {
            return this.f6467a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7491a(Context context, C1384k0 c1384k0, C20345u c20345u) throws b {
        Integer numM95981d;
        int i10 = 0;
        IllegalArgumentException illegalArgumentException = null;
        if (Build.VERSION.SDK_INT >= 34 && a.m7492a(context) != 0) {
            LinkedHashSet<InterfaceC1368g0> linkedHashSetM7379a = c1384k0.m7379a();
            if (linkedHashSetM7379a.isEmpty()) {
                throw new b("No cameras available", 0, null);
            }
            C20303h1.m95784a("CameraValidator", "Virtual device with ID: " + a.m7492a(context) + " has " + linkedHashSetM7379a.size() + " cameras. Skipping validation.");
            return;
        }
        if (c20345u != null) {
            try {
                numM95981d = c20345u.m95981d();
                if (numM95981d == null) {
                    C20303h1.m95795l("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e10) {
                C20303h1.m95787d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e10);
                return;
            }
        } else {
            numM95981d = null;
        }
        C20303h1.m95784a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numM95981d);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (c20345u == null || numM95981d.intValue() == 1)) {
                C20345u.f100323d.m95982e(c1384k0.m7379a());
                i10 = 1;
            }
        } catch (IllegalArgumentException e11) {
            illegalArgumentException = e11;
            C20303h1.m95796m("CameraValidator", "Camera LENS_FACING_BACK verification failed", illegalArgumentException);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (c20345u == null || numM95981d.intValue() == 0)) {
                C20345u.f100322c.m95982e(c1384k0.m7379a());
                i10++;
            }
        } catch (IllegalArgumentException e12) {
            illegalArgumentException = e12;
            C20303h1.m95796m("CameraValidator", "Camera LENS_FACING_FRONT verification failed", illegalArgumentException);
        }
        try {
            f6466a.m95982e(c1384k0.m7379a());
            C20303h1.m95784a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i10++;
        } catch (IllegalArgumentException unused) {
        }
        if (illegalArgumentException == null) {
            return;
        }
        C20303h1.m95786c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + c1384k0.m7379a());
        throw new b("Expected camera missing from device.", i10, illegalArgumentException);
    }
}
