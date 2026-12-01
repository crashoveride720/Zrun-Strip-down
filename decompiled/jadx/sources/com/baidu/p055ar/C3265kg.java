package com.baidu.p055ar;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;

/* JADX INFO: renamed from: com.baidu.ar.kg */
/* JADX INFO: loaded from: classes.dex */
public class C3265kg {

    /* JADX INFO: renamed from: Dg */
    private static String f15555Dg = "pro";

    /* JADX INFO: renamed from: Dh */
    private static String f15556Dh = "101";

    public static int getVersionCode() {
        return 6100;
    }

    public static String getVersionName() {
        return "6.1.0";
    }

    /* JADX INFO: renamed from: n */
    public static String m14468n(Context context) {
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
                        C3264kf.m14461cj("appId = ".concat(sb2.toString()));
                    }
                }
            } catch (PackageManager.NameNotFoundException e10) {
                e10.printStackTrace();
            }
            return sb2.toString();
        } catch (NullPointerException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
