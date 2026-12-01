package com.blankj.utilcode.util;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: renamed from: com.blankj.utilcode.util.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8190b {
    /* JADX INFO: renamed from: a */
    public static String m43366a() {
        return m43367b(C8196h.m43469a().getPackageName());
    }

    /* JADX INFO: renamed from: b */
    public static String m43367b(String str) {
        if (C8198j.m43536z(str)) {
            return "";
        }
        try {
            PackageManager packageManager = C8196h.m43469a().getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            return packageInfo == null ? "" : packageInfo.applicationInfo.loadLabel(packageManager).toString();
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m43368c() {
        return m43369d(C8196h.m43469a().getPackageName());
    }

    /* JADX INFO: renamed from: d */
    public static int m43369d(String str) {
        if (C8198j.m43536z(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = C8196h.m43469a().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return -1;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m43370e() {
        return m43371f(C8196h.m43469a().getPackageName());
    }

    /* JADX INFO: renamed from: f */
    public static String m43371f(String str) {
        if (C8198j.m43536z(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = C8196h.m43469a().getPackageManager().getPackageInfo(str, 0);
            return packageInfo == null ? "" : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return "";
        }
    }
}
