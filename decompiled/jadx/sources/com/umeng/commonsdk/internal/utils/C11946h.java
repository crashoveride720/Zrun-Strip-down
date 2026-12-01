package com.umeng.commonsdk.internal.utils;

import android.os.Build;
import java.io.File;

/* JADX INFO: renamed from: com.umeng.commonsdk.internal.utils.h */
/* JADX INFO: loaded from: classes3.dex */
public class C11946h {
    /* JADX INFO: renamed from: a */
    public static boolean m65481a() {
        return m65482b() || m65483c() || m65484d() || m65485e();
    }

    /* JADX INFO: renamed from: b */
    private static boolean m65482b() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* JADX INFO: renamed from: c */
    private static boolean m65483c() {
        try {
            if (new File("/system/app/Superuser.apk").exists()) {
                return true;
            }
        } catch (Exception unused) {
        }
        try {
            return new File("/system/app/Kinguser.apk").exists();
        } catch (Exception unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m65484d() {
        return new C11943e().m65478a(C11943e.a.check_su_binary) != null;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m65485e() {
        String[] strArr = {"/bin", "/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/", "/su/bin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
        for (int i10 = 0; i10 < 12; i10++) {
            if (new File(strArr[i10] + "su").exists()) {
                return true;
            }
        }
        return false;
    }
}
