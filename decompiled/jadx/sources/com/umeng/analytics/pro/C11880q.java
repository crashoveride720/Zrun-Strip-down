package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.android.mltcode.paycertification.utils.Constant;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C11752b;
import com.umeng.analytics.C11753c;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.process.UMProcessDBHelper;
import com.umeng.common.C11907b;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.C11958b;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ReportPolicy;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.utils.C11995c;
import com.umeng.commonsdk.utils.C11996d;
import com.umeng.commonsdk.utils.JSONArraySortUtil;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.UMCrashUtils;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.q */
/* JADX INFO: loaded from: classes3.dex */
public class C11880q {

    /* JADX INFO: renamed from: a */
    private static Context f67658a = null;

    /* JADX INFO: renamed from: l */
    private static final String f67659l = "first_activate_time";

    /* JADX INFO: renamed from: m */
    private static final String f67660m = "ana_is_f";

    /* JADX INFO: renamed from: n */
    private static final String f67661n = "thtstart";

    /* JADX INFO: renamed from: o */
    private static final String f67662o = "dstk_last_time";

    /* JADX INFO: renamed from: p */
    private static final String f67663p = "dstk_cnt";

    /* JADX INFO: renamed from: q */
    private static final String f67664q = "gkvc";

    /* JADX INFO: renamed from: r */
    private static final String f67665r = "ekvc";

    /* JADX INFO: renamed from: t */
    private static final String f67666t = "-1";

    /* JADX INFO: renamed from: x */
    private static final String f67667x = "com.umeng.umcrash.UMCrashUtils";

    /* JADX INFO: renamed from: y */
    private static Class<?> f67668y;

    /* JADX INFO: renamed from: z */
    private static Method f67669z;

    /* JADX INFO: renamed from: b */
    private c f67670b;

    /* JADX INFO: renamed from: c */
    private SharedPreferences f67671c;

    /* JADX INFO: renamed from: d */
    private String f67672d;

    /* JADX INFO: renamed from: e */
    private String f67673e;

    /* JADX INFO: renamed from: f */
    private int f67674f;

    /* JADX INFO: renamed from: g */
    private JSONArray f67675g;

    /* JADX INFO: renamed from: h */
    private final int f67676h;

    /* JADX INFO: renamed from: i */
    private int f67677i;

    /* JADX INFO: renamed from: j */
    private int f67678j;

    /* JADX INFO: renamed from: k */
    private long f67679k;

    /* JADX INFO: renamed from: s */
    private final long f67680s;

    /* JADX INFO: renamed from: u */
    private boolean f67681u;

    /* JADX INFO: renamed from: v */
    private boolean f67682v;

    /* JADX INFO: renamed from: w */
    private Object f67683w;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.q$a */
    public static class a {

        /* JADX INFO: renamed from: A */
        public static final int f67684A = 8209;

        /* JADX INFO: renamed from: B */
        public static final int f67685B = 8210;

        /* JADX INFO: renamed from: C */
        public static final int f67686C = 8211;

        /* JADX INFO: renamed from: D */
        public static final int f67687D = 8212;

        /* JADX INFO: renamed from: E */
        public static final int f67688E = 8213;

        /* JADX INFO: renamed from: F */
        public static final int f67689F = 8214;

        /* JADX INFO: renamed from: G */
        public static final int f67690G = 8215;

        /* JADX INFO: renamed from: a */
        public static final int f67691a = 4097;

        /* JADX INFO: renamed from: b */
        public static final int f67692b = 4098;

        /* JADX INFO: renamed from: c */
        public static final int f67693c = 4099;

        /* JADX INFO: renamed from: d */
        public static final int f67694d = 4100;

        /* JADX INFO: renamed from: e */
        public static final int f67695e = 4101;

        /* JADX INFO: renamed from: f */
        public static final int f67696f = 4102;

        /* JADX INFO: renamed from: g */
        public static final int f67697g = 4103;

        /* JADX INFO: renamed from: h */
        public static final int f67698h = 4104;

        /* JADX INFO: renamed from: i */
        public static final int f67699i = 4105;

        /* JADX INFO: renamed from: j */
        public static final int f67700j = 4106;

        /* JADX INFO: renamed from: k */
        public static final int f67701k = 4352;

        /* JADX INFO: renamed from: l */
        public static final int f67702l = 4353;

        /* JADX INFO: renamed from: m */
        public static final int f67703m = 4354;

        /* JADX INFO: renamed from: n */
        public static final int f67704n = 4355;

        /* JADX INFO: renamed from: o */
        public static final int f67705o = 4356;

        /* JADX INFO: renamed from: p */
        public static final int f67706p = 4357;

        /* JADX INFO: renamed from: q */
        public static final int f67707q = 4358;

        /* JADX INFO: renamed from: r */
        public static final int f67708r = 8193;

        /* JADX INFO: renamed from: s */
        public static final int f67709s = 8194;

        /* JADX INFO: renamed from: t */
        public static final int f67710t = 8195;

        /* JADX INFO: renamed from: u */
        public static final int f67711u = 8196;

        /* JADX INFO: renamed from: v */
        public static final int f67712v = 8197;

        /* JADX INFO: renamed from: w */
        public static final int f67713w = 8199;

        /* JADX INFO: renamed from: x */
        public static final int f67714x = 8200;

        /* JADX INFO: renamed from: y */
        public static final int f67715y = 8201;

        /* JADX INFO: renamed from: z */
        public static final int f67716z = 8208;
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.q$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C11880q f67717a = new C11880q();

        private b() {
        }
    }

    static {
        m65160h();
    }

