package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bb */
/* JADX INFO: loaded from: classes3.dex */
public class C11789bb {

    /* JADX INFO: renamed from: a */
    public static final String[] f66903a = {"um_plus_game_level", "um_plus_game_pay", "um_plus_game_buy", "um_plus_game_use", "um_plus_game_bonus"};

    /* JADX INFO: renamed from: b */
    public static final String[] f66904b = {"id", "ts", C11869f.f67417ac, "__ct__", "pn", "ds"};

    /* JADX INFO: renamed from: c */
    public static final String f66905c = "^(?!\\d)[a-zA-Z0-9_\\-\\+\\.]{1,}$";

    /* JADX INFO: renamed from: d */
    public static final int f66906d = 128;

    /* JADX INFO: renamed from: e */
    public static final int f66907e = 256;

    /* JADX INFO: renamed from: f */
    public static final int f66908f = 100;

    /* JADX INFO: renamed from: h */
    private a f66910h;

    /* JADX INFO: renamed from: i */
    private String f66911i;

    /* JADX INFO: renamed from: j */
    private String f66912j;

    /* JADX INFO: renamed from: k */
    private boolean f66913k;

    /* JADX INFO: renamed from: l */
    private Map<String, String> f66914l = null;

    /* JADX INFO: renamed from: m */
    private Map<String, Object> f66915m = null;

    /* JADX INFO: renamed from: g */
    JSONObject f66909g = null;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bb$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f66916a;

