package com.baidu.platform.comapi.walknavi.p186g.p187i.p195k;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.k.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7741b {
    /* JADX INFO: renamed from: a */
    public static String m41418a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            StringBuilder sb2 = new StringBuilder(context.getApplicationContext().getPackageName());
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getApplicationContext().getPackageName(), 0);
                if (packageInfo != null) {
                    String str = packageInfo.versionName;
                    if (!TextUtils.isEmpty(str)) {
                        sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
                        sb2.append(str);
                        C7740a.m41416a("appId = ".concat(sb2.toString()));
                    }
                }
            } catch (Exception unused) {
            }
            return sb2.toString();
        } catch (NullPointerException unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m41419b() {
        return "5.5.0";
    }

    /* JADX INFO: renamed from: a */
    public static int m41417a() {
        return 181;
    }
}
