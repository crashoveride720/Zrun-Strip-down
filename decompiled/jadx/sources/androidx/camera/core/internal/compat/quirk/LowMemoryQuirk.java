package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class LowMemoryQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f2918a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    /* JADX INFO: renamed from: c */
    public static boolean m3135c() {
        return f2918a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
