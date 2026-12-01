package com.baidu.location.p070b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.p075e.AbstractC3744f;
import com.baidu.location.p075e.C3742d;
import com.baidu.location.p075e.C3746h;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3646a {

    /* JADX INFO: renamed from: A */
    private static String f16705A = "BDLocConfigManager";

    /* JADX INFO: renamed from: B */
    private SharedPreferences f16706B;

    /* JADX INFO: renamed from: C */
    private long f16707C;

    /* JADX INFO: renamed from: D */
    private String f16708D;

    /* JADX INFO: renamed from: E */
    private a f16709E;

    /* JADX INFO: renamed from: F */
    private boolean f16710F;

    /* JADX INFO: renamed from: G */
    private String f16711G;

    /* JADX INFO: renamed from: H */
    private String f16712H;

    /* JADX INFO: renamed from: I */
    private String f16713I;

    /* JADX INFO: renamed from: J */
    private Context f16714J;

    /* JADX INFO: renamed from: a */
    public boolean f16715a;

    /* JADX INFO: renamed from: b */
    public int f16716b;

    /* JADX INFO: renamed from: c */
    public double f16717c;

    /* JADX INFO: renamed from: d */
    public int f16718d;

    /* JADX INFO: renamed from: e */
    public int f16719e;

    /* JADX INFO: renamed from: f */
    public double f16720f;

    /* JADX INFO: renamed from: g */
    public int f16721g;

    /* JADX INFO: renamed from: h */
    public int f16722h;

    /* JADX INFO: renamed from: i */
    public int f16723i;

    /* JADX INFO: renamed from: j */
    public int f16724j;

    /* JADX INFO: renamed from: k */
    public int f16725k;

    /* JADX INFO: renamed from: l */
    public int f16726l;

    /* JADX INFO: renamed from: m */
    public double[] f16727m;

    /* JADX INFO: renamed from: n */
    public int f16728n;

    /* JADX INFO: renamed from: o */
    public int f16729o;

    /* JADX INFO: renamed from: p */
    public int f16730p;

    /* JADX INFO: renamed from: q */
    public int f16731q;

    /* JADX INFO: renamed from: r */
    public int f16732r;

    /* JADX INFO: renamed from: s */
    public float f16733s;

    /* JADX INFO: renamed from: t */
    public float f16734t;

    /* JADX INFO: renamed from: u */
    public int f16735u;

    /* JADX INFO: renamed from: v */
    public int[] f16736v;

    /* JADX INFO: renamed from: w */
    public int f16737w;

    /* JADX INFO: renamed from: x */
    public int f16738x;

    /* JADX INFO: renamed from: y */
    public int f16739y;

    /* JADX INFO: renamed from: z */
    public int f16740z;

    /* JADX INFO: renamed from: com.baidu.location.b.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C3646a f16744a = new C3646a();
    }

    private C3646a() {
        this.f16706B = null;
        this.f16715a = false;
        this.f16716b = 16;
        this.f16707C = 300L;
        this.f16717c = 0.75d;
        this.f16718d = 0;
        this.f16719e = 1;
        this.f16720f = -0.10000000149011612d;
        this.f16721g = 0;
        this.f16722h = 1;
        this.f16723i = 1;
        this.f16724j = 10;
        this.f16725k = 3;
        this.f16726l = 40;
        this.f16728n = 1;
        this.f16729o = 0;
        this.f16730p = 1;
        this.f16731q = 1;
        this.f16732r = 0;
        this.f16733s = 0.2f;
        this.f16734t = 0.8f;
        this.f16735u = 0;
        this.f16736v = null;
        this.f16737w = 8;
        this.f16738x = 4000;
        this.f16739y = 1;
        this.f16740z = 1;
        this.f16708D = null;
        this.f16709E = null;
        this.f16710F = false;
        this.f16711G = null;
        this.f16712H = null;
        this.f16713I = null;
        this.f16714J = null;
    }

    /* JADX INFO: renamed from: a */
    private void m15748a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("is_check_Per") && jSONObject.getInt("is_check_Per") > 0) {
                this.f16715a = true;
            }
            if (jSONObject.has("wfnum")) {
                this.f16716b = jSONObject.getInt("wfnum");
            }
            if (jSONObject.has("freq")) {
                this.f16707C = jSONObject.getLong("freq");
            }
            if (jSONObject.has("wfsm")) {
                this.f16717c = jSONObject.getDouble("wfsm");
            }
            if (jSONObject.has("idmoc")) {
                this.f16718d = jSONObject.getInt("idmoc");
            }
            if (jSONObject.has("gnmcrm")) {
                this.f16720f = jSONObject.getDouble("gnmcrm");
            }
            if (jSONObject.has("gnmcon")) {
                this.f16721g = jSONObject.getInt("gnmcon");
            }
            if (jSONObject.has("lpcs")) {
                this.f16719e = jSONObject.getInt("lpcs");
            }
            if (jSONObject.has("iupl")) {
                this.f16722h = jSONObject.getInt("iupl");
            }
            if (jSONObject.has("opetco")) {
                this.f16723i = jSONObject.getInt("opetco");
            }
            if (jSONObject.has("ct")) {
                this.f16724j = jSONObject.getInt("ct");
            }
            if (jSONObject.has("suci")) {
                this.f16725k = jSONObject.getInt("suci");
            }
            if (jSONObject.has("smn")) {
                this.f16726l = jSONObject.getInt("smn");
            }
            if (jSONObject.has("bcar")) {
                m15753a(jSONObject);
            }
            if (jSONObject.has("ums")) {
                this.f16728n = jSONObject.getInt("ums");
            }
            if (jSONObject.has("hpdts")) {
                this.f16729o = jSONObject.getInt("hpdts");
            }
            if (jSONObject.has("oldts")) {
                this.f16730p = jSONObject.getInt("oldts");
            }
            if (jSONObject.has("nlp_loc_coarse")) {
                this.f16731q = jSONObject.optInt("nlp_loc_coarse");
            }
            if (jSONObject.has("new_loc_cache_switch")) {
                this.f16732r = jSONObject.optInt("new_loc_cache_switch");
            }
            if (jSONObject.has("nc_same_rate")) {
                this.f16733s = (float) jSONObject.optDouble("nc_same_rate", 0.8d);
            }
            if (jSONObject.has("cl_str_change_rate")) {
                this.f16734t = (float) jSONObject.optDouble("cl_str_change_rate", 0.2d);
            }
            if (jSONObject.has("cl_list_switch")) {
                this.f16735u = jSONObject.optInt("cl_list_switch", 0);
            }
            if (jSONObject.has("cl_str_switch")) {
                String[] strArrSplit = jSONObject.optString("cl_str_switch", "").split(SystemInfoUtil.COMMA);
                this.f16736v = new int[strArrSplit.length];
                int i10 = 0;
                for (String str2 : strArrSplit) {
                    this.f16736v[i10] = 0;
                    if (str2.length() > 0) {
                        try {
                            this.f16736v[i10] = Integer.parseInt(str2);
                        } catch (Throwable unused) {
                        }
                    }
                    i10++;
                }
            }
            if (jSONObject.has("cell_number")) {
                this.f16737w = jSONObject.optInt("cell_number", 10);
            }
            if (jSONObject.has("loc_str_length")) {
                this.f16738x = jSONObject.optInt("loc_str_length", 4000);
            }
            if (jSONObject.has("loc_to_foreground")) {
                this.f16739y = jSONObject.optInt("loc_to_foreground", 1);
            }
            if (jSONObject.has("hils")) {
                this.f16740z = jSONObject.optInt("hils", 1);
            }
            this.f16708D = str;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private String m15750c() {
        StringBuilder sb2 = new StringBuilder("v9.643|");
        sb2.append(this.f16712H);
        sb2.append("|");
        String str = Build.MODEL;
        sb2.append(str);
        sb2.append("&cu=");
        sb2.append(this.f16712H);
        sb2.append("&mb=");
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: com.baidu.location.b.a$a */
    public class a extends AbstractC3744f {

        /* JADX INFO: renamed from: a */
        String f16741a = null;

        /* JADX INFO: renamed from: b */
        boolean f16742b = false;

        public a() {
            this.f17767el = new HashMap();
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15756a(boolean z10) {
            if (z10 && this.f17765ej != null) {
                try {
                    new JSONObject(this.f17765ej);
                    if (C3646a.this.f16706B != null) {
                        SharedPreferences.Editor editorEdit = C3646a.this.f16706B.edit();
                        editorEdit.putString(C3646a.f16705A + "_newConfig", Base64.encodeToString(C3746h.m16477a(this.f17765ej.getBytes()), 0));
                        editorEdit.apply();
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            Map<String, Object> map = this.f17767el;
            if (map != null) {
                map.clear();
            }
            this.f16742b = false;
        }

        /* JADX INFO: renamed from: a */
        public void m15755a(String str) {
            if (this.f16742b) {
                return;
            }
            this.f16742b = true;
            this.f16741a = str;
            m16460b(C3742d.f17734f);
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15754a() {
            this.f17764ei = 2;
            String strEncode = Jni.encode(this.f16741a);
            this.f16741a = null;
            this.f17767el.put("qt", "conf");
            this.f17767el.put("req", strEncode);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3646a m15746a() {
        return b.f16744a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m15751a(double d10, double d11, String str) {
        SharedPreferences sharedPreferences;
        try {
            if (this.f16713I == null && str != null) {
                try {
                    if (str.equals("bd09") || str.equals("wgs84mc")) {
                        double[] dArrCoorEncrypt = Jni.coorEncrypt(d11, d10, BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        double d12 = dArrCoorEncrypt[1];
                        double d13 = dArrCoorEncrypt[0];
                        d10 = d12;
                        d11 = d13;
                    }
                    String str2 = String.format(Locale.US, "%.5f|%.5f", Double.valueOf(d11), Double.valueOf(d10));
                    this.f16713I = str2;
                    String strEncodeToString = Base64.encodeToString(str2.getBytes("UTF-8"), 0);
                    if (strEncodeToString != null && (sharedPreferences = this.f16706B) != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(f16705A + "_loc", strEncodeToString);
                        editorEdit.apply();
                    }
                } catch (Exception unused) {
                    this.f16713I = null;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m15752a(Context context, LocationClientOption locationClientOption, String str) {
        try {
            if (!this.f16710F && context != null) {
                this.f16710F = true;
                this.f16714J = context;
                if (locationClientOption == null) {
                    locationClientOption = new LocationClientOption();
                }
                this.f16711G = context.getPackageName();
                C3659l.m15931a().m15933a(this.f16714J);
                try {
                    this.f16712H = LBSAuthManager.getInstance(context).getCUID();
                } catch (Throwable unused) {
                    this.f16712H = null;
                }
                if (this.f16706B == null) {
                    this.f16706B = context.getSharedPreferences(f16705A + "BDLocConfig", 0);
                }
                SharedPreferences sharedPreferences = this.f16706B;
                if (sharedPreferences != null) {
                    long j10 = sharedPreferences.getLong(f16705A + "_lastCheckTime", 0L);
                    String string = this.f16706B.getString(f16705A + "_config", "");
                    String string2 = this.f16706B.getString(f16705A + "_newConfig", "");
                    if (!TextUtils.isEmpty(string2)) {
                        m15748a(new String(C3746h.m16482b(Base64.decode(string2, 0))));
                    } else if (!TextUtils.isEmpty(string)) {
                        m15748a(string);
                        SharedPreferences.Editor editorEdit = this.f16706B.edit();
                        editorEdit.remove(f16705A + "_config");
                        editorEdit.apply();
                    }
                    if (Math.abs((System.currentTimeMillis() / 1000) - j10) > this.f16707C) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences.Editor editorEdit2 = this.f16706B.edit();
                        editorEdit2.putLong(f16705A + "_lastCheckTime", jCurrentTimeMillis);
                        editorEdit2.apply();
                        m15747a(locationClientOption);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15747a(LocationClientOption locationClientOption) throws Throwable {
        String str = "&ver=" + C3746h.f17899x + "&usr=" + m15750c() + "&app=" + this.f16711G + "&prod=" + locationClientOption.prodName + "&newwf=1";
        String strSubstring = Build.VERSION.RELEASE;
        if (strSubstring != null && strSubstring.length() > 6) {
            strSubstring = strSubstring.substring(0, 6);
        }
        String str2 = str + "&sv=" + strSubstring;
        String strM16479b = C3746h.m16479b("ro.miui.ui.version.name");
        if (!TextUtils.isEmpty(strM16479b)) {
            str2 = str2 + "&miui=" + strM16479b;
        }
        String strM16499j = C3746h.m16499j();
        if (!TextUtils.isEmpty(strM16499j)) {
            str2 = str2 + "&mtk=" + strM16499j;
        }
        SharedPreferences sharedPreferencesM16033a = C3666s.m16033a(this.f16714J);
        String string = sharedPreferencesM16033a != null ? sharedPreferencesM16033a.getString("mapcity", null) : null;
        if (!TextUtils.isEmpty(string)) {
            str2 = str2 + "&city=" + string;
        }
        String strConcat = str2.concat("&sdk=9.643").concat("&stp=1");
        String string2 = this.f16706B.getString(f16705A + "_loc", null);
        if (!TextUtils.isEmpty(string2)) {
            try {
                strConcat = strConcat + "&loc=" + new String(Base64.decode(string2, 0), "UTF-8");
            } catch (Exception unused) {
            }
        }
        String str3 = strConcat + "&cnloc=" + C3659l.m15931a().m15936b();
        if (this.f16709E == null) {
            this.f16709E = new a();
        }
        this.f16709E.m15755a(str3);
    }

    /* JADX INFO: renamed from: a */
    public void m15753a(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            double[] dArr = this.f16727m;
            if (dArr != null && dArr.length > 0) {
                this.f16727m = null;
            }
            try {
                if (!jSONObject.has("bcar") || (jSONArray = jSONObject.getJSONArray("bcar")) == null || jSONArray.length() <= 0) {
                    return;
                }
                if (this.f16727m == null) {
                    this.f16727m = new double[jSONArray.length() * 4];
                }
                int i10 = 0;
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    this.f16727m[i10] = jSONArray.getJSONObject(i11).getDouble("x1");
                    this.f16727m[i10 + 1] = jSONArray.getJSONObject(i11).getDouble("y1");
                    int i12 = i10 + 3;
                    this.f16727m[i10 + 2] = jSONArray.getJSONObject(i11).getDouble("x2");
                    i10 += 4;
                    this.f16727m[i12] = jSONArray.getJSONObject(i11).getDouble("y2");
                }
            } catch (Exception unused) {
            }
        }
    }
}
