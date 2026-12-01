package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class Preview3AThreadCrashQuirk implements InterfaceC1356d2 {
    /* JADX INFO: renamed from: c */
    public static boolean m2960c() {
        return "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE);
    }
}
