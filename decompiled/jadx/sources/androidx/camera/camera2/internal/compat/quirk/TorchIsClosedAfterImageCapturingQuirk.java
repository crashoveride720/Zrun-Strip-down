package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class TorchIsClosedAfterImageCapturingQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f2832a = Arrays.asList("mi a1", "mi a2", "mi a2 lite", "redmi 4x", "redmi 5a", "redmi note 5", "redmi note 5 pro", "redmi 6 pro");

    /* JADX INFO: renamed from: c */
    public static boolean m2985c() {
        return f2832a.contains(Build.MODEL.toLowerCase(Locale.US));
    }
}
