package com.baidu.lbsapi.auth;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.p051a.p052a.p053a.p054a.C2885a;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class LBSAuthManager {
    public static final int CODE_AUTHENTICATE_SUCC = 0;
    public static final int CODE_AUTHENTICATING = 602;
    public static final int CODE_INNER_ERROR = -1;
    public static final int CODE_KEY_NOT_EXIST = 101;
    public static final int CODE_NETWORK_FAILED = -11;
    public static final int CODE_NETWORK_INVALID = -10;
    public static final int CODE_UNAUTHENTICATE = 601;
    public static final String VERSION = "1.0.31";

    /* JADX INFO: renamed from: a */
    private static Context f16494a = null;

    /* JADX INFO: renamed from: b */
    private static String f16495b = null;

    /* JADX INFO: renamed from: c */
    private static int f16496c = -1;

    /* JADX INFO: renamed from: d */
    private static String f16497d;

    /* JADX INFO: renamed from: e */
    private static String f16498e;

    /* JADX INFO: renamed from: h */
    private static C3627p f16499h;

    /* JADX INFO: renamed from: i */
    private static int f16500i;

    /* JADX INFO: renamed from: k */
    private static LBSAuthManager f16502k;

    /* JADX INFO: renamed from: m */
    private byte[] f16511m;

    /* JADX INFO: renamed from: j */
    private static Hashtable f16501j = new Hashtable();

    /* JADX INFO: renamed from: n */
    private static String f16503n = "";

    /* JADX INFO: renamed from: o */
    private static String f16504o = "";

    /* JADX INFO: renamed from: p */
    private static String f16505p = "";

    /* JADX INFO: renamed from: q */
    private static boolean f16506q = false;

    /* JADX INFO: renamed from: r */
    private static String f16507r = null;

    /* JADX INFO: renamed from: f */
    private C3616e f16508f = null;

    /* JADX INFO: renamed from: g */
    private C3618g f16509g = null;

    /* JADX INFO: renamed from: l */
    private boolean f16510l = false;

    /* JADX INFO: renamed from: s */
    private final Handler f16512s = new HandlerC3623l(this, Looper.getMainLooper());

    private LBSAuthManager(Context context) {
        f16494a = context;
        C3627p c3627p = f16499h;
        if (c3627p != null && !c3627p.isAlive()) {
            f16499h = null;
        }
        C3613b.m15623b("BaiduApiAuth SDK Version:1.0.31");
        m15619h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15605a(boolean z10, String str, Hashtable hashtable, String str2, String str3, int i10, String str4, String str5) {
        String strM15628a;
        String strM15595a = m15595a(f16494a, str2);
        if (strM15595a == null || strM15595a.equals("")) {
            return;
        }
        HashMap map = new HashMap();
        C3629r.m15667a();
        map.put(C11869f.f67392S, C3629r.m15668b() != null ? C3629r.m15668b() : "");
        map.put("url", "https://api.map.baidu.com/sdkcs/verify");
        C3613b.m15622a("url:https://api.map.baidu.com/sdkcs/verify");
        map.put("output", BodyData.TYPE_JSON);
        m15602a(map, "ak", strM15595a);
        C3613b.m15622a("ak:" + ((String) map.get("ak")));
        m15602a(map, "mcode", C3615d.m15629a(f16494a));
        map.put("from", "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry entry : hashtable.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                    map.put(str6, str7);
                }
            }
        }
        String cuid = !TextUtils.isEmpty(f16504o) ? getCUID() : f16507r;
        C3613b.m15622a("cuid:" + f16507r);
        if (TextUtils.isEmpty(cuid)) {
            map.put("cuid", "");
        } else {
            map.put("cuid", cuid);
        }
        map.put("pcn", f16494a.getPackageName());
        map.put("version", VERSION);
        map.put("macaddr", "");
        try {
            strM15628a = C3615d.m15628a();
        } catch (Exception unused) {
            strM15628a = "";
        }
        if (TextUtils.isEmpty(strM15628a)) {
            map.put(C11807bt.f67003N, "");
        } else {
            map.put(C11807bt.f67003N, strM15628a);
        }
        if (z10) {
            map.put("force", z10 ? "1" : "0");
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strM15610b = m15610b(str);
        if (!TextUtils.isEmpty(strM15610b)) {
            map.put("extend", strM15610b);
        }
        C3616e c3616e = new C3616e(f16494a);
        this.f16508f = c3616e;
        c3616e.m15641a(map, str3, i10, str4, str5, new C3625n(this, str, str2));
    }

    /* JADX INFO: renamed from: b */
    private void m15611b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "status";
        }
        f16494a.getSharedPreferences("authStatus_" + m15594a(f16494a), 0).edit().putString(str, str2).apply();
    }

    /* JADX INFO: renamed from: c */
    private String m15614c(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "status";
        }
        return f16494a.getSharedPreferences("authStatus_" + m15594a(f16494a), 0).getString(str, "{\"status\":601}");
    }

    public static LBSAuthManager getInstance(Context context) {
        if (f16502k == null) {
            synchronized (LBSAuthManager.class) {
                try {
                    if (f16502k == null) {
                        f16502k = new LBSAuthManager(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else if (context != null) {
            f16494a = context;
        } else if (C3613b.f16513a) {
            C3613b.m15624c("input context is null");
            new RuntimeException("here").printStackTrace();
        }
        return f16502k;
    }

    /* JADX INFO: renamed from: h */
    private void m15619h() {
        synchronized (LBSAuthManager.class) {
            if (f16499h == null) {
                C3627p c3627p = new C3627p("auth");
                f16499h = c3627p;
                c3627p.start();
                while (f16499h.f16555a == null) {
                    try {
                        C3613b.m15622a("wait for create auth thread.");
                        Thread.sleep(3L);
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
    }

    public int authenticate(boolean z10, String str, Hashtable hashtable, LBSAuthManagerListener lBSAuthManagerListener) {
        synchronized (LBSAuthManager.class) {
            boolean z11 = false;
            if (hashtable != null) {
                try {
                    String str2 = (String) hashtable.get("zero_auth");
                    if (str2 != null && Integer.valueOf(str2).intValue() == 1) {
                        z11 = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f16510l = z11;
            String str3 = System.currentTimeMillis() + "";
            if (lBSAuthManagerListener != null) {
                f16501j.put(str3, lBSAuthManagerListener);
            }
            String strM15595a = m15595a(f16494a, str3);
            if (strM15595a != null && !strM15595a.equals("")) {
                f16500i++;
                C3613b.m15622a(" mAuthCounter  ++ = " + f16500i);
                String strM15614c = m15614c(str);
                C3613b.m15622a("getAuthMessage from cache:" + strM15614c);
                int iM15592a = m15592a(strM15614c);
                if (iM15592a == 601) {
                    try {
                        m15611b(str, new JSONObject().put("status", 602).toString());
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
                m15619h();
                C3627p c3627p = f16499h;
                if (c3627p != null && c3627p.f16555a != null) {
                    C3613b.m15622a("mThreadLooper.mHandler = " + f16499h.f16555a);
                    f16499h.f16555a.post(new RunnableC3624m(this, iM15592a, z10, str, str3, hashtable));
                    return iM15592a;
                }
                return -1;
            }
            return 101;
        }
    }

    public String decodeAESMessage(String str) {
        byte[] bArr;
        if (str != null && str.length() > 0 && (bArr = this.f16511m) != null && bArr.length > 0) {
            try {
                Charset charset = StandardCharsets.UTF_8;
                byte[] bArrM15626a = C3614c.m15626a(str.getBytes(charset));
                byte[] bArr2 = this.f16511m;
                return new String(C3612a.m15620a(bArr2, bArr2, bArrM15626a), charset);
            } catch (Exception e10) {
                Log.e("LBSAuthManager", "decodeAESMessage", e10);
            }
        }
        return null;
    }

    public String getCUID() {
        if (!TextUtils.isEmpty(f16507r)) {
            return f16507r;
        }
        if (f16494a == null) {
            return "";
        }
        try {
            C3613b.m15622a("mIsPrivacyMode " + f16506q);
            if (f16506q) {
                C2885a.m12624a(!TextUtils.isEmpty(f16504o) ? f16504o : Settings.Secure.getString(f16494a.getContentResolver(), "android_id"));
                String strM12623a = C2885a.m12623a(f16494a);
                f16507r = strM12623a;
                C3613b.m15622a("getCUID: " + strM12623a);
                return strM12623a;
            }
            SharedPreferences sharedPreferences = f16494a.getSharedPreferences("Map_Privacy", 0);
            if (sharedPreferences.contains("cuid")) {
                return sharedPreferences.getString("cuid", "");
            }
            String str = C3628q.m15665a(UUID.randomUUID().toString().getBytes(), true) + "|MAPSDK001";
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("cuid", str);
            editorEdit.apply();
            return str;
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public String getKey() {
        Context context = f16494a;
        if (context == null) {
            return "";
        }
        try {
            return getPublicKey(context);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public String getMCode() {
        Context context = f16494a;
        return context == null ? "" : C3615d.m15629a(context);
    }

    public boolean getPrivacyMode() {
        return f16506q;
    }

    public String getPublicKey(Context context) throws PackageManager.NameNotFoundException {
        if (!TextUtils.isEmpty(f16503n)) {
            return f16503n;
        }
        return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.baidu.lbsapi.API_KEY");
    }

    public void setAndroidId(String str) {
        if (f16494a == null || TextUtils.isEmpty(str)) {
            return;
        }
        f16504o = str;
    }

    public void setHttpProxyUsernameAndPassword(String str, String str2) {
        f16497d = str;
        f16498e = str2;
    }

    public void setKey(String str) {
        if (f16494a == null || TextUtils.isEmpty(str)) {
            return;
        }
        f16503n = str;
    }

    public void setPackageName(String str) {
        f16505p = str;
    }

    public void setPrivacyMode(boolean z10) {
        Context context = f16494a;
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("Map_Privacy", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (z10) {
            editorEdit.putBoolean("privacyMode", z10);
            editorEdit.apply();
        } else {
            z10 = sharedPreferences.getBoolean("privacyMode", false);
        }
        f16506q = z10;
    }

    public void setProxy(String str, int i10) {
        f16495b = str;
        f16496c = i10;
    }

    /* JADX INFO: renamed from: b */
    private String m15610b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(m15614c(str));
            return !jSONObject.has("extend") ? "" : jSONObject.getString("extend");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    private void m15612b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        if (jSONObject.has("ck")) {
            jSONObject.remove("ck");
        }
        if (jSONObject.has("en")) {
            jSONObject.remove("en");
        }
    }

    /* JADX INFO: renamed from: a */
    private String m15593a(int i10) throws IOException {
        FileInputStream fileInputStream;
        try {
            try {
                fileInputStream = new FileInputStream("/proc/" + i10 + "/cmdline");
                try {
                    byte[] bArr = new byte[256];
                    int i11 = 0;
                    while (true) {
                        int i12 = fileInputStream.read();
                        if (i12 <= 0 || i11 >= 256) {
                            break;
                        }
                        bArr[i11] = (byte) i12;
                        i11++;
                    }
                    if (i11 <= 0) {
                        fileInputStream.close();
                        return null;
                    }
                    String str = new String(bArr, 0, i11, "UTF-8");
                    try {
                        fileInputStream.close();
                        return str;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                        return str;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (Throwable th3) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th3;
                    }
                }
            } catch (IOException e12) {
                e12.printStackTrace();
                return null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m15594a(Context context) {
        String strM15593a;
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            strM15593a = m15593a(Process.myPid());
        } catch (IOException unused) {
            strM15593a = null;
        }
        if (strM15593a != null) {
            return strM15593a;
        }
        return context == null ? "" : context.getPackageName();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[Catch: NameNotFoundException -> 0x0046, TRY_LEAVE, TryCatch #1 {NameNotFoundException -> 0x0046, blocks: (B:15:0x003f, B:19:0x0048, B:21:0x0052), top: B:29:0x003f }] */
    /* JADX INFO: renamed from: a */
    private String m15595a(Context context, String str) {
        LBSAuthManagerListener lBSAuthManagerListener;
        String str2 = "";
        if (!TextUtils.isEmpty(f16503n)) {
            return f16503n;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null) {
                LBSAuthManagerListener lBSAuthManagerListener2 = (LBSAuthManagerListener) f16501j.get(str);
                if (lBSAuthManagerListener2 != null) {
                    lBSAuthManagerListener2.onAuthResult(101, ErrorMessage.m15590a(101, "AndroidManifest.xml的application中没有meta-data标签"));
                }
                return "";
            }
            String string = bundle.getString("com.baidu.lbsapi.API_KEY");
            if (string != null) {
                try {
                    if (string.equals("")) {
                        lBSAuthManagerListener = (LBSAuthManagerListener) f16501j.get(str);
                        if (lBSAuthManagerListener != null) {
                            lBSAuthManagerListener.onAuthResult(101, ErrorMessage.m15590a(101, "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"));
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    str2 = string;
                    LBSAuthManagerListener lBSAuthManagerListener3 = (LBSAuthManagerListener) f16501j.get(str);
                    if (lBSAuthManagerListener3 != null) {
                        lBSAuthManagerListener3.onAuthResult(101, ErrorMessage.m15590a(101, "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"));
                    }
                    return str2;
                }
            } else {
                lBSAuthManagerListener = (LBSAuthManagerListener) f16501j.get(str);
                if (lBSAuthManagerListener != null) {
                    lBSAuthManagerListener.onAuthResult(101, ErrorMessage.m15590a(101, "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"));
                }
            }
            return string;
        } catch (PackageManager.NameNotFoundException unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15601a(String str, String str2, String str3) {
        C3627p c3627p;
        synchronized (LBSAuthManager.class) {
            if (str2 == null) {
                try {
                    str2 = m15614c(str);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Message messageObtainMessage = this.f16512s.obtainMessage();
            int i10 = -1;
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (!jSONObject.has("status")) {
                    jSONObject.put("status", -1);
                }
                if (!jSONObject.has("current")) {
                    jSONObject.put("current", System.currentTimeMillis());
                }
                m15611b(str, jSONObject.toString());
                if (jSONObject.has("current")) {
                    jSONObject.remove("current");
                }
                i10 = jSONObject.getInt("status");
                messageObtainMessage.what = i10;
                messageObtainMessage.obj = jSONObject;
                Bundle bundle = new Bundle();
                bundle.putString("listenerKey", str3);
                messageObtainMessage.setData(bundle);
                this.f16512s.sendMessage(messageObtainMessage);
            } catch (JSONException e10) {
                e10.printStackTrace();
                messageObtainMessage.what = i10;
                messageObtainMessage.obj = new JSONObject();
                Bundle bundle2 = new Bundle();
                bundle2.putString("listenerKey", str3);
                messageObtainMessage.setData(bundle2);
                this.f16512s.sendMessage(messageObtainMessage);
            }
            C3627p c3627p2 = f16499h;
            if (c3627p2 != null) {
                c3627p2.m15663c();
            }
            f16500i--;
            C3613b.m15622a("httpRequest called mAuthCounter-- = " + f16500i);
            if (f16500i == 0 && (c3627p = f16499h) != null) {
                c3627p.m15661a();
                f16499h = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15602a(HashMap map, String str, String str2) {
        if (map == null || map.size() <= 0 || str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            return;
        }
        try {
            String strM15666a = C3629r.m15666a(str2);
            if (strM15666a == null || strM15666a.length() <= 0) {
                map.put(str, str2);
            } else {
                map.put(str, strM15666a);
            }
        } catch (Exception e10) {
            map.put(str, str2);
            Log.e("LBSAuthManager", "encodeAuthParam", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15603a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0 || !jSONObject.has("en")) {
            return;
        }
        if (jSONObject.optInt("en", 0) == 0) {
            if (jSONObject.optString("ck").length() > 0) {
                this.f16511m = C3614c.m15626a(jSONObject.optString("ck").getBytes(StandardCharsets.UTF_8));
            }
        } else {
            m15604a(jSONObject, "ak");
            m15604a(jSONObject, "ck");
            m15604a(jSONObject, "sk");
            m15604a(jSONObject, "uid");
            m15612b(jSONObject);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15604a(JSONObject jSONObject, String str) {
        if (jSONObject == null || jSONObject.length() <= 0 || str == null || str.length() <= 0 || !jSONObject.has(str)) {
            return;
        }
        try {
            byte[] bArrM15669b = C3629r.m15669b(jSONObject.optString(str));
            if (bArrM15669b != null && bArrM15669b.length > 0) {
                jSONObject.put(str, new String(bArrM15669b, StandardCharsets.UTF_8));
                if ("ck".equals(str)) {
                    this.f16511m = bArrM15669b;
                    return;
                }
                return;
            }
            jSONObject.put(str, "");
            jSONObject.put("decode_status", -1);
        } catch (Exception e10) {
            Log.e("LBSAuthManager", " decodeAuthResult ", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m15592a(String str) {
        int i10 = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
            i10 = jSONObject.getInt("status");
            if (jSONObject.has("current") && i10 == 0) {
                long j10 = jSONObject.getLong("current");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if ((jCurrentTimeMillis - j10) / 3600000.0d >= 24.0d) {
                    i10 = 601;
                } else if (this.f16510l) {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    if (!simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis)).equals(simpleDateFormat.format(Long.valueOf(j10)))) {
                        i10 = 601;
                    }
                }
            }
            if (jSONObject.has("current") && i10 == 602) {
                if ((System.currentTimeMillis() - jSONObject.getLong("current")) / 1000 > 180.0d) {
                    return 601;
                }
            }
            return i10;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15606a(boolean z10, String str, Hashtable hashtable, String[] strArr, String str2, String str3, int i10, String str4, String str5) {
        String strM15628a;
        String strM15595a = m15595a(f16494a, str2);
        if (strM15595a == null || strM15595a.equals("")) {
            return;
        }
        HashMap map = new HashMap();
        C3629r.m15667a();
        map.put(C11869f.f67392S, C3629r.m15668b() != null ? C3629r.m15668b() : "");
        map.put("url", "https://api.map.baidu.com/sdkcs/verify");
        map.put("output", BodyData.TYPE_JSON);
        m15602a(map, "ak", strM15595a);
        map.put("from", "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry entry : hashtable.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                    map.put(str6, str7);
                }
            }
        }
        String cuid = !TextUtils.isEmpty(f16504o) ? getCUID() : f16507r;
        C3613b.m15622a("sendAuthRequests : cuid: " + cuid);
        if (TextUtils.isEmpty(cuid)) {
            map.put("cuid", "");
        } else {
            map.put("cuid", cuid);
        }
        map.put("pcn", f16494a.getPackageName());
        map.put("version", VERSION);
        map.put("macaddr", "");
        try {
            strM15628a = C3615d.m15628a();
        } catch (Exception unused) {
            strM15628a = "";
        }
        if (TextUtils.isEmpty(strM15628a)) {
            map.put(C11807bt.f67003N, "");
        } else {
            map.put(C11807bt.f67003N, strM15628a);
        }
        if (z10) {
            map.put("force", z10 ? "1" : "0");
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strM15610b = m15610b(str);
        if (!TextUtils.isEmpty(strM15610b)) {
            map.put("extend", strM15610b);
        }
        String[] strArr2 = new String[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            String strM15666a = C3629r.m15666a(strArr[i11]);
            if (strM15666a == null || strM15666a.length() <= 0) {
                strArr2[i11] = strArr[i11];
            } else {
                strArr2[i11] = strM15666a;
            }
        }
        C3618g c3618g = new C3618g(f16494a);
        this.f16509g = c3618g;
        c3618g.m15648a(map, strArr2, str3, i10, str4, str5, new C3626o(this, str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m15608a(String str, String str2) {
        String string;
        String strM15595a = m15595a(f16494a, str2);
        try {
            JSONObject jSONObject = new JSONObject(m15614c(str));
            if (!jSONObject.has("ak")) {
                return true;
            }
            if (jSONObject.has("en") && jSONObject.getInt("en") == 1) {
                m15604a(jSONObject, "ak");
            }
            string = jSONObject.getString("ak");
        } catch (JSONException e10) {
            e10.printStackTrace();
            string = "";
        }
        return (strM15595a == null || string == null || strM15595a.equals(string)) ? false : true;
    }
}
