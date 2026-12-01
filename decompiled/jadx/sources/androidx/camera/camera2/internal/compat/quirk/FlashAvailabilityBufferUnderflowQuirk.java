package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class FlashAvailabilityBufferUnderflowQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final Set<Pair<String, String>> f2813a = new HashSet();

    static {
        m2918c("sprd", "lemp");
        m2918c("sprd", "DM20C");
    }

    /* JADX INFO: renamed from: c */
    public static void m2918c(String str, String str2) {
        Set<Pair<String, String>> set = f2813a;
        Locale locale = Locale.US;
        set.add(new Pair<>(str.toLowerCase(locale), str2.toLowerCase(locale)));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2919d() {
        Set<Pair<String, String>> set = f2813a;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return set.contains(new Pair(str.toLowerCase(locale), Build.MODEL.toLowerCase(locale)));
    }
}
