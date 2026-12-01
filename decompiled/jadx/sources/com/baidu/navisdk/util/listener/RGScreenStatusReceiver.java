package com.baidu.navisdk.util.listener;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: loaded from: classes3.dex */
public class RGScreenStatusReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f35082a = "RGScreenStatusReceiver";

    /* JADX INFO: renamed from: c */
    private static Context f35084c;

    /* JADX INFO: renamed from: b */
    private static RGScreenStatusReceiver f35083b = new RGScreenStatusReceiver();

    /* JADX INFO: renamed from: d */
    private static boolean f35085d = false;

    /* JADX INFO: renamed from: a */
    public static void m38610a(Context context) {
        if (context == null) {
            return;
        }
        f35084c = context;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.setPriority(Integer.MAX_VALUE);
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                f35084c.registerReceiver(f35083b, intentFilter, 4);
            } else {
                f35084c.registerReceiver(f35083b, intentFilter);
            }
            f35085d = true;
        } catch (Exception unused) {
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
            LogUtil.m37974e(f35082a, "onReceive ACTION_SCREEN_ON");
            C7411b.m39083r().m39087a("3.w.2", "1", null, null);
        } else if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
            LogUtil.m37974e(f35082a, "onReceive ACTION_SCREEN_OFF");
            C7411b.m39083r().m39087a("3.w.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        } else if (intent.getAction().equals("android.intent.action.USER_PRESENT")) {
            LogUtil.m37974e(f35082a, "onReceive ACTION_USER_PRESENT");
            C7411b.m39083r().m39087a("3.w.2", "3", null, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m38609a() {
        try {
            Context context = f35084c;
            if (context != null && f35085d) {
                f35085d = false;
                context.unregisterReceiver(f35083b);
            }
            f35084c = null;
        } catch (Exception unused) {
        }
    }
}
