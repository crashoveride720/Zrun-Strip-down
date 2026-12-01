package com.baidu.navisdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.offlinedata.BNOfflineDataManager;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.listener.C7354a;
import com.baidu.navisdk.util.listener.NetworkListener;
import com.baidu.navisdk.util.listener.NetworkListenerV2;
import com.baidu.navisdk.util.statistic.C7407s;

/* JADX INFO: renamed from: com.baidu.navisdk.h */
/* JADX INFO: loaded from: classes2.dex */
public class C4814h {

    /* JADX INFO: renamed from: a */
    private static NetworkListener f22752a = null;

    /* JADX INFO: renamed from: b */
    private static NetworkListenerV2 f22753b = null;

    /* JADX INFO: renamed from: c */
    public static String f22754c = "others";

    /* JADX INFO: renamed from: a */
    public static void m21687a(Context context) {
        if (!C4820j.m21710e()) {
            m21695c(context);
            C7354a.m38625b(context);
        }
        JarUtils.setAsJar(context, false);
        if (C4820j.m21710e()) {
            C7261e0.m38063i(context);
        }
        if (C4820j.m21710e()) {
            return;
        }
        C7407s.m39037s().m39038n();
    }

    /* JADX INFO: renamed from: b */
    public static void m21693b(boolean z10) {
        if (C4820j.m21710e()) {
            BNOfflineDataManager.getInstance().isProvinceDataDownload(0);
        } else {
            BNOfflineDataManager.getInstance().initDownloadInfo(z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21695c(Context context) {
        f22752a = new NetworkListener(true);
        f22753b = new NetworkListenerV2();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        if (context != null) {
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    context.getApplicationContext().registerReceiver(f22752a, intentFilter, null, null, 4);
                    context.getApplicationContext().registerReceiver(f22753b, intentFilter, null, null, 4);
                } else {
                    context.getApplicationContext().registerReceiver(f22752a, intentFilter, null, null);
                    context.getApplicationContext().registerReceiver(f22753b, intentFilter, null, null);
                }
            } catch (Exception e10) {
                LogUtil.printException("initNetworkListener", e10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m21696d() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        NetworkListener networkListener = f22752a;
        if (networkListener != null && contextM20959a != null) {
            try {
                contextM20959a.unregisterReceiver(networkListener);
            } catch (Exception e10) {
                LogUtil.printException("unRegister", e10);
            }
            f22752a = null;
        }
        NetworkListenerV2 networkListenerV2 = f22753b;
        if (networkListenerV2 != null && contextM20959a != null) {
            try {
                contextM20959a.unregisterReceiver(networkListenerV2);
            } catch (Exception e11) {
                LogUtil.printException("unRegister", e11);
            }
            f22753b = null;
        }
        C7354a.m38630e();
    }

    /* JADX INFO: renamed from: e */
    public static void m21697e() {
        LogUtil.m37974e("dingbin", "updateAppSource is " + f22754c);
        if ("huawei".equals(f22754c)) {
            m21690b(1);
        } else if ("leshi".equals(f22754c)) {
            m21690b(2);
        } else {
            m21690b(0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m21689b() {
        if (C4820j.m21710e()) {
            return C4666b.m21092w();
        }
        return BNSettingManager.getDefaultRouteSort();
    }

    /* JADX INFO: renamed from: b */
    public static void m21692b(Context context) {
        if (C4820j.m21710e()) {
            m21696d();
            m21695c(context);
            C7354a.m38625b(context);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21691b(int i10, Bundle bundle) {
        C4666b.m21036c(i10, bundle);
        C7255b0.m37985a();
    }

    /* JADX INFO: renamed from: b */
    private static void m21690b(int i10) {
        C4813g.m21677a().m21681b(i10);
    }

    /* JADX INFO: renamed from: a */
    public static String m21683a(boolean z10) {
        String strM21069i = C4666b.m21069i();
        return (TextUtils.isEmpty(strM21069i) && z10) ? BNSettingManager.getPlateFromLocal() : strM21069i;
    }

    /* JADX INFO: renamed from: a */
    public static void m21685a(int i10, Bundle bundle) {
        C4666b.m21025b(i10, bundle);
        C7255b0.m37985a();
    }

    /* JADX INFO: renamed from: a */
    public static void m21686a(int i10, boolean z10, Bundle bundle) {
        C4666b.m21001a(i10, z10, bundle);
        C7255b0.m37985a();
    }

    /* JADX INFO: renamed from: a */
    public static void m21684a(int i10) {
        if (C4820j.m21710e()) {
            C4666b.m21065h(i10);
        } else {
            BNSettingManager.setDefaultRouteSort(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m21688a(String str) {
        C7289s0.m38274b().m38276a(3001, null);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m21682a() {
        return m21683a(true);
    }

    /* JADX INFO: renamed from: c */
    public static int m21694c() {
        return C7080b.m37796b(C4662R.color.nsdk_cl_rg_bg_a);
    }
}
