package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class in2 {

    /* JADX INFO: renamed from: a */
    public static final boolean f49976a;

    static {
        ClassLoader classLoader;
        char[] cArr = rq2.f55749d;
        boolean z10 = true;
        if (!o54.m53739e("robolectric", Build.FINGERPRINT) && (((classLoader = rq2.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z10 = false;
        }
        f49976a = z10;
    }
}
