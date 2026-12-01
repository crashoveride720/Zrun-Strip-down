package com.umeng.commonsdk.framework;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.C11934a;
import com.umeng.commonsdk.internal.C11935b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.C11959c;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.umeng.commonsdk.framework.a */
/* JADX INFO: loaded from: classes3.dex */
public class C11933a implements UMImprintChangeCallback {

    /* JADX INFO: renamed from: a */
    private static HandlerThread f68061a = null;

    /* JADX INFO: renamed from: b */
    private static Handler f68062b = null;

    /* JADX INFO: renamed from: c */
    private static Handler f68063c = null;

    /* JADX INFO: renamed from: d */
    private static final int f68064d = 200;

    /* JADX INFO: renamed from: e */
    private static final int f68065e = 273;

    /* JADX INFO: renamed from: f */
    private static final int f68066f = 274;

    /* JADX INFO: renamed from: g */
    private static final int f68067g = 512;

    /* JADX INFO: renamed from: h */
    private static final int f68068h = 769;

    /* JADX INFO: renamed from: i */
    private static a f68069i = null;

    /* JADX INFO: renamed from: j */
    private static ConnectivityManager f68070j = null;

    /* JADX INFO: renamed from: k */
    private static IntentFilter f68071k = null;

    /* JADX INFO: renamed from: l */
    private static volatile boolean f68072l = false;

    /* JADX INFO: renamed from: m */
    private static ArrayList<UMSenderStateNotify> f68073m = null;

    /* JADX INFO: renamed from: p */
    private static final String f68076p = "report_policy";

    /* JADX INFO: renamed from: q */
    private static final String f68077q = "report_interval";

    /* JADX INFO: renamed from: s */
    private static final int f68079s = 15;

    /* JADX INFO: renamed from: t */
    private static final int f68080t = 3;

    /* JADX INFO: renamed from: u */
    private static final int f68081u = 90;

    /* JADX INFO: renamed from: x */
    private static BroadcastReceiver f68084x;

    /* JADX INFO: renamed from: n */
    private static Object f68074n = new Object();

    /* JADX INFO: renamed from: o */
    private static ReentrantLock f68075o = new ReentrantLock();

    /* JADX INFO: renamed from: r */
    private static boolean f68078r = false;

    /* JADX INFO: renamed from: v */
    private static int f68082v = 15;

    /* JADX INFO: renamed from: w */
    private static Object f68083w = new Object();

