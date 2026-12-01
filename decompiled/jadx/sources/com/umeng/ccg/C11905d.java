package com.umeng.ccg;

import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11761ab;
import com.umeng.analytics.pro.C11763ad;
import com.umeng.analytics.pro.C11764ae;
import com.umeng.analytics.pro.C11765af;
import com.umeng.analytics.pro.C11766ag;
import com.umeng.analytics.pro.C11767ah;
import com.umeng.analytics.pro.C11768ai;
import com.umeng.analytics.pro.C11770ak;
import com.umeng.analytics.pro.C11772am;
import com.umeng.analytics.pro.C11774ao;
import com.umeng.analytics.pro.C11778as;
import com.umeng.analytics.pro.C11780au;
import com.umeng.analytics.pro.C11781av;
import com.umeng.analytics.pro.C11782aw;
import com.umeng.analytics.pro.C11783ax;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.InterfaceC11762ac;
import com.umeng.analytics.pro.RunnableC11776aq;
import com.umeng.analytics.pro.RunnableC11777ar;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.ccg.d */
/* JADX INFO: loaded from: classes3.dex */
public class C11905d implements C11904c.a {

    /* JADX INFO: renamed from: a */
    private static final String f67872a = "iucc";

    /* JADX INFO: renamed from: b */
    private static final String f67873b = C11791bd.m64668b().m64671b(C11791bd.f66925C);

    /* JADX INFO: renamed from: c */
    private static JSONObject f67874c = null;

    /* JADX INFO: renamed from: d */
    private static final String[] f67875d = {C11902a.f67821f, C11902a.f67822g, C11902a.f67823h};

    /* JADX INFO: renamed from: e */
    private static final String[] f67876e = {C11902a.f67821f, C11902a.f67822g, C11902a.f67823h, C11902a.f67824i};

    /* JADX INFO: renamed from: f */
    private static ArrayList<InterfaceC11762ac> f67877f = null;

    /* JADX INFO: renamed from: g */
    private static ArrayList<InterfaceC11762ac> f67878g = null;

    /* JADX INFO: renamed from: h */
    private static ArrayList<InterfaceC11762ac> f67879h = null;

    /* JADX INFO: renamed from: i */
    private static ArrayList<InterfaceC11762ac> f67880i = null;

    /* JADX INFO: renamed from: j */
    private static C11761ab f67881j = null;

    /* JADX INFO: renamed from: m */
    private static e f67882m = new e();

    /* JADX INFO: renamed from: k */
    private volatile String f67883k = "";

    /* JADX INFO: renamed from: l */
    private Map<String, b> f67884l = new HashMap();

    /* JADX INFO: renamed from: com.umeng.ccg.d$a */
    public static class a extends BroadcastReceiver {
        /* JADX INFO: renamed from: a */
        public long m65315a(ArrayList<InterfaceC11762ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return 0L;
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                InterfaceC11762ac interfaceC11762ac = arrayList.get(i10);
                if (interfaceC11762ac instanceof C11765af) {
                    return ((C11765af) interfaceC11762ac).mo64541c();
                }
            }
            return 0L;
        }

