package com.baidu.platform.comapi.walknavi.p186g.p187i.p195k;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import com.efs.sdk.base.core.util.NetworkUtil;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.k.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C7746g {
    /* JADX INFO: renamed from: a */
    public static NetworkInfo m41430a(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m41431b(Context context) {
        try {
            if (m41432c(context)) {
                return true;
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m41432c(Context context) {
        ConnectivityManager connectivityManager;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && 1 == activeNetworkInfo.getType() && activeNetworkInfo.isConnected()) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m41433d(Context context) {
        int wifiState;
        if (context == null) {
            return false;
        }
        try {
            wifiState = ((WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getWifiState();
        } catch (Exception unused) {
            wifiState = -1;
        }
        return wifiState == 3;
    }
}
