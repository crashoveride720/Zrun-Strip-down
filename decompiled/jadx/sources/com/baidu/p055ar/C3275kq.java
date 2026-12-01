package com.baidu.p055ar;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.efs.sdk.base.core.util.NetworkUtil;

/* JADX INFO: renamed from: com.baidu.ar.kq */
/* JADX INFO: loaded from: classes.dex */
public final class C3275kq {
    /* JADX INFO: renamed from: p */
    public static boolean m14510p(Context context) {
        NetworkInfo networkInfoM14512r = m14512r(context);
        return networkInfoM14512r != null && networkInfoM14512r.isAvailable();
    }

    /* JADX INFO: renamed from: q */
    public static boolean m14511q(Context context) {
        NetworkInfo networkInfoM14512r = m14512r(context);
        return networkInfoM14512r != null && networkInfoM14512r.isAvailable() && networkInfoM14512r.getType() == 1;
    }

    /* JADX INFO: renamed from: r */
    private static NetworkInfo m14512r(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    /* JADX INFO: renamed from: s */
    public static boolean m14513s(Context context) {
        NetworkInfo networkInfoM14512r = m14512r(context);
        return networkInfoM14512r != null && networkInfoM14512r.isAvailable() && networkInfoM14512r.getType() == 0;
    }

    /* JADX INFO: renamed from: t */
    public static int m14514t(Context context) {
        NetworkInfo networkInfoM14512r = m14512r(context);
        if (networkInfoM14512r != null && networkInfoM14512r.isAvailable() && networkInfoM14512r.getType() == 0) {
            String subtypeName = networkInfoM14512r.getSubtypeName();
            switch (networkInfoM14512r.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return 2;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return 3;
                case 13:
                    return 4;
                default:
                    if (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) {
                        return 3;
                    }
                    break;
            }
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: u */
    public static String m14515u(Context context) {
        if (!m14510p(context) || context == null) {
            return "not_Reachable";
        }
        if (m14511q(context)) {
            return NetworkUtil.NETWORK_TYPE_WIFI;
        }
        int iM14514t = m14514t(context);
        if (iM14514t == 2) {
            return "2G";
        }
        if (iM14514t == 3) {
            return "3G";
        }
        return iM14514t == 4 ? "4G" : "other_network";
    }
}
