package com.google.android.gms.internal.consent_sdk;

import android.os.Build;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.a2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9735a2 {
    /* JADX INFO: renamed from: a */
    public static boolean m58860a(boolean z10) {
        if (Build.VERSION.SDK_INT < 31) {
            return Build.DEVICE.startsWith("generic");
        }
        String str = Build.FINGERPRINT;
        return str.contains("generic") || str.contains("emulator") || Build.HARDWARE.contains("ranchu");
    }
}
