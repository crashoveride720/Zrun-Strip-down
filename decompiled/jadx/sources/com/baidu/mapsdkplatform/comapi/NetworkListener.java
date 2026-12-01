package com.baidu.mapsdkplatform.comapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapsdkplatform.comapi.util.C4119f;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkListener extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final String f20237a = "NetworkListener";

    /* JADX INFO: renamed from: a */
    public void m17470a(Context context) {
        String currentNetMode = NetworkUtil.getCurrentNetMode(context);
        String strM17893f = C4119f.m17893f();
        if (strM17893f == null || strM17893f.equals(currentNetMode)) {
            return;
        }
        C4119f.m17879a(currentNetMode);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m17470a(context);
        NetworkUtil.updateNetworkProxy(context);
    }
}
