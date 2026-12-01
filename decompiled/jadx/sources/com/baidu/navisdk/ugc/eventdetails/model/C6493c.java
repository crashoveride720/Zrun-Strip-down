package com.baidu.navisdk.ugc.eventdetails.model;

import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ugc.quickinput.tags.C6543b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6493c {

    /* JADX INFO: renamed from: L */
    private String f30103L;

    /* JADX INFO: renamed from: M */
    public C6543b f30104M;

    /* JADX INFO: renamed from: N */
    public C6543b f30105N;

    /* JADX INFO: renamed from: O */
    public String f30106O;

    /* JADX INFO: renamed from: P */
    public C6495e.b f30107P;

    /* JADX INFO: renamed from: Q */
    public C6495e f30108Q;

    /* JADX INFO: renamed from: R */
    public int f30109R;

    /* JADX INFO: renamed from: U */
    public String[] f30112U;

    /* JADX INFO: renamed from: V */
    public String f30113V;

    /* JADX INFO: renamed from: W */
    public ArrayList<C6497g> f30114W;

    /* JADX INFO: renamed from: X */
    public long f30115X;

    /* JADX INFO: renamed from: Y */
    public String f30116Y;

    /* JADX INFO: renamed from: Z */
    public String f30117Z;

    /* JADX INFO: renamed from: a0 */
    public String f30119a0;

    /* JADX INFO: renamed from: b0 */
    public String f30121b0;

    /* JADX INFO: renamed from: c0 */
    public String f30123c0;

    /* JADX INFO: renamed from: x */
    public C6495e.b f30145x;

    /* JADX INFO: renamed from: a */
    private c f30118a = null;

    /* JADX INFO: renamed from: b */
    private int f30120b = 0;

    /* JADX INFO: renamed from: c */
    private String f30122c = null;

    /* JADX INFO: renamed from: d */
    private String f30124d = null;

    /* JADX INFO: renamed from: e */
    private String f30126e = null;

    /* JADX INFO: renamed from: f */
    private String f30127f = null;

    /* JADX INFO: renamed from: g */
    private String f30128g = null;

    /* JADX INFO: renamed from: h */
    private String f30129h = null;

    /* JADX INFO: renamed from: i */
    private String f30130i = null;

    /* JADX INFO: renamed from: j */
    private int f30131j = 0;

    /* JADX INFO: renamed from: k */
    private int f30132k = 0;

    /* JADX INFO: renamed from: l */
    private int f30133l = 0;

    /* JADX INFO: renamed from: m */
    private String f30134m = null;

    /* JADX INFO: renamed from: n */
    private String f30135n = null;

    /* JADX INFO: renamed from: o */
    private String f30136o = null;

    /* JADX INFO: renamed from: p */
    private String f30137p = null;

    /* JADX INFO: renamed from: q */
    private String f30138q = null;

    /* JADX INFO: renamed from: r */
    private String[] f30139r = null;

    /* JADX INFO: renamed from: s */
    private String f30140s = null;

    /* JADX INFO: renamed from: t */
    private int f30141t = 0;

    /* JADX INFO: renamed from: u */
    private e f30142u = null;

    /* JADX INFO: renamed from: v */
    private d[] f30143v = null;

    /* JADX INFO: renamed from: w */
    private long f30144w = 0;

    /* JADX INFO: renamed from: y */
    private b f30146y = null;

    /* JADX INFO: renamed from: z */
    private long f30147z = 0;

    /* JADX INFO: renamed from: A */
    private long f30092A = 0;

    /* JADX INFO: renamed from: B */
    private String f30093B = null;

    /* JADX INFO: renamed from: C */
    private String f30094C = null;

    /* JADX INFO: renamed from: D */
    private String f30095D = null;

    /* JADX INFO: renamed from: E */
    private String f30096E = null;

    /* JADX INFO: renamed from: F */
    private ArrayList<String> f30097F = null;

    /* JADX INFO: renamed from: G */
    private String f30098G = null;

    /* JADX INFO: renamed from: H */
    private String f30099H = null;

    /* JADX INFO: renamed from: I */
    private String f30100I = null;

    /* JADX INFO: renamed from: J */
    public String f30101J = null;

    /* JADX INFO: renamed from: K */
    public String f30102K = null;

    /* JADX INFO: renamed from: S */
    public int f30110S = 1;

    /* JADX INFO: renamed from: T */
    public int f30111T = 0;

    /* JADX INFO: renamed from: d0 */
    public int f30125d0 = -1;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.c$a */
    public class a implements Comparator<C6497g> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C6497g c6497g, C6497g c6497g2) {
            long j10;
            long jM32010c = (c6497g == null ? Long.MAX_VALUE : c6497g.m32010c()) - (c6497g2 != null ? c6497g2.m32010c() : Long.MAX_VALUE);
            if (jM32010c > 2147483647L) {
                j10 = jM32010c - 2147483647L;
            } else {
                if (jM32010c >= -2147483648L) {
                    return (int) jM32010c;
                }
                j10 = jM32010c + 2147483647L;
            }
            return (int) j10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.c$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public String f30157a;

        /* JADX INFO: renamed from: b */
        public String f30158b;

        /* JADX INFO: renamed from: c */
        public String f30159c;

        /* JADX INFO: renamed from: d */
        public String f30160d;

        /* JADX INFO: renamed from: a */
        public String m31989a() {
            StringBuilder sb2 = new StringBuilder(7);
            if (!TextUtils.isEmpty(this.f30157a)) {
                sb2.append(this.f30157a);
            }
            if (!TextUtils.isEmpty(this.f30158b)) {
                sb2.append("\n");
                sb2.append(this.f30158b);
            }
            if (!TextUtils.isEmpty(this.f30159c)) {
                sb2.append("\n");
                sb2.append(this.f30159c);
            }
            if (!TextUtils.isEmpty(this.f30160d)) {
                sb2.append("\n");
                sb2.append(this.f30160d);
            }
            return sb2.toString().trim();
        }

        public String toString() {
            return "SubContent{startDay='" + this.f30157a + "', endDay='" + this.f30158b + "', weekDays='" + this.f30159c + "', interval='" + this.f30160d + "'}";
        }
    }

    /* JADX INFO: renamed from: W */
    private static Comparator<? super C6497g> m31881W() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m31882a(JSONObject jSONObject, boolean z10, C6493c c6493c, C6491a c6491a) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray4;
        if (jSONObject == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_EventDetails", "parseGetEventDetailResJSON jsonObj == null");
            }
            return false;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38123e()) {
            enumC7268i2.m38128g("UgcModule_EventDetails", "parseGetEventDetailResJSON " + jSONObject);
        }
        try {
            if (!z10) {
                try {
                    c6493c.m31927c(jSONObject.getInt("useful"));
                    c6493c.m31930d(jSONObject.getInt("useless"));
                } catch (Exception e10) {
                    e10.printStackTrace();
                    EnumC7268i enumC7268i3 = EnumC7268i.UGC;
                    if (enumC7268i3.m38117c()) {
                        enumC7268i3.m38116c("UgcModule_EventDetails", "parseGetEventDetailResJSON failed 1 " + e10.getMessage());
                    }
                }
                c6493c.m31933e(jSONObject.getInt("voted"));
                if (jSONObject.has("comment_num")) {
                    c6493c.m31922b(jSONObject.optInt("comment_num", 0));
                }
            }
            c6493c.m31936f(jSONObject.getInt("e_type"));
            if (c6491a != null) {
                c6491a.m31863b(c6493c.m31900P());
            }
            String string = jSONObject.getString("e_icon");
            String strTrim = null;
            c6493c.m31963s(string == null ? null : string.trim());
            c6493c.m31965t(jSONObject.optString("e_title"));
            c6493c.m31953n(jSONObject.optString("show_time"));
            String strOptString = jSONObject.optString("event_pic");
            if (strOptString != null) {
                strTrim = strOptString.trim();
            }
            c6493c.m31937f(strTrim);
            c6493c.m31959q(jSONObject.optString(C11791bd.f66940m));
            try {
                c6493c.m31928c(jSONObject.getString("away_from"));
                c6493c.m31956p(jSONObject.getString("time_interval"));
                c6493c.m31931d(jSONObject.getString("content"));
                c6493c.m31951m(jSONObject.getString("road_name"));
                c6493c.m31919a(m31884v(jSONObject.getString(AnnotatedPrivateKey.LABEL)));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (jSONObject.has("event_id")) {
                c6493c.m31924b(jSONObject.optLong("event_id"));
            }
            if (jSONObject.has("name")) {
                c6493c.m31941h(jSONObject.getString("name"));
            }
            if (jSONObject.has("point")) {
                c6493c.m31945j(jSONObject.getString("point"));
            }
            if (jSONObject.has("source") && (jSONArrayOptJSONArray4 = jSONObject.optJSONArray("source")) != null && jSONArrayOptJSONArray4.length() != 0) {
                int length = jSONArrayOptJSONArray4.length();
                d[] dVarArr = new d[length];
                int i10 = 0;
                while (i10 < length) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray4.getJSONObject(i10);
                    d dVar = new d();
                    if (jSONObject2.has("name")) {
                        dVar.f30154a = jSONObject2.optString("name", "");
                    }
                    if (jSONObject2.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                        dVar.f30155b = jSONObject2.optInt(MapBundleKey.MapObjKey.OBJ_LEVEL, 0);
                    }
                    if (jSONObject2.has("supplement")) {
                        dVar.f30156c = jSONObject2.optString("supplement", "");
                    }
                    dVarArr[i10] = dVar;
                    i10++;
                    jSONArrayOptJSONArray4 = jSONArrayOptJSONArray4;
                    length = length;
                }
                c6493c.m31918a(dVarArr);
            }
            if (jSONObject.has("supplement")) {
                c6493c.m31955o(jSONObject.optString("supplement", ""));
            }
            if (jSONObject.has("sub_content") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("sub_content")) != null) {
                e eVar = new e();
                if (jSONObjectOptJSONObject.has("start_day")) {
                    eVar.f30157a = jSONObjectOptJSONObject.optString("start_day", "");
                }
                if (jSONObjectOptJSONObject.has("end_day")) {
                    eVar.f30158b = jSONObjectOptJSONObject.optString("end_day", "");
                }
                if (jSONObjectOptJSONObject.has("week_days")) {
                    eVar.f30159c = jSONObjectOptJSONObject.optString("week_days", "");
                }
                if (jSONObjectOptJSONObject.has(C11807bt.f67070ba)) {
                    eVar.f30160d = jSONObjectOptJSONObject.optString(C11807bt.f67070ba, "");
                }
                c6493c.m31913a(eVar);
            }
            if (jSONObject.has("detail_id")) {
                c6493c.m31910a(jSONObject.optLong("detail_id"));
            }
            if (jSONObject.has("video_info")) {
                if (c6493c.f30145x == null) {
                    c6493c.f30145x = new C6495e.b();
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("video_info");
                if (jSONObjectOptJSONObject2 != null) {
                    c6493c.f30145x.f30192a = jSONObjectOptJSONObject2.optString("video_url");
                    c6493c.f30145x.f30193b = jSONObjectOptJSONObject2.optString("cover_url");
                    c6493c.f30145x.f30194c = jSONObjectOptJSONObject2.optInt("duration");
                }
            }
            int iOptInt = jSONObject.optInt("show_type", 1);
            c6493c.f30110S = iOptInt;
            if (iOptInt == 2 && c6491a != null && c6491a.m31874m()) {
                c6493c.f30110S = 3;
            }
            c6493c.f30111T = jSONObject.optInt("icon_id", 0);
            if (jSONObject.has("event_pics") && (jSONArrayOptJSONArray3 = jSONObject.optJSONArray("event_pics")) != null && jSONArrayOptJSONArray3.length() > 0) {
                c6493c.f30112U = new String[jSONArrayOptJSONArray3.length()];
                for (int i11 = 0; i11 < jSONArrayOptJSONArray3.length(); i11++) {
                    c6493c.f30112U[i11] = jSONArrayOptJSONArray3.optString(i11);
                }
            }
            c6493c.f30113V = jSONObject.optString("poi_name");
            if (c6491a != null) {
                if (jSONObject.has("poi_id")) {
                    c6491a.f30074u = jSONObject.optString("poi_id");
                }
                String str = c6493c.f30113V;
                c6491a.f30073t = str;
                if (TextUtils.isEmpty(str)) {
                    c6491a.f30073t = "地图上的点";
                }
            }
            if (jSONObject.has("chat_pic_list") || jSONObject.has("chat_video_list")) {
                c6493c.f30114W = new ArrayList<>();
                if (jSONObject.has("chat_pic_list") && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("chat_pic_list")) != null && jSONArrayOptJSONArray2.length() > 0) {
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i12);
                        c6493c.f30114W.add(new C6497g(jSONObjectOptJSONObject3.optString("picurl"), jSONObjectOptJSONObject3.optString("picurl"), 1, jSONObjectOptJSONObject3.optLong("timestamp")));
                    }
                }
                if (jSONObject.has("chat_video_list") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("chat_video_list")) != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i13 = 0; i13 < jSONArrayOptJSONArray.length(); i13++) {
                        JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i13);
                        c6493c.f30114W.add(new C6497g(jSONObjectOptJSONObject4.optString("cover_url"), jSONObjectOptJSONObject4.optString("video_url"), 2, jSONObjectOptJSONObject4.optLong("timestamp")));
                    }
                }
                if (c6493c.f30114W.size() > 1) {
                    Collections.sort(c6493c.f30114W, m31881W());
                }
            }
            if (jSONObject.has("room_id")) {
                EnumC7268i enumC7268i4 = EnumC7268i.UGC;
                if (enumC7268i4.m38120d()) {
                    enumC7268i4.m38122e("UgcModule_EventDetails", "roomId from SZserver is " + jSONObject.getLong("room_id"));
                }
                c6493c.f30115X = jSONObject.getLong("room_id");
            }
            if (jSONObject.has("room_guide")) {
                EnumC7268i enumC7268i5 = EnumC7268i.UGC;
                if (enumC7268i5.m38120d()) {
                    enumC7268i5.m38122e("UgcModule_EventDetails", "roomGuide from SZserver is " + jSONObject.getString("room_guide"));
                }
                c6493c.f30116Y = jSONObject.getString("room_guide");
            }
            c6493c.f30121b0 = jSONObject.optString("label_lane");
            c6493c.f30123c0 = jSONObject.optString("label_detail");
            c6493c.f30125d0 = jSONObject.optInt("platform", -1);
            return true;
        } catch (JSONException e12) {
            e12.printStackTrace();
            EnumC7268i enumC7268i6 = EnumC7268i.UGC;
            if (!enumC7268i6.m38117c()) {
                return false;
            }
            enumC7268i6.m38116c("UgcModule_EventDetails", "parseGetEventDetailResJSON failed 2 " + e12.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: u */
    public static C6493c m31883u(String str) {
        C6493c c6493c = new C6493c();
        try {
            if (m31882a(new JSONObject(str), false, c6493c, null)) {
                return c6493c;
            }
            return null;
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: v */
    private static String[] m31884v(String str) {
        if (str == null || str.length() <= 2) {
            return null;
        }
        String[] strArrSplit = str.substring(1, str.length() - 1).split(SystemInfoUtil.COMMA);
        if (strArrSplit.length >= 1) {
            strArrSplit[0] = strArrSplit[0].replace("\"", "");
        }
        if (strArrSplit.length >= 2) {
            strArrSplit[1] = strArrSplit[1].replace("\"", "");
        }
        if (TextUtils.isEmpty(strArrSplit[0]) && TextUtils.isEmpty(strArrSplit[1])) {
            return null;
        }
        return (strArrSplit.length <= 1 || TextUtils.isEmpty(strArrSplit[1])) ? new String[]{strArrSplit[0]} : strArrSplit;
    }

    /* JADX INFO: renamed from: A */
    public String m31885A() {
        return this.f30126e;
    }

    /* JADX INFO: renamed from: B */
    public d[] m31886B() {
        return this.f30143v;
    }

    /* JADX INFO: renamed from: C */
    public e m31887C() {
        return this.f30142u;
    }

    /* JADX INFO: renamed from: D */
    public String m31888D() {
        return this.f30103L;
    }

    /* JADX INFO: renamed from: E */
    public String m31889E() {
        return this.f30136o;
    }

    /* JADX INFO: renamed from: F */
    public ArrayList<C6495e.a> m31890F() {
        C6495e c6495e = this.f30108Q;
        if (c6495e == null) {
            return null;
        }
        return c6495e.f30172i;
    }

    /* JADX INFO: renamed from: G */
    public String m31891G() {
        C6495e c6495e = this.f30108Q;
        if (c6495e != null) {
            return c6495e.f30169f;
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public ArrayList<String> m31892H() {
        return this.f30097F;
    }

    /* JADX INFO: renamed from: I */
    public int m31893I() {
        return this.f30131j;
    }

    /* JADX INFO: renamed from: J */
    public int m31894J() {
        return this.f30132k;
    }

    /* JADX INFO: renamed from: K */
    public String m31895K() {
        return this.f30095D;
    }

    /* JADX INFO: renamed from: L */
    public String m31896L() {
        C6495e.b bVar = this.f30107P;
        if (bVar != null) {
            return bVar.m31996c();
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    public int m31897M() {
        return this.f30133l;
    }

    /* JADX INFO: renamed from: N */
    public String m31898N() {
        return this.f30122c;
    }

    /* JADX INFO: renamed from: O */
    public String m31899O() {
        return this.f30124d;
    }

    /* JADX INFO: renamed from: P */
    public int m31900P() {
        return this.f30120b;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m31901Q() {
        return (TextUtils.isEmpty(this.f30137p) && TextUtils.isEmpty(this.f30096E) && !m31905U()) ? false : true;
    }

    /* JADX INFO: renamed from: R */
    public boolean m31902R() {
        d[] dVarArr = this.f30143v;
        if (dVarArr != null && dVarArr.length > 0) {
            for (d dVar : dVarArr) {
                if (dVar != null && !dVar.m31988c()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: S */
    public boolean m31903S() {
        C6543b c6543b = this.f30105N;
        if (c6543b != null && c6543b.m32610a()) {
            return true;
        }
        C6543b c6543b2 = this.f30104M;
        return c6543b2 != null && c6543b2.m32610a();
    }

    /* JADX INFO: renamed from: T */
    public boolean m31904T() {
        return this.f30110S == 1;
    }

    /* JADX INFO: renamed from: U */
    public boolean m31905U() {
        C6495e.b bVar = this.f30107P;
        return bVar != null && bVar.m31997d();
    }

    /* JADX INFO: renamed from: V */
    public boolean m31906V() {
        return this.f30092A == 0;
    }

    /* JADX INFO: renamed from: b */
    public String m31921b() {
        C6495e c6495e = this.f30108Q;
        if (c6495e == null || c6495e.f30168e <= 0) {
            return "0";
        }
        return this.f30108Q.f30168e + "";
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C6495e.a> m31926c() {
        C6495e c6495e = this.f30108Q;
        if (c6495e == null) {
            return null;
        }
        return c6495e.f30173j;
    }

    /* JADX INFO: renamed from: d */
    public void m31931d(String str) {
        this.f30137p = str;
    }

    /* JADX INFO: renamed from: e */
    public void m31933e(int i10) {
        this.f30133l = i10;
    }

    /* JADX INFO: renamed from: f */
    public String m31935f() {
        return this.f30137p;
    }

    /* JADX INFO: renamed from: g */
    public int m31938g() {
        C6495e c6495e = this.f30108Q;
        if (c6495e == null) {
            return 0;
        }
        ArrayList<C6495e.a> arrayList = c6495e.f30173j;
        int size = arrayList != null ? arrayList.size() : 0;
        ArrayList<C6495e.a> arrayList2 = this.f30108Q.f30172i;
        if (arrayList2 != null) {
            size += arrayList2.size();
        }
        ArrayList<C6495e.a> arrayList3 = this.f30108Q.f30171h;
        return arrayList3 != null ? size + arrayList3.size() : size;
    }

    /* JADX INFO: renamed from: h */
    public void m31941h(String str) {
        this.f30093B = str;
    }

    /* JADX INFO: renamed from: i */
    public void m31943i(String str) {
        this.f30096E = str;
    }

    /* JADX INFO: renamed from: j */
    public void m31945j(String str) {
        this.f30094C = str;
    }

    /* JADX INFO: renamed from: k */
    public long m31946k() {
        return this.f30147z;
    }

    /* JADX INFO: renamed from: l */
    public String m31948l() {
        return this.f30128g;
    }

    /* JADX INFO: renamed from: m */
    public ArrayList<C6495e.a> m31950m() {
        C6495e c6495e = this.f30108Q;
        if (c6495e == null) {
            return null;
        }
        return c6495e.f30171h;
    }

    /* JADX INFO: renamed from: n */
    public String m31952n() {
        C6495e c6495e = this.f30108Q;
        if (c6495e != null) {
            return c6495e.f30170g;
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public String m31954o() {
        return this.f30098G;
    }

    /* JADX INFO: renamed from: p */
    public void m31956p(String str) {
        this.f30136o = str;
    }

    /* JADX INFO: renamed from: q */
    public void m31959q(String str) {
        this.f30130i = str;
    }

    /* JADX INFO: renamed from: r */
    public C6497g m31960r() {
        ArrayList<C6497g> arrayList = this.f30114W;
        if (arrayList == null) {
            return null;
        }
        for (C6497g c6497g : arrayList) {
            if (c6497g.m32011d() == 1) {
                return c6497g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public void m31963s(String str) {
        this.f30122c = str;
    }

    /* JADX INFO: renamed from: t */
    public void m31965t(String str) {
        this.f30124d = str;
    }

    public String toString() {
        return "BNRCEventDetailsModel{mOutlineDataBuild=" + this.f30118a + ", eType=" + this.f30120b + ", eIcon='" + this.f30122c + "', eTitle='" + this.f30124d + "', showTime='" + this.f30126e + "', eventPosition='" + this.f30127f + "', eventPic='" + this.f30128g + "', misc='" + this.f30129h + "', user='" + this.f30130i + "', useful=" + this.f30131j + ", useless=" + this.f30132k + ", voted=" + this.f30133l + ", userReport='" + this.f30134m + "', awayFrom='" + this.f30135n + "', timeInterval='" + this.f30136o + "', content='" + this.f30137p + "', roadName='" + this.f30138q + "', label=" + Arrays.toString(this.f30139r) + ", supplement='" + this.f30140s + "', commentsCount=" + this.f30141t + ", subContent=" + this.f30142u + ", sources=" + Arrays.toString(this.f30143v) + ", detailId=" + this.f30144w + ", videoInfoOnLine=" + this.f30145x + ", mCommentsDataBuild=" + this.f30146y + ", eventIdPlainText=" + this.f30147z + ", lastCommentId=" + this.f30092A + ", name='" + this.f30093B + "', point='" + this.f30094C + "', userPoint='" + this.f30095D + "', picPath='" + this.f30096E + "', uploadingPicPathList=" + this.f30097F + ", input='" + this.f30098G + "', rcInfo='" + this.f30099H + "', etaInfo='" + this.f30100I + "', congestionTime='" + this.f30101J + "', hasJamedTime='" + this.f30102K + "', sugWord='" + this.f30103L + "', laneTagData=" + this.f30104M + ", detailTagData=" + this.f30105N + ", realisticImgUrl='" + this.f30106O + "', videoInfo=" + this.f30107P + ", commentsData=" + this.f30108Q + ", newCommentNum=" + this.f30109R + ", showType=" + this.f30110S + ", subType=" + this.f30111T + ", detailPics=" + Arrays.toString(this.f30112U) + ", poiName='" + this.f30113V + "', mDetailImgAndVideoList=" + this.f30114W + ", roomId=" + this.f30115X + ", roomGuide='" + this.f30116Y + "', liveUrl='" + this.f30117Z + "', liveInfo='" + this.f30119a0 + "', labelLane='" + this.f30121b0 + "', labelDetail='" + this.f30123c0 + "', platform='" + this.f30125d0 + "'}";
    }

    /* JADX INFO: renamed from: w */
    public String m31968w() {
        return this.f30099H;
    }

    /* JADX INFO: renamed from: x */
    public String m31969x() {
        return this.f30106O;
    }

    /* JADX INFO: renamed from: y */
    public String m31970y() {
        return this.f30138q;
    }

    /* JADX INFO: renamed from: z */
    public String m31971z() {
        String str = !TextUtils.isEmpty(this.f30138q) ? this.f30138q : null;
        if (TextUtils.isEmpty(this.f30135n)) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return this.f30135n;
        }
        return str + " · " + this.f30135n;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private JSONObject f30148a = null;

        /* JADX INFO: renamed from: a */
        public void m31974a(JSONObject jSONObject) {
            this.f30148a = jSONObject;
        }

        /* JADX INFO: renamed from: a */
        public JSONObject m31973a() {
            return this.f30148a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.c$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private JSONObject f30149a = null;

        /* JADX INFO: renamed from: b */
        private boolean f30150b = false;

        /* JADX INFO: renamed from: c */
        private boolean f30151c = false;

        /* JADX INFO: renamed from: d */
        private String f30152d = null;

        /* JADX INFO: renamed from: e */
        private int f30153e = 0;

        /* JADX INFO: renamed from: a */
        public void m31977a(JSONObject jSONObject) {
            this.f30149a = jSONObject;
        }

        /* JADX INFO: renamed from: b */
        public JSONObject m31980b() {
            return this.f30149a;
        }

        /* JADX INFO: renamed from: c */
        public String m31982c() {
            return this.f30152d;
        }

        /* JADX INFO: renamed from: d */
        public int m31983d() {
            return this.f30153e;
        }

        /* JADX INFO: renamed from: e */
        public boolean m31984e() {
            return this.f30151c;
        }

        /* JADX INFO: renamed from: a */
        public void m31978a(boolean z10) {
            this.f30150b = z10;
        }

        /* JADX INFO: renamed from: b */
        public void m31981b(boolean z10) {
            this.f30151c = z10;
        }

        /* JADX INFO: renamed from: a */
        public void m31975a(int i10) {
            this.f30153e = i10;
        }

        /* JADX INFO: renamed from: a */
        public boolean m31979a() {
            return this.f30150b;
        }

        /* JADX INFO: renamed from: a */
        public void m31976a(String str) {
            this.f30152d = str;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m31930d(int i10) {
        this.f30132k = i10;
    }

    /* JADX INFO: renamed from: e */
    public b m31932e() {
        return this.f30146y;
    }

    /* JADX INFO: renamed from: f */
    public void m31936f(int i10) {
        this.f30120b = i10;
    }

    /* JADX INFO: renamed from: h */
    public long m31940h() {
        return this.f30144w;
    }

    /* JADX INFO: renamed from: i */
    public ArrayList<C6497g> m31942i() {
        return this.f30114W;
    }

    /* JADX INFO: renamed from: j */
    public String m31944j() {
        return this.f30100I;
    }

    /* JADX INFO: renamed from: k */
    public void m31947k(String str) {
        this.f30099H = str;
    }

    /* JADX INFO: renamed from: l */
    public void m31949l(String str) {
        this.f30106O = str;
    }

    /* JADX INFO: renamed from: o */
    public void m31955o(String str) {
        this.f30140s = str;
    }

    /* JADX INFO: renamed from: p */
    public String[] m31957p() {
        return this.f30139r;
    }

    /* JADX INFO: renamed from: q */
    public long m31958q() {
        return this.f30092A;
    }

    /* JADX INFO: renamed from: s */
    public String m31962s() {
        return this.f30093B;
    }

    /* JADX INFO: renamed from: t */
    public c m31964t() {
        return this.f30118a;
    }

    /* JADX INFO: renamed from: d */
    public int m31929d() {
        return this.f30141t;
    }

    /* JADX INFO: renamed from: e */
    public void m31934e(String str) {
        this.f30100I = str;
    }

    /* JADX INFO: renamed from: f */
    public void m31937f(String str) {
        this.f30128g = str;
    }

    /* JADX INFO: renamed from: c */
    public void m31928c(String str) {
        this.f30135n = str;
    }

    /* JADX INFO: renamed from: m */
    public void m31951m(String str) {
        this.f30138q = str;
    }

    /* JADX INFO: renamed from: n */
    public void m31953n(String str) {
        this.f30126e = str;
    }

    /* JADX INFO: renamed from: c */
    public void m31927c(int i10) {
        this.f30131j = i10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.c$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public String f30154a;

        /* JADX INFO: renamed from: b */
        public int f30155b = 0;

        /* JADX INFO: renamed from: c */
        public String f30156c;

        /* JADX INFO: renamed from: a */
        public void m31986a(d dVar) {
            if (dVar == null) {
                return;
            }
            this.f30155b = dVar.f30155b;
            this.f30156c = dVar.f30156c;
            this.f30154a = dVar.f30154a;
        }

        /* JADX INFO: renamed from: b */
        public int m31987b() {
            int i10 = this.f30155b;
            if (i10 == 1) {
                return C4662R.drawable.nsdk_ugc_detail_user_level_1;
            }
            if (i10 != 2) {
                return 0;
            }
            return C4662R.drawable.nsdk_ugc_detail_user_level_2;
        }

        /* JADX INFO: renamed from: c */
        public boolean m31988c() {
            return TextUtils.isEmpty(this.f30154a);
        }

        public String toString() {
            return "Source{name='" + this.f30154a + "', level=" + this.f30155b + ", supplement='" + this.f30156c + "'}";
        }

        /* JADX INFO: renamed from: a */
        public void m31985a() {
            this.f30155b = 0;
            this.f30156c = null;
            this.f30154a = null;
        }
    }

    /* JADX INFO: renamed from: u */
    public String m31966u() {
        return this.f30096E;
    }

    /* JADX INFO: renamed from: r */
    public void m31961r(String str) {
        this.f30095D = str;
    }

    /* JADX INFO: renamed from: b */
    public void m31925b(String str) {
        if (str == null) {
            return;
        }
        this.f30097F.remove(str);
    }

    /* JADX INFO: renamed from: g */
    public void m31939g(String str) {
        this.f30098G = str;
    }

    /* JADX INFO: renamed from: b */
    public void m31922b(int i10) {
        this.f30141t = i10;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "setCommentsCount: " + i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m31924b(long j10) {
        this.f30147z = j10;
    }

    /* JADX INFO: renamed from: b */
    public void m31923b(int i10, String str) {
        if (i10 != -1 && !TextUtils.isEmpty(str)) {
            if (this.f30104M == null) {
                this.f30104M = new C6543b();
            }
            C6543b c6543b = this.f30104M;
            c6543b.f30760a = str;
            c6543b.f30761b = i10;
            return;
        }
        this.f30104M = null;
    }

    /* JADX INFO: renamed from: v */
    public String m31967v() {
        return this.f30094C;
    }

    /* JADX INFO: renamed from: a */
    public boolean m31920a(JSONObject jSONObject, boolean z10) {
        ArrayList<C6495e.a> arrayList;
        if (jSONObject == null) {
            return false;
        }
        if (this.f30108Q == null) {
            this.f30108Q = new C6495e();
        }
        boolean zM31992a = this.f30108Q.m31992a(jSONObject, z10);
        if (zM31992a && (arrayList = this.f30108Q.f30173j) != null && arrayList.size() > 0) {
            ArrayList<C6495e.a> arrayList2 = this.f30108Q.f30173j;
            C6495e.a aVar = arrayList2.get(arrayList2.size() - 1);
            if (aVar != null) {
                this.f30092A = aVar.f30182i;
            }
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("parseAddComments: last --> ");
                sb2.append(aVar != null ? aVar.toString() : "null");
                enumC7268i.m38122e("UgcModule_EventDetails", sb2.toString());
            }
        }
        if (zM31992a) {
            this.f30141t = this.f30108Q.f30164a;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UgcModule_EventDetails", "parseAddComments result:  " + zM31992a + ", commentsCount: " + this.f30141t);
        }
        return zM31992a;
    }

    /* JADX INFO: renamed from: a */
    public void m31914a(C6495e.a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f30108Q == null) {
            this.f30108Q = new C6495e();
        }
        C6495e c6495e = this.f30108Q;
        if (c6495e.f30173j == null) {
            c6495e.f30173j = new ArrayList<>(8);
        }
        this.f30108Q.f30173j.add(0, aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m31919a(String[] strArr) {
        this.f30139r = strArr;
    }

    /* JADX INFO: renamed from: a */
    public void m31912a(c cVar) {
        this.f30118a = cVar;
    }

    /* JADX INFO: renamed from: a */
    public void m31911a(b bVar) {
        this.f30146y = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m31915a(String str) {
        if (this.f30097F == null) {
            this.f30097F = new ArrayList<>();
        }
        this.f30097F.add(str);
    }

    /* JADX INFO: renamed from: a */
    public void m31913a(e eVar) {
        this.f30142u = eVar;
    }

    /* JADX INFO: renamed from: a */
    public void m31918a(d[] dVarArr) {
        this.f30143v = dVarArr;
    }

    /* JADX INFO: renamed from: a */
    public void m31910a(long j10) {
        this.f30144w = j10;
    }

    /* JADX INFO: renamed from: a */
    public void m31916a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                this.f30103L = String.format("%s|%s", str2, str);
                return;
            } else {
                this.f30103L = String.format("|%s", str);
                return;
            }
        }
        this.f30103L = null;
    }

    /* JADX INFO: renamed from: a */
    public void m31917a(String str, String str2, int i10) {
        if (this.f30107P == null) {
            this.f30107P = new C6495e.b();
        }
        C6495e.b bVar = this.f30107P;
        bVar.f30196e = bVar.f30193b;
        bVar.f30195d = bVar.f30192a;
        bVar.f30192a = str;
        bVar.f30193b = str2;
        bVar.f30194c = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m31909a(int i10, String str) {
        if (i10 != -1 && !TextUtils.isEmpty(str)) {
            if (this.f30105N == null) {
                this.f30105N = new C6543b();
            }
            C6543b c6543b = this.f30105N;
            c6543b.f30760a = str;
            c6543b.f30761b = i10;
            return;
        }
        this.f30105N = null;
    }

    /* JADX INFO: renamed from: a */
    public void m31908a() {
        this.f30118a = null;
        this.f30120b = 0;
        this.f30122c = null;
        this.f30124d = null;
        this.f30126e = null;
        this.f30127f = null;
        this.f30128g = null;
        this.f30129h = null;
        this.f30130i = null;
        this.f30131j = 0;
        this.f30132k = 0;
        this.f30133l = 0;
        this.f30134m = null;
        this.f30135n = null;
        this.f30136o = null;
        this.f30137p = null;
        this.f30138q = null;
        this.f30139r = null;
        this.f30106O = null;
        this.f30147z = 0L;
        this.f30146y = null;
        this.f30092A = 0L;
        this.f30096E = null;
        this.f30098G = null;
        this.f30093B = null;
        this.f30094C = null;
        this.f30095D = null;
        this.f30141t = 0;
        this.f30143v = null;
        this.f30142u = null;
        this.f30144w = 0L;
        this.f30099H = null;
        this.f30100I = null;
        this.f30101J = null;
        this.f30102K = null;
        this.f30103L = null;
        this.f30107P = null;
        C6495e c6495e = this.f30108Q;
        if (c6495e != null) {
            c6495e.m31991a();
            this.f30108Q = null;
        }
        this.f30109R = 0;
        this.f30145x = null;
        this.f30104M = null;
        this.f30105N = null;
        this.f30110S = 1;
        this.f30111T = 0;
        this.f30112U = null;
        this.f30113V = null;
        this.f30115X = 0L;
        this.f30116Y = null;
        this.f30117Z = null;
        this.f30119a0 = null;
        this.f30121b0 = null;
        this.f30123c0 = null;
        this.f30125d0 = -1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX INFO: renamed from: a */
    public String m31907a(int i10) {
        boolean zIsEmpty = TextUtils.isEmpty(this.f30121b0);
        String str = this.f30123c0;
        String str2 = null;
        if (!zIsEmpty) {
            if (!TextUtils.isEmpty(str)) {
                return this.f30121b0 + this.f30123c0;
            }
            if (i10 == 110) {
                str2 = "施工";
            } else if (i10 != 3101) {
                switch (i10) {
                    case 101:
                        str2 = "拥堵";
                        break;
                    case 102:
                        str2 = "事故";
                        break;
                    case 103:
                        str2 = "管制";
                        break;
                }
            } else {
                str2 = "拥堵";
            }
            return this.f30121b0 + str2;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f30123c0;
    }
}
