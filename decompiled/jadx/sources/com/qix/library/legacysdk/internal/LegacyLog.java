package com.qix.library.legacysdk.internal;

import android.util.Log;
import com.qix.library.legacysdk.LegacySdk;

/* JADX INFO: loaded from: classes3.dex */
public final class LegacyLog {
    private static final String TAG = "LegacySdk";

    private LegacyLog() {
    }

    /* JADX INFO: renamed from: d */
    public static void m63734d(String str) {
        if (LegacySdk.config().logEnabled) {
            Log.d(TAG, str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m63735e(String str, Throwable th2) {
        if (LegacySdk.config().logEnabled) {
            Log.e(TAG, str, th2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m63736w(String str) {
        if (LegacySdk.config().logEnabled) {
            Log.w(TAG, str);
        }
    }
}
