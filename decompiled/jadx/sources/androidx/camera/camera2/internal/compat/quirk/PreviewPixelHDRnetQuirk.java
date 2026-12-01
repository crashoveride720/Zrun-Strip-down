package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class PreviewPixelHDRnetQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f2828a = Arrays.asList("sunfish", "bramble", "redfin", "barbet");

    /* JADX INFO: renamed from: c */
    public static boolean m2963c() {
        return "Google".equals(Build.MANUFACTURER) && f2828a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
