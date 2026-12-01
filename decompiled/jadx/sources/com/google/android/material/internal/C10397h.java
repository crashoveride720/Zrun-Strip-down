package com.google.android.material.internal;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.material.internal.h */
/* JADX INFO: loaded from: classes4.dex */
public class C10397h {
    /* JADX INFO: renamed from: a */
    public static String m60668a() {
        String str = Build.MANUFACTURER;
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    /* JADX INFO: renamed from: b */
    public static boolean m60669b() {
        return m60670c() || m60672e();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m60670c() {
        return m60668a().equals("lge");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m60671d() {
        return m60668a().equals("meizu");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m60672e() {
        return m60668a().equals("samsung");
    }
}
