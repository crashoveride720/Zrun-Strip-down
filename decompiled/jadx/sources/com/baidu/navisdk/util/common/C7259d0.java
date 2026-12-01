package com.baidu.navisdk.util.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.baidu.navisdk.framework.C4666b;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.d0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7259d0 {

    /* JADX INFO: renamed from: a */
    public static volatile int f34689a = 0;

    /* JADX INFO: renamed from: b */
    public static volatile int f34690b = -1;

    /* JADX INFO: renamed from: a */
    public static boolean m38033a(Context context) {
        int iM21093x = C4666b.m21093x();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NetworkUtilsV2", "isConnectNetwork --> mapLongLinkConnectType = " + iM21093x);
            LogUtil.m37974e("NetworkUtilsV2", "isConnectNetwork --> sConnectType = " + f34690b);
        }
        if (iM21093x == -1) {
            if (f34690b == 2) {
                return true;
            }
            return m38034b(context);
        }
        if (iM21093x == 2 || f34690b == 2) {
            return true;
        }
        return m38034b(context);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38034b(Context context) {
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("NetworkUtilsV2", "ConnectivityManager is null!");
                    LogUtil.m37974e("NetworkUtilsV2", "isNetworkAvailable --> isConnected = false");
                }
                return false;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                boolean zIsConnected = activeNetworkInfo.isConnected();
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("NetworkUtilsV2", "isNetworkAvailable --> activeInfo = " + activeNetworkInfo);
                    LogUtil.m37974e("NetworkUtilsV2", "isNetworkAvailable --> isConnected = " + zIsConnected);
                }
                return zIsConnected;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("NetworkUtilsV2", "No Connected!");
                LogUtil.m37974e("NetworkUtilsV2", "isNetworkAvailable --> isConnected = false");
            }
            return false;
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("NetworkUtilsV2", "isNetworkAvailable --> e = " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m38035c(Context context) {
        NetworkInfo activeNetworkInfo;
        return (context == null || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1) ? false : true;
    }
}