        static {
            int[] iArr = new int[a.values().length];
            f66916a = iArr;
            try {
                iArr[a.ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66916a[a.LABEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66916a[a.STRING_MAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f66916a[a.OBJECT_MAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bb$a */
    public enum a {
        ID,
        LABEL,
        STRING_MAP,
        OBJECT_MAP
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m64643a(String str, String str2, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            if (str2 == null) {
                jSONArray.put(C11784ay.f66883i);
                jSONObject.put("code", jSONArray);
                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, "");
                jSONObject.put("msg", str);
                return jSONObject;
            }
            if (str2.getBytes().length > 256) {
                if (z10) {
                    jSONArray.put(C11784ay.f66887m);
                } else {
                    jSONArray.put(C11784ay.f66884j);
                }
                jSONObject.put("code", jSONArray);
                if (str2.length() > 256) {
                    str2 = str2.substring(0, 256);
                }
                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, str2);
                jSONObject.put("msg", str);
            }
            return jSONObject;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private JSONObject m64646b(String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            if (str == null) {
                jSONArray.put(C11784ay.f66889o);
                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, "");
            } else if (TextUtils.isEmpty(str.trim())) {
                jSONArray.put(C11784ay.f66886l);
                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, "");
            } else {
                boolean z10 = str.trim().getBytes().length > 128;
                if (Arrays.asList(f66904b).contains(str)) {
                    jSONArray.put(C11784ay.f66881g);
                    jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, str);
                }
                if (!Pattern.matches(f66905c, str)) {
                    jSONArray.put(C11784ay.f66890p);
                    jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, str);
                }
                if (z10) {
                    jSONArray.put(C11784ay.f66882h);
                    if (str.length() > 128) {
                        str = str.substring(0, 128);
                    }
                    jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, str);
                }
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("code", jSONArray);
                jSONObject.put("msg", obj);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: c */
    private JSONObject m64648c(String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (obj instanceof String) {
                return m64643a(str, (String) obj, false);
            }
            if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof Float) || (obj instanceof Double)) {
                return jSONObject;
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(C11784ay.f66891q);
            jSONObject.put("code", jSONArray);
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, obj.getClass().getName());
            jSONObject.put("msg", str);
            return jSONObject;
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[PHI: r4
      0x0072: PHI (r4v6 java.lang.String) = (r4v5 java.lang.String), (r4v7 java.lang.String) binds: [B:20:0x005c, B:23:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: h */
    private void m64649h() {
        String str;
        try {
            JSONArray jSONArray = new JSONArray();
            String str2 = this.f66911i;
            String strSubstring = "";
            if (str2 == null) {
                jSONArray.put(C11784ay.f66875a);
            } else if (TextUtils.isEmpty(str2.trim())) {
                jSONArray.put(C11784ay.f66876b);
            } else {
                boolean z10 = this.f66911i.trim().getBytes().length > 128;
                if (Arrays.asList(f66903a).contains(this.f66911i)) {
                    jSONArray.put(C11784ay.f66877c);
                    str = this.f66911i;
                } else {
                    str = null;
                }
                if (!Pattern.matches(f66905c, this.f66911i)) {
                    jSONArray.put(C11784ay.f66879e);
                    str = this.f66911i;
                }
                if (z10) {
                    jSONArray.put(C11784ay.f66878d);
                    int length = this.f66911i.length();
                    str = this.f66911i;
                    if (length > 128) {
                        strSubstring = str.substring(0, 128);
                    } else {
                        strSubstring = str;
                    }
                } else {
                    strSubstring = str;
                }
            }
            if (strSubstring != null) {
                this.f66909g.put("eID", strSubstring);
                if (jSONArray.length() > 0) {
                    this.f66909g.put("code", jSONArray);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private void m64650i() {
        try {
            m64649h();
            JSONObject jSONObjectM64643a = m64643a(this.f66911i, this.f66912j, true);
            if (jSONObjectM64643a.length() > 0) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObjectM64643a);
                if (this.f66909g == null) {
                    this.f66909g = new JSONObject();
                }
                if (!this.f66909g.has("eID")) {
                    this.f66909g.put("eID", this.f66911i);
                }
                this.f66909g.put("epps", jSONArray);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: j */
    private void m64651j() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            m64649h();
            if (this.f66914l == null) {
                this.f66915m = null;
            } else {
                this.f66915m = new HashMap(this.f66914l);
            }
            m64644a(this.f66915m, jSONObject, jSONArray);
            m64645a(jSONObject, jSONArray);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: k */
    private void m64652k() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            m64649h();
            m64644a(this.f66915m, jSONObject, jSONArray);
            m64645a(jSONObject, jSONArray);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m64662d() {
        return this.f66913k;
    }

    /* JADX INFO: renamed from: e */
    public Map<String, String> m64663e() {
        return this.f66914l;
    }

    /* JADX INFO: renamed from: f */
    public Map<String, Object> m64664f() {
        return this.f66915m;
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m64665g() {
        this.f66909g = new JSONObject();
        int i10 = AnonymousClass1.f66916a[this.f66910h.ordinal()];
        if (i10 == 1) {
            m64649h();
            JSONObject jSONObject = this.f66909g;
            if (jSONObject == null || jSONObject.length() <= 0) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "result: " + this.f66909g);
            }
        } else if (i10 == 2) {
            m64650i();
            JSONObject jSONObject2 = this.f66909g;
            if (jSONObject2 == null || jSONObject2.length() <= 0) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "result: " + this.f66909g);
            }
        } else if (i10 == 3) {
            m64651j();
            JSONObject jSONObject3 = this.f66909g;
            if (jSONObject3 == null || jSONObject3.length() <= 0) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "result: " + this.f66909g);
            }
        } else if (i10 != 4) {
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "unknown CkItem type!");
        } else {
            m64652k();
            JSONObject jSONObject4 = this.f66909g;
            if (jSONObject4 == null || jSONObject4.length() <= 0) {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "未检查到错误。 ");
            } else {
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "result: " + this.f66909g);
            }
        }
        return this.f66909g;
    }

    /* JADX INFO: renamed from: c */
    public String m64661c() {
        return this.f66912j;
    }

    /* JADX INFO: renamed from: a */
    public C11789bb m64654a(a aVar) {
        this.f66910h = aVar;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C11789bb m64655a(String str) {
        this.f66911i = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C11789bb m64657a(boolean z10) {
        this.f66913k = z10;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C11789bb m64656a(Map<String, String> map) {
        this.f66914l = map;
        return this;
    }

    /* JADX INFO: renamed from: a */
    private void m64645a(JSONObject jSONObject, JSONArray jSONArray) throws JSONException {
        if (this.f66909g == null) {
            this.f66909g = new JSONObject();
        }
        if (jSONArray.length() > 0) {
            this.f66909g.put("epps", jSONArray);
            if (jSONObject.length() > 0) {
                this.f66909g.put("pps", jSONObject);
            }
        }
        if (!this.f66909g.has("epps") || this.f66909g.has("code")) {
            return;
        }
        this.f66909g.put("eID", this.f66911i);
    }

    /* JADX INFO: renamed from: a */
    private void m64644a(Map<String, Object> map, JSONObject jSONObject, JSONArray jSONArray) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray2 = new JSONArray();
            if (map == null) {
                jSONArray2.put(C11784ay.f66888n);
            } else if (map.isEmpty()) {
                jSONArray2.put(C11784ay.f66885k);
            } else if (map.size() > 100) {
                jSONArray2.put(C11784ay.f66880f);
            }
            if (jSONArray2.length() > 0) {
                jSONObject2.put("code", jSONArray2);
                jSONArray.put(jSONObject2);
            } else {
                m64647b(map, jSONObject, jSONArray);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONArray m64642a(String str, Object obj) {
        JSONArray jSONArray = null;
        try {
            JSONObject jSONObjectM64646b = m64646b(str, obj);
            if (jSONObjectM64646b.length() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                try {
                    jSONArray2.put(jSONObjectM64646b);
                    jSONArray = jSONArray2;
                } catch (Throwable unused) {
                    return jSONArray2;
                }
            }
            JSONObject jSONObjectM64648c = m64648c(str, obj);
            if (jSONObjectM64648c.length() <= 0) {
                return jSONArray;
            }
            if (jSONArray == null) {
                jSONArray = new JSONArray();
            }
            jSONArray.put(jSONObjectM64648c);
            return jSONArray;
        } catch (Throwable unused2) {
            return jSONArray;
        }
    }

    /* JADX INFO: renamed from: a */
    public a m64653a() {
        return this.f66910h;
    }

    /* JADX INFO: renamed from: b */
    public C11789bb m64658b(String str) {
        this.f66912j = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C11789bb m64659b(Map<String, Object> map) {
        this.f66915m = map;
        return this;
    }

    /* JADX INFO: renamed from: b */
    private void m64647b(Map<String, Object> map, JSONObject jSONObject, JSONArray jSONArray) {
        try {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                JSONArray jSONArrayM64642a = m64642a(str, obj);
                if (jSONArrayM64642a != null && jSONArrayM64642a.length() > 0) {
                    for (int i10 = 0; i10 < jSONArrayM64642a.length(); i10++) {
                        jSONArray.put(jSONArrayM64642a.get(i10));
                    }
                } else {
                    jSONObject.put(str, obj);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public String m64660b() {
        return this.f66911i;
    }
}
