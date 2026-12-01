package com.baidu.navisdk.util.listener;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class UsbListener extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static UsbListener f35089a = new UsbListener();

    /* JADX INFO: renamed from: b */
    private static final List<Handler> f35090b = new ArrayList();

    /* JADX INFO: renamed from: a */
    private static void m38613a(int i10, int i11, int i12) {
        List<Handler> list = f35090b;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(list).iterator();
        while (it.hasNext()) {
            Message.obtain((Handler) it.next(), i10, i11, i12, null).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m38617b(Handler handler) {
        if (handler != null) {
            List<Handler> list = f35090b;
            if (list.contains(handler)) {
                list.remove(handler);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.hardware.usb.action.USB_STATE")) {
            int i10 = 0;
            if (intent.getExtras().getBoolean("connected")) {
                C7411b.m39083r().m39089b("3.r.2");
                m38613a(ErrorCode.MSP_ERROR_RES_LOAD, 1, 0);
                i10 = 1;
            } else {
                m38613a(ErrorCode.MSP_ERROR_RES_LOAD, 0, 0);
            }
            LogUtil.m37974e("UsbListener", "usb connect is changed arg1 " + i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m38616b(Context context) {
        try {
            context.unregisterReceiver(f35089a);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m38615a(Handler handler) {
        if (handler != null) {
            List<Handler> list = f35090b;
            if (list.contains(handler)) {
                return;
            }
            list.add(handler);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m38614a(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.hardware.usb.action.USB_STATE");
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(f35089a, intentFilter, 4);
            } else {
                context.registerReceiver(f35089a, intentFilter);
            }
        } catch (Exception unused) {
        }
    }
}
