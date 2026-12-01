package com.baidu.navisdk.util.listener;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Message;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkListener extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    private static final List<Handler> f35070d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private static Object f35071e = new Object();

    /* JADX INFO: renamed from: a */
    private boolean f35072a;

    /* JADX INFO: renamed from: b */
    private Context f35073b;

    /* JADX INFO: renamed from: c */
    private AbstractC7421f f35074c = new C7349a(com.baidu.mapsdkplatform.comapi.NetworkListener.f20237a, null);

    /* JADX INFO: renamed from: com.baidu.navisdk.util.listener.NetworkListener$a */
    public class C7349a extends AbstractC7421f<String, String> {
        public C7349a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (NetworkListener.this.f35073b == null) {
                return null;
            }
            NetworkListener networkListener = NetworkListener.this;
            networkListener.m38601a(networkListener.f35073b);
            return null;
        }
    }

    public NetworkListener() {
        this.f35072a = false;
        this.f35072a = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38601a(Context context) {
        NetworkInfo activeNetworkInfo;
        int i10;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return;
            } else {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            }
        } catch (Exception unused) {
            activeNetworkInfo = null;
        }
        int i11 = 0;
        if (activeNetworkInfo != null) {
            int type = activeNetworkInfo.getType();
            boolean zIsConnected = activeNetworkInfo.isConnected();
            int i12 = (type != 0 && type == 1 && zIsConnected) ? 1 : 0;
            i10 = !zIsConnected ? 0 : 1;
            i11 = i12;
        } else {
            i10 = 0;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(com.baidu.mapsdkplatform.comapi.NetworkListener.f20237a, "wifiState = " + i11 + ", connectState = " + i10);
        }
        int i13 = C7257c0.f34677a;
        if (i11 == i13 && !this.f35072a) {
            C7257c0.f34678b = i10;
            return;
        }
        if (i11 != i13 || i10 != C7257c0.f34678b) {
            C7257c0.f34677a = i11;
            C7257c0.f34678b = i10;
            m38600a(5555, i11, i10);
        }
        C7257c0.f34677a = i11;
        C7257c0.f34678b = i10;
    }

    /* JADX INFO: renamed from: b */
    public static void m38604b(Handler handler) {
        synchronized (f35071e) {
            if (handler != null) {
                try {
                    List<Handler> list = f35070d;
                    if (list.contains(handler)) {
                        list.remove(handler);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.f35073b = context;
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f35074c, false);
        C7418c.m39119a().mo39127c(this.f35074c, new C7420e(200, 0), 200L);
    }

    public NetworkListener(boolean z10) {
        this.f35072a = false;
        this.f35072a = z10;
    }

    /* JADX INFO: renamed from: a */
    public static void m38602a(Handler handler) {
        synchronized (f35071e) {
            if (handler != null) {
                try {
                    List<Handler> list = f35070d;
                    if (!list.contains(handler)) {
                        list.add(handler);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m38600a(int i10, int i11, int i12) {
        ArrayList<Handler> arrayList;
        Message messageObtain;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(com.baidu.mapsdkplatform.comapi.NetworkListener.f20237a, "dispatchMessage arg1=" + i11 + "arg2=" + i12);
        }
        synchronized (f35071e) {
            arrayList = new ArrayList(f35070d);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        for (Handler handler : arrayList) {
            if (handler != null && (messageObtain = Message.obtain(handler, i10, i11, i12, null)) != null) {
                messageObtain.sendToTarget();
            }
        }
    }
}
