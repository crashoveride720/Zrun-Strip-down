package com.baidu.navisdk.util.listener;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4733n;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7258d;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: loaded from: classes3.dex */
public class RingModeStatusReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static boolean f35086a = false;

    /* JADX INFO: renamed from: b */
    private static RingModeStatusReceiver f35087b = new RingModeStatusReceiver();

    /* JADX INFO: renamed from: c */
    private static ContentObserver f35088c = new C7353b(new HandlerC7352a("RMSR"));

    /* JADX INFO: renamed from: com.baidu.navisdk.util.listener.RingModeStatusReceiver$a */
    public class HandlerC7352a extends HandlerC7426a {
        public HandlerC7352a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
        }
    }

    private RingModeStatusReceiver() {
    }

    /* JADX INFO: renamed from: a */
    public static void m38611a(Context context) {
        LogUtil.m37974e("RingModeStatusReceiver", "initRingModeStatusReceiver");
        if (context == null || f35086a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.media.RINGER_MODE_CHANGED");
        intentFilter.setPriority(Integer.MAX_VALUE);
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(f35087b, intentFilter, 4);
            } else {
                context.registerReceiver(f35087b, intentFilter);
            }
            f35086a = true;
        } catch (Exception e10) {
            LogUtil.m37974e("RingModeStatusReceiver", "initRingModeStatusReceiver cause :" + e10.getCause());
            LogUtil.m37974e("RingModeStatusReceiver", "initRingModeStatusReceiver crash :" + e10.getMessage());
        }
        if (C7261e0.m38066l()) {
            context.getContentResolver().registerContentObserver(Settings.System.getUriFor("volume_panel_mute_enable"), true, f35088c);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m38612b(Context context) {
        LogUtil.m37974e("RingModeStatusReceiver", "uninitRingModeStatusReceiver");
        if (context == null || !f35086a) {
            return;
        }
        f35086a = false;
        try {
            context.unregisterReceiver(f35087b);
        } catch (Exception e10) {
            LogUtil.m37974e("RingModeStatusReceiver", "uninitRingModeStatusReceiver crash :" + e10.getMessage());
        }
        if (C7261e0.m38066l()) {
            context.getContentResolver().unregisterContentObserver(f35088c);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        InterfaceC4733n interfaceC4733nM38000n;
        String action = intent.getAction();
        LogUtil.m37974e("RingModeStatusReceiver", "action:" + action);
        if ("android.media.RINGER_MODE_CHANGED".equals(action) && (interfaceC4733nM38000n = C7255b0.m38000n()) != null) {
            interfaceC4733nM38000n.mo21343a(C7258d.m38023c(context) <= 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.listener.RingModeStatusReceiver$b */
    public class C7353b extends ContentObserver {
        public C7353b(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            LogUtil.m37974e("RingModeStatusReceiver", "deliverSelfNotifications");
            return super.deliverSelfNotifications();
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10, Uri uri) {
            super.onChange(z10, uri);
            LogUtil.m37974e("RingModeStatusReceiver", "onChange selfChange:" + z10 + ", Uri:" + uri.toString());
            InterfaceC4733n interfaceC4733nM38000n = C7255b0.m38000n();
            if (interfaceC4733nM38000n != null) {
                interfaceC4733nM38000n.mo21343a(C7258d.m38023c(C4665a.m20958c().m20959a()) <= 0);
            }
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            super.onChange(z10);
            LogUtil.m37974e("RingModeStatusReceiver", "onChange selfChange:" + z10);
        }
    }
}
