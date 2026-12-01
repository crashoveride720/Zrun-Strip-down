package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class Nexus4AndroidLTargetAspectRatioQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f2827a = Arrays.asList("NEXUS 4");

    /* JADX INFO: renamed from: d */
    public static boolean m2958d() {
        "GOOGLE".equalsIgnoreCase(Build.BRAND);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public int m2959c() {
        return 2;
    }
}
