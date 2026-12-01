package com.umeng.analytics;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.filter.C11754a;
import com.umeng.analytics.filter.C11755b;
import com.umeng.analytics.pro.C11760aa;
import com.umeng.analytics.pro.C11869f;
import com.umeng.analytics.pro.C11874k;
import com.umeng.analytics.pro.C11875l;
import com.umeng.analytics.pro.C11876m;
import com.umeng.analytics.pro.C11877n;
import com.umeng.analytics.pro.C11878o;
import com.umeng.analytics.pro.C11880q;
import com.umeng.analytics.pro.C11881r;
import com.umeng.analytics.pro.C11884u;
import com.umeng.analytics.pro.C11886w;
import com.umeng.analytics.pro.C11887x;
import com.umeng.analytics.pro.InterfaceC11879p;
import com.umeng.analytics.pro.InterfaceC11885v;
import com.umeng.common.ISysListener;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C11996d;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11752b implements InterfaceC11879p, InterfaceC11885v {

    /* JADX INFO: renamed from: A */
    private static final String f66718A = "umsp_2";

    /* JADX INFO: renamed from: B */
    private static final String f66719B = "umsp_3";

    /* JADX INFO: renamed from: C */
    private static final String f66720C = "umsp_4";

    /* JADX INFO: renamed from: D */
    private static final String f66721D = "umsp_5";

    /* JADX INFO: renamed from: a */
    private static Context f66722a = null;

    /* JADX INFO: renamed from: h */
    private static final String f66723h = "sp_uapp";

    /* JADX INFO: renamed from: i */
    private static final String f66724i = "prepp_uapp";

    /* JADX INFO: renamed from: o */
    private static final int f66725o = 128;

    /* JADX INFO: renamed from: p */
    private static final int f66726p = 256;

    /* JADX INFO: renamed from: q */
    private static String f66727q = "";

    /* JADX INFO: renamed from: r */
    private static String f66728r = "";

    /* JADX INFO: renamed from: t */
    private static final String f66730t = "ekv_bl_ver";

    /* JADX INFO: renamed from: w */
    private static final String f66732w = "ekv_wl_ver";

    /* JADX INFO: renamed from: z */
    private static final String f66733z = "umsp_1";

    /* JADX INFO: renamed from: b */
    private ISysListener f66734b;

    /* JADX INFO: renamed from: c */
    private C11881r f66735c;

    /* JADX INFO: renamed from: d */
    private C11887x f66736d;

    /* JADX INFO: renamed from: e */
    private C11876m f66737e;

    /* JADX INFO: renamed from: f */
    private C11886w f66738f;

    /* JADX INFO: renamed from: g */
    private C11877n f66739g;

    /* JADX INFO: renamed from: j */
    private boolean f66740j;

    /* JADX INFO: renamed from: k */
    private volatile JSONObject f66741k;

    /* JADX INFO: renamed from: l */
    private volatile JSONObject f66742l;

    /* JADX INFO: renamed from: m */
    private volatile JSONObject f66743m;

    /* JADX INFO: renamed from: n */
    private boolean f66744n;

    /* JADX INFO: renamed from: u */
    private C11754a f66745u;

    /* JADX INFO: renamed from: x */
    private C11755b f66746x;

    /* JADX INFO: renamed from: y */
    private C11878o f66747y;

    /* JADX INFO: renamed from: s */
    private static final String f66729s = C11869f.f67432ar;

    /* JADX INFO: renamed from: v */
    private static final String f66731v = C11869f.f67433as;

    /* JADX INFO: renamed from: com.umeng.analytics.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11752b f66748a = new C11752b();

        private a() {
        }
    }

    static {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            f66722a = appContext.getApplicationContext();
        }
    }

    private C11752b() {
        this.f66735c = new C11881r();
        this.f66736d = new C11887x();
        this.f66737e = new C11876m();
        this.f66738f = C11886w.m65230a();
        this.f66739g = null;
        this.f66740j = false;
        this.f66741k = null;
        this.f66742l = null;
        this.f66743m = null;
        this.f66744n = false;
        this.f66745u = null;
        this.f66746x = null;
        this.f66747y = null;
        this.f66735c.m65202a(this);
    }

    /* JADX INFO: renamed from: b */
    private void m64427b(String str, Object obj) {
        try {
            if (this.f66741k == null) {
                this.f66741k = new JSONObject();
            }
            int i10 = 0;
            if (!obj.getClass().isArray()) {
                if (!(obj instanceof List)) {
                    if ((obj instanceof String) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Short)) {
                        this.f66741k.put(str, obj);
                        return;
                    }
                    return;
                }
                List list = (List) obj;
                JSONArray jSONArray = new JSONArray();
                while (i10 < list.size()) {
                    Object obj2 = list.get(i10);
                    if ((obj2 instanceof String) || (obj2 instanceof Long) || (obj2 instanceof Integer) || (obj2 instanceof Float) || (obj2 instanceof Double) || (obj2 instanceof Short)) {
                        jSONArray.put(list.get(i10));
                    }
                    i10++;
                }
                this.f66741k.put(str, jSONArray);
                return;
            }
            if (obj instanceof String[]) {
                String[] strArr = (String[]) obj;
                if (strArr.length > 10) {
                    return;
                }
                JSONArray jSONArray2 = new JSONArray();
                while (i10 < strArr.length) {
                    String str2 = strArr[i10];
                    if (str2 != null && !HelperUtils.checkStrLen(str2, 256)) {
                        jSONArray2.put(strArr[i10]);
                    }
                    i10++;
                }
                this.f66741k.put(str, jSONArray2);
                return;
            }
            if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                JSONArray jSONArray3 = new JSONArray();
                while (i10 < jArr.length) {
                    jSONArray3.put(jArr[i10]);
                    i10++;
                }
                this.f66741k.put(str, jSONArray3);
                return;
            }
            if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                JSONArray jSONArray4 = new JSONArray();
                while (i10 < iArr.length) {
                    jSONArray4.put(iArr[i10]);
                    i10++;
                }
                this.f66741k.put(str, jSONArray4);
                return;
            }
            if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                JSONArray jSONArray5 = new JSONArray();
                while (i10 < fArr.length) {
                    jSONArray5.put(fArr[i10]);
                    i10++;
                }
                this.f66741k.put(str, jSONArray5);
                return;
            }
            if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                JSONArray jSONArray6 = new JSONArray();
                while (i10 < dArr.length) {
                    jSONArray6.put(dArr[i10]);
                    i10++;
                }
                this.f66741k.put(str, jSONArray6);
                return;
            }
            if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                JSONArray jSONArray7 = new JSONArray();
                while (i10 < sArr.length) {
                    jSONArray7.put((int) sArr[i10]);
                    i10++;
                }
                this.f66741k.put(str, jSONArray7);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m64428c(String str, Object obj) {
        int length;
        try {
            if (TextUtils.isEmpty(str)) {
                MLog.m65567e("key is " + str + ", please check key, illegal");
                return false;
            }
            try {
                length = str.getBytes("UTF-8").length;
            } catch (UnsupportedEncodingException unused) {
                length = 0;
            }
            if (length > 128) {
                MLog.m65567e("key length is " + length + ", please check key, illegal");
                return false;
            }
            if (obj instanceof String) {
                if (((String) obj).getBytes("UTF-8").length <= 256) {
                    return true;
                }
                MLog.m65567e("value length is " + ((String) obj).getBytes("UTF-8").length + ", please check value, illegal");
                return false;
            }
            if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float)) {
                return true;
            }
            MLog.m65567e("value is " + obj + ", please check value, type illegal");
            return false;
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m64439a(Context context, String str, Object obj) {
        int i10 = 0;
        try {
            if (context == null) {
                UMLog.m65373aq(C11875l.f67593af, 0, "\\|");
                return;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("registerSuperProperty can not be called in child process");
                return;
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            if (!TextUtils.isEmpty(str) && obj != null) {
                if (!str.equals(f66733z) && !str.equals(f66718A) && !str.equals(f66719B) && !str.equals(f66720C) && !str.equals(f66721D)) {
                    MLog.m65567e("property name is " + str + ", please check key, must be correct!");
                    return;
                }
                if ((obj instanceof String) && !HelperUtils.checkStrLen(obj.toString(), 256)) {
                    MLog.m65567e("property value is " + obj + ", please check value, lawless!");
                    return;
                }
                try {
                    if (this.f66741k == null) {
                        this.f66741k = new JSONObject();
                    }
                    if (!obj.getClass().isArray()) {
                        if (!(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Short)) {
                            MLog.m65567e("please check value, illegal type!");
                            return;
                        }
                        this.f66741k.put(str, obj);
                    } else if (obj instanceof String[]) {
                        String[] strArr = (String[]) obj;
                        if (strArr.length > 10) {
                            MLog.m65567e("please check value, size is " + strArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray = new JSONArray();
                        while (i10 < strArr.length) {
                            String str2 = strArr[i10];
                            if (str2 != null && HelperUtils.checkStrLen(str2, 256)) {
                                jSONArray.put(strArr[i10]);
                                i10++;
                            }
                            MLog.m65567e("please check value, length is " + strArr[i10].length() + ", overlength 256!");
                            return;
                        }
                        this.f66741k.put(str, jSONArray);
                    } else if (obj instanceof long[]) {
                        long[] jArr = (long[]) obj;
                        if (jArr.length > 10) {
                            MLog.m65567e("please check value, size is " + jArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        while (i10 < jArr.length) {
                            jSONArray2.put(jArr[i10]);
                            i10++;
                        }
                        this.f66741k.put(str, jSONArray2);
                    } else if (obj instanceof int[]) {
                        int[] iArr = (int[]) obj;
                        if (iArr.length > 10) {
                            MLog.m65567e("please check value, size is " + iArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray3 = new JSONArray();
                        while (i10 < iArr.length) {
                            jSONArray3.put(iArr[i10]);
                            i10++;
                        }
                        this.f66741k.put(str, jSONArray3);
                    } else if (obj instanceof float[]) {
                        float[] fArr = (float[]) obj;
                        if (fArr.length > 10) {
                            MLog.m65567e("please check value, size is " + fArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray4 = new JSONArray();
                        while (i10 < fArr.length) {
                            jSONArray4.put(fArr[i10]);
                            i10++;
                        }
                        this.f66741k.put(str, jSONArray4);
                    } else if (obj instanceof double[]) {
                        double[] dArr = (double[]) obj;
                        if (dArr.length > 10) {
                            MLog.m65567e("please check value, size is " + dArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray5 = new JSONArray();
                        while (i10 < dArr.length) {
                            jSONArray5.put(dArr[i10]);
                            i10++;
                        }
                        this.f66741k.put(str, jSONArray5);
                    } else {
                        if (!(obj instanceof short[])) {
                            MLog.m65567e("please check value, illegal type!");
                            return;
                        }
                        short[] sArr = (short[]) obj;
                        if (sArr.length > 10) {
                            MLog.m65567e("please check value, size is " + sArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray6 = new JSONArray();
                        while (i10 < sArr.length) {
                            jSONArray6.put((int) sArr[i10]);
                            i10++;
                        }
                        this.f66741k.put(str, jSONArray6);
                    }
                } catch (Throwable unused) {
                }
                Context context2 = f66722a;
                UMWorkDispatch.sendEvent(context2, 8195, CoreProtocol.getInstance(context2), this.f66741k.toString());
                return;
            }
            UMLog.m65373aq(C11875l.f67594ag, 0, "\\|");
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m64466d(Context context, String str) {
        try {
            if (context == null) {
                UMLog.m65373aq(C11875l.f67595ah, 0, "\\|");
                return;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("unregisterSuperProperty can not be called in child process");
                return;
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            if (TextUtils.isEmpty(str)) {
                UMLog.m65373aq(C11875l.f67594ag, 0, "\\|");
                return;
            }
            if (!str.equals(f66733z) && !str.equals(f66718A) && !str.equals(f66719B) && !str.equals(f66720C) && !str.equals(f66721D)) {
                MLog.m65567e("please check key or value, must be correct!");
                return;
            }
            if (this.f66741k == null) {
                this.f66741k = new JSONObject();
            }
            if (this.f66741k.has(str)) {
                this.f66741k.remove(str);
                Context context2 = f66722a;
                UMWorkDispatch.sendEvent(context2, C11880q.a.f67712v, CoreProtocol.getInstance(context2), str);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized Object m64468e(Context context, String str) {
        try {
            if (context == null) {
                UMLog.m65373aq(C11875l.f67596ai, 0, "\\|");
                return null;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("getSuperProperty can not be called in child process");
                return null;
            }
            if (TextUtils.isEmpty(str)) {
                UMLog.m65373aq(C11875l.f67594ag, 0, "\\|");
                return null;
            }
            if (!str.equals(f66733z) && !str.equals(f66718A) && !str.equals(f66719B) && !str.equals(f66720C) && !str.equals(f66721D)) {
                MLog.m65567e("please check key or value, must be correct!");
                return null;
            }
            if (this.f66741k == null) {
                this.f66741k = new JSONObject();
            } else if (this.f66741k.has(str)) {
                return this.f66741k.opt(str);
            }
            return null;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m64473f(Context context, String str) {
        try {
            if (context == null) {
                UMLog.m65373aq(C11875l.f67601an, 0, "\\|");
                return;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("unregisterPreProperty can not be called in child process");
                return;
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            if (this.f66743m == null) {
                this.f66743m = new JSONObject();
            }
            if (str != null && str.length() > 0) {
                if (this.f66743m.has(str)) {
                    this.f66743m.remove(str);
                    Context context2 = f66722a;
                    UMWorkDispatch.sendEvent(context2, 8200, CoreProtocol.getInstance(context2), this.f66743m.toString());
                } else if (UMConfigure.isDebugLog()) {
                    UMLog.m65373aq(C11875l.f67602ao, 0, "\\|");
                }
                return;
            }
            MLog.m65567e("please check propertics, property is null!");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m64475g(Context context) {
        try {
            if (context == null) {
                UMLog.m65373aq(C11875l.f67603ap, 0, "\\|");
                return;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("clearPreProperties can not be called in child process");
                return;
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            if (this.f66743m.length() > 0) {
                Context context2 = f66722a;
                UMWorkDispatch.sendEvent(context2, C11880q.a.f67715y, CoreProtocol.getInstance(context2), null);
            }
            this.f66743m = new JSONObject();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized JSONObject m64476h(Context context) {
        try {
            if (context == null) {
                UMLog.m65373aq(C11875l.f67604aq, 0, "\\|");
                return null;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("getPreProperties can not be called in child process");
                return null;
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            if (this.f66743m == null) {
                this.f66743m = new JSONObject();
            }
            JSONObject jSONObject = new JSONObject();
            if (this.f66743m.length() > 0) {
                try {
                    jSONObject = new JSONObject(this.f66743m.toString());
                } catch (JSONException unused) {
                }
            }
            return jSONObject;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m64478i() {
        try {
            Context context = f66722a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m65567e("onEndSessionInternal can not be called in child process");
                    return;
                }
                Context context2 = f66722a;
                UMWorkDispatch.sendEvent(context2, 4104, CoreProtocol.getInstance(context2), Long.valueOf(System.currentTimeMillis()));
                Context context3 = f66722a;
                UMWorkDispatch.sendEvent(context3, 4100, CoreProtocol.getInstance(context3), null);
                Context context4 = f66722a;
                UMWorkDispatch.sendEvent(context4, 4099, CoreProtocol.getInstance(context4), null);
                Context context5 = f66722a;
                UMWorkDispatch.sendEvent(context5, 4105, CoreProtocol.getInstance(context5), null);
            }
        } catch (Throwable unused) {
        }
        ISysListener iSysListener = this.f66734b;
        if (iSysListener != null) {
            iSysListener.onAppPause();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m64479j() {
        try {
            Context context = f66722a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m65567e("onProfileSignOff can not be called in child process");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", jCurrentTimeMillis);
            Context context2 = f66722a;
            UMWorkDispatch.sendEvent(context2, 4102, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f66722a;
            UMWorkDispatch.sendEvent(context3, C11880q.a.f67705o, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m65569e(" Excepthon  in  onProfileSignOff", th2);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m64480k() {
        try {
            Context context = f66722a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m65567e("unregisterSuperPropertyByCoreProtocol can not be called in child process");
                return;
            }
            if (this.f66741k != null) {
                SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(f66722a).edit();
                editorEdit.putString(f66723h, this.f66741k.toString());
                editorEdit.commit();
            } else {
                this.f66741k = new JSONObject();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: l */
    public synchronized JSONObject m64481l() {
        Context context = f66722a;
        if (context == null) {
            return null;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m65567e("getSuperPropertiesJSONObject can not be called in child process");
            return null;
        }
        if (this.f66741k == null) {
            this.f66741k = new JSONObject();
        }
        return this.f66741k;
    }

    /* JADX INFO: renamed from: m */
    public synchronized void m64482m() {
        try {
            Context context = f66722a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m65567e("clearSuperPropertiesByCoreProtocol can not be called in child process");
                } else {
                    SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(f66722a).edit();
                    editorEdit.remove(f66723h);
                    editorEdit.commit();
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11879p
    /* JADX INFO: renamed from: n */
    public void mo64483n() {
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> onIntoBackground triggered.");
        if (AnalyticsConfig.enable && FieldManager.m65354b()) {
            if (!FieldManager.allow(C11996d.f68471D)) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> 退出发送策略: 云控控制字关闭。功能不生效");
            } else {
                if (UMWorkDispatch.eventHasExist(C11880q.a.f67685B)) {
                    return;
                }
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> 退出时发送策略 被触发！");
                Context context = f66722a;
                UMWorkDispatch.sendEvent(context, C11880q.a.f67685B, CoreProtocol.getInstance(context), null);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m64432i(Context context) {
        try {
            if (context == null) {
                MLog.m65567e("unexpected null context in getNativeSuperProperties");
                return;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (this.f66741k == null) {
                this.f66741k = new JSONObject();
            }
            if (this.f66742l == null) {
                this.f66742l = new JSONObject();
            }
            String string = sharedPreferences.getString(f66724i, null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    this.f66743m = new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            if (this.f66743m == null) {
                this.f66743m = new JSONObject();
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: g */
    public String m64474g() {
        if (!UMUtils.isMainProgress(f66722a)) {
            MLog.m65567e("getOnPausedActivityName can not be called in child process");
            return null;
        }
        return f66728r;
    }

    /* JADX INFO: renamed from: g */
    private boolean m64431g(String str) {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length >= 0 && length < 256) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        MLog.m65567e("The length of profile value must be less than 256 bytes.");
        return false;
    }

    /* JADX INFO: renamed from: h */
    public void m64477h() {
        try {
            Context context = f66722a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m65567e("onStartSessionInternal can not be called in child process");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Context context2 = f66722a;
                UMWorkDispatch.sendEvent(context2, 4352, CoreProtocol.getInstance(context2), Long.valueOf(jCurrentTimeMillis));
                Context context3 = f66722a;
                UMWorkDispatch.sendEvent(context3, 4103, CoreProtocol.getInstance(context3), Long.valueOf(jCurrentTimeMillis));
            }
            ISysListener iSysListener = this.f66734b;
            if (iSysListener != null) {
                iSysListener.onAppResume();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m64472f(Context context) {
        try {
            if (context == null) {
                UMLog.m65373aq(C11875l.f67595ah, 0, "\\|");
                return;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("clearSuperProperties can not be called in child process");
                return;
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            this.f66741k = new JSONObject();
            Context context2 = f66722a;
            UMWorkDispatch.sendEvent(context2, C11880q.a.f67711u, CoreProtocol.getInstance(context2), null);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m64429e(String str) {
        if (this.f66745u.enabled() && this.f66745u.matchHit(str)) {
            return true;
        }
        if (!this.f66746x.enabled()) {
            return false;
        }
        if (!this.f66746x.matchHit(str)) {
            return true;
        }
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> white list match! id = " + str);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m64470e() {
        this.f66742l = null;
    }

    /* JADX INFO: renamed from: e */
    public synchronized String m64469e(Context context) {
        try {
            if (context == null) {
                UMLog.m65373aq(C11875l.f67596ai, 0, "\\|");
                return null;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("getSuperProperties can not be called in child process");
                return null;
            }
            if (this.f66741k != null) {
                return this.f66741k.toString();
            }
            this.f66741k = new JSONObject();
            return null;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public String m64471f() {
        if (!UMUtils.isMainProgress(f66722a)) {
            MLog.m65567e("getOnResumedActivityName can not be called in child process");
            return null;
        }
        return f66727q;
    }

    /* JADX INFO: renamed from: f */
    private boolean m64430f(String str) {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length > 0 && length < 128) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        MLog.m65567e("The length of profile key must be less than 128 bytes.");
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m64461c(Context context) {
        if (context == null) {
            UMLog.m65373aq(C11875l.f67620p, 0, "\\|");
            return;
        }
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
            return;
        }
        if (f66722a == null) {
            f66722a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f66722a)) {
            MLog.m65567e("onPause can not be called in child process");
            return;
        }
        if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
            UMLog.m65373aq(C11875l.f67621q, 2, "\\|");
        }
        try {
            if (!this.f66740j || !this.f66744n) {
                m64435a(context);
            }
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                this.f66737e.m65251b(context.getClass().getName());
            }
            m64478i();
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m65569e("Exception occurred in Mobclick.onRause(). ", th2);
            }
        }
        if (UMConfigure.isDebugLog() && (context instanceof Activity)) {
            f66728r = context.getClass().getName();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m64465d(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("onKillProcess can not be called in child process");
                return;
            }
            C11877n c11877n = this.f66739g;
            if (c11877n != null) {
                c11877n.m65131c();
            }
            C11877n.m65112a(context, "onKillProcess");
            C11876m c11876m = this.f66737e;
            if (c11876m != null) {
                c11876m.m65250b();
            }
            C11887x c11887x = this.f66736d;
            if (c11887x != null) {
                c11887x.m65250b();
            }
            Context context2 = f66722a;
            if (context2 != null) {
                C11886w c11886w = this.f66738f;
                if (c11886w != null) {
                    c11886w.m65246c(context2, Long.valueOf(System.currentTimeMillis()));
                }
                C11880q.m65141a(f66722a).m65186d();
                C11887x.m65248a(f66722a);
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                    C11877n.m65120c(f66722a);
                }
                PreferenceWrapper.getDefault(f66722a).edit().commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public void m64462c(Context context, String str) {
        if (context == null) {
            UMLog.m65373aq(C11875l.f67630z, 0, "\\|");
            return;
        }
        if (f66722a == null) {
            f66722a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f66722a)) {
            MLog.m65567e("setSecret can not be called in child process");
            return;
        }
        if (!this.f66740j || !this.f66744n) {
            m64435a(f66722a);
        }
        AnalyticsConfig.m64422a(f66722a, str);
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m64464d() {
        return this.f66742l;
    }

    /* JADX INFO: renamed from: d */
    public void m64467d(String str) {
        if (m64431g(str)) {
            m64450a(C11869f.f67389P, (Object) str);
        }
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m64460c() {
        return this.f66743m;
    }

    /* JADX INFO: renamed from: c */
    public void m64463c(String str) {
        if (m64431g(str)) {
            m64450a(C11869f.f67388O, (Object) str);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m64459b(String str) {
        if (!UMUtils.isMainProgress(f66722a)) {
            MLog.m65567e("onPageEnd can not be called in child process");
            return;
        }
        try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_AUTO) {
                this.f66736d.m65251b(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m64456b(Context context) {
        if (context == null) {
            MLog.m65567e("unexpected null context in onResume");
            return;
        }
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
            return;
        }
        if (f66722a == null) {
            f66722a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f66722a)) {
            MLog.m65567e("onResume can not be called in child process");
            return;
        }
        if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
            UMLog.m65373aq(C11875l.f67619o, 2, "\\|");
        }
        try {
            if (!this.f66740j || !this.f66744n) {
                m64435a(context);
            }
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                this.f66737e.m65249a(context.getClass().getName());
            }
            m64477h();
            if (UMConfigure.isDebugLog() && (context instanceof Activity)) {
                f66727q = context.getClass().getName();
            }
        } catch (Throwable th2) {
            MLog.m65569e("Exception occurred in Mobclick.onResume(). ", th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m64457b(Context context, String str) {
        try {
            if (context == null) {
                UMLog.m65373aq(C11875l.f67574N, 0, "\\|");
                return;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("onDeepLinkReceived can not be called in child process");
                return;
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            if (TextUtils.isEmpty(str)) {
                UMLog.m65373aq(C11875l.f67575O, 0, "\\|");
                return;
            }
            HashMap map = new HashMap();
            map.put(C11869f.f67411aK, str);
            m64426a(f66722a, C11869f.f67410aJ, (Map<String, Object>) map, -1L, false);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m65571e(th2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m64455b() {
        return this.f66741k;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m64458b(Object obj) {
        try {
            Context context = f66722a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m65567e("updateNativePrePropertiesByCoreProtocol can not be called in child process");
                return;
            }
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(f66722a).edit();
            if (obj != null) {
                String str = (String) obj;
                if (editorEdit != null && !TextUtils.isEmpty(str)) {
                    editorEdit.putString(f66724i, str).commit();
                }
            } else if (editorEdit != null) {
                editorEdit.remove(f66724i).commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64435a(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (this.f66745u == null) {
                C11754a c11754a = new C11754a(f66729s, "ekv_bl_ver");
                this.f66745u = c11754a;
                c11754a.register(f66722a);
            }
            if (this.f66746x == null) {
                C11755b c11755b = new C11755b(f66731v, "ekv_wl_ver");
                this.f66746x = c11755b;
                c11755b.register(f66722a);
            }
            if (UMUtils.isMainProgress(f66722a)) {
                if (!this.f66740j) {
                    this.f66740j = true;
                    m64432i(f66722a);
                }
                synchronized (this) {
                    try {
                        if (!this.f66744n) {
                            C11877n c11877nM65110a = C11877n.m65110a(context);
                            this.f66739g = c11877nM65110a;
                            if (c11877nM65110a.m65128a()) {
                                this.f66744n = true;
                            }
                            this.f66747y = C11878o.m65133a();
                            try {
                                C11878o.m65134a(context);
                                this.f66747y.m65139a(this);
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (UMConfigure.isDebugLog()) {
                    UMLog.mutlInfo(C11875l.f67562B, 3, "", null, null);
                }
                UMWorkDispatch.registerConnStateObserver(CoreProtocol.getInstance(f66722a));
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64449a(String str) {
        if (!UMUtils.isMainProgress(f66722a)) {
            MLog.m65567e("onPageStart can not be called in child process");
            return;
        }
        try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_AUTO) {
                this.f66736d.m65249a(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64447a(ISysListener iSysListener) {
        if (!UMUtils.isMainProgress(f66722a)) {
            MLog.m65567e("setSysListener can not be called in child process");
        } else {
            this.f66734b = iSysListener;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64436a(Context context, int i10) {
        if (context == null) {
            MLog.m65567e("unexpected null context in setVerticalType");
            return;
        }
        if (f66722a == null) {
            f66722a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f66722a)) {
            MLog.m65567e("setVerticalType can not be called in child process");
            return;
        }
        if (!this.f66740j || !this.f66744n) {
            m64435a(f66722a);
        }
        AnalyticsConfig.m64421a(f66722a, i10);
    }

    /* JADX INFO: renamed from: a */
    public void m64441a(Context context, String str, HashMap<String, Object> map) {
        if (context == null) {
            return;
        }
        try {
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("onGKVEvent can not be called in child process");
                return;
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            String string = "";
            if (this.f66741k == null) {
                this.f66741k = new JSONObject();
            } else {
                string = this.f66741k.toString();
            }
            C11884u.m65213a(f66722a).m65226a(str, map, string);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m65571e(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64438a(Context context, String str) {
        if (context == null) {
            UMLog.m65373aq(C11875l.f67627w, 0, "\\|");
            return;
        }
        if (f66722a == null) {
            f66722a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f66722a)) {
            MLog.m65567e("reportError can not be called in child process");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (UMConfigure.isDebugLog()) {
                UMLog.m65373aq(C11875l.f67628x, 0, "\\|");
                return;
            }
            return;
        }
        try {
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put(C11869f.f67396W, 2);
            jSONObject.put(C11869f.f67397X, str);
            jSONObject.put("__ii", this.f66738f.m65244c());
            Context context2 = f66722a;
            UMWorkDispatch.sendEvent(context2, 4106, CoreProtocol.getInstance(context2), jSONObject);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m65571e(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64444a(Context context, Throwable th2) {
        if (context != null && th2 != null) {
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("reportError can not be called in child process");
                return;
            }
            try {
                if (!this.f66740j || !this.f66744n) {
                    m64435a(f66722a);
                }
                m64438a(f66722a, DataHelper.convertExceptionToString(th2));
                return;
            } catch (Exception e10) {
                if (MLog.DEBUG) {
                    MLog.m65571e(e10);
                    return;
                }
                return;
            }
        }
        UMLog.m65373aq(C11875l.f67629y, 0, "\\|");
    }

    /* JADX INFO: renamed from: a */
    public void m64440a(Context context, String str, String str2, long j10, int i10) {
        if (context == null) {
            return;
        }
        try {
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            if (m64429e(str)) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String string = "";
            if (this.f66741k == null) {
                this.f66741k = new JSONObject();
            } else {
                string = this.f66741k.toString();
            }
            C11884u.m65213a(f66722a).m65224a(str, str2, j10, i10, string);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m65571e(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64443a(Context context, String str, Map<String, Object> map, long j10) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (Arrays.asList(C11869f.f67412aL).contains(str)) {
                    UMLog.m65373aq(C11875l.f67606b, 0, "\\|");
                    return;
                }
                if (map.isEmpty()) {
                    UMLog.m65373aq(C11875l.f67608d, 0, "\\|");
                    return;
                }
                Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (Arrays.asList(C11869f.f67412aL).contains(it.next().getKey())) {
                        UMLog.m65373aq(C11875l.f67609e, 0, "\\|");
                        return;
                    }
                }
                m64426a(context, str, map, j10, false);
                return;
            }
            UMLog.m65373aq(C11875l.f67607c, 0, "\\|");
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m65571e(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64442a(Context context, String str, Map<String, Object> map) {
        m64426a(context, str, map, -1L, true);
    }

    /* JADX INFO: renamed from: a */
    private void m64426a(Context context, String str, Map<String, Object> map, long j10, boolean z10) {
        try {
            if (context == null) {
                MLog.m65567e("context is null in onEventNoCheck, please check!");
                return;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            if (m64429e(str)) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String string = "";
            if (this.f66741k == null) {
                this.f66741k = new JSONObject();
            } else {
                string = this.f66741k.toString();
            }
            C11884u.m65213a(f66722a).m65225a(str, map, j10, string, z10);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m65571e(th2);
            }
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11885v
    /* JADX INFO: renamed from: a */
    public void mo64452a(Throwable th2) {
        try {
            Context context = f66722a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m65567e("onAppCrash can not be called in child process");
                return;
            }
            if (AnalyticsConfig.enable) {
                C11887x c11887x = this.f66736d;
                if (c11887x != null) {
                    c11887x.m65250b();
                }
                C11877n.m65112a(f66722a, "onAppCrash");
                C11876m c11876m = this.f66737e;
                if (c11876m != null) {
                    c11876m.m65250b();
                }
                C11877n c11877n = this.f66739g;
                if (c11877n != null) {
                    c11877n.m65131c();
                }
                C11886w c11886w = this.f66738f;
                if (c11886w != null) {
                    c11886w.m65246c(f66722a, Long.valueOf(System.currentTimeMillis()));
                }
                if (th2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONObject.put(C11869f.f67396W, 1);
                    jSONObject.put(C11869f.f67397X, DataHelper.convertExceptionToString(th2));
                    C11874k.m65073a(f66722a).m65091a(this.f66738f.m65244c(), jSONObject.toString(), 1);
                }
                C11880q.m65141a(f66722a).m65186d();
                C11887x.m65248a(f66722a);
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                    C11877n.m65120c(f66722a);
                }
                PreferenceWrapper.getDefault(f66722a).edit().commit();
            }
        } catch (Exception e10) {
            if (MLog.DEBUG) {
                MLog.m65569e("Exception in onAppCrash", e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64451a(String str, String str2) {
        try {
            Context context = f66722a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m65567e("onProfileSignIn can not be called in child process");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C11869f.f67386M, str);
            jSONObject.put("uid", str2);
            jSONObject.put("ts", jCurrentTimeMillis);
            Context context2 = f66722a;
            UMWorkDispatch.sendEvent(context2, 4101, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f66722a;
            UMWorkDispatch.sendEvent(context3, C11880q.a.f67705o, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m65569e(" Excepthon  in  onProfileSignIn", th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64454a(boolean z10) {
        Context context = f66722a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m65567e("setCatchUncaughtExceptions can not be called in child process");
        } else {
            if (AnalyticsConfig.CHANGE_CATCH_EXCEPTION_NOTALLOW) {
                return;
            }
            AnalyticsConfig.CATCH_EXCEPTION = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64453a(GL10 gl10) {
        String[] gpu = UMUtils.getGPU(gl10);
        if (gpu.length == 2) {
            AnalyticsConfig.GPU_VENDER = gpu[0];
            AnalyticsConfig.GPU_RENDERER = gpu[1];
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64433a(double d10, double d11) {
        Context context = f66722a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m65567e("setLocation can not be called in child process");
            return;
        }
        if (AnalyticsConfig.f66695a == null) {
            AnalyticsConfig.f66695a = new double[2];
        }
        double[] dArr = AnalyticsConfig.f66695a;
        dArr[0] = d10;
        dArr[1] = d11;
    }

    /* JADX INFO: renamed from: a */
    public void m64437a(Context context, MobclickAgent.EScenarioType eScenarioType) {
        if (context == null) {
            MLog.m65567e("unexpected null context in setScenarioType");
            return;
        }
        if (f66722a == null) {
            f66722a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f66722a)) {
            MLog.m65567e("setScenarioType can not be called in child process");
            return;
        }
        if (eScenarioType != null) {
            m64436a(f66722a, eScenarioType.toValue());
        }
        if (this.f66740j && this.f66744n) {
            return;
        }
        m64435a(f66722a);
    }

    /* JADX INFO: renamed from: a */
    public void m64434a(long j10) {
        Context context = f66722a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m65567e("setSessionContinueMillis can not be called in child process");
        } else {
            AnalyticsConfig.kContinueSessionMillis = j10;
            C11760aa.m64512a().m64521a(AnalyticsConfig.kContinueSessionMillis);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C11752b m64425a() {
        return a.f66748a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m64448a(Object obj) {
        try {
            Context context = f66722a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m65567e("registerSuperPropertyByCoreProtocol can not be called in child process");
                return;
            }
            if (obj != null) {
                String str = (String) obj;
                SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(f66722a).edit();
                if (editorEdit != null && !TextUtils.isEmpty(str)) {
                    editorEdit.putString(f66723h, this.f66741k.toString()).commit();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m64445a(Context context, List<String> list) {
        try {
            if (context == null) {
                UMLog.m65373aq(C11875l.f67597aj, 0, "\\|");
                return;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("setFirstLaunchEvent can not be called in child process");
                return;
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            C11884u.m65213a(f66722a).m65227a(list);
        } catch (Throwable th2) {
            MLog.m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m64446a(Context context, JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            if (context == null) {
                UMLog.m65373aq(C11875l.f67599al, 0, "\\|");
                return;
            }
            if (f66722a == null) {
                f66722a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f66722a)) {
                MLog.m65567e("registerPreProperties can not be called in child process");
                return;
            }
            if (!this.f66740j || !this.f66744n) {
                m64435a(f66722a);
            }
            if (this.f66743m == null) {
                this.f66743m = new JSONObject();
            }
            if (jSONObject != null && jSONObject.length() > 0) {
                try {
                    jSONObject2 = new JSONObject(this.f66743m.toString());
                } catch (Exception unused) {
                    jSONObject2 = null;
                }
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                Iterator<String> itKeys = jSONObject.keys();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        try {
                            String string = itKeys.next().toString();
                            Object obj = jSONObject.get(string);
                            if (m64428c(string, obj)) {
                                jSONObject2.put(string, obj);
                                if (jSONObject2.length() > 10) {
                                    MLog.m65567e("please check propertics, size overlength!");
                                    return;
                                }
                                continue;
                            } else {
                                return;
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
                this.f66743m = jSONObject2;
                if (this.f66743m.length() > 0) {
                    Context context2 = f66722a;
                    UMWorkDispatch.sendEvent(context2, C11880q.a.f67713w, CoreProtocol.getInstance(context2), this.f66743m.toString());
                }
                return;
            }
            UMLog.m65373aq(C11875l.f67600am, 0, "\\|");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64450a(String str, Object obj) {
        if (m64430f(str)) {
            if (!(obj instanceof String) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof Float) && !(obj instanceof Double)) {
                MLog.m65567e("userProfile: Invalid value type, please check!");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C11869f.f67392S, str);
                if (obj instanceof String) {
                    String strTrim = (String) obj;
                    if (strTrim.length() > 0) {
                        strTrim = strTrim.trim();
                    }
                    if (!m64431g(strTrim)) {
                        return;
                    } else {
                        jSONObject.put(C11869f.f67393T, strTrim);
                    }
                } else {
                    jSONObject.put(C11869f.f67393T, obj);
                }
                Context context = f66722a;
                UMWorkDispatch.sendEvent(context, C11880q.a.f67707q, CoreProtocol.getInstance(context), jSONObject);
            } catch (Throwable unused) {
            }
        }
    }
}