    private C11880q() {
        this.f67670b = null;
        this.f67671c = null;
        this.f67672d = null;
        this.f67673e = null;
        this.f67674f = 10;
        this.f67675g = new JSONArray();
        this.f67676h = 5000;
        this.f67677i = 0;
        this.f67678j = 0;
        this.f67679k = 0L;
        this.f67680s = 28800000L;
        this.f67681u = false;
        this.f67682v = false;
        this.f67683w = new Object();
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67658a);
            this.f67679k = sharedPreferences.getLong(f67661n, 0L);
            this.f67677i = sharedPreferences.getInt(f67664q, 0);
            this.f67678j = sharedPreferences.getInt(f67665r, 0);
            this.f67670b = new c();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private void m65149c(JSONObject jSONObject) {
        try {
            if (C11874k.m65073a(f67658a).m65101e()) {
                jSONObject.put(C11958b.m65546a("app_version"), UMUtils.getAppVersionName(f67658a));
                jSONObject.put(C11958b.m65546a("version_code"), UMUtils.getAppVersionCode(f67658a));
                return;
            }
            JSONObject jSONObjectM65103g = C11874k.m65073a(f67658a).m65103g();
            if (jSONObjectM65103g != null) {
                String strOptString = jSONObjectM65103g.optString("__av");
                String strOptString2 = jSONObjectM65103g.optString("__vc");
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject.put(C11958b.m65546a("app_version"), UMUtils.getAppVersionName(f67658a));
                } else {
                    jSONObject.put(C11958b.m65546a("app_version"), strOptString);
                }
                if (TextUtils.isEmpty(strOptString2)) {
                    jSONObject.put(C11958b.m65546a("version_code"), UMUtils.getAppVersionCode(f67658a));
                } else {
                    jSONObject.put(C11958b.m65546a("version_code"), strOptString2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private void m65151d(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(C11958b.m65546a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(C11958b.m65546a("analytics"));
                if (jSONObject4.has("ekv")) {
                    jSONObject3.put("ekv", jSONObject4.getJSONArray("ekv"));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.m65561d("[埋点验证模式]事件:" + jSONObject3.toString());
                        } else {
                            MLog.m65561d("事件:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C11869f.f67399Z)) {
                    jSONObject3.put(C11869f.f67399Z, jSONObject4.getJSONArray(C11869f.f67399Z));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.m65561d("[埋点验证模式]游戏事件:" + jSONObject3.toString());
                        } else {
                            MLog.m65561d("游戏事件:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C11869f.f67394U)) {
                    jSONObject3.put(C11869f.f67394U, jSONObject4.getJSONArray(C11869f.f67394U));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.m65561d("[埋点验证模式]错误:" + jSONObject3.toString());
                        } else {
                            MLog.m65561d("错误:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C11869f.f67453n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(C11869f.f67453n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i10);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            if (jSONObject5.has(C11869f.f67460u)) {
                                jSONObject5.remove(C11869f.f67460u);
                            }
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(C11869f.f67453n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.m65561d("[埋点验证模式]会话:" + jSONObject3.toString());
                        } else {
                            MLog.m65561d("会话:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C11869f.f67382I)) {
                    jSONObject3.put(C11869f.f67382I, jSONObject4.getJSONObject(C11869f.f67382I));
                }
                if (jSONObject4.has(C11869f.f67385L)) {
                    jSONObject3.put(C11869f.f67385L, jSONObject4.getJSONObject(C11869f.f67385L));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.m65561d("[埋点验证模式]账号:" + jSONObject3.toString());
                        } else {
                            MLog.m65561d("账号:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has("dplus")) {
                jSONObject3.put("dplus", jSONObject.getJSONObject("dplus"));
            }
            if (jSONObject.has(C11958b.m65546a("header")) && (jSONObject2 = jSONObject.getJSONObject(C11958b.m65546a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(C11958b.m65546a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(C11958b.m65546a("sdk_version")));
                }
                if (jSONObject2.has(C11958b.m65546a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(C11958b.m65546a("device_id")));
                }
                if (jSONObject2.has(C11958b.m65546a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(C11958b.m65546a("device_model")));
                }
                if (jSONObject2.has(C11958b.m65546a("version_code"))) {
                    jSONObject3.put("version", jSONObject2.getInt(C11958b.m65546a("version_code")));
                }
                if (jSONObject2.has(C11958b.m65546a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(C11958b.m65546a("appkey")));
                }
                if (jSONObject2.has(C11958b.m65546a("channel"))) {
                    jSONObject3.put("channel", jSONObject2.getString(C11958b.m65546a("channel")));
                }
                if (jSONObject3.length() > 0) {
                    MLog.m65561d("基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th2) {
            MLog.m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m65154e(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(C11958b.m65546a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(C11958b.m65546a("analytics"));
                if (jSONObject4.has(C11869f.f67453n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(C11869f.f67453n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i10);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(C11869f.f67453n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        MLog.m65561d("本次启动会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(C11869f.f67385L)) {
                    jSONObject3.put(C11869f.f67385L, jSONObject4.getJSONObject(C11869f.f67385L));
                    if (jSONObject3.length() > 0) {
                        MLog.m65561d("本次启动账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has(C11958b.m65546a("header")) && jSONObject.has(C11958b.m65546a("header")) && (jSONObject2 = jSONObject.getJSONObject(C11958b.m65546a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(C11958b.m65546a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(C11958b.m65546a("sdk_version")));
                }
                if (jSONObject2.has(C11958b.m65546a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(C11958b.m65546a("device_id")));
                }
                if (jSONObject2.has(C11958b.m65546a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(C11958b.m65546a("device_model")));
                }
                if (jSONObject2.has(C11958b.m65546a("version_code"))) {
                    jSONObject3.put("version", jSONObject2.getInt(C11958b.m65546a("version_code")));
                }
                if (jSONObject2.has(C11958b.m65546a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(C11958b.m65546a("appkey")));
                }
                if (jSONObject2.has(C11958b.m65546a("channel"))) {
                    jSONObject3.put("channel", jSONObject2.getString(C11958b.m65546a("channel")));
                }
                if (jSONObject3.length() > 0) {
                    MLog.m65561d("本次启动基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th2) {
            MLog.m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m65156f(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        try {
            if (!jSONObject.getJSONObject(C11958b.m65546a("header")).has(C11869f.f67408aH)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(C11958b.m65546a("analytics")) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(C11958b.m65546a("analytics"))) != null && jSONObjectOptJSONObject.length() > 0 && jSONObjectOptJSONObject.has(C11869f.f67453n)) {
                    C11874k.m65073a(f67658a).m65090a(true, false);
                }
                C11874k.m65073a(f67658a).m65094b();
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has(C11958b.m65546a("analytics"))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C11958b.m65546a("analytics"));
                if (jSONObject2.has(C11869f.f67453n) && (jSONObjectOptJSONObject2 = jSONObject2.getJSONArray(C11869f.f67453n).optJSONObject(0)) != null) {
                    String strOptString = jSONObjectOptJSONObject2.optString("id");
                    if (!TextUtils.isEmpty(strOptString)) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: really delete instant session data");
                        C11874k.m65073a(f67658a).m65095b(strOptString);
                    }
                }
            }
            C11874k.m65073a(f67658a).m65094b();
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: send INSTANT_SESSION_START_CONTINUE event because OVERSIZE.");
            Context context = f67658a;
            UMWorkDispatch.sendEvent(context, 4353, CoreProtocol.getInstance(context), null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    private void m65159g(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (jSONObject.getJSONObject(C11958b.m65546a("header")).has(C11869f.f67408aH)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(C11958b.m65546a("analytics"))) {
                    if (!jSONObject.getJSONObject(C11958b.m65546a("analytics")).has(C11869f.f67453n)) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> Error, Should not go to this branch.");
                        return;
                    }
                    C11874k.m65073a(f67658a).m65105i();
                    C11874k.m65073a(f67658a).m65104h();
                    C11874k.m65073a(f67658a).m65096b(true, false);
                    C11874k.m65073a(f67658a).m65087a();
                    return;
                }
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has(C11958b.m65546a("analytics")) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(C11958b.m65546a("analytics"))) != null && jSONObjectOptJSONObject.length() > 0) {
                if (jSONObjectOptJSONObject.has(C11869f.f67453n)) {
                    C11874k.m65073a(f67658a).m65096b(true, false);
                }
                if (jSONObjectOptJSONObject.has("ekv") || jSONObjectOptJSONObject.has(C11869f.f67399Z)) {
                    C11874k.m65073a(f67658a).m65104h();
                }
                if (jSONObjectOptJSONObject.has(C11869f.f67394U)) {
                    C11874k.m65073a(f67658a).m65105i();
                }
            }
            C11874k.m65073a(f67658a).m65087a();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    private void m65161h(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject == null || jSONObject.length() <= 0 || !jSONObject.has("__ii")) {
                return;
            }
            String strOptString = jSONObject.optString("__ii");
            jSONObject.remove("__ii");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            C11874k.m65073a(f67658a).m65091a(strOptString, obj.toString(), 2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private void m65162i() {
        JSONObject jSONObjectM65179b = m65179b(UMEnvelopeBuild.maxDataSpace(f67658a));
        if (jSONObjectM65179b == null || jSONObjectM65179b.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) jSONObjectM65179b.opt("header");
        JSONObject jSONObject2 = (JSONObject) jSONObjectM65179b.opt("content");
        if (f67658a == null || jSONObject == null || jSONObject2 == null) {
            return;
        }
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> constructInstantMessage: request build envelope.");
        JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(f67658a, jSONObject, jSONObject2);
        if (jSONObjectBuildEnvelopeWithExtHeader != null) {
            try {
                if (jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + jSONObjectBuildEnvelopeWithExtHeader.getInt("exception"));
                }
            } catch (Throwable unused) {
            }
            if (UMConfigure.isDebugLog()) {
                m65154e(jSONObjectBuildEnvelopeWithExtHeader);
            }
            m65183b((Object) jSONObjectBuildEnvelopeWithExtHeader);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m65163j() {
        JSONObject jSONObjectBuildEnvelopeWithExtHeader;
        JSONObject jSONObjectM65173a = m65173a(UMEnvelopeBuild.maxDataSpace(f67658a));
        if (jSONObjectM65173a == null || jSONObjectM65173a.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) jSONObjectM65173a.opt("header");
        JSONObject jSONObject2 = (JSONObject) jSONObjectM65173a.opt("content");
        Context context = f67658a;
        if (context == null || jSONObject == null || jSONObject2 == null || (jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, jSONObject2)) == null) {
            return;
        }
        try {
            if (jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + jSONObjectBuildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        if (UMConfigure.isDebugLog()) {
            m65151d(jSONObjectBuildEnvelopeWithExtHeader);
        }
        m65175a((Object) jSONObjectBuildEnvelopeWithExtHeader);
    }

    /* JADX INFO: renamed from: k */
    private JSONObject m65164k() {
        JSONObject jSONObjectM65165l = m65165l();
        if (jSONObjectM65165l != null) {
            try {
                jSONObjectM65165l.put("st", "1");
            } catch (Throwable unused) {
            }
        }
        return jSONObjectM65165l;
    }

    /* JADX INFO: renamed from: l */
    private JSONObject m65165l() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (AnalyticsConfig.mWrapperType != null && AnalyticsConfig.mWrapperVersion != null) {
                jSONObject.put(C11958b.m65546a("wrapper_version"), AnalyticsConfig.mWrapperVersion);
                jSONObject.put(C11958b.m65546a("wrapper_type"), AnalyticsConfig.mWrapperType);
            }
            int verticalType = AnalyticsConfig.getVerticalType(f67658a);
            jSONObject.put(C11958b.m65546a(C11869f.f67448i), verticalType);
            String str = "9.8.0";
            if (verticalType == 1) {
                String gameSdkVersion = AnalyticsConfig.getGameSdkVersion(f67658a);
                if (!TextUtils.isEmpty(gameSdkVersion)) {
                    str = gameSdkVersion;
                }
                jSONObject.put(C11958b.m65546a("sdk_version"), str);
            } else {
                jSONObject.put(C11958b.m65546a("sdk_version"), "9.8.0");
            }
            String strMD5 = HelperUtils.MD5(AnalyticsConfig.getSecretKey(f67658a));
            if (!TextUtils.isEmpty(strMD5)) {
                jSONObject.put(C11958b.m65546a("secret"), strMD5);
            }
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(f67658a, "pr_ve", null);
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67658a);
            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(f67658a, C11869f.f67434at, "");
            if (!TextUtils.isEmpty(strImprintProperty2)) {
                if (AnalyticsConfig.CLEAR_EKV_BL) {
                    jSONObject.put(C11958b.m65546a(C11869f.f67436av), "");
                } else {
                    jSONObject.put(C11958b.m65546a(C11869f.f67436av), strImprintProperty2);
                }
            }
            String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(f67658a, C11869f.f67435au, "");
            if (!TextUtils.isEmpty(strImprintProperty3)) {
                if (AnalyticsConfig.CLEAR_EKV_WL) {
                    jSONObject.put(C11958b.m65546a(C11869f.f67437aw), "");
                } else {
                    jSONObject.put(C11958b.m65546a(C11869f.f67437aw), strImprintProperty3);
                }
            }
            jSONObject.put(C11958b.m65546a(C11869f.f67428an), "1.0.0");
            if (m65172s()) {
                jSONObject.put(C11958b.m65546a(C11869f.f67430ap), "1");
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putLong(f67660m, 0L).commit();
                }
            }
            jSONObject.put(C11958b.m65546a(C11869f.f67451l), m65166m());
            jSONObject.put(C11958b.m65546a(C11869f.f67452m), m65167n());
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("vers_name", "");
                if (!TextUtils.isEmpty(string)) {
                    String str2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (TextUtils.isEmpty(strImprintProperty)) {
                        jSONObject.put(C11958b.m65546a(C11869f.f67451l), sharedPreferences.getString("vers_pre_version", "0"));
                        jSONObject.put(C11958b.m65546a(C11869f.f67452m), sharedPreferences.getString("vers_date", str2));
                    }
                    sharedPreferences.edit().putString("pre_version", string).putString("cur_version", DeviceConfig.getAppVersionName(f67658a)).putString("pre_date", str2).remove("vers_name").remove("vers_code").remove("vers_date").remove("vers_pre_version").commit();
                }
            }
            return jSONObject;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: m */
    private String m65166m() {
        String string = "0";
        String strImprintProperty = null;
        try {
            strImprintProperty = UMEnvelopeBuild.imprintProperty(f67658a, "pr_ve", null);
            if (!TextUtils.isEmpty(strImprintProperty)) {
                string = strImprintProperty;
            } else {
                if (!TextUtils.isEmpty(this.f67672d)) {
                    return this.f67672d;
                }
                if (this.f67671c == null) {
                    this.f67671c = PreferenceWrapper.getDefault(f67658a);
                }
                String string2 = this.f67671c.getString("pre_version", "");
                String appVersionName = DeviceConfig.getAppVersionName(f67658a);
                boolean zIsEmpty = TextUtils.isEmpty(string2);
                SharedPreferences sharedPreferences = this.f67671c;
                if (zIsEmpty) {
                    sharedPreferences.edit().putString("pre_version", "0").putString("cur_version", appVersionName).commit();
                } else {
                    string = sharedPreferences.getString("cur_version", "");
                    if (appVersionName.equals(string)) {
                        string = string2;
                    } else {
                        this.f67671c.edit().putString("pre_version", string).putString("cur_version", appVersionName).commit();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        this.f67672d = string;
        return string;
    }

    /* JADX INFO: renamed from: n */
    private String m65167n() {
        String strImprintProperty = null;
        try {
            strImprintProperty = UMEnvelopeBuild.imprintProperty(f67658a, "ud_da", null);
            if (TextUtils.isEmpty(strImprintProperty)) {
                if (!TextUtils.isEmpty(this.f67673e)) {
                    return this.f67673e;
                }
                if (this.f67671c == null) {
                    this.f67671c = PreferenceWrapper.getDefault(f67658a);
                }
                String string = this.f67671c.getString("pre_date", "");
                if (TextUtils.isEmpty(string)) {
                    string = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    this.f67671c.edit().putString("pre_date", string).commit();
                } else {
                    String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (!string.equals(str)) {
                        this.f67671c.edit().putString("pre_date", str).commit();
                        strImprintProperty = str;
                    }
                }
                strImprintProperty = string;
            }
        } catch (Throwable unused) {
        }
        this.f67673e = strImprintProperty;
        return strImprintProperty;
    }

    /* JADX INFO: renamed from: o */
    private void m65168o() {
        try {
            this.f67677i = 0;
            this.f67678j = 0;
            this.f67679k = System.currentTimeMillis();
            PreferenceWrapper.getDefault(f67658a).edit().putLong(f67662o, System.currentTimeMillis()).putInt(f67663p, 0).commit();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: p */
    private boolean m65169p() {
        try {
            if (!TextUtils.isEmpty(C11886w.m65230a().m65240b())) {
                m65182b(f67658a);
            }
            if (this.f67675g.length() <= 0) {
                return false;
            }
            for (int i10 = 0; i10 < this.f67675g.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = this.f67675g.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                    String strOptString = jSONObjectOptJSONObject.optString("__i");
                    if (TextUtils.isEmpty(strOptString) || f67666t.equals(strOptString)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m65170q() {
        if (this.f67675g.length() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (int i10 = 0; i10 < this.f67675g.length(); i10++) {
                try {
                    JSONObject jSONObject = this.f67675g.getJSONObject(i10);
                    if (jSONObject == null || jSONObject.length() <= 0) {
                        jSONArray.put(jSONObject);
                    } else {
                        String strOptString = jSONObject.optString("__i");
                        boolean zIsEmpty = TextUtils.isEmpty(strOptString);
                        String str = f67666t;
                        if (zIsEmpty || f67666t.equals(strOptString)) {
                            String strM65240b = C11886w.m65230a().m65240b();
                            if (!TextUtils.isEmpty(strM65240b)) {
                                str = strM65240b;
                            }
                            jSONObject.put("__i", str);
                        }
                        jSONArray.put(jSONObject);
                    }
                } catch (Throwable unused) {
                }
            }
            this.f67675g = jSONArray;
        }
    }

    /* JADX INFO: renamed from: r */
    private void m65171r() {
        Context context;
        SharedPreferences sharedPreferences;
        try {
            if (!m65172s() || (context = f67658a) == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null || sharedPreferences.getLong(f67659l, 0L) != 0) {
                return;
            }
            sharedPreferences.edit().putLong(f67659l, System.currentTimeMillis()).commit();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: s */
    private boolean m65172s() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f67658a;
            return (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null || sharedPreferences.getLong(f67660m, -1L) == 0) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65176a(Object obj, int i10) {
        if (C11995c.m65924a()) {
            if (i10 != 4357) {
                return;
            }
            try {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> clean db in silent mode.");
                C11873j.m65065a(f67658a);
                C11995c.m65927c(f67658a);
            } catch (Throwable unused) {
            }
        }
        if (AnalyticsConfig.enable) {
            try {
                if (i10 == 4358) {
                    if (obj != null && (obj instanceof JSONObject)) {
                        String strOptString = ((JSONObject) obj).optString(C11869f.f67392S);
                        Object objOpt = ((JSONObject) obj).opt(C11869f.f67393T);
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        String[] strArrM64490a = C11753c.m64490a(f67658a);
                        if (strArrM64490a == null || TextUtils.isEmpty(strArrM64490a[0]) || TextUtils.isEmpty(strArrM64490a[1])) {
                            MLog.m65567e("Please call MobclickAgent.onProfileSignIn() function before set user profile property.");
                            return;
                        }
                        if (C11869f.f67388O.equals(strOptString)) {
                            C11753c.m64488a((String) objOpt);
                            return;
                        } else if (C11869f.f67389P.equals(strOptString)) {
                            C11753c.m64493b((String) objOpt);
                            return;
                        } else {
                            C11753c.m64489a(strOptString, objOpt);
                            return;
                        }
                    }
                    return;
                }
                switch (i10) {
                    case 4097:
                        if (!UMUtils.isMainProgress(f67658a)) {
                            UMProcessDBHelper.getInstance(f67658a).insertEventsInSubProcess(UMFrUtils.getSubProcessName(f67658a), new JSONArray().put(obj));
                            return;
                        }
                        if (obj != null) {
                            m65153e(obj);
                        }
                        if (f67666t.equals(((JSONObject) obj).optString("__i"))) {
                            return;
                        }
                        m65178a(false);
                        return;
                    case 4098:
                        if (obj != null) {
                            m65153e(obj);
                        }
                        if (f67666t.equals(((JSONObject) obj).optString("__i"))) {
                            return;
                        }
                        m65178a(false);
                        return;
                    case 4099:
                        C11887x.m65248a(f67658a);
                        return;
                    case 4100:
                        C11877n.m65120c(f67658a);
                        return;
                    case 4101:
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNIN");
                        m65177a((Object) null, true);
                        m65158g(obj);
                        return;
                    case 4102:
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNOFF");
                        m65177a((Object) null, true);
                        m65155f(obj);
                        return;
                    case 4103:
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> START_SESSION");
                        C11886w.m65230a().m65239a(f67658a, obj);
                        synchronized (this.f67683w) {
                            this.f67682v = true;
                            break;
                        }
                        return;
                    case 4104:
                        C11886w.m65230a().m65246c(f67658a, obj);
                        return;
                    case 4105:
                        m65186d();
                        return;
                    case 4106:
                        m65161h(obj);
                        return;
                    default:
                        switch (i10) {
                            case 4352:
                                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> INSTANT_SESSION_START");
                                C11886w.m65230a().m65242b(f67658a, obj);
                                synchronized (this.f67683w) {
                                    this.f67681u = true;
                                    break;
                                }
                                return;
                            case 4353:
                                m65177a(obj, true);
                                return;
                            case a.f67703m /* 4354 */:
                                m65184c();
                                return;
                            case a.f67704n /* 4355 */:
                                if (!UMUtils.isMainProgress(f67658a)) {
                                    UMProcessDBHelper.getInstance(f67658a).insertEventsInSubProcess(UMFrUtils.getSubProcessName(f67658a), new JSONArray().put(obj));
                                    return;
                                } else {
                                    if (obj != null) {
                                        m65153e(obj);
                                        m65186d();
                                        return;
                                    }
                                    return;
                                }
                            case a.f67705o /* 4356 */:
                                if (obj == null || f67668y == null || f67669z == null) {
                                    return;
                                }
                                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_CHANGE_NOTIFY");
                                String string = "";
                                String string2 = "";
                                if (obj instanceof JSONObject) {
                                    JSONObject jSONObject = (JSONObject) obj;
                                    if (jSONObject.has("uid") && jSONObject.has(C11869f.f67386M)) {
                                        string = jSONObject.getString(C11869f.f67386M);
                                        string2 = jSONObject.getString("uid");
                                    }
                                    m65143a(string2, string);
                                    return;
                                }
                                return;
                            default:
                                switch (i10) {
                                    case 8195:
                                        C11752b.m64425a().m64448a(obj);
                                        return;
                                    case a.f67711u /* 8196 */:
                                        C11752b.m64425a().m64482m();
                                        return;
                                    case a.f67712v /* 8197 */:
                                        C11752b.m64425a().m64480k();
                                        return;
                                    default:
                                        switch (i10) {
                                            case a.f67713w /* 8199 */:
                                            case 8200:
                                                C11752b.m64425a().m64458b(obj);
                                                return;
                                            case a.f67715y /* 8201 */:
                                                C11752b.m64425a().m64458b((Object) null);
                                                return;
                                            default:
                                                switch (i10) {
                                                    case a.f67716z /* 8208 */:
                                                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> receive DELAY_BUILD_ENVELOPE event.");
                                                        Context context = f67658a;
                                                        UMWorkDispatch.sendEvent(context, a.f67684A, CoreProtocol.getInstance(context), null);
                                                        Context context2 = f67658a;
                                                        UMWorkDispatch.sendEvent(context2, a.f67703m, CoreProtocol.getInstance(context2), null);
                                                        return;
                                                    case a.f67684A /* 8209 */:
                                                        m65177a(obj, false);
                                                        return;
                                                    case a.f67685B /* 8210 */:
                                                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> recv BUILD_ENVELOPE_IMMEDIATELY.");
                                                        if (UMUtils.isMainProgress(f67658a) && !(this.f67670b.m65196c() instanceof ReportPolicy.ReportQuasiRealtime)) {
                                                            m65178a(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        switch (i10) {
                                                            case a.f67688E /* 8213 */:
                                                                if (FieldManager.allow(C11996d.f68472E)) {
                                                                    if (DeviceConfig.getGlobleActivity(f67658a) != null) {
                                                                        C11886w.m65233b(f67658a);
                                                                    }
                                                                    Context context3 = f67658a;
                                                                    UMWorkDispatch.sendEventEx(context3, a.f67688E, CoreProtocol.getInstance(context3), null, 5000L);
                                                                    return;
                                                                }
                                                                return;
                                                            case a.f67689F /* 8214 */:
                                                                if (obj != null && (obj instanceof JSONObject)) {
                                                                    String strOptString2 = ((JSONObject) obj).optString(AnalyticsConfig.RTD_START_TIME);
                                                                    String strOptString3 = ((JSONObject) obj).optString(AnalyticsConfig.RTD_PERIOD);
                                                                    String strOptString4 = ((JSONObject) obj).optString("debugkey");
                                                                    if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3) || TextUtils.isEmpty(strOptString4)) {
                                                                        return;
                                                                    }
                                                                    Context context4 = f67658a;
                                                                    String str = AnalyticsConfig.RTD_SP_FILE;
                                                                    C11907b.m65330a(context4, str, AnalyticsConfig.RTD_START_TIME, strOptString2);
                                                                    C11907b.m65330a(f67658a, str, AnalyticsConfig.RTD_PERIOD, strOptString3);
                                                                    C11907b.m65330a(f67658a, str, "debugkey", strOptString4);
                                                                    return;
                                                                }
                                                                return;
                                                            case a.f67690G /* 8215 */:
                                                                C11907b.m65329a(f67658a, AnalyticsConfig.RTD_SP_FILE);
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                        }
                                }
                        }
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m65180b(boolean z10) {
        JSONArray jSONArray;
        JSONObject jSONObjectM65086a = null;
        try {
            jSONObjectM65086a = C11874k.m65073a(f67658a).m65086a(z10);
            if (jSONObjectM65086a == null) {
                jSONObjectM65086a = new JSONObject();
            } else {
                try {
                    boolean zHas = jSONObjectM65086a.has(C11869f.f67453n);
                    jSONObjectM65086a = jSONObjectM65086a;
                    if (zHas) {
                        JSONArray jSONArray2 = jSONObjectM65086a.getJSONArray(C11869f.f67453n);
                        JSONArray jSONArray3 = new JSONArray();
                        int i10 = 0;
                        while (i10 < jSONArray2.length()) {
                            JSONObject jSONObject = (JSONObject) jSONArray2.get(i10);
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(C11869f.f67459t);
                            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(C11869f.f67460u);
                            if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 != null) {
                                jSONObject.put(C11869f.f67459t, jSONArrayOptJSONArray2);
                                jSONObject.remove(C11869f.f67460u);
                            }
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                                    arrayList.add((JSONObject) jSONArrayOptJSONArray.get(i11));
                                }
                                for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                                    arrayList.add((JSONObject) jSONArrayOptJSONArray2.get(i12));
                                }
                                JSONArraySortUtil jSONArraySortUtil = new JSONArraySortUtil();
                                jSONArraySortUtil.setCompareKey(C11869f.f67463x);
                                Collections.sort(arrayList, jSONArraySortUtil);
                                JSONArray jSONArray4 = new JSONArray();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    jSONArray4.put((JSONObject) it.next());
                                }
                                jSONObject.put(C11869f.f67459t, jSONArray4);
                                jSONObject.remove(C11869f.f67460u);
                            }
                            if (jSONObject.has(C11869f.f67459t)) {
                                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(C11869f.f67459t);
                                int i13 = 0;
                                while (i13 < jSONArrayOptJSONArray3.length()) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i13);
                                    if (jSONObject2.has(C11869f.f67463x)) {
                                        jSONObject2.put("ts", jSONObject2.getLong(C11869f.f67463x));
                                        jSONObject2.remove(C11869f.f67463x);
                                    }
                                    i13++;
                                    jSONArray2 = jSONArray2;
                                }
                                jSONArray = jSONArray2;
                                jSONObject.put(C11869f.f67459t, jSONArrayOptJSONArray3);
                                jSONObject.put(C11869f.f67465z, jSONArrayOptJSONArray3.length());
                            } else {
                                jSONArray = jSONArray2;
                                jSONObject.put(C11869f.f67465z, 0);
                            }
                            jSONArray3.put(jSONObject);
                            i10++;
                            jSONArray2 = jSONArray;
                        }
                        jSONObjectM65086a.put(C11869f.f67453n, jSONArray3);
                        jSONObjectM65086a = jSONObjectM65086a;
                    }
                } catch (Exception e10) {
                    MLog.m65567e("merge pages error");
                    e10.printStackTrace();
                    jSONObjectM65086a = jSONObjectM65086a;
                }
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67658a);
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("userlevel", "");
                if (!TextUtils.isEmpty(string)) {
                    jSONObjectM65086a.put("userlevel", string);
                }
            }
            String[] strArrM64490a = C11753c.m64490a(f67658a);
            if (strArrM64490a != null && !TextUtils.isEmpty(strArrM64490a[0]) && !TextUtils.isEmpty(strArrM64490a[1])) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(C11869f.f67386M, strArrM64490a[0]);
                jSONObject3.put("puid", strArrM64490a[1]);
                if (jSONObject3.length() > 0) {
                    JSONObject jSONObject4 = new JSONObject();
                    String strM64485a = C11753c.m64485a();
                    if (strM64485a != null) {
                        jSONObject4.put(C11869f.f67388O, strM64485a);
                    }
                    String strM64491b = C11753c.m64491b();
                    if (strM64491b != null) {
                        jSONObject4.put(C11869f.f67389P, strM64491b);
                    }
                    Map<String, Object> mapM64494c = C11753c.m64494c(f67658a);
                    if (mapM64494c != null && mapM64494c.size() > 0) {
                        for (String str : mapM64494c.keySet()) {
                            jSONObject4.put(str, mapM64494c.get(str));
                        }
                    }
                    if (jSONObject4.length() > 0) {
                        jSONObject3.put("up", jSONObject4);
                    }
                    jSONObjectM65086a.put(C11869f.f67385L, jSONObject3);
                }
            }
            if (ABTest.getService(f67658a).isInTest()) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(ABTest.getService(f67658a).getTestName(), ABTest.getService(f67658a).getGroupInfo());
                jSONObjectM65086a.put(C11869f.f67384K, jSONObject5);
            }
            C11883t.m65206a().m65211a(jSONObjectM65086a, f67658a);
        } catch (Throwable unused) {
        }
        return jSONObjectM65086a;
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.q$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private Map<String, Object> f67724a;

        /* JADX INFO: renamed from: b */
        private String f67725b;

        /* JADX INFO: renamed from: c */
        private String f67726c;

        /* JADX INFO: renamed from: d */
        private long f67727d;

        private d() {
            this.f67724a = null;
            this.f67725b = null;
            this.f67726c = null;
            this.f67727d = 0L;
        }

        /* JADX INFO: renamed from: a */
        public Map<String, Object> m65197a() {
            return this.f67724a;
        }

        /* JADX INFO: renamed from: b */
        public String m65198b() {
            return this.f67726c;
        }

        /* JADX INFO: renamed from: c */
        public String m65199c() {
            return this.f67725b;
        }

        /* JADX INFO: renamed from: d */
        public long m65200d() {
            return this.f67727d;
        }

        public d(String str, Map<String, Object> map, String str2, long j10) {
            this.f67724a = map;
            this.f67725b = str;
            this.f67727d = j10;
            this.f67726c = str2;
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m65160h() {
        try {
            f67668y = UMCrashUtils.class;
            Method declaredMethod = UMCrashUtils.class.getDeclaredMethod("setPuidAndProvider", String.class, String.class);
            if (declaredMethod != null) {
                f67669z = declaredMethod;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.q$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private ReportPolicy.ReportStrategy f67718a = null;

        /* JADX INFO: renamed from: b */
        private int f67719b = -1;

        /* JADX INFO: renamed from: c */
        private int f67720c = -1;

        /* JADX INFO: renamed from: d */
        private int f67721d = -1;

        /* JADX INFO: renamed from: e */
        private int f67722e = -1;

        /* JADX INFO: renamed from: f */
        private ABTest f67723f;

        public c() {
            this.f67723f = null;
            this.f67723f = ABTest.getService(C11880q.f67658a);
        }

        /* JADX INFO: renamed from: a */
        public int[] m65194a(int i10, int i11) {
            int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C11880q.f67658a, "report_policy", C11880q.f67666t)).intValue();
            int iIntValue2 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C11880q.f67658a, "report_interval", C11880q.f67666t)).intValue();
            if (iIntValue == -1 || !ReportPolicy.isValid(iIntValue)) {
                return new int[]{i10, i11};
            }
            if (6 == iIntValue) {
                if (iIntValue2 == -1 || iIntValue2 < 90 || iIntValue2 > 86400) {
                    iIntValue2 = 90;
                }
                return new int[]{iIntValue, iIntValue2 * 1000};
            }
            if (11 != iIntValue) {
                return new int[]{i10, i11};
            }
            if (iIntValue2 == -1 || iIntValue2 < 15 || iIntValue2 > 3600) {
                iIntValue2 = 15;
            }
            return new int[]{iIntValue, iIntValue2 * 1000};
        }

        /* JADX INFO: renamed from: b */
        public void m65195b() {
            Defcon service = Defcon.getService(C11880q.f67658a);
            if (service.isOpen()) {
                ReportPolicy.ReportStrategy reportStrategy = this.f67718a;
                this.f67718a = ((reportStrategy instanceof ReportPolicy.DefconPolicy) && reportStrategy.isValid()) ? this.f67718a : new ReportPolicy.DefconPolicy(StatTracer.getInstance(C11880q.f67658a), service);
            } else {
                int iM65192a = 0;
                boolean z10 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C11880q.f67658a, "integrated_test", C11880q.f67666t)).intValue() == 1;
                if (UMConfigure.isDebugLog() && z10 && !MLog.DEBUG) {
                    UMLog.mutlInfo(C11875l.f67571K, 3, "\\|", null, null);
                }
                if (MLog.DEBUG && z10) {
                    this.f67718a = new ReportPolicy.DebugPolicy(StatTracer.getInstance(C11880q.f67658a));
                } else if (this.f67723f.isInTest() && "RPT".equals(this.f67723f.getTestName())) {
                    if (this.f67723f.getTestPolicy() == 6) {
                        if (Integer.valueOf(UMEnvelopeBuild.imprintProperty(C11880q.f67658a, "test_report_interval", C11880q.f67666t)).intValue() != -1) {
                            iM65192a = m65192a(Constant.RESULT_CODE_90000);
                        } else {
                            iM65192a = this.f67720c;
                            if (iM65192a <= 0) {
                                iM65192a = this.f67722e;
                            }
                        }
                    }
                    this.f67718a = m65191b(this.f67723f.getTestPolicy(), iM65192a);
                } else {
                    int i10 = this.f67721d;
                    int i11 = this.f67722e;
                    int i12 = this.f67719b;
                    if (i12 != -1) {
                        i11 = this.f67720c;
                        i10 = i12;
                    }
                    this.f67718a = m65191b(i10, i11);
                }
            }
            if (UMConfigure.isDebugLog()) {
                try {
                    ReportPolicy.ReportStrategy reportStrategy2 = this.f67718a;
                    if (reportStrategy2 instanceof ReportPolicy.ReportAtLaunch) {
                        UMLog.mutlInfo(C11875l.f67569I, 3, "", null, null);
                        return;
                    }
                    if (reportStrategy2 instanceof ReportPolicy.ReportByInterval) {
                        UMLog.mutlInfo(C11875l.f67570J, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportByInterval) reportStrategy2).getReportInterval() / 1000)});
                    } else if (reportStrategy2 instanceof ReportPolicy.DebugPolicy) {
                        UMLog.mutlInfo(C11875l.f67572L, 3, "", null, null);
                    } else if (reportStrategy2 instanceof ReportPolicy.ReportQuasiRealtime) {
                        UMLog.mutlInfo(C11875l.f67573M, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportQuasiRealtime) reportStrategy2).getReportInterval() / 1000)});
                    }
                } catch (Throwable unused) {
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public ReportPolicy.ReportStrategy m65196c() {
            m65195b();
            return this.f67718a;
        }

        /* JADX INFO: renamed from: a */
        public void m65193a() {
            try {
                int[] iArrM65194a = m65194a(-1, -1);
                this.f67719b = iArrM65194a[0];
                this.f67720c = iArrM65194a[1];
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public int m65192a(int i10) {
            int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(C11880q.f67658a, "test_report_interval", C11880q.f67666t)).intValue();
            return (iIntValue == -1 || iIntValue < 90 || iIntValue > 86400) ? i10 : iIntValue * 1000;
        }

        /* JADX INFO: renamed from: b */
        private ReportPolicy.ReportStrategy m65191b(int i10, int i11) {
            if (i10 == 0) {
                ReportPolicy.ReportStrategy reportStrategy = this.f67718a;
                return reportStrategy instanceof ReportPolicy.ReportRealtime ? reportStrategy : new ReportPolicy.ReportRealtime();
            }
            if (i10 == 1) {
                ReportPolicy.ReportStrategy reportStrategy2 = this.f67718a;
                return reportStrategy2 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy2 : new ReportPolicy.ReportAtLaunch();
            }
            if (i10 == 4) {
                ReportPolicy.ReportStrategy reportStrategy3 = this.f67718a;
                return reportStrategy3 instanceof ReportPolicy.ReportDaily ? reportStrategy3 : new ReportPolicy.ReportDaily(StatTracer.getInstance(C11880q.f67658a));
            }
            if (i10 == 5) {
                ReportPolicy.ReportStrategy reportStrategy4 = this.f67718a;
                return reportStrategy4 instanceof ReportPolicy.ReportWifiOnly ? reportStrategy4 : new ReportPolicy.ReportWifiOnly(C11880q.f67658a);
            }
            if (i10 == 6) {
                ReportPolicy.ReportStrategy reportStrategy5 = this.f67718a;
                if (reportStrategy5 instanceof ReportPolicy.ReportByInterval) {
                    ((ReportPolicy.ReportByInterval) reportStrategy5).setReportInterval(i11);
                    return reportStrategy5;
                }
                return new ReportPolicy.ReportByInterval(StatTracer.getInstance(C11880q.f67658a), i11);
            }
            if (i10 != 8) {
                ReportPolicy.ReportStrategy reportStrategy6 = this.f67718a;
                if (i10 != 11) {
                    return reportStrategy6 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy6 : new ReportPolicy.ReportAtLaunch();
                }
                if (reportStrategy6 instanceof ReportPolicy.ReportQuasiRealtime) {
                    ((ReportPolicy.ReportQuasiRealtime) reportStrategy6).setReportInterval(i11);
                    return reportStrategy6;
                }
                ReportPolicy.ReportQuasiRealtime reportQuasiRealtime = new ReportPolicy.ReportQuasiRealtime();
                reportQuasiRealtime.setReportInterval(i11);
                return reportQuasiRealtime;
            }
            ReportPolicy.ReportStrategy reportStrategy7 = this.f67718a;
            return reportStrategy7 instanceof ReportPolicy.SmartPolicy ? reportStrategy7 : new ReportPolicy.SmartPolicy(StatTracer.getInstance(C11880q.f67658a));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m65184c() {
        m65182b(f67658a);
        m65186d();
        m65178a(true);
    }

    /* JADX INFO: renamed from: c */
    private boolean m65150c(boolean z10) {
        if (m65172s() || AnalyticsConfig.isRealTimeDebugMode()) {
            return true;
        }
        if (this.f67670b == null) {
            this.f67670b = new c();
        }
        this.f67670b.m65193a();
        ReportPolicy.ReportStrategy reportStrategyM65196c = this.f67670b.m65196c();
        boolean zShouldSendMessage = reportStrategyM65196c.shouldSendMessage(z10);
        if (zShouldSendMessage) {
            if (((reportStrategyM65196c instanceof ReportPolicy.ReportByInterval) || (reportStrategyM65196c instanceof ReportPolicy.DebugPolicy) || (reportStrategyM65196c instanceof ReportPolicy.ReportQuasiRealtime)) && m65169p()) {
                m65186d();
            }
            if ((reportStrategyM65196c instanceof ReportPolicy.DefconPolicy) && m65169p()) {
                m65186d();
            }
            if (UMConfigure.isDebugLog()) {
                MLog.m65561d("数据发送策略 : ".concat(reportStrategyM65196c.getClass().getSimpleName()));
            }
        }
        return zShouldSendMessage;
    }

    /* JADX INFO: renamed from: c */
    public void m65185c(Object obj) {
        m65182b(f67658a);
        m65186d();
        if (m65152d(false)) {
            m65163j();
        }
    }

    /* JADX INFO: renamed from: f */
    public long m65189f() {
        SharedPreferences sharedPreferences;
        long jCurrentTimeMillis = 0;
        try {
            Context context = f67658a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return 0L;
            }
            long j10 = sharedPreferences.getLong(f67659l, 0L);
            if (j10 != 0) {
                return j10;
            }
            try {
                jCurrentTimeMillis = System.currentTimeMillis();
                sharedPreferences.edit().putLong(f67659l, jCurrentTimeMillis).commit();
                return jCurrentTimeMillis;
            } catch (Throwable unused) {
                return j10;
            }
        } catch (Throwable unused2) {
            return jCurrentTimeMillis;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m65155f(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                long j10 = jSONObject.getLong("ts");
                m65182b(f67658a);
                m65186d();
                String[] strArrM64490a = C11753c.m64490a(f67658a);
                if (strArrM64490a == null || TextUtils.isEmpty(strArrM64490a[0]) || TextUtils.isEmpty(strArrM64490a[1])) {
                    return;
                }
                C11886w.m65230a().m65238a(f67658a, j10);
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + C11760aa.m64512a().m64526c(f67658a));
                boolean zM65243b = C11886w.m65230a().m65243b(f67658a, j10, false);
                C11753c.m64492b(f67658a);
                C11886w.m65230a().m65237a(f67658a, j10, true);
                if (zM65243b) {
                    C11886w.m65230a().m65241b(f67658a, j10);
                }
            }
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m65569e(" Excepthon  in  onProfileSignOff", th2);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m65158g(Object obj) {
        try {
            m65182b(f67658a);
            m65186d();
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                String string = jSONObject.getString(C11869f.f67386M);
                String string2 = jSONObject.getString("uid");
                long j10 = jSONObject.getLong("ts");
                String[] strArrM64490a = C11753c.m64490a(f67658a);
                if (strArrM64490a != null && string.equals(strArrM64490a[0]) && string2.equals(strArrM64490a[1])) {
                    return;
                }
                C11886w.m65230a().m65238a(f67658a, j10);
                String strM64526c = C11760aa.m64512a().m64526c(f67658a);
                boolean zM65243b = C11886w.m65230a().m65243b(f67658a, j10, false);
                C11753c.m64486a(f67658a, string, string2);
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + strM64526c);
                C11886w.m65230a().m65237a(f67658a, j10, true);
                if (zM65243b) {
                    C11886w.m65230a().m65241b(f67658a, j10);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    private void m65153e(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (2050 == jSONObject.getInt("__t")) {
                if (!m65144a(this.f67679k, this.f67677i)) {
                    return;
                } else {
                    this.f67677i++;
                }
            } else if (2049 == jSONObject.getInt("__t")) {
                if (!m65144a(this.f67679k, this.f67678j)) {
                    return;
                } else {
                    this.f67678j++;
                }
            }
            boolean zIsRealTimeDebugMode = AnalyticsConfig.isRealTimeDebugMode();
            JSONArray jSONArray = this.f67675g;
            if (zIsRealTimeDebugMode) {
                if (jSONArray == null) {
                    this.f67675g = new JSONArray();
                }
                this.f67675g.put(jSONObject);
                C11874k.m65073a(f67658a).m65088a(this.f67675g);
                this.f67675g = new JSONArray();
                return;
            }
            if (jSONArray.length() >= this.f67674f) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>>*** 超过10个事件，事件落库。");
                C11874k.m65073a(f67658a).m65088a(this.f67675g);
                this.f67675g = new JSONArray();
            }
            if (this.f67679k == 0) {
                this.f67679k = System.currentTimeMillis();
            }
            this.f67675g.put(jSONObject);
        } catch (Throwable th2) {
            MLog.m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m65188e() {
        if (m65152d(false)) {
            m65163j();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m65148b(JSONObject jSONObject) {
        JSONObject jSONObjectM65102f;
        if (C11874k.m65073a(UMGlobalContext.getAppContext(f67658a)).m65098c() || (jSONObjectM65102f = C11874k.m65073a(UMGlobalContext.getAppContext(f67658a)).m65102f()) == null) {
            return;
        }
        String strOptString = jSONObjectM65102f.optString("__av");
        String strOptString2 = jSONObjectM65102f.optString("__vc");
        try {
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject.put(C11958b.m65546a("app_version"), UMUtils.getAppVersionName(f67658a));
            } else {
                jSONObject.put(C11958b.m65546a("app_version"), strOptString);
            }
            if (TextUtils.isEmpty(strOptString2)) {
                jSONObject.put(C11958b.m65546a("version_code"), UMUtils.getAppVersionCode(f67658a));
            } else {
                jSONObject.put(C11958b.m65546a("version_code"), strOptString2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m65179b(long j10) {
        if (TextUtils.isEmpty(C11760aa.m64512a().m64527d(UMGlobalContext.getAppContext(f67658a)))) {
            return null;
        }
        JSONObject jSONObjectM65093b = C11874k.m65073a(UMGlobalContext.getAppContext(f67658a)).m65093b(false);
        String[] strArrM64490a = C11753c.m64490a(f67658a);
        if (strArrM64490a != null && !TextUtils.isEmpty(strArrM64490a[0]) && !TextUtils.isEmpty(strArrM64490a[1])) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(C11869f.f67386M, strArrM64490a[0]);
                jSONObject.put("puid", strArrM64490a[1]);
                if (jSONObject.length() > 0) {
                    jSONObjectM65093b.put(C11869f.f67385L, jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        int iM65210a = C11883t.m65206a().m65210a(f67658a);
        if (jSONObjectM65093b.length() == 1 && jSONObjectM65093b.optJSONObject(C11869f.f67385L) != null && iM65210a != 3) {
            return null;
        }
        C11883t.m65206a().m65212b(jSONObjectM65093b, f67658a);
        if (jSONObjectM65093b.length() <= 0 && iM65210a != 3) {
            return null;
        }
        JSONObject jSONObjectM65164k = m65164k();
        if (jSONObjectM65164k != null) {
            m65148b(jSONObjectM65164k);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (iM65210a == 3) {
                jSONObject3.put("analytics", new JSONObject());
            } else if (jSONObjectM65093b.length() > 0) {
                jSONObject3.put("analytics", jSONObjectM65093b);
            }
            if (jSONObjectM65164k != null && jSONObjectM65164k.length() > 0) {
                jSONObject2.put("header", jSONObjectM65164k);
            }
            if (jSONObject3.length() > 0) {
                jSONObject2.put("content", jSONObject3);
            }
            return m65147b(jSONObject2, j10);
        } catch (Throwable unused2) {
            return jSONObject2;
        }
    }

    /* JADX INFO: renamed from: b */
    private JSONObject m65147b(JSONObject jSONObject, long j10) {
        try {
            if (C11882s.m65204a(jSONObject) <= j10) {
                return jSONObject;
            }
            jSONObject = null;
            C11874k.m65073a(f67658a).m65090a(true, false);
            C11874k.m65073a(f67658a).m65094b();
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> Instant session packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m65181b() {
    }

    /* JADX INFO: renamed from: b */
    public void m65183b(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    if (jSONObject.has("exception")) {
                        if (101 == jSONObject.getInt("exception")) {
                            return;
                        }
                        m65156f(jSONObject);
                        return;
                    }
                    m65156f(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m65182b(Context context) {
        try {
            C11874k.m65073a(context).m65100d();
            m65170q();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65174a() {
        if (f67658a != null) {
            synchronized (this.f67683w) {
                try {
                    if (this.f67681u) {
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> network is now available, rebuild instant session data packet.");
                        Context context = f67658a;
                        UMWorkDispatch.sendEvent(context, 4353, CoreProtocol.getInstance(context), null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            synchronized (this.f67683w) {
                try {
                    if (this.f67682v) {
                        Context context2 = f67658a;
                        UMWorkDispatch.sendEvent(context2, a.f67703m, CoreProtocol.getInstance(context2), null);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65143a(String str, String str2) {
        Method method;
        Class<?> cls = f67668y;
        if (cls == null || (method = f67669z) == null) {
            return;
        }
        try {
            method.invoke(cls, str, str2);
        } catch (Throwable unused) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> reflect call setPuidAndProvider method of crash lib failed.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C11880q m65141a(Context context) {
        if (f67658a == null && context != null) {
            f67658a = context.getApplicationContext();
        }
        return b.f67717a;
    }

    /* JADX INFO: renamed from: a */
    public void m65178a(boolean z10) {
        if (m65150c(z10)) {
            if (!(this.f67670b.m65196c() instanceof ReportPolicy.ReportQuasiRealtime)) {
                if (UMEnvelopeBuild.isReadyBuild(f67658a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> constructMessage()");
                    m65163j();
                    return;
                }
                return;
            }
            if (z10) {
                if (UMEnvelopeBuild.isOnline(f67658a)) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> send session start in policy ReportQuasiRealtime.");
                    m65163j();
                    return;
                }
                return;
            }
            if (UMEnvelopeBuild.isReadyBuild(f67658a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> send normal data in policy ReportQuasiRealtime.");
                m65163j();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m65186d() {
        try {
            if (this.f67675g.length() > 0) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>>*** flushMemoryData: 事件落库。");
                C11874k.m65073a(f67658a).m65088a(this.f67675g);
                this.f67675g = new JSONArray();
            }
            PreferenceWrapper.getDefault(f67658a).edit().putLong(f67661n, this.f67679k).putInt(f67664q, this.f67677i).putInt(f67665r, this.f67678j).commit();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m65145a(JSONArray jSONArray) {
        int length = jSONArray.length();
        List listAsList = Arrays.asList("$$_onUMengEnterForeground", "$$_onUMengEnterBackground", "$$_onUMengEnterForegroundInitError");
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null && listAsList.contains(jSONObjectOptJSONObject.optString("id"))) {
                    i10++;
                }
            } catch (Throwable unused) {
            }
        }
        return i10 >= length;
    }

    /* JADX INFO: renamed from: d */
    public void m65187d(Object obj) {
        m65171r();
        m65166m();
        m65167n();
        m65178a(true);
    }

    /* JADX INFO: renamed from: a */
    private boolean m65146a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ekv");
        int length = jSONArrayOptJSONArray.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(itKeys.next());
                    if (jSONArrayOptJSONArray2 != null && m65145a(jSONArrayOptJSONArray2)) {
                        i10++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return i10 >= length;
    }

    /* JADX INFO: renamed from: d */
    private boolean m65152d(boolean z10) {
        if (this.f67670b == null) {
            this.f67670b = new c();
        }
        ReportPolicy.ReportStrategy reportStrategyM65196c = this.f67670b.m65196c();
        if (!(reportStrategyM65196c instanceof ReportPolicy.DefconPolicy)) {
            return true;
        }
        if (z10) {
            return ((ReportPolicy.DefconPolicy) reportStrategyM65196c).shouldSendMessageByInstant();
        }
        return reportStrategyM65196c.shouldSendMessage(false);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m65173a(long j10) {
        if (TextUtils.isEmpty(C11760aa.m64512a().m64527d(f67658a))) {
            return null;
        }
        JSONObject jSONObjectM65180b = m65180b(false);
        int iM65210a = C11883t.m65206a().m65210a(f67658a);
        if (jSONObjectM65180b.length() > 0) {
            if (jSONObjectM65180b.length() == 1) {
                if (jSONObjectM65180b.optJSONObject(C11869f.f67385L) != null && iM65210a != 3) {
                    return null;
                }
                if (!TextUtils.isEmpty(jSONObjectM65180b.optString("userlevel")) && iM65210a != 3) {
                    return null;
                }
            } else if (jSONObjectM65180b.length() == 2 && jSONObjectM65180b.optJSONObject(C11869f.f67385L) != null && !TextUtils.isEmpty(jSONObjectM65180b.optString("userlevel")) && iM65210a != 3) {
                return null;
            }
            String strOptString = jSONObjectM65180b.optString(C11869f.f67453n);
            String strOptString2 = jSONObjectM65180b.optString(C11869f.f67399Z);
            String strOptString3 = jSONObjectM65180b.optString("ekv");
            if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3) && m65146a(jSONObjectM65180b)) {
                return null;
            }
        } else if (iM65210a != 3) {
            return null;
        }
        JSONObject jSONObjectM65165l = m65165l();
        if (jSONObjectM65165l != null) {
            m65149c(jSONObjectM65165l);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (iM65210a == 3) {
                jSONObject2.put("analytics", new JSONObject());
            } else if (jSONObjectM65180b.length() > 0) {
                jSONObject2.put("analytics", jSONObjectM65180b);
            }
            if (jSONObjectM65165l != null && jSONObjectM65165l.length() > 0) {
                jSONObject.put("header", jSONObjectM65165l);
            }
            if (jSONObject2.length() > 0) {
                jSONObject.put("content", jSONObject2);
            }
            return m65142a(jSONObject, j10);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m65142a(JSONObject jSONObject, long j10) {
        try {
            if (C11882s.m65204a(jSONObject) <= j10) {
                return jSONObject;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("header");
            jSONObject2.put(C11869f.f67408aH, C11882s.m65204a(jSONObject));
            jSONObject.put("header", jSONObject2);
            return C11882s.m65205a(f67658a, j10, jSONObject);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m65144a(long j10, int i10) {
        if (j10 == 0) {
            return true;
        }
        if (System.currentTimeMillis() - j10 <= 28800000) {
            return i10 < 5000;
        }
        m65168o();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m65175a(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0) {
                    if (jSONObject.has("exception")) {
                        if (101 == jSONObject.getInt("exception")) {
                            return;
                        }
                        m65159g(jSONObject);
                        return;
                    }
                    m65159g(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65177a(Object obj, boolean z10) {
        if (z10) {
            if (m65152d(true)) {
                m65162i();
            }
        } else if (UMEnvelopeBuild.isOnline(f67658a) && m65152d(true)) {
            m65162i();
        }
    }
}
