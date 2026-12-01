package com.blankj.utilcode.util;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.blankj.utilcode.util.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C8193e {

    /* JADX INFO: renamed from: a */
    public static final Set<C8196h.b<Object>> f39681a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: com.blankj.utilcode.util.e$a */
    public enum a {
        NETWORK_ETHERNET,
        NETWORK_WIFI,
        NETWORK_5G,
        NETWORK_4G,
        NETWORK_3G,
        NETWORK_2G,
        NETWORK_UNKNOWN,
        NETWORK_NO
    }

    /* JADX INFO: renamed from: a */
    public static NetworkInfo m43451a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) C8196h.m43469a().getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    /* JADX INFO: renamed from: b */
    public static a m43452b() {
        if (m43454d()) {
            return a.NETWORK_ETHERNET;
        }
        NetworkInfo networkInfoM43451a = m43451a();
        if (networkInfoM43451a == null || !networkInfoM43451a.isAvailable()) {
            return a.NETWORK_NO;
        }
        if (networkInfoM43451a.getType() == 1) {
            return a.NETWORK_WIFI;
        }
        if (networkInfoM43451a.getType() != 0) {
            return a.NETWORK_UNKNOWN;
        }
        switch (networkInfoM43451a.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return a.NETWORK_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return a.NETWORK_3G;
            case 13:
            case 18:
                return a.NETWORK_4G;
            case 19:
            default:
                String subtypeName = networkInfoM43451a.getSubtypeName();
                return (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) ? a.NETWORK_3G : a.NETWORK_UNKNOWN;
            case 20:
                return a.NETWORK_5G;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m43453c() {
        NetworkInfo networkInfoM43451a = m43451a();
        return networkInfoM43451a != null && networkInfoM43451a.isConnected();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m43454d() {
        NetworkInfo networkInfo;
        NetworkInfo.State state;
        ConnectivityManager connectivityManager = (ConnectivityManager) C8196h.m43469a().getSystemService("connectivity");
        if (connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(9)) == null || (state = networkInfo.getState()) == null) {
            return false;
        }
        return state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING;
    }
}
