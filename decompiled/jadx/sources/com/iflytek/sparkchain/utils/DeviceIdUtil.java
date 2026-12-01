package com.iflytek.sparkchain.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.iflytek.sparkchain.core.Auth;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceIdUtil {
    /* JADX INFO: renamed from: fa */
    public static String m61774fa() {
        return "";
    }

    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: fb */
    public static String m61775fb() {
        try {
            return Settings.Secure.getString(getContext().getContentResolver(), "android_id");
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: fc */
    public static String m61776fc() {
        return "";
    }

    /* JADX INFO: renamed from: fd */
    public static String m61777fd() {
        return "";
    }

    /* JADX INFO: renamed from: fe */
    public static String m61778fe() {
        return "";
    }

    /* JADX INFO: renamed from: ff */
    public static boolean m61779ff() {
        return false;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    /* JADX INFO: renamed from: fg */
    public static String m61780fg() {
        return "";
    }

    /* JADX INFO: renamed from: fh */
    public static String m61781fh() {
        return "";
    }

    public static Context getContext() {
        return Auth.m61735c().m61736a();
    }

    public static int getSDKVersion() {
        return Build.VERSION.SDK_INT;
    }
}