        /* JADX INFO: renamed from: b */
        public boolean m65316b(ArrayList<InterfaceC11762ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return false;
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (arrayList.get(i10).mo64540b()) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                if (!TextUtils.isEmpty(action) && action.equals("android.intent.action.SCREEN_ON") && C11905d.f67881j != null && (C11905d.f67881j instanceof C11764ae)) {
                    if (!m65316b(C11905d.f67880i)) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "don't send INVOKE_APPACT_WHEN_SCREEN_ON msg.");
                    } else {
                        C11904c.m65282a(UMGlobalContext.getAppContext(), 304, C11905d.m65287a(), null, m65315a(C11905d.f67880i) * 1000);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.ccg.d$b */
    public class b {

        /* JADX INFO: renamed from: b */
        private JSONArray f67890b;

        /* JADX INFO: renamed from: c */
        private String f67891c;

        public b(JSONArray jSONArray, String str) {
            this.f67890b = jSONArray;
            this.f67891c = str;
        }

        /* JADX INFO: renamed from: a */
        public JSONArray m65317a() {
            return this.f67890b;
        }

        /* JADX INFO: renamed from: b */
        public String m65318b() {
            return this.f67891c;
        }
    }

    /* JADX INFO: renamed from: com.umeng.ccg.d$c */
    public class c {

        /* JADX INFO: renamed from: a */
        public String f67892a;

        /* JADX INFO: renamed from: b */
        public int f67893b;

        /* JADX INFO: renamed from: c */
        public int f67894c;

        public c(String str, int i10, int i11) {
            this.f67892a = str;
            this.f67893b = i10;
            this.f67894c = i11;
        }
    }

    /* JADX INFO: renamed from: com.umeng.ccg.d$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private static final C11905d f67896a = new C11905d();

        private d() {
        }
    }

    /* JADX INFO: renamed from: com.umeng.ccg.d$e */
    public static class e extends BroadcastReceiver {
        /* JADX INFO: renamed from: a */
        public long m65320a(ArrayList<InterfaceC11762ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return 0L;
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                InterfaceC11762ac interfaceC11762ac = arrayList.get(i10);
                if (interfaceC11762ac instanceof C11765af) {
                    return ((C11765af) interfaceC11762ac).mo64541c();
                }
            }
            return 0L;
        }

        /* JADX INFO: renamed from: b */
        public boolean m65321b(ArrayList<InterfaceC11762ac> arrayList) {
            if (arrayList == null || arrayList.size() <= 0) {
                return false;
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (arrayList.get(i10).mo64540b()) {
                    return false;
                }
            }
            return true;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals("android.intent.action.SCREEN_ON")) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_SCREEN_ON");
                    if (m65321b(C11905d.f67877f)) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "report screen_on event.");
                        C11904c.m65282a(UMGlobalContext.getAppContext(), 301, C11905d.m65287a(), null, m65320a(C11905d.f67877f) * 1000);
                    } else {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "don't report screen_on event.");
                    }
                }
                if (action.equals("android.intent.action.SCREEN_OFF")) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_SCREEN_OFF");
                    if (m65321b(C11905d.f67878g)) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "report screen_off event.");
                        C11904c.m65282a(UMGlobalContext.getAppContext(), 302, C11905d.m65287a(), null, m65320a(C11905d.f67878g) * 1000);
                    } else {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "don't report screen_off event.");
                    }
                }
                if (action.equals("android.intent.action.USER_PRESENT")) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv intent : ACTION_USER_PRESENT");
                    if (!m65321b(C11905d.f67879h)) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "don't report screen_unlock event.");
                        return;
                    }
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "report screen_unlock event.");
                    C11904c.m65282a(UMGlobalContext.getAppContext(), 303, C11905d.m65287a(), null, m65320a(C11905d.f67879h) * 1000);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m65302c(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has(C11902a.f67816a)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C11902a.f67816a);
            C11761ab c11761abM65286a = null;
            C11761ab c11761abM65286a2 = jSONObjectOptJSONObject.has(C11902a.f67817b) ? m65286a(C11902a.f67817b, jSONObjectOptJSONObject.optJSONObject(C11902a.f67817b)) : null;
            C11761ab c11761abM65286a3 = jSONObjectOptJSONObject.has(C11902a.f67818c) ? m65286a(C11902a.f67818c, jSONObjectOptJSONObject.optJSONObject(C11902a.f67818c)) : null;
            C11761ab c11761abM65286a4 = jSONObjectOptJSONObject.has(C11902a.f67819d) ? m65286a(C11902a.f67819d, jSONObjectOptJSONObject.optJSONObject(C11902a.f67819d)) : null;
            C11761ab c11761abM65286a5 = jSONObjectOptJSONObject.has(C11902a.f67820e) ? m65286a(C11902a.f67820e, jSONObjectOptJSONObject.optJSONObject(C11902a.f67820e)) : null;
            C11761ab c11761abM65286a6 = jSONObjectOptJSONObject.has(C11902a.f67821f) ? m65286a(C11902a.f67821f, jSONObjectOptJSONObject.optJSONObject(C11902a.f67821f)) : null;
            C11761ab c11761abM65286a7 = jSONObjectOptJSONObject.has(C11902a.f67822g) ? m65286a(C11902a.f67822g, jSONObjectOptJSONObject.optJSONObject(C11902a.f67822g)) : null;
            C11761ab c11761abM65286a8 = jSONObjectOptJSONObject.has(C11902a.f67823h) ? m65286a(C11902a.f67823h, jSONObjectOptJSONObject.optJSONObject(C11902a.f67823h)) : null;
            if (jSONObjectOptJSONObject.has(C11902a.f67824i)) {
                c11761abM65286a = m65286a(C11902a.f67824i, jSONObjectOptJSONObject.optJSONObject(C11902a.f67824i));
                f67881j = c11761abM65286a;
            }
            ArrayList arrayList = new ArrayList();
            if (c11761abM65286a2 != null) {
                arrayList.add(c11761abM65286a2);
            }
            if (c11761abM65286a3 != null) {
                arrayList.add(c11761abM65286a3);
            }
            if (c11761abM65286a4 != null) {
                arrayList.add(c11761abM65286a4);
            }
            if (c11761abM65286a5 != null) {
                arrayList.add(c11761abM65286a5);
            }
            if (c11761abM65286a6 != null) {
                arrayList.add(c11761abM65286a6);
            }
            if (c11761abM65286a7 != null) {
                arrayList.add(c11761abM65286a7);
            }
            if (c11761abM65286a8 != null) {
                arrayList.add(c11761abM65286a8);
            }
            if (c11761abM65286a != null) {
                arrayList.add(c11761abM65286a);
            }
            C11904c.m65281a(UMGlobalContext.getAppContext(), 202, m65287a(), arrayList);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private Long m65303d(Context context) {
        try {
            SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(context);
            if (sharedPreferencesM64612a != null) {
                return Long.valueOf(sharedPreferencesM64612a.getLong(C11780au.f66865d, 0L));
            }
        } catch (Throwable unused) {
        }
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    private String m65306e(Context context) {
        try {
            SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(context);
            if (sharedPreferencesM64612a != null) {
                return sharedPreferencesM64612a.getString(C11780au.f66866e, "");
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: g */
    private boolean m65308g() {
        SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(UMGlobalContext.getAppContext());
        if (sharedPreferencesM64612a != null) {
            String string = sharedPreferencesM64612a.getString(C11780au.f66867f, "");
            if (TextUtils.isEmpty(string)) {
                m65309h();
                return false;
            }
            try {
                if (!C11778as.m64602a().keySet().equals(C11778as.m64603a(new JSONObject(string)).keySet())) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private void m65309h() {
        try {
            SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(UMGlobalContext.getAppContext());
            if (sharedPreferencesM64612a != null) {
                sharedPreferencesM64612a.edit().putString(C11780au.f66867f, new JSONObject(C11778as.m64602a()).toString()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m65310i() {
        try {
            SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(UMGlobalContext.getAppContext());
            return (sharedPreferencesM64612a == null || TextUtils.isEmpty(sharedPreferencesM64612a.getString(C11780au.f66868g, ""))) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    private JSONObject m65311j() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C11783ax.m64625b(UMUtils.genUmc(), byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            C11783ax.m64624a(byteArray, UMUtils.genSin());
            String str = new String(byteArray);
            byteArrayOutputStream.reset();
            return new JSONObject(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:187:0x04a4 A[Catch: all -> 0x0654, TryCatch #1 {all -> 0x0654, blocks: (B:9:0x0058, B:11:0x0066, B:17:0x0085, B:19:0x009b, B:21:0x00a3, B:24:0x00ae, B:26:0x00b9, B:28:0x00c3, B:31:0x00f8, B:33:0x0103, B:35:0x010d, B:38:0x0142, B:40:0x014d, B:42:0x0157, B:44:0x0189, B:46:0x018d, B:48:0x01aa, B:50:0x01bf, B:52:0x01c5, B:54:0x01d1, B:56:0x01dc, B:60:0x01f1, B:62:0x01f7, B:66:0x0206, B:68:0x0211, B:70:0x0215, B:72:0x021d, B:74:0x0225, B:76:0x0230, B:79:0x0240, B:81:0x0244, B:83:0x0263, B:85:0x0278, B:87:0x0288, B:89:0x028e, B:90:0x029e, B:92:0x02a4, B:93:0x02b4, B:95:0x02ba, B:96:0x02ca, B:98:0x02d0, B:101:0x02e7, B:103:0x02ed, B:105:0x02f3, B:109:0x02fe, B:111:0x030d, B:113:0x0316, B:117:0x0323, B:119:0x032f, B:121:0x0335, B:124:0x0372, B:122:0x035a, B:126:0x037a, B:128:0x0382, B:130:0x038b, B:132:0x038f, B:136:0x039a, B:138:0x03aa, B:140:0x03b7, B:142:0x03bd, B:144:0x03cd, B:146:0x03d7, B:148:0x03e1, B:150:0x03e7, B:151:0x03ee, B:159:0x0423, B:161:0x0436, B:162:0x043e, B:164:0x0445, B:166:0x0449, B:178:0x0480, B:180:0x0488, B:182:0x0492, B:184:0x0498, B:186:0x04a0, B:187:0x04a4, B:188:0x04a7, B:190:0x04ad, B:192:0x04d0, B:219:0x057d, B:221:0x058b, B:223:0x0591, B:224:0x059d, B:230:0x05b4, B:232:0x05c0, B:234:0x05ce, B:244:0x060c, B:245:0x062d, B:247:0x0633), top: B:254:0x0031 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v17, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v20, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r0v95 */
    @Override // com.umeng.ccg.C11904c.a
    /* JADX INFO: renamed from: a */
    public void mo65285a(Object obj, int i10) {
        JSONObject jSONObjectM65314b;
        ArrayList arrayList;
        int size;
        JSONObject jSONObject;
        JSONObject jSONObjectM64552d;
        b bVar;
        b bVar2;
        b bVar3;
        int i11 = 0;
        JSONObject jSONObject2 = null;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        try {
            switch (i10) {
                case 101:
                    if (obj != null && (obj instanceof String)) {
                        String str = (String) obj;
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_NEW_CONFIG msg. source iucc is: ".concat(str));
                        JSONObject jSONObjectM64591a = C11774ao.m64591a(UMGlobalContext.getAppContext(), str);
                        if (jSONObjectM64591a != null) {
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[imprint] send request. body: " + jSONObjectM64591a.toString());
                            C11781av.m64614a(new RunnableC11777ar(RunnableC11777ar.f66847a, jSONObjectM64591a, str), 0L, timeUnit);
                        }
                        if (m65310i()) {
                            m65301c(UMGlobalContext.getAppContext());
                            String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f67872a, "");
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "manual check iucc value: " + strImprintProperty);
                            m65293a(strImprintProperty);
                        }
                        break;
                    }
                    break;
                case 102:
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_RESPONSE msg.");
                    this.f67883k = "";
                    if (obj == null || !(obj instanceof JSONObject)) {
                        C11904c.m65281a(UMGlobalContext.getAppContext(), 104, m65287a(), null);
                    } else {
                        JSONObject jSONObject3 = (JSONObject) obj;
                        if (m65296a(jSONObject3.optJSONObject("config"))) {
                            C11904c.m65281a(UMGlobalContext.getAppContext(), 103, m65287a(), jSONObject3);
                        } else {
                            C11904c.m65281a(UMGlobalContext.getAppContext(), 104, m65287a(), null);
                        }
                    }
                    break;
                case 103:
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_SUCCESS msg.");
                    Context appContext = UMGlobalContext.getAppContext();
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject4 = (JSONObject) obj;
                        JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("config");
                        String strOptString = jSONObject4.optString("sourceIucc");
                        if (jSONObjectOptJSONObject != null) {
                            if (m65310i()) {
                                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> 成功拉取云配参数后，检测到should fetch标志，清除此标志。更新SDK类型集缓存值");
                                m65309h();
                                m65295a(false);
                            }
                            m65292a(appContext, jSONObjectOptJSONObject, strOptString);
                            CcgAgent.notifyConfigChanged(jSONObjectOptJSONObject);
                        }
                        break;
                    }
                    break;
                case 104:
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[workEvent]: recv FETCH_FAILED msg.");
                    break;
                case 105:
                    for (String str2 : CcgAgent.getCollectItemList()) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[forbid_sdk] 采集项: " + str2 + "; 值: " + CcgAgent.getForbidSdkArray(str2).toString());
                    }
                    JSONObject jSONObject5 = "[workEvent]: recv LOAD_CONFIG msg.";
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[workEvent]: recv LOAD_CONFIG msg.");
                    try {
                        try {
                            jSONObjectM65314b = m65314b(UMGlobalContext.getAppContext());
                            if (jSONObjectM65314b != null) {
                                try {
                                    if (m65296a(jSONObjectM65314b)) {
                                        i11 = 1;
                                    }
                                } catch (Throwable unused) {
                                    jSONObject5 = new JSONObject();
                                    jSONObject5.put("result", (Object) i11);
                                    jSONObject5 = jSONObject5;
                                    if (jSONObjectM65314b != null) {
                                    }
                                    C11904c.m65281a(UMGlobalContext.getAppContext(), 106, m65287a(), jSONObject5);
                                    return;
                                }
                            }
                            jSONObject5 = new JSONObject();
                            jSONObject5.put("result", i11);
                            jSONObject5 = jSONObject5;
                            if (jSONObjectM65314b != null) {
                                jSONObject5.put("config", jSONObjectM65314b);
                            }
                        } catch (Throwable unused2) {
                            jSONObjectM65314b = null;
                        }
                        break;
                    } catch (Throwable unused3) {
                    }
                    C11904c.m65281a(UMGlobalContext.getAppContext(), 106, m65287a(), jSONObject5);
                    break;
                case 106:
                    if (obj != null && (obj instanceof JSONObject)) {
                        JSONObject jSONObject6 = (JSONObject) obj;
                        if (jSONObject6.has("result")) {
                            if ((jSONObject6.optInt("result") & 1) == 0 || !jSONObject6.has("config")) {
                                CcgAgent.notifyConfigReady(null);
                            } else {
                                JSONObject jSONObjectOptJSONObject2 = jSONObject6.optJSONObject("config");
                                f67874c = jSONObjectOptJSONObject2;
                                if (jSONObjectOptJSONObject2 != null) {
                                    CcgAgent.notifyConfigReady(jSONObjectOptJSONObject2);
                                } else {
                                    CcgAgent.notifyConfigReady(null);
                                }
                            }
                        }
                        if (m65308g()) {
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> 检测到集成的SDK类型集合发生变化，发起云配参数拉取请求(设置本地should fetch标志).");
                            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f67872a, "");
                            m65295a(true);
                            C11904c.m65281a(UMGlobalContext.getAppContext(), 101, m65287a(), strImprintProperty2);
                        } else {
                            m65301c(UMGlobalContext.getAppContext());
                            String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), f67872a, "");
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "manual check iucc value: " + strImprintProperty3);
                            m65293a(strImprintProperty3);
                        }
                        break;
                    }
                    break;
                case 107:
                    if (obj != null) {
                        try {
                            if (obj instanceof String) {
                                String str3 = (String) obj;
                                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "[IMPRINT_IUCC_CHANGED] iucc : ".concat(str3));
                                m65293a(str3);
                            }
                        } catch (Throwable th2) {
                            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "[imprint] process error " + th2.getMessage());
                            return;
                        }
                    }
                    break;
                default:
                    switch (i10) {
                        case 201:
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv PARSE_CONFIG msg.");
                            if (obj != null && (obj instanceof JSONObject)) {
                                m65302c((JSONObject) obj);
                                break;
                            }
                            break;
                        case 202:
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv COLLECTION_JUDGMENT msg.");
                            if (obj != null && (obj instanceof ArrayList) && (size = (arrayList = (ArrayList) obj).size()) > 0) {
                                int i12 = 0;
                                while (i12 < size) {
                                    C11761ab c11761ab = (C11761ab) arrayList.get(i12);
                                    String strMo64532a = c11761ab.mo64532a();
                                    if (C11902a.f67824i.equalsIgnoreCase(strMo64532a)) {
                                        jSONObject = new JSONObject();
                                        jSONObject.put(C11902a.f67825j, 202);
                                    } else {
                                        jSONObject = jSONObject2;
                                    }
                                    JSONObject jSONObjectMo64533a = c11761ab.mo64533a(strMo64532a, jSONObject);
                                    if (jSONObjectMo64533a != null) {
                                        long jOptLong = !Arrays.asList(f67875d).contains(c11761ab.mo64532a()) ? jSONObjectMo64533a.optLong("delay") * 1000 : 0L;
                                        if (C11902a.f67824i.equalsIgnoreCase(c11761ab.mo64532a()) && jSONObjectMo64533a.optInt(C11902a.f67841z) == 0) {
                                            jOptLong = jSONObjectMo64533a.optLong("delay") * 1000;
                                        }
                                        int iOptInt = jSONObjectMo64533a.optInt(C11902a.f67840y);
                                        jSONObjectMo64533a.remove("delay");
                                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "send START_COLLECT msg, delayTs = " + jOptLong);
                                        C11904c.m65282a(UMGlobalContext.getAppContext(), (C11902a.f67824i.equalsIgnoreCase(c11761ab.mo64532a()) && iOptInt == 2) ? 204 : 203, m65287a(), jSONObjectMo64533a, jOptLong);
                                    }
                                    i12++;
                                    arrayList = arrayList;
                                    jSONObject2 = jSONObject;
                                }
                                break;
                            }
                            break;
                        case 203:
                            if (obj != null && (obj instanceof JSONObject)) {
                                JSONObject jSONObject7 = (JSONObject) obj;
                                String strOptString2 = jSONObject7.optString("actionName");
                                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv START_COLLECT msg. name is : " + strOptString2);
                                if (C11903b.m65274a(strOptString2)) {
                                    String string = jSONObject7.toString();
                                    if (Arrays.asList(f67876e).contains(strOptString2)) {
                                        if (C11902a.f67821f.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_SCREEN_ON");
                                            m65290a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_ON", f67882m);
                                        }
                                        if (C11902a.f67822g.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_SCREEN_OFF");
                                            m65290a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_OFF", f67882m);
                                        }
                                        if (C11902a.f67823h.equalsIgnoreCase(strOptString2)) {
                                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "register Intent.ACTION_USER_PRESENT");
                                            m65290a(UMGlobalContext.getAppContext(), "android.intent.action.USER_PRESENT", f67882m);
                                        }
                                        if (C11902a.f67824i.equalsIgnoreCase(strOptString2)) {
                                            int actUpFlag = CcgAgent.getActUpFlag();
                                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "act up flag: " + actUpFlag);
                                            if (actUpFlag <= 0 && jSONObject7.has(C11902a.f67841z)) {
                                                int iOptInt2 = jSONObject7.optInt(C11902a.f67841z);
                                                if (iOptInt2 == 0) {
                                                    m65291a(UMGlobalContext.getAppContext(), strOptString2, jSONObject7);
                                                } else if (iOptInt2 == 1) {
                                                    m65290a(UMGlobalContext.getAppContext(), "android.intent.action.SCREEN_ON", new a());
                                                }
                                            }
                                        }
                                    } else {
                                        m65299b(strOptString2);
                                        if (CcgAgent.hasRegistedActionInfo()) {
                                            boolean z10 = CcgAgent.getActionInfo("anti") != null;
                                            String strOptString3 = jSONObject7.optString(C11902a.f67834s);
                                            if (TextUtils.isEmpty(strOptString3)) {
                                                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "忽略 本次采集项[" + strOptString2 + "]采集请求.");
                                            } else {
                                                ActionInfo actionInfo = CcgAgent.getActionInfo(strOptString3);
                                                if (actionInfo != null) {
                                                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "调用[" + strOptString3 + "] onCommand接口方法, 参数: " + jSONObject7.toString());
                                                    actionInfo.onCommand(UMGlobalContext.getAppContext(), strOptString2, jSONObject7);
                                                }
                                            }
                                            if (!z10) {
                                                C11778as.m64604a(UMGlobalContext.getAppContext(), string);
                                            }
                                        } else {
                                            C11778as.m64604a(UMGlobalContext.getAppContext(), string);
                                        }
                                    }
                                } else {
                                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "Local switch of [" + strOptString2 + "] is off, ignore this command.");
                                }
                                break;
                            }
                            break;
                        case 204:
                            if (obj != null && (obj instanceof JSONObject)) {
                                JSONObject jSONObject8 = (JSONObject) obj;
                                String strOptString4 = jSONObject8.optString("actionName");
                                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv ACTUP_EVENT msg. name is : " + strOptString4);
                                if (!C11903b.m65274a(strOptString4)) {
                                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "Local switch of [" + strOptString4 + "] is off, ignore this command.");
                                    break;
                                } else if (C11902a.f67824i.equalsIgnoreCase(strOptString4)) {
                                    int actUpFlag2 = CcgAgent.getActUpFlag();
                                    int iOptInt3 = jSONObject8.has("index") ? jSONObject8.optInt("index") : 0;
                                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "act up flag: " + actUpFlag2);
                                    if ((actUpFlag2 <= 0 || iOptInt3 != 0) && jSONObject8.has(C11902a.f67841z)) {
                                        int iOptInt4 = jSONObject8.optInt(C11902a.f67841z);
                                        int iOptInt5 = jSONObject8.optInt(C11902a.f67840y);
                                        if (iOptInt4 == 0 && iOptInt5 == 2) {
                                            m65291a(UMGlobalContext.getAppContext(), strOptString4, jSONObject8);
                                            C11761ab c11761ab2 = f67881j;
                                            if (c11761ab2 != null && (c11761ab2 instanceof C11764ae) && (jSONObjectM64552d = ((C11764ae) c11761ab2).m64552d(C11902a.f67824i)) != null) {
                                                C11904c.m65282a(UMGlobalContext.getAppContext(), 204, m65287a(), jSONObjectM64552d, jSONObjectM64552d.has("delay") ? jSONObjectM64552d.optInt("delay") * 1000 : 0L);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        default:
                            switch (i10) {
                                case 301:
                                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_ON msg.");
                                    m65299b(C11902a.f67821f);
                                    if (this.f67884l.containsKey(C11902a.f67821f) && (bVar = this.f67884l.get(C11902a.f67821f)) != null) {
                                        JSONObject jSONObjectM64590a = C11774ao.m64590a(UMGlobalContext.getAppContext(), 1, bVar.m65317a(), bVar.m65318b());
                                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "screen_on event param: " + jSONObjectM64590a.toString());
                                        C11781av.m64614a(new RunnableC11776aq(RunnableC11776aq.f66841a, jSONObjectM64590a), 0L, timeUnit);
                                        break;
                                    }
                                    break;
                                case 302:
                                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_OFF msg.");
                                    m65299b(C11902a.f67822g);
                                    if (this.f67884l.containsKey(C11902a.f67822g) && (bVar2 = this.f67884l.get(C11902a.f67822g)) != null) {
                                        JSONObject jSONObjectM64590a2 = C11774ao.m64590a(UMGlobalContext.getAppContext(), 3, bVar2.m65317a(), bVar2.m65318b());
                                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "screen_off event param: " + jSONObjectM64590a2.toString());
                                        C11781av.m64614a(new RunnableC11776aq(RunnableC11776aq.f66841a, jSONObjectM64590a2), 0L, timeUnit);
                                        break;
                                    }
                                    break;
                                case 303:
                                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv REPORT_SCREEN_UNLOCK msg.");
                                    m65299b(C11902a.f67823h);
                                    if (this.f67884l.containsKey(C11902a.f67823h) && (bVar3 = this.f67884l.get(C11902a.f67823h)) != null) {
                                        JSONObject jSONObjectM64590a3 = C11774ao.m64590a(UMGlobalContext.getAppContext(), 2, bVar3.m65317a(), bVar3.m65318b());
                                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "screen_unlock event param: " + jSONObjectM64590a3.toString());
                                        C11781av.m64614a(new RunnableC11776aq(RunnableC11776aq.f66841a, jSONObjectM64590a3), 0L, timeUnit);
                                        break;
                                    }
                                    break;
                                case 304:
                                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv INVOKE_APPACT_WHEN_SC_ON msg.");
                                    if (C11903b.m65274a(C11902a.f67824i)) {
                                        JSONObject jSONObject9 = new JSONObject();
                                        jSONObject9.put(C11902a.f67825j, 304);
                                        C11761ab c11761ab3 = f67881j;
                                        JSONObject jSONObjectMo64533a2 = c11761ab3.mo64533a(c11761ab3.mo64532a(), jSONObject9);
                                        if (jSONObjectMo64533a2 != null) {
                                            m65291a(UMGlobalContext.getAppContext(), C11902a.f67824i, jSONObjectMo64533a2);
                                        } else {
                                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "appActAction.process return null !");
                                        }
                                    } else {
                                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "Local switch of [umc_cfg] is off, ignore this command.");
                                    }
                                    break;
                                case 305:
                                    c cVar = (c) obj;
                                    JSONObject jSONObjectM65288a = m65288a(cVar.f67892a, cVar.f67893b, cVar.f67894c);
                                    if (jSONObjectM65288a != null) {
                                        C11781av.m64614a(new RunnableC11776aq(RunnableC11776aq.f66842b, jSONObjectM65288a), 0L, timeUnit);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } catch (Throwable unused4) {
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized JSONObject m65314b(Context context) {
        FileInputStream fileInputStreamOpenFileInput;
        JSONObject jSONObject = null;
        try {
            File filesDir = context.getFilesDir();
            String str = f67873b;
            if (!new File(filesDir, str).exists()) {
                return null;
            }
            try {
                fileInputStreamOpenFileInput = context.openFileInput(str);
                try {
                    JSONObject jSONObject2 = new JSONObject(new String(C11783ax.m64624a(HelperUtils.readStreamToByteArray(fileInputStreamOpenFileInput), UMConfigure.sAppkey.getBytes())));
                    try {
                        C11778as.m64605a(fileInputStreamOpenFileInput);
                    } catch (Throwable unused) {
                    }
                    jSONObject = jSONObject2;
                } catch (Throwable unused2) {
                    C11778as.m64605a(fileInputStreamOpenFileInput);
                }
            } catch (Throwable unused3) {
                fileInputStreamOpenFileInput = null;
            }
        } catch (Throwable unused4) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    private long m65297b(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("ts")) {
            return 0L;
        }
        try {
            return jSONObject.optLong("ts");
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m65299b(String str) {
        String str2 = C11780au.f66863b + str;
        SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(UMGlobalContext.getAppContext());
        if (sharedPreferencesM64612a != null) {
            sharedPreferencesM64612a.edit().putLong(str2, System.currentTimeMillis()).commit();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m65301c(Context context) {
        ImprintHandler.getImprintService(context).registImprintCallback(f67872a, new UMImprintChangeCallback() { // from class: com.umeng.ccg.d.1
            @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                C11904c.m65281a(UMGlobalContext.getAppContext(), 107, C11905d.m65287a(), str2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static C11905d m65287a() {
        return d.f67896a;
    }

    /* JADX INFO: renamed from: a */
    public void m65313a(Context context) {
        C11904c.m65281a(context, 105, m65287a(), null);
    }

    /* JADX INFO: renamed from: a */
    private boolean m65296a(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("code")) {
            return false;
        }
        try {
            return 200 == jSONObject.optInt("code") && jSONObject.has(C11902a.f67816a) && jSONObject.has("ts");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m65292a(Context context, JSONObject jSONObject, String str) {
        try {
            long jM65297b = m65297b(jSONObject);
            byte[] bArrM64624a = C11783ax.m64624a(jSONObject.toString().getBytes(), UMConfigure.sAppkey.getBytes());
            if (bArrM64624a != null && bArrM64624a.length > 1) {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(context.getFilesDir(), f67873b));
                try {
                    fileOutputStream.write(bArrM64624a);
                    fileOutputStream.flush();
                    C11778as.m64605a(fileOutputStream);
                    m65289a(context, str, jM65297b);
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "saveConfigFile success.");
                } catch (Throwable th2) {
                    C11778as.m64605a(fileOutputStream);
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65294a(String str, InterfaceC11762ac interfaceC11762ac) {
        if (C11902a.f67821f.equalsIgnoreCase(str)) {
            if (f67877f == null) {
                f67877f = new ArrayList<>();
            }
            f67877f.add(interfaceC11762ac);
        }
        if (C11902a.f67822g.equalsIgnoreCase(str)) {
            if (f67878g == null) {
                f67878g = new ArrayList<>();
            }
            f67878g.add(interfaceC11762ac);
        }
        if (C11902a.f67823h.equalsIgnoreCase(str)) {
            if (f67879h == null) {
                f67879h = new ArrayList<>();
            }
            f67879h.add(interfaceC11762ac);
        }
        if (C11902a.f67824i.equalsIgnoreCase(str)) {
            if (f67880i == null) {
                f67880i = new ArrayList<>();
            }
            f67880i.add(interfaceC11762ac);
        }
    }

    /* JADX INFO: renamed from: a */
    private C11761ab m65286a(String str, JSONObject jSONObject) {
        C11761ab c11761ab;
        JSONArray jSONArrayOptJSONArray;
        C11761ab c11761ab2;
        JSONArray jSONArrayOptJSONArray2;
        String str2 = C11902a.f67836u;
        if (jSONObject == null) {
            return null;
        }
        try {
            if (!jSONObject.has(C11902a.f67827l) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(C11902a.f67827l)) == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(0);
            boolean zHas = jSONObject2.has(C11902a.f67828m);
            boolean zHas2 = jSONObject2.has(C11902a.f67831p);
            boolean zHas3 = jSONObject2.has(C11902a.f67832q);
            if (!zHas || !zHas2 || !zHas3) {
                return null;
            }
            int iOptInt = jSONObject2.optInt(C11902a.f67828m);
            long jOptLong = jSONObject2.optLong(C11902a.f67831p);
            long jOptLong2 = jSONObject2.optLong(C11902a.f67832q);
            String strOptString = jSONObject2.optString(C11902a.f67833r);
            ArrayList arrayList = new ArrayList();
            c11761ab = null;
            if (!jSONObject2.has(C11902a.f67829n)) {
                str2 = C11902a.f67836u;
            } else {
                try {
                    JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray(C11902a.f67829n);
                    HashSet hashSet = new HashSet();
                    if (jSONArrayOptJSONArray3 != null) {
                        int i10 = 0;
                        for (int length = jSONArrayOptJSONArray3.length(); i10 < length; length = length) {
                            hashSet.add(Integer.valueOf(jSONArrayOptJSONArray3.getInt(i10)));
                            i10++;
                        }
                    }
                    if (hashSet.size() > 0) {
                        C11772am c11772am = new C11772am(hashSet);
                        if (Arrays.asList(f67875d).contains(str)) {
                            m65294a(str, c11772am);
                        } else {
                            arrayList.add(c11772am);
                            if (C11902a.f67824i.equalsIgnoreCase(str)) {
                                m65294a(str, c11772am);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            if (jSONObject2.has(C11902a.f67830o)) {
                String strOptString2 = jSONObject2.optString(C11902a.f67830o);
                if (!TextUtils.isEmpty(strOptString2)) {
                    C11770ak c11770ak = new C11770ak(strOptString2);
                    HashSet hashSet2 = new HashSet();
                    for (int i11 = 1; i11 <= 24; i11++) {
                        if (c11770ak.m64561a(i11)) {
                            hashSet2.add(Integer.valueOf(i11));
                        }
                    }
                    if (hashSet2.size() > 0) {
                        C11766ag c11766ag = new C11766ag(hashSet2);
                        if (Arrays.asList(f67875d).contains(str)) {
                            m65294a(str, c11766ag);
                        } else {
                            arrayList.add(c11766ag);
                        }
                        if (C11902a.f67824i.equalsIgnoreCase(str)) {
                            m65294a(str, c11766ag);
                        }
                    }
                }
            }
            arrayList.add(new C11768ai(iOptInt));
            C11767ah c11767ah = new C11767ah(str, jOptLong);
            String[] strArr = f67875d;
            if (Arrays.asList(strArr).contains(str)) {
                m65294a(str, c11767ah);
            } else {
                arrayList.add(c11767ah);
            }
            if (C11902a.f67824i.equalsIgnoreCase(str)) {
                m65294a(str, c11767ah);
            }
            C11765af c11765af = new C11765af(jOptLong2);
            if (Arrays.asList(strArr).contains(str)) {
                m65294a(str, c11765af);
                arrayList.add(c11765af);
            } else {
                arrayList.add(c11765af);
            }
            if (C11902a.f67824i.equalsIgnoreCase(str)) {
                m65294a(str, c11765af);
            }
            if (C11902a.f67820e.equals(str)) {
                c11761ab2 = new C11763ad(str, arrayList);
            } else if (C11902a.f67824i.equals(str)) {
                c11761ab2 = new C11764ae(str, arrayList);
            } else {
                c11761ab2 = new C11761ab(str, arrayList);
            }
            C11761ab c11761ab3 = c11761ab2;
            try {
                c11761ab3.mo64537b(str, jSONObject2);
                c11761ab3.mo64534a(strOptString);
                String str3 = "";
                String str4 = str2;
                if (jSONObject.has(str4) && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray(str4)) != null) {
                    Map<String, b> map = this.f67884l;
                    if (map != null && !map.containsKey(str)) {
                        this.f67884l.put(str, new b(new JSONArray(jSONArrayOptJSONArray2.toString()), strOptString));
                    }
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                        str3 = str3 + jSONArrayOptJSONArray2.getString(i12);
                        if (i12 < length2 - 1) {
                            str3 = str3 + SystemInfoUtil.COMMA;
                        }
                    }
                }
                c11761ab3.mo64536b(str3);
                return c11761ab3;
            } catch (Throwable unused2) {
                return c11761ab3;
            }
        } catch (Throwable unused3) {
            c11761ab = null;
        }
        return c11761ab;
    }

    /* JADX INFO: renamed from: a */
    private void m65289a(Context context, String str, long j10) {
        SharedPreferences sharedPreferencesM64612a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length != 4 || (sharedPreferencesM64612a = C11780au.m64612a(context)) == null) {
                return;
            }
            long j11 = Long.parseLong(strArrSplit[0]);
            String str2 = strArrSplit[1];
            SharedPreferences.Editor editorEdit = sharedPreferencesM64612a.edit();
            editorEdit.putLong(C11780au.f66864c, j10);
            editorEdit.putLong(C11780au.f66865d, j11);
            editorEdit.putString(C11780au.f66866e, str2).commit();
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "updateTsS1S2 : ts = " + j10 + "; s1 = " + j11 + "; s2 = " + str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65293a(String str) {
        try {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length != 4) {
                return;
            }
            long j10 = Long.parseLong(strArrSplit[0]);
            String str2 = strArrSplit[1];
            if (!TextUtils.isEmpty(this.f67883k)) {
                String[] strArrSplit2 = this.f67883k.split("@");
                if (strArrSplit2.length == 2) {
                    long j11 = Long.parseLong(strArrSplit2[0]);
                    String str3 = strArrSplit2[1];
                    if (j11 == j10 && str3.equalsIgnoreCase(str2)) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "重复的iucc S1 and S2, 忽略本次更新，不发起fetch。");
                        return;
                    }
                }
            }
            SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(UMGlobalContext.getAppContext());
            if (sharedPreferencesM64612a != null) {
                if (sharedPreferencesM64612a.getLong(C11780au.f66864c, 0L) != j10) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "local config ts != iuccS1, send FETCH_NEW_CONFIG msg.");
                    this.f67883k = String.valueOf(j10) + "@" + str2;
                    C11904c.m65281a(UMGlobalContext.getAppContext(), 101, m65287a(), str);
                    return;
                }
                m65303d(UMGlobalContext.getAppContext());
                if (m65306e(UMGlobalContext.getAppContext()).equalsIgnoreCase(str2)) {
                    return;
                }
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "local S2 != iuccS2, send FETCH_NEW_CONFIG msg.");
                this.f67883k = String.valueOf(j10) + "@" + str2;
                C11904c.m65281a(UMGlobalContext.getAppContext(), 101, m65287a(), str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65295a(boolean z10) {
        try {
            SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(UMGlobalContext.getAppContext());
            if (sharedPreferencesM64612a != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesM64612a.edit();
                if (z10) {
                    editorEdit.putString(C11780au.f66868g, "1").commit();
                } else {
                    editorEdit.putString(C11780au.f66868g, "").commit();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m65288a(String str, int i10, int i11) {
        b bVar;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("id", "$$_umc_ev1");
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("tt", str);
            jSONObject.put(C11902a.f67814D, i10);
            jSONObject.put("result", i11);
            if (!this.f67884l.containsKey(C11902a.f67824i) || (bVar = this.f67884l.get(C11902a.f67824i)) == null) {
                return null;
            }
            JSONObject jSONObjectM64592a = C11774ao.m64592a(UMGlobalContext.getAppContext(), bVar.m65317a(), bVar.m65318b());
            JSONObject jSONObjectM64593a = C11774ao.m64593a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectM64592a == null || jSONObjectM64593a == null) {
                return null;
            }
            return C11774ao.m64594a(jSONObjectM64592a, jSONObjectM64593a);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m65312a(String str, String str2, String str3, long j10, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", "$$_umc_ev2");
            jSONObject.put("ts", j10);
            jSONObject.put("tt", str);
            jSONObject.put("flag", str2);
            jSONObject.put("ss", str3);
            if (z10) {
                jSONObject.put("cd", 1);
            } else {
                jSONObject.put("cd", 0);
            }
            JSONObject jSONObjectM64592a = C11774ao.m64592a(UMGlobalContext.getAppContext(), new JSONArray(), "");
            JSONObject jSONObjectM64593a = C11774ao.m64593a(UMGlobalContext.getAppContext(), jSONObject);
            if (jSONObjectM64592a == null || jSONObjectM64593a == null) {
                return null;
            }
            return C11774ao.m64594a(jSONObjectM64592a, jSONObjectM64593a);
        } catch (Throwable unused) {
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    private void m65291a(Context context, String str, JSONObject jSONObject) {
        Object objM64617a;
        try {
            m65299b(C11902a.f67824i);
            final String strOptString = "";
            if (jSONObject.has("target")) {
                strOptString = jSONObject.optString("target");
            }
            if (TextUtils.isEmpty(strOptString)) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> target is empty, ignore umc_cfg process");
                return;
            }
            final int iOptInt = jSONObject.has(C11902a.f67814D) ? jSONObject.optInt(C11902a.f67814D) : 0;
            if (iOptInt == 0) {
                JSONObject jSONObjectM65311j = m65311j();
                if (jSONObjectM65311j == null || (objM64617a = C11782aw.m64617a(jSONObjectM65311j.optString(C11807bt.f67028aL), jSONObjectM65311j.optString("s"), new Class[]{String.class}, context, new Object[]{jSONObjectM65311j.optString(C11807bt.f67018aB)})) == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("ss", Base64.encodeToString(C11783ax.m64624a(DeviceConfig.getPackageName(context).getBytes(), UMUtils.genSin()), 0).trim());
                C11782aw.m64617a(jSONObjectM65311j.optString("m"), jSONObjectM65311j.optString("x"), new Class[]{String.class, String.class, String[].class, Bundle.class, Activity.class, C11782aw.m64615a(jSONObjectM65311j.optString("z")), Handler.class}, objM64617a, new Object[]{strOptString, C11902a.f67826k, null, bundle, null, new AccountManagerCallback<Bundle>() { // from class: com.umeng.ccg.d.2
                    @Override // android.accounts.AccountManagerCallback
                    public void run(AccountManagerFuture<Bundle> accountManagerFuture) {
                        int i10 = 1;
                        try {
                            accountManagerFuture.getResult();
                            i10 = 0;
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> umc_cfg p s!");
                        } catch (Throwable unused) {
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> umc_cfg p f!");
                        }
                        C11904c.m65281a(UMGlobalContext.getAppContext(), 305, C11905d.m65287a(), C11905d.this.new c(strOptString, iOptInt, i10));
                    }
                }, null});
                return;
            }
            JSONObject jSONObjectM65288a = m65288a(strOptString, iOptInt, 0);
            if (jSONObjectM65288a != null) {
                C11781av.m64614a(new RunnableC11776aq(RunnableC11776aq.f66842b, jSONObjectM65288a), 0L, TimeUnit.SECONDS);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65290a(Context context, String str, BroadcastReceiver broadcastReceiver) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(str);
        context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
