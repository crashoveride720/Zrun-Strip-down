package com.baidu.navisdk.util.common;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.n */
/* JADX INFO: loaded from: classes3.dex */
public class C7278n {
    /* JADX INFO: renamed from: a */
    public static boolean m38179a(Activity activity, int i10) {
        try {
            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
            intent.setData(Uri.parse("package:" + activity.getPackageName()));
            activity.startActivityForResult(intent, i10);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38182b(Context context, int i10) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            Settings.System.putInt(contentResolver, "screen_brightness_mode", i10);
            contentResolver.notifyChange(Settings.System.getUriFor("screen_brightness_mode"), null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m38183c(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return Settings.System.canWrite(context);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m38181b(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness_mode");
        } catch (Exception e10) {
            e10.printStackTrace();
            return 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m38178a(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness");
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38180a(Context context, int i10) {
        try {
            Settings.System.putInt(context.getContentResolver(), "screen_brightness", i10);
            context.getContentResolver().notifyChange(Settings.System.getUriFor("screen_brightness"), null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