    /* JADX INFO: renamed from: com.umeng.commonsdk.framework.a$a */
    public static class a extends FileObserver {
        public a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i10, String str) {
            if ((i10 & 8) != 8) {
                return;
            }
            ULog.m65591d("--->>> envelope file created >>> " + str);
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            C11933a.m65401c(273);
        }
    }

    static {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            f68070j = (ConnectivityManager) appContext.getSystemService("connectivity");
        }
        f68084x = new BroadcastReceiver() { // from class: com.umeng.commonsdk.framework.a.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    UMWorkDispatch.sendEvent(context, C11934a.f68091E, C11935b.m65413a(context).m65414a(), null);
                }
            }
        };
    }

    public C11933a(Context context, Handler handler) {
        if (f68070j == null) {
            Context appContext = UMGlobalContext.getAppContext();
            if (f68070j != null) {
                f68070j = (ConnectivityManager) appContext.getSystemService("connectivity");
            }
        }
        f68063c = handler;
        try {
            if (f68061a == null) {
                HandlerThread handlerThread = new HandlerThread("NetWorkSender");
                f68061a = handlerThread;
                handlerThread.start();
                if (f68069i == null) {
                    a aVar = new a(UMFrUtils.getEnvelopeDirPath(context));
                    f68069i = aVar;
                    aVar.startWatching();
                    ULog.m65591d("--->>> FileMonitor has already started!");
                }
                m65408j();
                if (f68062b == null) {
                    f68062b = new Handler(f68061a.getLooper()) { // from class: com.umeng.commonsdk.framework.a.3
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            int i10 = message.what;
                            if (i10 == 273) {
                                ULog.m65591d("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
                                try {
                                    C11933a.f68075o.tryLock(1L, TimeUnit.SECONDS);
                                    try {
                                        C11933a.m65412n();
                                    } catch (Throwable unused) {
                                    }
                                    C11933a.f68075o.unlock();
                                    return;
                                } catch (Throwable unused2) {
                                    return;
                                }
                            }
                            if (i10 == 274) {
                                C11933a.m65410l();
                            } else {
                                if (i10 != 512) {
                                    return;
                                }
                                C11933a.m65411m();
                            }
                        }
                    };
                }
                ImprintHandler.getImprintService(context).registImprintCallback(f68076p, this);
                ImprintHandler.getImprintService(context).registImprintCallback(f68077q, this);
            }
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(context, th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65394a(UMSenderStateNotify uMSenderStateNotify) {
        synchronized (f68074n) {
            try {
                if (f68073m == null) {
                    f68073m = new ArrayList<>();
                }
                if (uMSenderStateNotify != null) {
                    for (int i10 = 0; i10 < f68073m.size(); i10++) {
                        if (uMSenderStateNotify == f68073m.get(i10)) {
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> addConnStateObserver: input item has exist.");
                            return;
                        }
                    }
                    f68073m.add(uMSenderStateNotify);
                }
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), th2);
            }
        }
    }

    @SuppressLint({"NewApi", "MissingPermission"})
    /* JADX INFO: renamed from: b */
    public static void m65399b(Context context) {
        if (context == null) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> registerNetReceiver: context is null, registerNetReceiver failed.");
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (!DeviceConfig.checkPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> ACCESS_NETWORK_STATE permission access denied.");
                return;
            }
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addTransportType(1).build();
            if (f68070j != null) {
                final Context applicationContext = context.getApplicationContext();
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> 注册网络状态监听器:registerNetworkCallback");
                f68070j.registerNetworkCallback(networkRequestBuild, new ConnectivityManager.NetworkCallback() { // from class: com.umeng.commonsdk.framework.a.1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onAvailable(Network network) {
                        Context context2 = applicationContext;
                        UMWorkDispatch.sendEvent(context2, C11934a.f68091E, C11935b.m65413a(context2).m65414a(), null);
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                        super.onCapabilitiesChanged(network, networkCapabilities);
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLost(Network network) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> onLost");
                        Context context2 = applicationContext;
                        UMWorkDispatch.sendEvent(context2, C11934a.f68091E, C11935b.m65413a(context2).m65414a(), null, 2000L);
                    }
                });
                return;
            }
            return;
        }
        if (!DeviceConfig.checkPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> ACCESS_NETWORK_STATE permission access denied.");
            return;
        }
        if (f68070j == null || f68071k != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        f68071k = intentFilter;
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        if (f68084x != null) {
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> 注册网络状态监听器:registerReceiver");
            context.registerReceiver(f68084x, f68071k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m65401c(int i10) {
        Handler handler;
        if (!f68072l || (handler = f68062b) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i10;
        f68062b.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: d */
    public static void m65402d() {
        if (f68075o.tryLock()) {
            try {
                m65398b(273);
            } finally {
                f68075o.unlock();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m65403e() {
        m65391a(274, 3000);
    }

    /* JADX INFO: renamed from: j */
    private void m65408j() {
        synchronized (f68083w) {
            try {
                if ("11".equals(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f68076p, ""))) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                    f68078r = true;
                    f68082v = 15;
                    int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f68077q, "15")).intValue();
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + iIntValue);
                    if (iIntValue < 3 || iIntValue > f68081u) {
                        f68082v = 15;
                    } else {
                        f68082v = iIntValue * 1000;
                    }
                } else {
                    f68078r = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static void m65409k() {
        if (f68061a != null) {
            f68061a = null;
        }
        if (f68062b != null) {
            f68062b = null;
        }
        if (f68063c != null) {
            f68063c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static void m65410l() {
        int size;
        synchronized (f68074n) {
            try {
                ArrayList<UMSenderStateNotify> arrayList = f68073m;
                if (arrayList != null && (size = arrayList.size()) > 0) {
                    for (int i10 = 0; i10 < size; i10++) {
                        f68073m.get(i10).onSenderIdle();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static void m65411m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static void m65412n() {
        ULog.m65591d("--->>> handleProcessNext: Enter...");
        if (f68072l) {
            Context appContext = UMModuleRegister.getAppContext();
            try {
                if (UMFrUtils.envelopeFileNumber(appContext) > 0) {
                    ULog.m65591d("--->>> The envelope file exists.");
                    if (UMFrUtils.envelopeFileNumber(appContext) > 200) {
                        ULog.m65591d("--->>> Number of envelope files is greater than 200, remove old files first.");
                        UMFrUtils.removeRedundantEnvelopeFiles(appContext, 200);
                    }
                    File envelopeFile = UMFrUtils.getEnvelopeFile(appContext);
                    if (envelopeFile != null) {
                        String path = envelopeFile.getPath();
                        ULog.m65591d("--->>> Ready to send envelope file [" + path + "].");
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> send envelope file [ " + path + "].");
                        if (!new C11959c(appContext).m65560a(envelopeFile)) {
                            ULog.m65591d("--->>> Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.m65591d("--->>> Send envelope file success, delete it.");
                        if (!UMFrUtils.removeEnvelopeFile(envelopeFile)) {
                            ULog.m65591d("--->>> Failed to delete already processed file. We try again after delete failed.");
                            UMFrUtils.removeEnvelopeFile(envelopeFile);
                        }
                        m65401c(273);
                        return;
                    }
                }
                m65403e();
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(appContext, th2);
            }
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        synchronized (f68083w) {
            try {
                if (f68076p.equals(str)) {
                    if ("11".equals(str2)) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                        f68078r = true;
                    } else {
                        f68078r = false;
                    }
                }
                if (f68077q.equals(str)) {
                    int iIntValue = Integer.valueOf(str2).intValue();
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + iIntValue);
                    if (iIntValue < 3 || iIntValue > f68081u) {
                        f68082v = 15000;
                    } else {
                        f68082v = iIntValue * 1000;
                    }
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> really set report_interval value to: " + f68082v);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m65400c() {
    }

    /* JADX INFO: renamed from: a */
    public static void m65393a(Context context) {
        if (f68070j != null || context == null) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        f68070j = connectivityManager;
        if (connectivityManager != null) {
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> createCMIfNeeded:注册网络状态监听器。");
            m65399b(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65396a() {
        boolean z10;
        synchronized (f68083w) {
            z10 = f68078r;
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static void m65395a(boolean z10) {
        int size;
        f68072l = z10;
        if (z10) {
            synchronized (f68074n) {
                try {
                    ArrayList<UMSenderStateNotify> arrayList = f68073m;
                    if (arrayList != null && (size = arrayList.size()) > 0) {
                        for (int i10 = 0; i10 < size; i10++) {
                            f68073m.get(i10).onConnectionAvailable();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "网络状态通知：尝试发送 MSG_PROCESS_NEXT");
            m65402d();
            return;
        }
        ULog.m65603i("--->>> network disconnected.");
        f68072l = false;
    }

    /* JADX INFO: renamed from: a */
    private static void m65392a(int i10, long j10) {
        Handler handler;
        if (!f68072l || (handler = f68062b) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i10;
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> sendMsgDelayed: " + j10);
        f68062b.sendMessageDelayed(messageObtainMessage, j10);
    }

    /* JADX INFO: renamed from: a */
    private static void m65391a(int i10, int i11) {
        Handler handler;
        if (!f68072l || (handler = f68062b) == null) {
            return;
        }
        handler.removeMessages(i10);
        Message messageObtainMessage = f68062b.obtainMessage();
        messageObtainMessage.what = i10;
        f68062b.sendMessageDelayed(messageObtainMessage, i11);
    }

    /* JADX INFO: renamed from: b */
    public static int m65397b() {
        int i10;
        synchronized (f68083w) {
            i10 = f68082v;
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    private static void m65398b(int i10) {
        Handler handler;
        if (!f68072l || (handler = f68062b) == null || handler.hasMessages(i10)) {
            return;
        }
        Message messageObtainMessage = f68062b.obtainMessage();
        messageObtainMessage.what = i10;
        f68062b.sendMessage(messageObtainMessage);
    }
}
