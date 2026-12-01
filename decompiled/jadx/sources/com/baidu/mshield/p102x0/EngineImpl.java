package com.baidu.mshield.p102x0;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p102x0.p103c.C4173a;
import com.baidu.mshield.p102x0.p103c.C4175c;
import com.baidu.mshield.p102x0.p104d.C4177b;
import com.baidu.mshield.p102x0.p104d.C4178c;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.p102x0.p104d.C4180e;
import com.baidu.mshield.p102x0.p104d.C4182g;
import com.baidu.mshield.p102x0.p104d.p105h.AbstractC4184b;
import com.baidu.mshield.p102x0.p104d.p105h.C4186d;
import com.baidu.mshield.p102x0.p106e.C4187a;
import com.baidu.mshield.p102x0.p108g.C4190a;
import com.baidu.mshield.p102x0.p109h.C4191a;
import com.baidu.mshield.p102x0.p111j.C4196a;
import com.baidu.mshield.p102x0.p113l.C4198a;
import com.baidu.mshield.p102x0.p113l.C4200c;
import com.baidu.mshield.p102x0.receiver.ReceiverWork;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.xclient.gdid.C8158a;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class EngineImpl {
    public static final String KEY_ACCOUNT_ID = "aid";
    public static final String KEY_ANDROID_ID = "arid";
    public static final String KEY_ANDROID_LEVEL = "arl";
    public static final String KEY_ANDROID_VERSION = "arv";
    public static final String KEY_CUID = "cuid";
    public static final String KEY_MODEL = "mod";
    public static final String KEY_PACKAGE = "p";
    public static final String KEY_SENSOR_LIST = "sl";
    public static final String KEY_SIGNATURE = "s";
    public static final String KEY_WIFI_STATE = "ws";
    public static boolean isUnload = false;
    public static Context mContext = null;
    public static String sAppkey = "";
    private static EngineImpl sInstance = null;
    public static boolean sIsArm = true;
    public static boolean sIsX86 = false;
    public static String sSecKey = "";
    public String ids = "{}";
    private IntentFilter mSecAlarmFilter;
    private IntentFilter mSecSystemFilter;
    private C4198a pref;
    private ReceiverWork secReceiver;
    private C4200c sofirePreferences;
    public static final HashMap<String, String> PROPERTY_MAP = new HashMap<>();
    public static int sScreenStatus = 1;
    public static String sLoadVersion = C4171a.f20763c;
    public static String secName = C4171a.f20764d;
    public static String secPackageName = C4171a.f20761a;

    /* JADX INFO: renamed from: com.baidu.mshield.x0.EngineImpl$a */
    public class RunnableC4169a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f20757a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f20758b;

        public RunnableC4169a(int i10, boolean z10) {
            this.f20757a = i10;
            this.f20758b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            EngineImpl.this.doInit(this.f20757a, this.f20758b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mshield.x0.EngineImpl$b */
    public class C4170b extends AbstractC4184b {

        /* JADX INFO: renamed from: com.baidu.mshield.x0.EngineImpl$b$a */
        public class a extends TimerTask {
            public a(C4170b c4170b) {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C4179d.m18278b(EngineImpl.mContext);
            }
        }

        public C4170b() {
        }

        @Override // com.baidu.mshield.p102x0.p104d.p105h.AbstractC4184b
        /* JADX INFO: renamed from: a */
        public void mo18238a() {
            try {
                C4134a.m17967b("setAliveDate");
                C4179d.m18300q(EngineImpl.mContext);
                C4179d.m18268a(EngineImpl.mContext.getApplicationContext(), C4171a.f20764d, C4171a.f20761a, EngineImpl.sLoadVersion, "1001003", "1001002");
                if (EngineImpl.this.pref.m18395d("1001003").equals("")) {
                    new Timer().schedule(new a(this), 60000L);
                } else {
                    C4179d.m18278b(EngineImpl.mContext);
                }
            } catch (Throwable th2) {
                C4179d.m18270a(th2);
            }
        }
    }

    private EngineImpl(Context context) {
        mContext = context;
        this.pref = new C4198a(context);
        this.sofirePreferences = new C4200c(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doInit(int i10, boolean z10) {
        try {
            isUnload = false;
            C4179d.m18296m(mContext);
            C8158a.m43096a(mContext, sAppkey, sSecKey);
            this.pref.m18409g(sLoadVersion);
            registerReceiver();
            C4177b.m18251a(mContext, true);
            initReport();
            setAlarms();
            C4173a.m18240a(mContext);
            C4175c.m18246a(mContext);
            com.baidu.mshield.p114x6.EngineImpl.getInstance(mContext).init(i10, z10);
            com.baidu.mshield.p114x6.EngineImpl.getInstance(mContext).setSecImpl(new C4172b());
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    public static synchronized EngineImpl getInstance(Context context) {
        try {
            if (sInstance == null) {
                sInstance = new EngineImpl(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sInstance;
    }

    private void handleTokenLogic() {
        try {
            if (C4179d.m18273a(mContext, "plc95", false, this.pref)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C4204b c4204b = new C4204b(mContext);
                String strM18437B = c4204b.m18437B();
                int iM18524w = c4204b.m18524w();
                int iM18522v = c4204b.m18522v();
                JSONArray jSONArray = TextUtils.isEmpty(strM18437B) ? new JSONArray() : new JSONArray(strM18437B);
                if (jSONArray.length() + 1 > iM18524w) {
                    jSONArray.remove(0);
                }
                StringBuilder sb2 = new StringBuilder();
                int i10 = iM18522v + 1;
                sb2.append(i10);
                sb2.append("#");
                sb2.append(this.sofirePreferences.m18426d());
                sb2.append("#");
                sb2.append(jCurrentTimeMillis);
                jSONArray.put(sb2.toString());
                c4204b.m18454a(i10);
                c4204b.m18496j(jSONArray.toString());
                String strM18428e = this.sofirePreferences.m18428e();
                long jM18417o = this.pref.m18417o();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C4178c c4178c = new C4178c();
                C4179d.m18267a(mContext, "plc95", c4178c, this.pref);
                long j10 = ((long) c4178c.f20780d) * 60000;
                if (TextUtils.isEmpty(strM18428e)) {
                    new C4191a().m18346a(mContext, 6, 1, j10);
                    this.pref.m18405f(jCurrentTimeMillis2);
                } else if (jCurrentTimeMillis2 - jM18417o >= j10) {
                    this.sofirePreferences.m18427d(strM18428e);
                    this.sofirePreferences.m18429e("");
                    this.pref.m18405f(jCurrentTimeMillis2);
                    new C4191a().m18346a(mContext, 6, 1, j10);
                }
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    private void initReport() {
        C4186d.m18317b().m18319a(new C4170b());
    }

    private void registerReceiver() {
        try {
            this.secReceiver = new ReceiverWork();
            if (this.mSecAlarmFilter == null) {
                IntentFilter intentFilter = new IntentFilter();
                this.mSecAlarmFilter = intentFilter;
                intentFilter.addAction("com.baidu.mshield.x0.alarm.action");
                if (Build.VERSION.SDK_INT < 33) {
                    mContext.registerReceiver(this.secReceiver, this.mSecAlarmFilter);
                    return;
                }
                try {
                    mContext.registerReceiver(this.secReceiver, this.mSecAlarmFilter, 4);
                } catch (Throwable th2) {
                    C4179d.m18270a(th2);
                }
            }
        } catch (Throwable th3) {
            C4179d.m18270a(th3);
        }
    }

    private void setAlarms() {
        long jCurrentTimeMillis;
        try {
            C4198a c4198a = new C4198a(mContext);
            C4177b.m18251a(mContext, false);
            long jM18416n = c4198a.m18416n();
            if (jM18416n == 0) {
                jCurrentTimeMillis = ((long) C4177b.m18252b(mContext)) * 60000;
                c4198a.m18401e(System.currentTimeMillis() + jCurrentTimeMillis);
            } else {
                jCurrentTimeMillis = jM18416n - System.currentTimeMillis();
                if (jCurrentTimeMillis < 0) {
                    jCurrentTimeMillis = 50;
                }
            }
            C4177b.m18248a(mContext, jCurrentTimeMillis);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    public int adm(String str) {
        return 0;
    }

    public int aen(String str) {
        return 0;
    }

    public String getAidFWM() {
        return C4180e.m18303a(mContext);
    }

    public String getIccFWM() {
        return "";
    }

    public String getIds() {
        return this.ids;
    }

    public String getImeFWM() {
        return "";
    }

    public String getImsFWM() {
        return "";
    }

    public String getMaFWM() {
        return "";
    }

    public String getNui() {
        return C4182g.m18305b(mContext);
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
            C4179d.m18270a(th3);
            return "";
        }
    }

    public int gpol() {
        return C4196a.m18365a(mContext).m18367a((C4196a.b) null, false);
    }

    public String gtdid() {
        try {
            return C8158a.m43100b();
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return "";
        }
    }

    public String ice(String str, int i10, String str2) {
        handleTokenLogic();
        return C4190a.m18332a(mContext, str, i10, str2);
    }

    public synchronized boolean init(int i10, boolean z10) {
        new Thread(new RunnableC4169a(i10, z10)).start();
        return true;
    }

    public String mqa(int i10, String str, int i11) {
        return "";
    }

    public void reportAlive() {
        C4179d.m18278b(mContext);
    }

    public void sendWMCrashLog(int i10) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", i10);
            jSONArray.put(jSONObject);
            C4179d.m18269a(mContext, jSONArray, "1001133");
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    public void setBusy(boolean z10) {
    }

    public void setPkgNameVersion(String str, String str2) {
        try {
            C4134a.m17967b("p : " + str + " : v : " + str2);
            com.baidu.mshield.p114x6.EngineImpl.getInstance(mContext).setPkgNameVersion(str, str2);
            if (!TextUtils.isEmpty(str)) {
                C4171a.f20761a = str;
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            sLoadVersion = str2;
            this.pref.m18409g(str2);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    public void setRunStatus(int i10) {
        try {
            this.pref.m18400e(i10);
            com.baidu.mshield.p114x6.EngineImpl.getInstance(mContext).setRunStatus(i10);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    public void setSecurityVerifyInfo(String str, String str2, HashMap<String, String> map) {
        try {
            C4134a.m17967b("a : " + str + " s : " + str2);
            com.baidu.mshield.p114x6.EngineImpl.getInstance(mContext).setSecurityVerifyInfo(str, str2, map);
            C8158a.m43097a(mContext, str, str2, map);
            sAppkey = str;
            sSecKey = str2;
            if (map != null) {
                HashMap<String, String> map2 = PROPERTY_MAP;
                synchronized (map2) {
                    map2.putAll(map);
                }
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    public Boolean stop() {
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: ud */
    public void m18237ud(HashMap<String, String> map) {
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
                com.baidu.mshield.p114x6.EngineImpl.getInstance(mContext).m18434ud(map);
            } catch (Throwable th3) {
                C4179d.m18270a(th3);
            }
        }
    }

    public void unload() {
        try {
            mContext.unregisterReceiver(this.secReceiver);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
        C4177b.m18247a(mContext);
        stop();
        C4187a.m18321a().m18324b();
        C8158a.m43105c();
        C4186d.m18317b().m18320c();
        com.baidu.mshield.p114x6.EngineImpl.getInstance(mContext).unload();
        isUnload = true;
    }

    public String uqi() {
        return "";
    }

    public String xgz(String str) {
        return "";
    }

    public String ice(int i10) {
        return ice("", i10);
    }

    public String ice(String str, int i10) {
        return ice(str, i10, "");
    }

    public String ice() {
        return ice(-1);
    }
}
