package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final class m30 {
    /* JADX INFO: renamed from: a */
    public static void m52604a(Context context) {
        m52610g(context, "init_without_write");
    }

    /* JADX INFO: renamed from: b */
    public static void m52605b(Context context) {
        m52610g(context, "crash_without_write");
    }

    /* JADX INFO: renamed from: c */
    public static int m52606c(Context context) {
        return m52609f(context, "init_without_write");
    }

    /* JADX INFO: renamed from: d */
    public static int m52607d(Context context) {
        return m52609f(context, "crash_without_write");
    }

    /* JADX INFO: renamed from: e */
    public static void m52608e(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putInt("init_without_write", 0).putInt("crash_without_write", 0).commit();
    }

    /* JADX INFO: renamed from: f */
    public static int m52609f(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        if (sharedPreferences == null) {
            return 0;
        }
        try {
            return sharedPreferences.getInt(str, 0);
        } catch (ClassCastException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m52610g(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putInt(str, m52609f(context, str) + 1).commit();
    }
}
