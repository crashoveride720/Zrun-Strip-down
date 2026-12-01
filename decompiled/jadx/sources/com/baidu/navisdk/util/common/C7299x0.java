package com.baidu.navisdk.util.common;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.efs.sdk.base.core.util.NetworkUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.x0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7299x0 {
    /* JADX INFO: renamed from: a */
    public static int m38324a(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
        if (wifiManager != null) {
            try {
                return wifiManager.getWifiState();
            } catch (Throwable th2) {
                if (EnumC7268i.COMMON.m38117c()) {
                    EnumC7268i.COMMON.m38116c("WifiUtils", "getWifiState: " + th2.getMessage());
                }
                EnumC7268i enumC7268i = EnumC7268i.COMMON;
                if (enumC7268i.m38114b()) {
                    enumC7268i.m38108a("WifiUtils", th2);
                }
            }
        }
        return 4;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38325b(Context context) {
        int iM38324a = m38324a(context);
        return iM38324a == 3 || iM38324a == 2;
    }
}
