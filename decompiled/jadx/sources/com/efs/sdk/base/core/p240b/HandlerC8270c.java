package com.efs.sdk.base.core.p240b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import com.efs.sdk.base.core.config.remote.C8296b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p244d.C8306f;
import com.efs.sdk.base.core.util.C8311a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.concurrent.C8318a;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.efs.sdk.base.core.b.c */
/* JADX INFO: loaded from: classes3.dex */
public class HandlerC8270c extends Handler {

    /* JADX INFO: renamed from: a */
    private static final Map<String, Long> f40075a = new HashMap<String, Long>() { // from class: com.efs.sdk.base.core.b.c.1
        {
            put("flow_5min", 300000L);
            put("flow_hour", 3600000L);
            put("flow_day", 86400000L);
        }
    };

    /* JADX INFO: renamed from: b */
    private static final Map<String, Long> f40076b = new HashMap<String, Long>() { // from class: com.efs.sdk.base.core.b.c.2
        {
            Long lValueOf = Long.valueOf(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            put("flow_5min", lValueOf);
            put("flow_hour", lValueOf);
            put("flow_day", Long.valueOf(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE));
        }
    };

    /* JADX INFO: renamed from: c */
    private Map<String, AtomicInteger> f40077c;

    /* JADX INFO: renamed from: d */
    private volatile SharedPreferences f40078d;

    /* JADX INFO: renamed from: e */
    private volatile SharedPreferences.Editor f40079e;

    /* JADX INFO: renamed from: f */
    private Context f40080f;

    /* JADX INFO: renamed from: g */
    private String f40081g;

    /* JADX INFO: renamed from: com.efs.sdk.base.core.b.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final HandlerC8270c f40082a = new HandlerC8270c(0);
    }

    private HandlerC8270c() {
        super(C8318a.f40248a.getLooper());
        this.f40077c = new ConcurrentHashMap(5);
        this.f40080f = ControllerCenter.getGlobalEnvStruct().mAppContext;
        this.f40081g = ControllerCenter.getGlobalEnvStruct().getAppid();
        m43934b();
        File fileM44044c = C8311a.m44044c(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (fileM44044c.exists()) {
            FileUtil.delete(fileM44044c);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m43933a(String str, long j10, String str2, String str3, long j11) {
        m43934b();
        if (this.f40078d == null) {
            Log.m44037w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
            return false;
        }
        List<String> listM43931a = m43931a(str, str2, str3);
        Map<String, String> mapM43995c = C8296b.m43978a().m43995c();
        for (String str4 : listM43931a) {
            if (Math.abs(System.currentTimeMillis() - this.f40078d.getLong("curr_time_".concat(String.valueOf(str)), System.currentTimeMillis())) > j10) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = str;
                messageObtain.arg1 = Long.valueOf(j10).intValue();
                sendMessage(messageObtain);
            }
            long jM43929a = m43929a(mapM43995c, str, str4);
            long j12 = this.f40078d.getLong(str4, 0L);
            if (j12 + j11 > jM43929a) {
                Log.m44029i("efs.flow", "flow limit, key: " + str4 + ", max: " + jM43929a + ", now: " + j12 + ", size: " + j11);
                m43932a(str4);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m43934b() {
        try {
            m43935c();
        } catch (Throwable th2) {
            Log.m44026e("efs.flow", "init sharedpreferences error", th2);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m43935c() {
        if (this.f40078d == null) {
            synchronized (HandlerC8270c.class) {
                try {
                    if (this.f40078d == null) {
                        this.f40078d = SharedPreferencesUtils.getSharedPreferences(this.f40080f, this.f40081g.toLowerCase() + "_flow");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (this.f40079e == null) {
            synchronized (HandlerC8270c.class) {
                try {
                    if (this.f40079e == null) {
                        this.f40079e = this.f40078d.edit();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        int i10 = message.what;
        if (i10 == 0) {
            m43934b();
            if (this.f40078d == null) {
                Log.m44037w("efs.flow", "sharedpreferences is null, cann't get last flow stat");
                return;
            }
            if (this.f40079e == null) {
                Log.m44037w("efs.flow", "sharedpreferences editor is null, cann't refresh flow stat");
                return;
            }
            String strValueOf = String.valueOf(message.obj);
            long j10 = message.arg1;
            String netStatus = GlobalInfoManager.getInstance().getNetStatus();
            for (String str : f40075a.keySet()) {
                String strConcat = "curr_time_".concat(String.valueOf(str));
                if (!this.f40078d.contains(strConcat)) {
                    this.f40079e.putLong(strConcat, System.currentTimeMillis());
                }
                for (String str2 : m43931a(str, strValueOf, netStatus)) {
                    this.f40079e.putLong(str2, this.f40078d.getLong(str2, 0L) + j10);
                }
            }
            this.f40079e.apply();
            return;
        }
        if (i10 != 1) {
            Log.m44037w("efs.flow", "flow stat listener not support action '" + message.what + "'");
            return;
        }
        String strValueOf2 = String.valueOf(message.obj);
        long j11 = message.arg1;
        m43934b();
        if (this.f40078d == null) {
            Log.m44037w("efs.flow", "sharedpreferences is null, cann't get last refresh timestamp");
            return;
        }
        if (this.f40079e == null) {
            Log.m44037w("efs.flow", "sharedpreferences editor is null, cann't refresh timestamp");
            return;
        }
        String strConcat2 = "curr_time_".concat(strValueOf2);
        if (Math.abs(System.currentTimeMillis() - this.f40078d.getLong(strConcat2, System.currentTimeMillis())) >= j11) {
            for (String str3 : this.f40078d.getAll().keySet()) {
                if (str3.startsWith(strValueOf2)) {
                    this.f40079e.putLong(str3, 0L);
                }
            }
            this.f40079e.putLong(strConcat2, System.currentTimeMillis());
            this.f40079e.apply();
            this.f40077c.clear();
        }
    }

    public /* synthetic */ HandlerC8270c(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m43936a(String str, long j10) {
        String netStatus = GlobalInfoManager.getInstance().getNetStatus();
        boolean z10 = true;
        for (Map.Entry<String, Long> entry : f40075a.entrySet()) {
            String str2 = str;
            long j11 = j10;
            boolean zM43933a = m43933a(entry.getKey(), entry.getValue().longValue(), str2, netStatus, j11);
            if (!zM43933a) {
                return zM43933a;
            }
            z10 = zM43933a;
            str = str2;
            j10 = j11;
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static HandlerC8270c m43930a() {
        return a.f40082a;
    }

    /* JADX INFO: renamed from: a */
    private void m43932a(String str) {
        if (!this.f40077c.containsKey(str) || this.f40077c.get(str) == null || this.f40077c.get(str).get() <= 10) {
            C8306f.a.f40205a.m44015a(C8296b.m43978a().f40160d.mConfigVersion, str);
            if (str.equals("flow_day")) {
                C8306f.a.f40205a.m44014a(C8296b.m43978a().f40160d.mConfigVersion);
            }
            if (!this.f40077c.containsKey(str)) {
                this.f40077c.put(str, new AtomicInteger());
            }
            this.f40077c.get(str).incrementAndGet();
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m43929a(Map<String, String> map, String str, String str2) {
        long jLongValue = f40076b.get(str).longValue();
        if (map != null && map.containsKey(str2) && !TextUtils.isEmpty(map.get(str2))) {
            try {
                return Long.parseLong(map.get(str2));
            } catch (Throwable th2) {
                Log.m44038w("efs.flow", "get max flow error", th2);
            }
        }
        return jLongValue;
    }

    /* JADX INFO: renamed from: a */
    private static List<String> m43931a(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str + JNISearchConst.LAYER_ID_DIVIDER + str2);
        }
        if (!TextUtils.isEmpty(str3) && !NetworkUtil.NETWORK_CLASS_UNKNOWN.equalsIgnoreCase(str3)) {
            arrayList.add(str + JNISearchConst.LAYER_ID_DIVIDER + str3);
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            arrayList.add(str + JNISearchConst.LAYER_ID_DIVIDER + str2 + JNISearchConst.LAYER_ID_DIVIDER + str3);
        }
        return arrayList;
    }
}
