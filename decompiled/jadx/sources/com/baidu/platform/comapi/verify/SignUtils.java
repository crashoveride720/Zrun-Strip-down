package com.baidu.platform.comapi.verify;

import android.content.Context;
import android.content.pm.Signature;
import android.os.Build;
import com.jieli.component.utils.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class SignUtils {

    /* JADX INFO: renamed from: a */
    private static int f37274a = 621133959;

    /* JADX INFO: renamed from: a */
    private static int m40997a(Context context) {
        Signature[] apkContentsSigners;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                apkContentsSigners = context.getPackageManager().getPackageInfo(Constants.PACKAGE_NAME_MAP_BAIDU, 134217728).signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(Constants.PACKAGE_NAME_MAP_BAIDU, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(Constants.PACKAGE_NAME_MAP_BAIDU, 134217728).signingInfo.getSigningCertificateHistory();
            } else {
                apkContentsSigners = context.getPackageManager().getPackageInfo(Constants.PACKAGE_NAME_MAP_BAIDU, 64).signatures;
            }
            return apkContentsSigners[0].hashCode();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m40998b(Context context) {
        return m40997a(context) == f37274a;
    }

    public static boolean verifySign(Context context) {
        return m40998b(context);
    }
}
