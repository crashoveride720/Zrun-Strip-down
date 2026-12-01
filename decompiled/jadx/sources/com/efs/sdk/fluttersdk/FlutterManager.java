package com.efs.sdk.fluttersdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class FlutterManager {
    public static final String TAG = "FlutterManager";

    /* JADX INFO: renamed from: a */
    private static EfsReporter f40267a = null;

    /* JADX INFO: renamed from: b */
    private static FlutterConfigManager f40268b = null;

    /* JADX INFO: renamed from: c */
    private static Context f40269c = null;
    public static boolean isDebug = true;

    public static Map<String, Object> getCloudConfig() {
        FlutterConfigManager flutterConfigManager = f40268b;
        if (flutterConfigManager != null) {
            return flutterConfigManager.getCloudConfig();
        }
        return null;
    }

    public static FlutterConfigManager getFlutterConfigManager() {
        return f40268b;
    }

    public static long getLongValue(String str) {
        Context context = f40269c;
        if (context == null) {
            Log.m44025e(TAG, "Flutter Manager not init!");
            return 0L;
        }
        try {
            return context.getSharedPreferences("efs_flutter_bridge", 0).getLong(str, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static Map<String, Object> getNativeParams() {
        FlutterConfigManager flutterConfigManager = f40268b;
        if (flutterConfigManager != null) {
            return flutterConfigManager.getNativeParams();
        }
        return null;
    }

    public static EfsReporter getReporter() {
        return f40267a;
    }

    public static void init(Context context, EfsReporter efsReporter) {
        if (context == null || efsReporter == null) {
            Log.m44025e(TAG, "init Flutter manager error! parameter is null!");
            return;
        }
        f40269c = context;
        f40267a = efsReporter;
        f40268b = new FlutterConfigManager(context, efsReporter);
    }

    public static boolean putLongValue(String str, long j10) {
        Context context = f40269c;
        if (context == null) {
            Log.m44025e(TAG, "Flutter Manager not init!");
            return false;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("efs_flutter_bridge", 0).edit();
            editorEdit.putLong(str, j10);
            editorEdit.apply();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
