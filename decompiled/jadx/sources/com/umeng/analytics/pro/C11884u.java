package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.u */
/* JADX INFO: loaded from: classes3.dex */
public class C11884u {

    /* JADX INFO: renamed from: a */
    private static final String f67736a = "fs_lc_tl_uapp";

    /* JADX INFO: renamed from: f */
    private static final String f67737f = "-1";

    /* JADX INFO: renamed from: g */
    private static Context f67738g;

    /* JADX INFO: renamed from: b */
    private final int f67739b;

    /* JADX INFO: renamed from: c */
    private final int f67740c;

    /* JADX INFO: renamed from: d */
    private final int f67741d;

    /* JADX INFO: renamed from: e */
    private final int f67742e;

    /* JADX INFO: renamed from: h */
    private JSONObject f67743h;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.u$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11884u f67744a = new C11884u();

        private a() {
        }
    }

    private C11884u() {
        this.f67739b = 128;
        this.f67740c = 256;
        this.f67741d = 1024;
        this.f67742e = 10;
        this.f67743h = null;
        try {
            m65219b(f67738g);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m65221b(Map<String, Object> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (!m65218a(entry.getKey())) {
                            UMLog.m65373aq(C11875l.f67612h, 0, "\\|");
                            return false;
                        }
                        if (entry.getValue() == null) {
                            UMLog.m65373aq(C11875l.f67613i, 0, "\\|");
                            return false;
                        }
                        if (entry.getValue() instanceof String) {
                            if (C11869f.f67411aK.equals(entry.getKey())) {
                                if (!m65223c(entry.getValue().toString())) {
                                    UMLog.m65373aq(C11875l.f67576P, 0, "\\|");
                                    return false;
                                }
                            } else if ("_$!url".equals(entry.getKey())) {
                                if (!m65223c(entry.getValue().toString())) {
                                    UMLog.m65373aq("url参数长度超过限制。|参数url长度不能超过1024字符。", 0, "\\|");
                                    return false;
                                }
                            } else if (!m65220b(entry.getValue().toString())) {
                                UMLog.m65373aq(C11875l.f67614j, 0, "\\|");
                                return false;
                            }
                        }
                    }
                    return true;
                }
            } catch (Exception unused) {
                return true;
            }
        }
        UMLog.m65373aq(C11875l.f67611g, 0, "\\|");
        return false;
    }

    /* JADX INFO: renamed from: c */
    private void m65222c(Context context) {
        try {
            if (this.f67743h != null) {
                PreferenceWrapper.getDefault(f67738g).edit().putString(f67736a, this.f67743h.toString()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65225a(String str, Map<String, Object> map, long j10, String str2, boolean z10) {
        try {
            if (!m65218a(str)) {
                UMLog.m65373aq(C11875l.f67610f, 0, "\\|");
                return;
            }
            if (m65221b(map)) {
                if (map.size() > 100) {
                    MLog.m65567e("map size is " + map.size() + ", please check");
                    return;
                }
                if (Arrays.asList(C11869f.f67413aM).contains(str)) {
                    MLog.m65567e("key is " + str + ", please check key, illegal");
                    UMLog.m65373aq(C11875l.f67606b, 0, "\\|");
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", System.currentTimeMillis());
                if (j10 > 0) {
                    jSONObject.put(C11869f.f67417ac, j10);
                }
                jSONObject.put("__t", C11874k.f67541a);
                ULog.m65603i("befort ekv map, event is " + jSONObject.toString());
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (Arrays.asList(C11869f.f67413aM).contains(entry.getKey())) {
                        UMLog.m65373aq(C11875l.f67609e, 0, "\\|");
                        return;
                    }
                    Object value = entry.getValue();
                    if ((value instanceof String) || (value instanceof Integer) || (value instanceof Long) || (value instanceof Short) || (value instanceof Float) || (value instanceof Double)) {
                        jSONObject.put(entry.getKey(), value);
                    } else {
                        if (!value.getClass().isArray()) {
                            MLog.m65567e("please check key or value, illegal type!");
                            return;
                        }
                        if (value instanceof int[]) {
                            int[] iArr = (int[]) value;
                            if (iArr.length > 10) {
                                MLog.m65567e("please check key or value, size overlength!");
                                return;
                            }
                            JSONArray jSONArray = new JSONArray();
                            for (int i10 : iArr) {
                                jSONArray.put(i10);
                            }
                            jSONObject.put(entry.getKey(), jSONArray);
                        } else if (value instanceof double[]) {
                            double[] dArr = (double[]) value;
                            if (dArr.length > 10) {
                                MLog.m65567e("please check key or value, size overlength!");
                                return;
                            }
                            JSONArray jSONArray2 = new JSONArray();
                            for (double d10 : dArr) {
                                jSONArray2.put(d10);
                            }
                            jSONObject.put(entry.getKey(), jSONArray2);
                        } else if (value instanceof long[]) {
                            long[] jArr = (long[]) value;
                            if (jArr.length > 10) {
                                MLog.m65567e("please check key or value, size overlength!");
                                return;
                            }
                            JSONArray jSONArray3 = new JSONArray();
                            for (long j11 : jArr) {
                                jSONArray3.put(j11);
                            }
                            jSONObject.put(entry.getKey(), jSONArray3);
                        } else if (value instanceof float[]) {
                            float[] fArr = (float[]) value;
                            if (fArr.length > 10) {
                                MLog.m65567e("please check key or value, size overlength!");
                                return;
                            }
                            JSONArray jSONArray4 = new JSONArray();
                            for (float f10 : fArr) {
                                jSONArray4.put(f10);
                            }
                            jSONObject.put(entry.getKey(), jSONArray4);
                        } else if (value instanceof short[]) {
                            short[] sArr = (short[]) value;
                            if (sArr.length > 10) {
                                MLog.m65567e("please check key or value, size overlength!");
                                return;
                            }
                            JSONArray jSONArray5 = new JSONArray();
                            for (short s10 : sArr) {
                                jSONArray5.put((int) s10);
                            }
                            jSONObject.put(entry.getKey(), jSONArray5);
                        } else {
                            if (!(value instanceof String[])) {
                                MLog.m65567e("please check key or value, illegal type!");
                                return;
                            }
                            String[] strArr = (String[]) value;
                            if (strArr.length > 10) {
                                MLog.m65567e("please check key or value, size overlength!");
                                return;
                            }
                            JSONArray jSONArray6 = new JSONArray();
                            for (int i11 = 0; i11 < strArr.length; i11++) {
                                String str3 = strArr[i11];
                                if (str3 == null) {
                                    MLog.m65567e("please check array, null item!");
                                    return;
                                } else {
                                    if (!m65220b(str3)) {
                                        return;
                                    }
                                    jSONArray6.put(strArr[i11]);
                                }
                            }
                            jSONObject.put(entry.getKey(), jSONArray6);
                        }
                    }
                }
                String strM64527d = UMUtils.isMainProgress(f67738g) ? C11760aa.m64512a().m64527d(UMGlobalContext.getAppContext(f67738g)) : C11760aa.m64512a().m64520a(UMGlobalContext.getAppContext(f67738g), jSONObject.getLong("ts"));
                if (TextUtils.isEmpty(strM64527d)) {
                    strM64527d = f67737f;
                }
                jSONObject.put("__i", strM64527d);
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(C11869f.f67401aA, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                jSONObject.put("ds", 0);
                jSONObject.put("pn", UMGlobalContext.getInstance(f67738g).getProcessName(f67738g));
                m65215a();
                JSONObject jSONObject3 = this.f67743h;
                if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f67743h.get(str)).booleanValue()) {
                    jSONObject.put(C11869f.f67419ae, 1);
                    this.f67743h.put(str, true);
                    m65222c(f67738g);
                }
                ULog.m65603i("----->>>>>ekv event json is " + jSONObject.toString());
                if (z10) {
                    Context context = f67738g;
                    UMWorkDispatch.sendEvent(context, C11880q.a.f67704n, CoreProtocol.getInstance(context), jSONObject);
                } else {
                    Context context2 = f67738g;
                    UMWorkDispatch.sendEvent(context2, 4097, CoreProtocol.getInstance(context2), jSONObject);
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m65223c(String str) {
        if (str == null) {
            return true;
        }
        try {
            return str.trim().getBytes().length <= 1024;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m65220b(String str) {
        if (str == null) {
            return true;
        }
        try {
            if (str.trim().getBytes().length <= 256) {
                return true;
            }
        } catch (Exception unused) {
        }
        MLog.m65567e("value is " + str + ", please check value, illegal");
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m65219b(Context context) {
        try {
            String string = PreferenceWrapper.getDefault(context).getString(f67736a, null);
            if (!TextUtils.isEmpty(string)) {
                this.f67743h = new JSONObject(string);
            }
            m65215a();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65224a(String str, String str2, long j10, int i10, String str3) {
        String strM64520a;
        try {
            if (m65218a(str) && m65220b(str2)) {
                if (Arrays.asList(C11869f.f67413aM).contains(str)) {
                    MLog.m65567e("key is " + str + ", please check key, illegal");
                    UMLog.m65373aq(C11875l.f67617m, 0, "\\|");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", jCurrentTimeMillis);
                if (j10 > 0) {
                    jSONObject.put(C11869f.f67417ac, j10);
                }
                jSONObject.put("__t", C11874k.f67541a);
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put(str, str2);
                }
                if (UMUtils.isMainProgress(f67738g)) {
                    strM64520a = C11760aa.m64512a().m64527d(UMGlobalContext.getAppContext(f67738g));
                } else {
                    strM64520a = C11760aa.m64512a().m64520a(UMGlobalContext.getAppContext(f67738g), jCurrentTimeMillis);
                }
                if (TextUtils.isEmpty(strM64520a)) {
                    strM64520a = f67737f;
                }
                jSONObject.put("__i", strM64520a);
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str3);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(C11869f.f67401aA, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                jSONObject.put("ds", 0);
                jSONObject.put("pn", UMGlobalContext.getInstance(f67738g).getProcessName(f67738g));
                m65215a();
                JSONObject jSONObject3 = this.f67743h;
                if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f67743h.get(str)).booleanValue()) {
                    jSONObject.put(C11869f.f67419ae, 1);
                    this.f67743h.put(str, true);
                    m65222c(f67738g);
                }
                Context context = f67738g;
                UMWorkDispatch.sendEvent(context, 4097, CoreProtocol.getInstance(context), jSONObject);
                return;
            }
            UMLog.m65373aq(C11875l.f67616l, 0, "\\|");
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C11884u m65213a(Context context) {
        if (f67738g == null && context != null) {
            f67738g = context.getApplicationContext();
        }
        return a.f67744a;
    }

    /* JADX INFO: renamed from: a */
    public void m65226a(String str, Map<String, Object> map, String str2) {
        try {
            if (m65218a(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", System.currentTimeMillis());
                jSONObject.put(C11869f.f67417ac, 0);
                jSONObject.put("__t", C11874k.f67542b);
                ULog.m65603i("befort gkv map, event is " + jSONObject.toString());
                Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                for (int i10 = 0; i10 < 10 && it.hasNext(); i10++) {
                    Map.Entry<String, Object> next = it.next();
                    if (!C11869f.f67419ae.equals(next.getKey()) && !C11869f.f67417ac.equals(next.getKey()) && !"id".equals(next.getKey()) && !"ts".equals(next.getKey())) {
                        Object value = next.getValue();
                        if ((value instanceof String) || (value instanceof Integer) || (value instanceof Long)) {
                            jSONObject.put(next.getKey(), value);
                        }
                    }
                }
                String strM64527d = C11760aa.m64512a().m64527d(UMGlobalContext.getAppContext(f67738g));
                if (TextUtils.isEmpty(strM64527d)) {
                    strM64527d = f67737f;
                }
                jSONObject.put("__i", strM64527d);
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(C11869f.f67401aA, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                jSONObject.put("ds", 0);
                jSONObject.put("pn", UMGlobalContext.getInstance(f67738g).getProcessName(f67738g));
                ULog.m65603i("----->>>>>gkv event json is " + jSONObject.toString());
                Context context = f67738g;
                UMWorkDispatch.sendEvent(context, 4098, CoreProtocol.getInstance(context), jSONObject);
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65215a() {
        try {
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(f67738g, "track_list", "");
            if (TextUtils.isEmpty(strImprintProperty)) {
                return;
            }
            String[] strArrSplit = strImprintProperty.split("!");
            JSONObject jSONObject = new JSONObject();
            int i10 = 0;
            if (this.f67743h != null) {
                for (String str : strArrSplit) {
                    String strSubStr = HelperUtils.subStr(str, 128);
                    if (this.f67743h.has(strSubStr)) {
                        jSONObject.put(strSubStr, this.f67743h.get(strSubStr));
                    }
                }
            }
            this.f67743h = new JSONObject();
            if (strArrSplit.length >= 10) {
                while (i10 < 10) {
                    m65216a(strArrSplit[i10], jSONObject);
                    i10++;
                }
            } else {
                while (i10 < strArrSplit.length) {
                    m65216a(strArrSplit[i10], jSONObject);
                    i10++;
                }
            }
            m65222c(f67738g);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65216a(String str, JSONObject jSONObject) throws JSONException {
        String strSubStr = HelperUtils.subStr(str, 128);
        if (jSONObject.has(strSubStr)) {
            m65217a(strSubStr, ((Boolean) jSONObject.get(strSubStr)).booleanValue());
        } else {
            m65217a(strSubStr, false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65217a(String str, boolean z10) {
        try {
            if (C11869f.f67419ae.equals(str) || C11869f.f67417ac.equals(str) || "id".equals(str) || "ts".equals(str) || this.f67743h.has(str)) {
                return;
            }
            this.f67743h.put(str, z10);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65227a(List<String> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    m65215a();
                    JSONObject jSONObject = this.f67743h;
                    if (jSONObject == null) {
                        this.f67743h = new JSONObject();
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            JSONObject jSONObject2 = this.f67743h;
                            if (jSONObject2 == null) {
                                this.f67743h = new JSONObject();
                            } else if (jSONObject2.length() >= 5) {
                                break;
                            }
                            String str = list.get(i10);
                            if (!TextUtils.isEmpty(str)) {
                                m65217a(HelperUtils.subStr(str, 128), false);
                            }
                        }
                        m65222c(f67738g);
                        return;
                    }
                    if (jSONObject.length() >= 5) {
                        MLog.m65561d("already setFistLaunchEvent, igone.");
                        return;
                    }
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (this.f67743h.length() >= 5) {
                            MLog.m65561d(" add setFistLaunchEvent over.");
                            return;
                        }
                        m65217a(HelperUtils.subStr(list.get(i11), 128), false);
                    }
                    m65222c(f67738g);
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        UMLog.m65373aq(C11875l.f67598ak, 0, "\\|");
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m65214a(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    String key = entry.getKey();
                    if (key != null) {
                        String strSubStr = HelperUtils.subStr(key, 128);
                        Object value = entry.getValue();
                        if (value != null) {
                            int i10 = 0;
                            if (value.getClass().isArray()) {
                                if (value instanceof int[]) {
                                    int[] iArr = (int[]) value;
                                    JSONArray jSONArray = new JSONArray();
                                    while (i10 < iArr.length) {
                                        jSONArray.put(iArr[i10]);
                                        i10++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray);
                                } else if (value instanceof double[]) {
                                    double[] dArr = (double[]) value;
                                    JSONArray jSONArray2 = new JSONArray();
                                    while (i10 < dArr.length) {
                                        jSONArray2.put(dArr[i10]);
                                        i10++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray2);
                                } else if (value instanceof long[]) {
                                    long[] jArr = (long[]) value;
                                    JSONArray jSONArray3 = new JSONArray();
                                    while (i10 < jArr.length) {
                                        jSONArray3.put(jArr[i10]);
                                        i10++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray3);
                                } else if (value instanceof float[]) {
                                    float[] fArr = (float[]) value;
                                    JSONArray jSONArray4 = new JSONArray();
                                    while (i10 < fArr.length) {
                                        jSONArray4.put(fArr[i10]);
                                        i10++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray4);
                                } else if (value instanceof short[]) {
                                    short[] sArr = (short[]) value;
                                    JSONArray jSONArray5 = new JSONArray();
                                    while (i10 < sArr.length) {
                                        jSONArray5.put((int) sArr[i10]);
                                        i10++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray5);
                                }
                            } else if (value instanceof List) {
                                List list = (List) value;
                                JSONArray jSONArray6 = new JSONArray();
                                while (i10 < list.size()) {
                                    Object obj = list.get(i10);
                                    if ((obj instanceof String) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Short)) {
                                        jSONArray6.put(list.get(i10));
                                    }
                                    i10++;
                                }
                                if (jSONArray6.length() > 0) {
                                    jSONObject.put(strSubStr, jSONArray6);
                                }
                            } else if (value instanceof String) {
                                jSONObject.put(strSubStr, HelperUtils.subStr(value.toString(), 256));
                            } else if (!(value instanceof Long) && !(value instanceof Integer) && !(value instanceof Float) && !(value instanceof Double) && !(value instanceof Short)) {
                                MLog.m65567e("The param has not support type. please check !");
                            } else {
                                jSONObject.put(strSubStr, value);
                            }
                        }
                    }
                } catch (Exception e10) {
                    MLog.m65571e(e10);
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private boolean m65218a(String str) {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length > 0 && length <= 128) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        MLog.m65567e("key is " + str + ", please check key, illegal");
        return false;
    }
}
