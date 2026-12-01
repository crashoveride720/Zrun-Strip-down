package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11832cq;
import com.umeng.analytics.pro.C11869f;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.C11936c;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.stateless.C11953a;
import com.umeng.commonsdk.stateless.C11954b;
import com.umeng.commonsdk.stateless.C11956d;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.C11970f;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C11995c;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11958b {

    /* JADX INFO: renamed from: a */
    public static String f68226a = null;

    /* JADX INFO: renamed from: b */
    public static String f68227b = "";

    /* JADX INFO: renamed from: c */
    private static final String f68228c = "EnvelopeManager";

    /* JADX INFO: renamed from: d */
    private static final String f68229d = "debug.umeng.umTaskId";

    /* JADX INFO: renamed from: e */
    private static final String f68230e = "debug.umeng.umCaseId";

    /* JADX INFO: renamed from: f */
    private static final String f68231f = "empty";

    /* JADX INFO: renamed from: g */
    private static String f68232g = "";

    /* JADX INFO: renamed from: h */
    private static String f68233h = "";

    /* JADX INFO: renamed from: i */
    private static String f68234i;

    /* JADX INFO: renamed from: j */
    private static Map<String, String> f68235j;

    /* JADX INFO: renamed from: l */
    private static boolean f68236l;

    /* JADX INFO: renamed from: k */
    private int f68237k = 0;

    static {
        HashMap map = new HashMap();
        f68235j = map;
        map.put("header", "#h");
        f68235j.put("sdk_type", "#sdt");
        f68235j.put(C11807bt.f67006Q, "#ac");
        f68235j.put("device_model", "#dm");
        f68235j.put(C11807bt.f67099g, "#umid");
        f68235j.put(C11807bt.f67116x, C11807bt.f67116x);
        f68235j.put(C11807bt.f67003N, "#lang");
        f68235j.put("device_type", "#dt");
        f68235j.put(C11807bt.f67118z, "#rl");
        f68235j.put(C11807bt.f66997H, "#dmf");
        f68235j.put(C11807bt.f66999J, "#dn");
        f68235j.put("platform_version", "#pv");
        f68235j.put("font_size_setting", "#fss");
        f68235j.put("os_version", "#ov");
        f68235j.put(C11807bt.f66998I, "#did");
        f68235j.put("platform_sdk_version", "#psv");
        f68235j.put(C11807bt.f66995F, "#db");
        f68235j.put("appkey", "#ak");
        f68235j.put(C11807bt.f67014Y, "#itr");
        f68235j.put("id_type", "#it");
        f68235j.put("uuid", "#ud");
        f68235j.put("device_id", "#dd");
        f68235j.put(C11807bt.f67013X, "#imp");
        f68235j.put("sdk_version", "#sv");
        f68235j.put("st", "#st");
        f68235j.put("analytics", "#a");
        f68235j.put(C11807bt.f67107o, "#pkg");
        f68235j.put(C11807bt.f67108p, "#sig");
        f68235j.put(C11807bt.f67109q, "#sis1");
        f68235j.put(C11807bt.f67110r, "#sis");
        f68235j.put("app_version", "#av");
        f68235j.put("version_code", "#vc");
        f68235j.put(C11807bt.f67114v, "#imd");
        f68235j.put(C11807bt.f66991B, "#mnc");
        f68235j.put(C11807bt.f66994E, "#boa");
        f68235j.put(C11807bt.f66996G, "#mant");
        f68235j.put(C11807bt.f67002M, "#tz");
        f68235j.put(C11807bt.f67004O, "#ct");
        f68235j.put(C11807bt.f67005P, "#car");
        f68235j.put(C11807bt.f67111s, "#disn");
        f68235j.put("network_type", "#nt");
        f68235j.put(C11807bt.f67069b, "#cv");
        f68235j.put(C11807bt.f67096d, "#mv");
        f68235j.put(C11807bt.f67095c, "#cot");
        f68235j.put(C11807bt.f67097e, "#mod");
        f68235j.put(C11807bt.f67052aj, "#al");
        f68235j.put("session_id", "#sid");
        f68235j.put(C11807bt.f67008S, "#ip");
        f68235j.put(C11807bt.f67010U, "#sre");
        f68235j.put(C11807bt.f67011V, "#fre");
        f68235j.put(C11807bt.f67012W, "#ret");
        f68235j.put("channel", "#chn");
        f68235j.put("wrapper_type", "#wt");
        f68235j.put("wrapper_version", "#wv");
        f68235j.put(C11807bt.f67071bb, "#tsv");
        f68235j.put(C11807bt.f67072bc, "#rps");
        f68235j.put(C11807bt.f67077bh, "#mov");
        f68235j.put(C11869f.f67448i, "#vt");
        f68235j.put("secret", "#sec");
        f68235j.put(C11869f.f67428an, "#prv");
        f68235j.put(C11869f.f67451l, "#$prv");
        f68235j.put(C11869f.f67452m, "#uda");
        f68235j.put(C11807bt.f67016a, "#tok");
        f68235j.put(C11807bt.f67036aT, "#iv");
        f68235j.put(C11807bt.f67007R, "#ast");
        f68235j.put("backstate", "#bst");
        f68235j.put("zdata_ver", "#zv");
        f68235j.put("zdata_req_ts", "#zrt");
        f68235j.put("app_b_v", "#bv");
        f68235j.put("zdata", "#zta");
        f68235j.put(C11807bt.f67058ap, "#mt");
        f68235j.put(C11807bt.f67055am, "#zsv");
        f68235j.put("others_OS", "#oos");
    }

    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String, org.json.JSONObject] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:153:0x0410
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: a */
    private static org.json.JSONObject m65548a(android.content.Context r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.C11958b.m65548a(android.content.Context, java.lang.String, boolean):org.json.JSONObject");
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m65556b(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        Context context2;
        Throwable th2;
        Envelope envelopeM65545a;
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(m65546a("header"), new JSONObject());
            try {
                if (m65552b()) {
                    jSONObject.put("umTaskId", f68232g);
                    jSONObject.put("umCaseId", f68233h);
                }
            } catch (Throwable unused) {
            }
            if (jSONObject != null) {
                try {
                    jSONObject3 = m65549a(jSONObject3, jSONObject);
                } catch (Throwable th3) {
                    th2 = th3;
                    context2 = context;
                }
            }
            if (jSONObject3 != null && jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null && (next instanceof String)) {
                        String str2 = next;
                        if (jSONObject2.opt(str2) != null) {
                            try {
                                jSONObject3.put(str2, jSONObject2.opt(str2));
                            } catch (Exception unused2) {
                            }
                        }
                    }
                }
            }
            if (jSONObject3 != null && DataHelper.largeThanMaxSize(jSONObject3.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
                }
                return m65547a(113, jSONObject3);
            }
            if (jSONObject3 != null) {
                envelopeM65545a = m65545a(context, jSONObject3.toString().getBytes());
                if (envelopeM65545a == null) {
                    return m65547a(111, jSONObject3);
                }
            } else {
                envelopeM65545a = null;
            }
            Envelope envelope = envelopeM65545a;
            if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return m65547a(114, jSONObject3);
            }
            context2 = context;
            try {
                int iM65543a = m65543a(context2, envelope, "z==1.2.0", DeviceConfig.getAppVersionName(context), str);
                if (iM65543a != 0) {
                    return m65547a(iM65543a, jSONObject3);
                }
                if (ULog.DEBUG) {
                    Log.i(f68228c, "constructHeader size is " + jSONObject3.toString().getBytes().length);
                }
                return jSONObject3;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            context2 = context;
        }
        th2 = th;
        UMCrashManager.reportCrash(context2, th2);
        return m65547a(110, new JSONObject());
    }

    /* JADX INFO: renamed from: b */
    private static boolean m65552b() {
        f68232g = UMUtils.getSystemProperty(f68229d, "");
        f68233h = UMUtils.getSystemProperty(f68230e, "");
        return (!TextUtils.isEmpty(f68232g) && !f68231f.equals(f68232g)) && (!TextUtils.isEmpty(f68233h) && !f68231f.equals(f68233h));
    }

    /* JADX INFO: renamed from: b */
    private static int[] m65553b(Context context) {
        int[] iArr = new int[3];
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(C11936c.f68128a, 0);
            if (sharedPreferences != null) {
                iArr[0] = sharedPreferences.getInt(C11936c.f68129b, 0);
                iArr[1] = sharedPreferences.getInt(C11936c.f68130c, 0);
                iArr[2] = sharedPreferences.getInt("policyGrantResult", 0);
            }
        } catch (Throwable unused) {
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public static void m65550a() {
        if (f68234i != null) {
            f68234i = null;
            C11970f.m65680a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m65544a(Context context) {
        long j10 = DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX - DataHelper.ENVELOPE_EXTRA_LENGTH;
        if (ULog.DEBUG) {
            Log.i(f68228c, "free size is " + j10);
        }
        return j10;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m65547a(int i10, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("exception", i10);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("exception", i10);
        } catch (Exception unused2) {
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m65555a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3) {
        JSONObject jSONObject3;
        String strSubstring;
        Envelope envelope;
        JSONObject jSONObjectOptJSONObject;
        if (ULog.DEBUG && jSONObject != null && jSONObject2 != null) {
            Log.i(f68228c, "headerJSONObject size is " + jSONObject.toString().getBytes().length);
            Log.i(f68228c, "bodyJSONObject size is " + jSONObject2.toString().getBytes().length);
        }
        if (context != null && jSONObject2 != null) {
            try {
                boolean z10 = jSONObject2.has("analytics") && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("analytics")) != null && jSONObjectOptJSONObject.has(C11869f.f67453n);
                String str4 = str2;
                JSONObject jSONObjectM65548a = m65548a(context, str4, z10);
                if (jSONObjectM65548a != null && jSONObject != null) {
                    jSONObjectM65548a = m65549a(jSONObjectM65548a, jSONObject);
                }
                JSONObject jSONObject4 = jSONObjectM65548a;
                if (jSONObject4 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (next != null && (next instanceof String)) {
                            String str5 = next;
                            if (jSONObject2.opt(str5) != null) {
                                try {
                                    jSONObject4.put(m65546a(str5), jSONObject2.opt(str5));
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = C11807bt.f67030aN;
                }
                String str6 = TextUtils.isEmpty(str3) ? "1.0.0" : str3;
                if (jSONObject4 != null) {
                    strSubstring = str4 + "==" + str6 + "&=";
                    if (TextUtils.isEmpty(strSubstring)) {
                        return m65547a(101, jSONObject4);
                    }
                    if (strSubstring.endsWith("&=")) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                    }
                } else {
                    strSubstring = null;
                }
                if (jSONObject4 != null) {
                    try {
                        C11970f c11970fM65679a = C11970f.m65679a(context);
                        if (c11970fM65679a != null) {
                            c11970fM65679a.m65687b();
                            String strEncodeToString = Base64.encodeToString(new C11832cq().m64905a(c11970fM65679a.m65688c()), 0);
                            if (!TextUtils.isEmpty(strEncodeToString)) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject(m65546a("header"));
                                jSONObject5.put(m65546a(C11807bt.f67014Y), strEncodeToString);
                                jSONObject4.put(m65546a("header"), jSONObject5);
                            }
                        }
                    } catch (Exception unused2) {
                    }
                }
                if (jSONObject4 != null && DataHelper.largeThanMaxSize(jSONObject4.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                    SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
                    }
                    return m65547a(113, jSONObject4);
                }
                if (jSONObject4 != null) {
                    Envelope envelopeM65545a = m65545a(context, jSONObject4.toString().getBytes());
                    if (envelopeM65545a == null) {
                        return m65547a(111, jSONObject4);
                    }
                    envelope = envelopeM65545a;
                } else {
                    envelope = null;
                }
                if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                    return m65547a(114, jSONObject4);
                }
                int iM65543a = m65543a(context, envelope, strSubstring, jSONObject4 != null ? jSONObject4.optJSONObject(m65546a("header")).optString(m65546a("app_version")) : null, str);
                if (iM65543a != 0) {
                    return m65547a(iM65543a, jSONObject4);
                }
                if (ULog.DEBUG) {
                    Log.i(f68228c, "constructHeader size is " + jSONObject4.toString().getBytes().length);
                }
                if (!strSubstring.startsWith("z") && !strSubstring.startsWith(C11807bt.f67025aI) && !strSubstring.startsWith(C11807bt.f67031aO) && !strSubstring.startsWith(C11807bt.f67018aB) && !C11954b.m65500a()) {
                    new C11954b(context);
                    C11954b.m65501b();
                }
                return jSONObject4;
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(context, th2);
                if (jSONObject != null) {
                    try {
                        JSONObject jSONObject6 = new JSONObject();
                        try {
                            jSONObject6.put("header", jSONObject);
                        } catch (JSONException unused3) {
                        } catch (Exception e10) {
                            e = e10;
                            jSONObject3 = jSONObject6;
                            UMCrashManager.reportCrash(context, e);
                            return m65547a(110, jSONObject3);
                        }
                        jSONObject3 = jSONObject6;
                    } catch (Exception e11) {
                        e = e11;
                        jSONObject3 = null;
                    }
                } else {
                    jSONObject3 = null;
                }
                if (jSONObject3 == null) {
                    try {
                        jSONObject3 = new JSONObject();
                    } catch (Exception e12) {
                        e = e12;
                        UMCrashManager.reportCrash(context, e);
                        return m65547a(110, jSONObject3);
                    }
                }
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (next2 != null && (next2 instanceof String)) {
                        String str7 = next2;
                        if (jSONObject2.opt(str7) != null) {
                            try {
                                jSONObject3.put(str7, jSONObject2.opt(str7));
                            } catch (Exception unused4) {
                            }
                        }
                    }
                }
                return m65547a(110, jSONObject3);
            }
        }
        return m65547a(110, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m65554a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        Context context2;
        Throwable th2;
        Envelope envelopeM65545a;
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(m65546a("header"), new JSONObject());
            if (jSONObject != null) {
                try {
                    jSONObject3 = m65549a(jSONObject3, jSONObject);
                } catch (Throwable th3) {
                    th2 = th3;
                    context2 = context;
                    UMCrashManager.reportCrash(context2, th2);
                    return m65547a(110, new JSONObject());
                }
            }
            if (jSONObject3 != null && jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null && (next instanceof String)) {
                        String str2 = next;
                        if (jSONObject2.opt(str2) != null) {
                            try {
                                jSONObject3.put(str2, jSONObject2.opt(str2));
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            if (jSONObject3 != null && DataHelper.largeThanMaxSize(jSONObject3.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
                }
                return m65547a(113, jSONObject3);
            }
            if (jSONObject3 != null) {
                envelopeM65545a = m65545a(context, jSONObject3.toString().getBytes());
                if (envelopeM65545a == null) {
                    return m65547a(111, jSONObject3);
                }
            } else {
                envelopeM65545a = null;
            }
            Envelope envelope = envelopeM65545a;
            if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return m65547a(114, jSONObject3);
            }
            context2 = context;
            try {
                int iM65543a = m65543a(context2, envelope, "h==1.2.0", "", str);
                if (iM65543a != 0) {
                    return m65547a(iM65543a, jSONObject3);
                }
                if (ULog.DEBUG) {
                    Log.i(f68228c, "constructHeader size is " + jSONObject3.toString().getBytes().length);
                }
                return jSONObject3;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                UMCrashManager.reportCrash(context2, th2);
                return m65547a(110, new JSONObject());
            }
        } catch (Throwable th5) {
            th = th5;
            context2 = context;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m65546a(String str) {
        return f68235j.containsKey(str) ? f68235j.get(str) : str;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m65549a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null && jSONObject.opt(m65546a("header")) != null && (jSONObject.opt(m65546a("header")) instanceof JSONObject)) {
            JSONObject jSONObject3 = (JSONObject) jSONObject.opt(m65546a("header"));
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && (next instanceof String)) {
                    String str = next;
                    if (jSONObject2.opt(str) != null) {
                        try {
                            jSONObject3.put(str, jSONObject2.opt(str));
                            if (str.equals(m65546a(C11869f.f67448i)) && (jSONObject2.opt(str) instanceof Integer)) {
                                this.f68237k = ((Integer) jSONObject2.opt(str)).intValue();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private Envelope m65545a(Context context, byte[] bArr) {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, "codex", null);
        int iIntValue = -1;
        try {
            if (!TextUtils.isEmpty(strImprintProperty)) {
                iIntValue = Integer.valueOf(strImprintProperty).intValue();
            }
        } catch (NumberFormatException e10) {
            UMCrashManager.reportCrash(context, e10);
        }
        if (iIntValue == 0) {
            return Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        if (iIntValue == 1) {
            return Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        if (f68236l) {
            return Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        return Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
    }

    /* JADX INFO: renamed from: a */
    private int m65543a(Context context, Envelope envelope, String str, String str2, String str3) {
        if (context == null || envelope == null || TextUtils.isEmpty(str)) {
            return 101;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = DeviceConfig.getAppVersionName(context);
        }
        String strM65532b = C11956d.m65532b(str3);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("&&");
        sb2.append(str2);
        sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
        sb2.append(System.currentTimeMillis());
        sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
        sb2.append(strM65532b);
        sb2.append(".log");
        byte[] binary = envelope.toBinary();
        if (C11995c.m65924a()) {
            return str.startsWith(C11807bt.f67029aM) ? UMFrUtils.saveEnvelopeFile(context, sb2.toString(), binary) : UMErrorCode.E_UM_BE_ERROR_WORK_MODE;
        }
        if (str.startsWith(C11807bt.f67029aM)) {
            return UMErrorCode.E_UM_BE_ERROR_WORK_MODE;
        }
        if (!str.startsWith("z") && !str.startsWith(C11807bt.f67025aI) && !str.startsWith(C11807bt.f67018aB) && !str.startsWith(C11807bt.f67031aO)) {
            return C11956d.m65522a(context, C11953a.f68198f, sb2.toString(), binary);
        }
        return UMFrUtils.saveEnvelopeFile(context, sb2.toString(), binary);
    }

    /* JADX INFO: renamed from: a */
    public static void m65551a(boolean z10) {
        f68236l = z10;
    }
}
