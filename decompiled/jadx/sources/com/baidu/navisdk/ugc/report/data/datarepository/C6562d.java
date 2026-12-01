package com.baidu.navisdk.ugc.report.data.datarepository;

import android.graphics.drawable.Drawable;
import com.baidu.navisdk.ugc.routereport.models.C6606a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.d */
/* JADX INFO: loaded from: classes2.dex */
public class C6562d {

    /* JADX INFO: renamed from: m */
    private static C6562d f30848m = null;

    /* JADX INFO: renamed from: n */
    public static boolean f30849n = false;

    /* JADX INFO: renamed from: c */
    private C6564f f30852c;

    /* JADX INFO: renamed from: f */
    private ArrayList<C6560b> f30855f;

    /* JADX INFO: renamed from: a */
    private a f30850a = null;

    /* JADX INFO: renamed from: b */
    private c f30851b = null;

    /* JADX INFO: renamed from: d */
    private String f30853d = null;

    /* JADX INFO: renamed from: e */
    private C6560b f30854e = null;

    /* JADX INFO: renamed from: g */
    private ArrayList<C6560b> f30856g = null;

    /* JADX INFO: renamed from: h */
    private ArrayList<C6560b> f30857h = null;

    /* JADX INFO: renamed from: i */
    private ArrayList<C6560b> f30858i = null;

    /* JADX INFO: renamed from: j */
    private ArrayList<C6560b> f30859j = null;

    /* JADX INFO: renamed from: k */
    private ArrayList<C6560b> f30860k = null;

    /* JADX INFO: renamed from: l */
    private b f30861l = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.d$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f30862a;

        /* JADX INFO: renamed from: b */
        public String f30863b;

        /* JADX INFO: renamed from: c */
        public String f30864c;

        /* JADX INFO: renamed from: d */
        public String f30865d;

        /* JADX INFO: renamed from: e */
        public String f30866e;

        /* JADX INFO: renamed from: f */
        public String f30867f;

        /* JADX INFO: renamed from: g */
        public String f30868g;

