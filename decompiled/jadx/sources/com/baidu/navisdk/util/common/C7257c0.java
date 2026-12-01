package com.baidu.navisdk.util.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.c0 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class C7257c0 {

    /* JADX INFO: renamed from: a */
    public static int f34677a = -1;

    /* JADX INFO: renamed from: b */
    public static int f34678b = -1;

    /* JADX INFO: renamed from: a */
    public static int m38012a(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return -100;
        }
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("getActiveNetworkSubtype", e10);
            }
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null) {
            return -100;
        }
        if (activeNetworkInfo.getType() == 1) {
            return 88;
        }
        return activeNetworkInfo.getSubtype();
    }

    /* JADX INFO: renamed from: b */
    public static String m38014b(Context context) {
        NetworkInfo activeNetworkInfo;
        int subtype = 1;
        if (context == null) {
            return Integer.toString(1);
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Exception unused) {
        }
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getType() == 1 ? 2 : activeNetworkInfo.getSubtype() + 1000;
        }
        return Integer.toString(subtype);
    }

    /* JADX INFO: renamed from: c */
    public static int m38016c(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager.getActiveNetworkInfo() == null) {
                return 0;
            }
            int type = connectivityManager.getActiveNetworkInfo().getType();
            if (type != 0) {
                return type != 1 ? 1 : 2;
            }
            return 3;
        } catch (Exception unused) {
            return 1;
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static boolean m38017d(Context context) {
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                LogUtil.m37974e("NetworkUtils", "ConnectivityManager is null");
                return false;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            LogUtil.m37974e("NetworkUtils", "No Connected！");
            return false;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m38018e(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1);
            return networkInfo != null && networkInfo.isConnected();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38015b(Context context, int i10) {
        NetworkInfo.State state;
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                LogUtil.m37974e("NetworkUtils", "ConnectivityManager is null");
                return false;
            }
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(i10);
            return networkInfo != null && ((state = networkInfo.getState()) == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static NetworkInfo m38013a(Context context, int i10) {
        if (context == null) {
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (i10 == 2) {
            return connectivityManager.getNetworkInfo(1);
        }
        if (i10 != 3) {
            return null;
        }
        return connectivityManager.getNetworkInfo(0);
    }
}
