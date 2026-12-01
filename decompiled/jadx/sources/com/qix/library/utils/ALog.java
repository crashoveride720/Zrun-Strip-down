package com.qix.library.utils;

import android.util.Log;
import p726xa.C20107a;

/* JADX INFO: loaded from: classes3.dex */
public class ALog {
    private static boolean localityLog = false;

    /* JADX INFO: renamed from: d */
    public static void m63850d(String str, String str2) {
        if (!localityLog) {
            Log.d(str, str2);
            return;
        }
        C20107a.m95325b(str + ", " + str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m63851e(String str, String str2) {
        if (!localityLog) {
            Log.e(str, str2);
            return;
        }
        C20107a.m95326c(str + ", " + str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m63852i(String str, String str2) {
        if (!localityLog) {
            Log.i(str, str2);
            return;
        }
        C20107a.m95327d(str + ", " + str2);
    }

    /* JADX INFO: renamed from: v */
    public static void m63853v(String str, String str2) {
        if (!localityLog) {
            Log.v(str, str2);
            return;
        }
        C20107a.m95328e(str + ", " + str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m63854w(String str, String str2) {
        if (!localityLog) {
            Log.w(str, str2);
            return;
        }
        C20107a.m95329f(str + ", " + str2);
    }
}