        public a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.f30862a = str;
            this.f30863b = str2;
            this.f30864c = str3;
            this.f30865d = str4;
            this.f30866e = str5;
            this.f30867f = str6;
            this.f30868g = str7;
        }

        public String toString() {
            return "ActBaseDataModel{entryIconUrl='" + this.f30862a + "', bannerIconUrl='" + this.f30863b + "', camaraIconUrl='" + this.f30864c + "', entryTips='" + this.f30865d + "', bannerTips='" + this.f30866e + "', camraTips='" + this.f30867f + "', bottonTips='" + this.f30868g + "'}";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.d$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public String f30869a = "";

        /* JADX INFO: renamed from: b */
        public ArrayList<a> f30870b = null;

        /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.d$b$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            int f30871a;

            /* JADX INFO: renamed from: b */
            String f30872b;

            /* JADX INFO: renamed from: c */
            String f30873c;

            /* JADX INFO: renamed from: d */
            Drawable f30874d = null;

            public String toString() {
                return "CheckBoxOption{type=" + this.f30871a + ", optionText='" + this.f30872b + "', IconUrl='" + this.f30873c + "', IconDrawable=" + this.f30874d + '}';
            }
        }

        public String toString() {
            return "CheckBoxContentModel{title='" + this.f30869a + "', optionList=" + Arrays.toString(this.f30870b.toArray()) + '}';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.d$c */
    public static class c {
    }

    private C6562d() {
        this.f30852c = null;
        this.f30855f = null;
        C6564f c6564fM32767e = C6564f.m32767e();
        this.f30852c = c6564fM32767e;
        this.f30855f = c6564fM32767e.m32770a();
    }

    /* JADX INFO: renamed from: c */
    private C6560b m32733c(JSONObject jSONObject) {
        C6560b c6560b = new C6560b();
        c6560b.f30834b = jSONObject.optInt("type");
        c6560b.f30833a = jSONObject.optString(MessageBundle.TITLE_ENTRY);
        c6560b.f30835c = jSONObject.optString("icon");
        c6560b.f30836d = jSONObject.optString("link");
        c6560b.f30837e = jSONObject.optString("describe");
        c6560b.f30838f = jSONObject.optString("marker");
        c6560b.f30839g = jSONObject.optString("markerColor");
        return c6560b;
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m32734d(JSONObject jSONObject) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcDataRepository", "parseCheckBoxContentData: " + jSONObject);
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.getJSONObject("ugc_navi_checkbox_content_2").optJSONObject("yongdu");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            b bVar = new b();
            this.f30861l = bVar;
            bVar.f30869a = jSONObjectOptJSONObject.optString(MessageBundle.TITLE_ENTRY);
            this.f30861l.f30870b = new ArrayList<>();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("option");
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                b.a aVar = new b.a();
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                aVar.f30872b = jSONObject2.optString("optionText");
                aVar.f30873c = jSONObject2.optString("optionIconUrl");
                aVar.f30871a = jSONObject2.optInt("optionType");
                this.f30861l.f30870b.add(aVar);
            }
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("UgcDataRepository", "解析后数据 : " + this.f30861l.toString());
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i3 = EnumC7268i.UGC;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("UgcDataRepository", "key获取数据失败" + jSONObject);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m32735e(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("map_feedback_15_3");
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcDataRepository", "mainDataObject" + jSONObject2);
            }
            if (jSONObject2 != null) {
                JSONArray jSONArray = jSONObject2.getJSONArray("location");
                JSONArray jSONArray2 = jSONObject2.getJSONArray("road");
                JSONArray jSONArray3 = jSONObject2.getJSONArray("other");
                int length = jSONArray.length();
                int length2 = jSONArray2.length();
                int length3 = jSONArray3.length();
                this.f30858i = new ArrayList<>(length);
                this.f30859j = new ArrayList<>(length2);
                this.f30860k = new ArrayList<>(length3);
                for (int i10 = 0; i10 < length; i10++) {
                    this.f30858i.add(m32733c(jSONArray.getJSONObject(i10)));
                }
                for (int i11 = 0; i11 < length2; i11++) {
                    this.f30859j.add(m32733c(jSONArray2.getJSONObject(i11)));
                }
                for (int i12 = 0; i12 < length3; i12++) {
                    this.f30860k.add(m32733c(jSONArray3.getJSONObject(i12)));
                }
            }
        } catch (Exception unused) {
            this.f30858i = null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static C6562d m32736h() {
        if (f30848m == null) {
            f30848m = new C6562d();
        }
        return f30848m;
    }

    /* JADX INFO: renamed from: i */
    private void m32737i() {
        if (this.f30855f == null || this.f30856g == null || this.f30857h == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f30855f.size(); i10++) {
            this.f30852c.m32772a(this.f30855f.get(i10), 1);
        }
        for (int i11 = 0; i11 < this.f30856g.size(); i11++) {
            this.f30852c.m32772a(this.f30856g.get(i11), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4 A[Catch: all -> 0x001b, Exception -> 0x0111, TryCatch #4 {Exception -> 0x0111, blocks: (B:37:0x00ab, B:39:0x00c4, B:40:0x00cc, B:42:0x00d4, B:43:0x00ec, B:45:0x00f4), top: B:60:0x00ab, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4 A[Catch: all -> 0x001b, Exception -> 0x0111, TryCatch #4 {Exception -> 0x0111, blocks: (B:37:0x00ab, B:39:0x00c4, B:40:0x00cc, B:42:0x00d4, B:43:0x00ec, B:45:0x00f4), top: B:60:0x00ab, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f4 A[Catch: all -> 0x001b, Exception -> 0x0111, TRY_LEAVE, TryCatch #4 {Exception -> 0x0111, blocks: (B:37:0x00ab, B:39:0x00c4, B:40:0x00cc, B:42:0x00d4, B:43:0x00ec, B:45:0x00f4), top: B:60:0x00ab, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public synchronized boolean m32740a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        boolean z10;
        try {
            if (jSONObject.has("ugc_sug")) {
                C6567i.m32802c().m32804a(jSONObject.getJSONObject("ugc_sug"));
                if (jSONObject.has("login_guide")) {
                    try {
                        if (jSONObject.optJSONObject("login_guide").optInt("value") == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        f30849n = z10;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    try {
                        C6606a.m33209a().m33215a(jSONObject.optJSONArray("ugc_carpage"), jSONObject.optJSONObject("route_result_end_error"));
                    } catch (Exception e11) {
                        EnumC7268i enumC7268i = EnumC7268i.UGC;
                        if (enumC7268i.m38117c()) {
                            enumC7268i.m38116c("UgcDataRepository", "parseCloudJson ugc_carpage " + e11.toString());
                        }
                    }
                    try {
                        C6606a.m33209a().m33214a(jSONObject.optJSONArray("ugc_finishpage"));
                    } catch (Exception e12) {
                        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                        if (enumC7268i2.m38117c()) {
                            enumC7268i2.m38116c("UgcDataRepository", "parseCloudJson ugc_finishpage " + e12.toString());
                        }
                    }
                    try {
                        m32742b(jSONObject);
                        this.f30857h = this.f30852c.m32773b();
                        m32735e(jSONObject);
                        m32734d(jSONObject);
                        jSONObjectOptJSONObject = jSONObject.optJSONObject("navi_report_entry_icon");
                        if (jSONObjectOptJSONObject != null) {
                            this.f30853d = jSONObjectOptJSONObject.optString("value");
                        }
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ugc_act");
                        if (jSONObjectOptJSONObject2 != null) {
                            this.f30850a = new a(jSONObjectOptJSONObject2.optString("entry_icon"), null, null, null, null, null, jSONObjectOptJSONObject2.optString("botton_tips"));
                        }
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("ugc_act_tips");
                        if (jSONObjectOptJSONObject3 != null) {
                            C6560b c6560b = new C6560b(jSONObjectOptJSONObject3.optString(TextBundle.TEXT_ENTRY), 0, jSONObjectOptJSONObject3.optString("icon"));
                            this.f30854e = c6560b;
                            c6560b.f30836d = jSONObjectOptJSONObject3.optString("url");
                        }
                    } catch (Exception unused) {
                        this.f30856g = null;
                        this.f30857h = null;
                        this.f30858i = null;
                        this.f30859j = null;
                        this.f30860k = null;
                        return false;
                    }
                } else {
                    C6606a.m33209a().m33215a(jSONObject.optJSONArray("ugc_carpage"), jSONObject.optJSONObject("route_result_end_error"));
                    C6606a.m33209a().m33214a(jSONObject.optJSONArray("ugc_finishpage"));
                    m32742b(jSONObject);
                    this.f30857h = this.f30852c.m32773b();
                    m32735e(jSONObject);
                    m32734d(jSONObject);
                    jSONObjectOptJSONObject = jSONObject.optJSONObject("navi_report_entry_icon");
                    if (jSONObjectOptJSONObject != null) {
                        this.f30853d = jSONObjectOptJSONObject.optString("value");
                    }
                    jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ugc_act");
                    if (jSONObjectOptJSONObject2 != null) {
                        this.f30850a = new a(jSONObjectOptJSONObject2.optString("entry_icon"), null, null, null, null, null, jSONObjectOptJSONObject2.optString("botton_tips"));
                    }
                    jSONObjectOptJSONObject3 = jSONObject.optJSONObject("ugc_act_tips");
                    if (jSONObjectOptJSONObject3 != null) {
                        C6560b c6560b2 = new C6560b(jSONObjectOptJSONObject3.optString(TextBundle.TEXT_ENTRY), 0, jSONObjectOptJSONObject3.optString("icon"));
                        this.f30854e = c6560b2;
                        c6560b2.f30836d = jSONObjectOptJSONObject3.optString("url");
                    }
                }
            } else if (jSONObject.has("login_guide")) {
                if (jSONObject.optJSONObject("login_guide").optInt("value") == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                f30849n = z10;
                C6606a.m33209a().m33215a(jSONObject.optJSONArray("ugc_carpage"), jSONObject.optJSONObject("route_result_end_error"));
                C6606a.m33209a().m33214a(jSONObject.optJSONArray("ugc_finishpage"));
                m32742b(jSONObject);
                this.f30857h = this.f30852c.m32773b();
                m32735e(jSONObject);
                m32734d(jSONObject);
                jSONObjectOptJSONObject = jSONObject.optJSONObject("navi_report_entry_icon");
                if (jSONObjectOptJSONObject != null) {
                    this.f30853d = jSONObjectOptJSONObject.optString("value");
                }
                jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ugc_act");
                if (jSONObjectOptJSONObject2 != null) {
                    this.f30850a = new a(jSONObjectOptJSONObject2.optString("entry_icon"), null, null, null, null, null, jSONObjectOptJSONObject2.optString("botton_tips"));
                }
                jSONObjectOptJSONObject3 = jSONObject.optJSONObject("ugc_act_tips");
                if (jSONObjectOptJSONObject3 != null) {
                    C6560b c6560b3 = new C6560b(jSONObjectOptJSONObject3.optString(TextBundle.TEXT_ENTRY), 0, jSONObjectOptJSONObject3.optString("icon"));
                    this.f30854e = c6560b3;
                    c6560b3.f30836d = jSONObjectOptJSONObject3.optString("url");
                }
            } else {
                C6606a.m33209a().m33215a(jSONObject.optJSONArray("ugc_carpage"), jSONObject.optJSONObject("route_result_end_error"));
                C6606a.m33209a().m33214a(jSONObject.optJSONArray("ugc_finishpage"));
                m32742b(jSONObject);
                this.f30857h = this.f30852c.m32773b();
                m32735e(jSONObject);
                m32734d(jSONObject);
                jSONObjectOptJSONObject = jSONObject.optJSONObject("navi_report_entry_icon");
                if (jSONObjectOptJSONObject != null) {
                    this.f30853d = jSONObjectOptJSONObject.optString("value");
                }
                jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ugc_act");
                if (jSONObjectOptJSONObject2 != null) {
                    this.f30850a = new a(jSONObjectOptJSONObject2.optString("entry_icon"), null, null, null, null, null, jSONObjectOptJSONObject2.optString("botton_tips"));
                }
                jSONObjectOptJSONObject3 = jSONObject.optJSONObject("ugc_act_tips");
                if (jSONObjectOptJSONObject3 != null) {
                    C6560b c6560b4 = new C6560b(jSONObjectOptJSONObject3.optString(TextBundle.TEXT_ENTRY), 0, jSONObjectOptJSONObject3.optString("icon"));
                    this.f30854e = c6560b4;
                    c6560b4.f30836d = jSONObjectOptJSONObject3.optString("url");
                }
            }
        } catch (Exception e13) {
            if (EnumC7268i.UGC.m38120d()) {
                e13.printStackTrace();
            }
        }
        throw th;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m32742b(JSONObject jSONObject) {
        ArrayList arrayList;
        ArrayList arrayList2;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcDataRepository", "parseUgcDynamicEvents: " + jSONObject);
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("ugc_map");
            JSONArray jSONArray2 = jSONObject.getJSONArray("ugc_navi");
            if (jSONArray != null) {
                arrayList = new ArrayList(jSONArray.length() + 1);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                    int i11 = jSONObject2.getInt("type");
                    if (this.f30852c.m32778d(i11)) {
                        arrayList.add(new C6560b(jSONObject2.getString(MessageBundle.TITLE_ENTRY), i11, jSONObject2.getString("icon")));
                    }
                }
            } else {
                arrayList = null;
            }
            if (jSONArray2 != null) {
                arrayList2 = new ArrayList(jSONArray2.length() + 1);
                for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i12);
                    int i13 = jSONObject3.getInt("type");
                    if (this.f30852c.m32778d(i13)) {
                        arrayList2.add(new C6560b(jSONObject3.getString(MessageBundle.TITLE_ENTRY), i13, jSONObject3.getString("icon")));
                    }
                }
            } else {
                arrayList2 = null;
            }
            if (jSONObject.has("ugc_extreme_weather_item")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ugc_extreme_weather_item");
                C6560b c6560b = jSONObjectOptJSONObject != null ? new C6560b(jSONObjectOptJSONObject.optString(MessageBundle.TITLE_ENTRY), jSONObjectOptJSONObject.optInt("type"), jSONObjectOptJSONObject.optString("icon")) : null;
                if (c6560b != null && this.f30852c.m32778d(c6560b.f30834b)) {
                    if (arrayList != null) {
                        arrayList.add(c6560b);
                    }
                    if (arrayList2 != null) {
                        arrayList2.add(new C6560b(c6560b.f30833a, c6560b.f30834b, c6560b.f30835c));
                    }
                }
            }
            if (this.f30856g == null) {
                this.f30856g = new ArrayList<>(6);
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                this.f30856g.clear();
                this.f30856g.addAll(arrayList2);
            }
        } catch (Exception unused) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public ArrayList<C6560b> m32746f() {
        return this.f30852c.m32777d();
    }

    /* JADX INFO: renamed from: g */
    public void m32747g() {
        if (this.f30855f == null || this.f30856g == null || this.f30857h == null) {
            return;
        }
        m32737i();
    }

    public String toString() {
        return "UgcDataRepository{mActBaseDataModel=" + this.f30850a + ", mCommonBaseDataModel=" + this.f30851b + ", mNaviUgcReportIconUrl='" + this.f30853d + "', mMapUgcActTipModel=" + this.f30854e + ", mMapUgcDataList=" + this.f30855f + ", mNaviUgcDataList=" + this.f30856g + ", mNaviUgcMayiDataList=" + this.f30857h + ", mMapPositionFeedBackDataList=" + this.f30858i + ", mMapRoadFeedBackDataList=" + this.f30859j + ", mMapOtherFeedBackDataList=}";
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C6560b> m32743c() {
        if (this.f30855f == null) {
            this.f30855f = this.f30852c.m32770a();
        }
        return this.f30855f;
    }

    /* JADX INFO: renamed from: e */
    public ArrayList<C6560b> m32745e() {
        if (this.f30856g == null) {
            this.f30856g = this.f30852c.m32775c();
        }
        return this.f30856g;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<C6560b> m32744d() {
        if (this.f30857h == null) {
            this.f30857h = this.f30852c.m32773b();
        }
        return this.f30857h;
    }

    /* JADX INFO: renamed from: b */
    public String m32741b() {
        return this.f30853d;
    }

    /* JADX INFO: renamed from: a */
    public a m32738a() {
        return this.f30850a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32739a(int i10) {
        ArrayList<C6560b> arrayList = this.f30857h;
        if (arrayList == null) {
            return false;
        }
        Iterator<C6560b> it = arrayList.iterator();
        while (it.hasNext()) {
            if (i10 == it.next().f30834b) {
                return true;
            }
        }
        return false;
    }
}
