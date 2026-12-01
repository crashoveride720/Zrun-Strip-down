package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p022b0.InterfaceC1356d2;
import p590r.C17932v;
import p615s.C18268b0;

/* JADX INFO: loaded from: classes.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: b */
    public static final List<String> f2830b = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");

    /* JADX INFO: renamed from: a */
    public final C18268b0 f2831a;

    public TorchFlashRequiredFor3aUpdateQuirk(C18268b0 c18268b0) {
        this.f2831a = c18268b0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2979c(C18268b0 c18268b0) {
        return m2980d() && m2982g(c18268b0);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m2980d() {
        Iterator<String> it = f2830b.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2981e(C18268b0 c18268b0) {
        return Build.VERSION.SDK_INT >= 28 && C17932v.m87490E(c18268b0, 5) == 5;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m2982g(C18268b0 c18268b0) {
        return ((Integer) c18268b0.m88811a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m2983h(C18268b0 c18268b0) {
        return m2979c(c18268b0);
    }

    /* JADX INFO: renamed from: f */
    public boolean m2984f() {
        return !m2981e(this.f2831a);
    }
}
