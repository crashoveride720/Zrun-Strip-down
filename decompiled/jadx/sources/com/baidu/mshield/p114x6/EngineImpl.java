package com.baidu.mshield.p114x6;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p118e.C4217h;
import com.baidu.mshield.p114x6.p119f.C4218a;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.mshield.p114x6.p119f.C4224g;
import com.baidu.mshield.p114x6.p119f.p120m.C4232c;
import com.baidu.mshield.p114x6.recv.MyReceiver;
import com.baidu.xclient.gdid.C8158a;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class EngineImpl {
    public static final String KEY_ACCOUNT_ID = "aid";
    public static final String KEY_ANDROID_ID = "arid";
    public static final String KEY_ANDROID_LEVEL = "arl";
    public static final String KEY_ANDROID_VERSION = "arv";
    public static final String KEY_CUID = "cuid";
    public static final String KEY_MODEL = "mod";
    public static final String KEY_OAID = "oid";
    public static final String KEY_PACKAGE = "p";
    public static final String KEY_SENSOR_LIST = "sl";
    public static final String KEY_SIGNATURE = "s";
    public static final String KEY_WIFI_STATE = "ws";
    private static EngineImpl instance = null;
    public static String sAppkey = null;
    public static String sLoadVersion = "4.2.6";
    public static String sSecKey;
    private IntentFilter alarmIntentFilter;
    private Context mContext;
    private InterfaceC4202a mSecApi;
    private MyReceiver receiver;
    public static final HashMap<String, String> PROPERTY_MAP = new HashMap<>();
    public static boolean isUnload = false;

    private EngineImpl(Context context) {
        this.mContext = context;
    }

    public static synchronized EngineImpl getInstance(Context context) {
        try {
            if (instance == null) {
                instance = new EngineImpl(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return instance;
    }

    private void registerReceiver() {
        try {
            if (this.alarmIntentFilter == null) {
                this.alarmIntentFilter = new IntentFilter();
            }
            this.alarmIntentFilter.addAction("com.baidu.mshield.x6.alarm.work.zid");
            this.alarmIntentFilter.addAction("com.baidu.mshield.x6.alarm.work.finger");
            this.alarmIntentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.alarmIntentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
            MyReceiver myReceiver = new MyReceiver();
            this.receiver = myReceiver;
            int i10 = Build.VERSION.SDK_INT;
            Context context = this.mContext;
            if (i10 < 33) {
                context.registerReceiver(myReceiver, this.alarmIntentFilter);
                return;
            }
            try {
                context.registerReceiver(myReceiver, this.alarmIntentFilter, 4);
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        } catch (Throwable th3) {
            C4223f.m18642b(th3);
        }
    }

    private void unRegister() {
        try {
            this.mContext.unregisterReceiver(this.receiver);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    public void bdsd(int i10, boolean z10) {
        C4217h.m18597a(this.mContext).m18601a(i10, z10);
    }

    public String bqp() {
        return "";
    }

    public String getEmulatorSig() {
        return "";
    }

    public String getPropertyByType(String str) {
        try {
            HashMap<String, String> map = PROPERTY_MAP;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            C4223f.m18642b(th3);
            return "";
        }
    }

    public InterfaceC4202a getSecApi() {
        return this.mSecApi;
    }

    public synchronized boolean init(int i10, boolean z10) {
        isUnload = false;
        C4223f.m18652h(this.mContext);
        registerReceiver();
        C4218a.m18605b(this.mContext);
        C4218a.m18606c(this.mContext);
        C4217h.m18597a(this.mContext).m18602b();
        return true;
    }

    public void setBusy(boolean z10) {
    }

    public void setPkgNameVersion(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            C4224g.f20910a = str;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        sLoadVersion = str2;
    }

    public void setRunStatus(int i10) {
    }

    public void setSecImpl(InterfaceC4202a interfaceC4202a) {
        this.mSecApi = interfaceC4202a;
    }

    public void setSecurityVerifyInfo(String str, String str2, HashMap<String, String> map) {
        sAppkey = str;
        sSecKey = str2;
        if (map != null) {
            HashMap<String, String> map2 = PROPERTY_MAP;
            synchronized (map2) {
                map2.putAll(map);
            }
        }
    }

    public void uccs(int i10, int i11) {
        new C4204b(this.mContext).m18498k(i10);
        C4217h.m18597a(this.mContext).m18600a(i10, i11);
    }

    /* JADX INFO: renamed from: ud */
    public void m18434ud(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (PROPERTY_MAP) {
                    try {
                        for (String str : map.keySet()) {
                            PROPERTY_MAP.put(str, map.get(str));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C8158a.m43098a(map);
            } catch (Throwable th3) {
                C4223f.m18642b(th3);
            }
        }
    }

    public synchronized void unload() {
        C4218a.m18604a(this.mContext);
        unRegister();
        C4232c.m18672b().m18675c();
        isUnload = true;
    }
}
