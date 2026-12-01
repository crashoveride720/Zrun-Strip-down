package com.baidu.p055ar;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Locale;

/* JADX INFO: renamed from: com.baidu.ar.au */
/* JADX INFO: loaded from: classes.dex */
public class C2958au {

    /* JADX INFO: renamed from: com.baidu.ar.au$a */
    public enum a {
        WIFI,
        CMNET,
        CMWAP,
        NONE
    }

    /* JADX INFO: renamed from: d */
    public static boolean m13023d(Context context) {
        try {
            NetworkInfo[] allNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo();
            if (allNetworkInfo != null) {
                for (NetworkInfo networkInfo : allNetworkInfo) {
                    if (networkInfo != null && networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                        return true;
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static a m13024e(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                return (activeNetworkInfo.getExtraInfo() == null || !activeNetworkInfo.getExtraInfo().toLowerCase(Locale.getDefault()).equals("cmnet")) ? a.CMWAP : a.CMNET;
            }
            return type == 1 ? a.WIFI : a.NONE;
        }
        return a.NONE;
    }
}
