package com.umeng.commonsdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.HashMap;

/* JADX INFO: renamed from: com.umeng.commonsdk.utils.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11994b {

    /* JADX INFO: renamed from: a */
    private static HashMap<String, PackageInfo> f68454a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private static Object f68455b = new Object();

    /* JADX INFO: renamed from: com.umeng.commonsdk.utils.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11994b f68456a = new C11994b();

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public PackageInfo m65919a(Context context, String str, int i10) {
        PackageInfo packageInfo;
        synchronized (f68455b) {
            try {
                if (f68454a.containsKey(str)) {
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> pkg： " + str + ", pkgInfo缓存命中，直接返回");
                    packageInfo = f68454a.get(str);
                } else {
                    try {
                        packageInfo = context.getPackageManager().getPackageInfo(str, i10);
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> pkg： " + str + ", 获取pkgInfo并缓存");
                        f68454a.put(str, packageInfo);
                    } catch (PackageManager.NameNotFoundException unused) {
                        f68454a.put(str, null);
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> pkg: " + str + "，目标包未安装。");
                        packageInfo = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return packageInfo;
    }

    private C11994b() {
    }

    /* JADX INFO: renamed from: a */
    public static C11994b m65918a() {
        return a.f68456a;
    }
}
