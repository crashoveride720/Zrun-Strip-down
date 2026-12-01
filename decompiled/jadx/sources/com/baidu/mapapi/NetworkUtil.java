package com.baidu.mapapi;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkUtil {

    /* JADX INFO: renamed from: a */
    public static boolean f17918a = false;

    /* JADX INFO: renamed from: b */
    private static C3752a f17919b;

    /* JADX INFO: renamed from: c */
    private static ConnectivityManager f17920c;

    /* JADX INFO: renamed from: d */
    private static NetworkUpdate2MapListener f17921d;

    public static NetworkInfo getActiveNetworkInfo(Context context) {
        if (context == null) {
            return null;
        }
        f17920c = (ConnectivityManager) context.getSystemService("connectivity");
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return f17920c.getActiveNetworkInfo();
            }
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().build();
            ConnectivityManager connectivityManager = f17920c;
            if (connectivityManager != null) {
                if (f17918a) {
                    return connectivityManager.getActiveNetworkInfo();
                }
                C3752a c3752a = new C3752a(context);
                f17919b = c3752a;
                f17920c.registerNetworkCallback(networkRequestBuild, c3752a);
                f17918a = true;
            }
            return null;
        } catch (Exception unused) {
        }
    }

    public static String getCurrentNetMode(Context context) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return null;
        }
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo(context);
        int i10 = 0;
        if (activeNetworkInfo != null) {
            if (activeNetworkInfo.getType() != 1) {
                if (Build.VERSION.SDK_INT <= 29) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (telephonyManager != null) {
                        switch (telephonyManager.getNetworkType()) {
                            case 1:
                            case 2:
                                i10 = 6;
                                break;
                            case 3:
                            case 9:
                            case 10:
                            case 15:
                                i10 = 9;
                                break;
                            case 4:
                                i10 = 5;
                                break;
                            case 5:
                            case 6:
                            case 7:
                            case 12:
                                i10 = 7;
                                break;
                            case 8:
                                i10 = 8;
                                break;
                            case 11:
                                i10 = 2;
                                break;
                            case 13:
                                i10 = 4;
                                break;
                            case 14:
                                i10 = 10;
                                break;
                        }
                    } else {
                        return Integer.toString(0);
                    }
                } else {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
                        return "mobile";
                    }
                    boolean zHasTransport = networkCapabilities.hasTransport(1);
                    boolean zHasTransport2 = networkCapabilities.hasTransport(0);
                    boolean zHasTransport3 = networkCapabilities.hasTransport(3);
                    boolean zHasTransport4 = networkCapabilities.hasTransport(6);
                    boolean zHasTransport5 = networkCapabilities.hasTransport(4);
                    boolean zHasTransport6 = networkCapabilities.hasTransport(5);
                    if (zHasTransport) {
                        return "WIFI";
                    }
                    if (zHasTransport2) {
                        return "CELLULAR";
                    }
                    if (zHasTransport3) {
                        return "ETHERNET";
                    }
                    if (zHasTransport4) {
                        return "LoWPAN";
                    }
                    if (zHasTransport5) {
                        return "VPN";
                    }
                    return zHasTransport6 ? "WifiAware" : "mobile";
                }
            } else {
                i10 = 1;
            }
        }
        return Integer.toString(i10);
    }

    public static boolean initConnectState() {
        return true;
    }

    public static boolean isNetworkAvailable(Context context) {
        try {
            if (isWifiConnected(context)) {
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

    public static boolean isWifiConnected(Context context) {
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

    public static void setNetworkUpdate2MapListener(NetworkUpdate2MapListener networkUpdate2MapListener) {
        f17921d = networkUpdate2MapListener;
    }

    public static void unregisterNetworkCallback() {
        ConnectivityManager connectivityManager;
        C3752a c3752a;
        if (Build.VERSION.SDK_INT < 29 || (connectivityManager = f17920c) == null || (c3752a = f17919b) == null || !f17918a) {
            return;
        }
        connectivityManager.unregisterNetworkCallback(c3752a);
        f17918a = false;
    }

    public static void updateNetworkInfo2Map() {
        NetworkUpdate2MapListener networkUpdate2MapListener = f17921d;
        if (networkUpdate2MapListener != null) {
            networkUpdate2MapListener.networkUpdate();
        }
    }

    public static void updateNetworkProxy(Context context) {
        SysUpdateObservable.getInstance().updateNetworkProxy(context);
    }

    public static boolean isWifiConnected(NetworkInfo networkInfo) {
        if (networkInfo != null) {
            try {
                return 1 == networkInfo.getType() && networkInfo.isConnected();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }
}
