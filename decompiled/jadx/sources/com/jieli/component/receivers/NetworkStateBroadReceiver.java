package com.jieli.component.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.jieli.component.Logcat;
import com.jieli.component.network.WifiHelper;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkStateBroadReceiver extends BroadcastReceiver {
    private WifiHelper mWifiHelper;
    private final String tag = getClass().getSimpleName();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        byte b10;
        if (this.mWifiHelper == null) {
            this.mWifiHelper = WifiHelper.getInstance(context.getApplicationContext());
        }
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        action.getClass();
        switch (action) {
            case "android.net.conn.CONNECTIVITY_CHANGE":
                b10 = 0;
                break;
            case "android.net.wifi.STATE_CHANGE":
                b10 = 1;
                break;
            case "android.net.wifi.supplicant.STATE_CHANGE":
                b10 = 2;
                break;
            default:
                b10 = -1;
                break;
        }
        int i10 = WifiHelper.STATE_NETWORK_TYPE_IS_MOBILE;
        switch (b10) {
            case 0:
                if (!this.mWifiHelper.isWifiOpen()) {
                    if (!WifiHelper.isNetWorkConnectedType(context.getApplicationContext(), 0)) {
                        i10 = WifiHelper.STATE_NETWORK_NOT_OPEN;
                    }
                    this.mWifiHelper.notifyWifiState(i10);
                }
                break;
            case 1:
                NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getConnectionInfo();
                String str = this.tag;
                if (networkInfo != null) {
                    Logcat.m61904w(str, "networkInfo : " + networkInfo);
                    if (networkInfo.getDetailedState() == NetworkInfo.DetailedState.CONNECTED) {
                        if (networkInfo.getType() != 1) {
                            Logcat.m61901e(this.tag, "networkType is not TYPE_WIFI");
                            this.mWifiHelper.notifyWifiState(WifiHelper.STATE_NETWORK_TYPE_IS_MOBILE);
                        } else if (connectionInfo == null || TextUtils.isEmpty(connectionInfo.getSSID())) {
                            String str2 = this.tag;
                            StringBuilder sb2 = new StringBuilder("wifiInfo is  empty or ssid is ");
                            sb2.append(connectionInfo == null ? "null" : connectionInfo.toString());
                            Logcat.m61901e(str2, sb2.toString());
                            this.mWifiHelper.notifyWifiState(WifiHelper.STATE_WIFI_INFO_EMPTY);
                        } else {
                            this.mWifiHelper.notifyWifiConnect(connectionInfo);
                        }
                    }
                } else {
                    Logcat.m61901e(str, "networkInfo is null");
                    this.mWifiHelper.notifyWifiState(WifiHelper.STATE_NETWORK_INFO_EMPTY);
                }
                break;
            case 2:
                SupplicantState supplicantState = (SupplicantState) intent.getParcelableExtra("newState");
                int intExtra = intent.getIntExtra("supplicantError", -1);
                Logcat.m61902i(this.tag, "supplicantError=" + intExtra + ", state=" + supplicantState);
                if (SupplicantState.DISCONNECTED.equals(supplicantState) && intExtra == 1) {
                    this.mWifiHelper.notifyWifiState(WifiHelper.STATE_WIFI_PWD_NOT_MATCH);
                    break;
                }
                break;
        }
    }
}
