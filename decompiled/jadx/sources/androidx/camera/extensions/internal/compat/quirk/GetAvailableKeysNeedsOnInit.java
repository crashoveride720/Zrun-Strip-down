package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class GetAvailableKeysNeedsOnInit implements InterfaceC1356d2 {
    /* JADX INFO: renamed from: c */
    public static boolean m3144c() {
        return Build.BRAND.equalsIgnoreCase("SAMSUNG");
    }
}
