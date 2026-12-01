package com.baidu.navisdk.yellowtipdata.model;

import android.text.TextUtils;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C7489b {

    /* JADX INFO: renamed from: b */
    private static ArrayList<d> f35885b;

    /* JADX INFO: renamed from: c */
    private static ArrayList<c> f35886c;

    /* JADX INFO: renamed from: d */
    private static ArrayList<b> f35887d;

    /* JADX INFO: renamed from: a */
    public static final C7489b f35884a = new C7489b();

    /* JADX INFO: renamed from: e */
    private static ArrayList<b> f35888e = new ArrayList<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f35889a = "#FFFF7F50";

        /* JADX INFO: renamed from: b */
        private String f35890b = "#FFFFFFFF";

        /* JADX INFO: renamed from: a */
        public final void m39520a(String str) {
            str.getClass();
            this.f35889a = str;
        }

        /* JADX INFO: renamed from: b */
        public final void m39521b(String str) {
            str.getClass();
            this.f35890b = str;
        }

        public String toString() {
            return "DuTipTextColor(dayColor='" + this.f35889a + "', nightColor='" + this.f35890b + "')";
        }
    }

    private C7489b() {
    }

    /* JADX INFO: renamed from: a */
    private final void m39512a() {
        f35888e.add(new b(0, new c("", ""), new d("", "", -1), 0));
        f35888e.add(new b(1, new c("#3377FF", "#11141A"), new d("https://lbsnavi.cdn.bcebos.com/base/online/20230402171559/jiaojingtuijian_test.png", "https://lbsnavi.cdn.bcebos.com/base/online/20230402171559/jiaojingtuijian_test.png", -1), 15));
        f35888e.add(new b(2, new c("#00BE9B", "#11141A"), new d("https://lbsnavi.cdn.bcebos.com/base/online/20230402171550/shengyouluxian_test.png", "https://lbsnavi.cdn.bcebos.com/base/online/20230402171550/shengyouluxian_test.png", -1), 15));
        f35888e.add(new b(3, new c("#3377FF", "#11141A"), new d("https://lbsnavi.cdn.bcebos.com/base/online/20230412221816/shulu_select.png", "https://lbsnavi.cdn.bcebos.com/base/online/20230412221823/shulu_unselect.png", -1), 15));
    }

    /* JADX INFO: renamed from: b */
    private final ArrayList<c> m39513b(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<c> arrayList = new ArrayList<>();
        if (jSONObject != null && !TextUtils.isEmpty(jSONObject.toString()) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("tag_color")) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                c cVar = new c();
                Object objOpt = jSONArrayOptJSONArray.opt(i10);
                if (objOpt == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString = ((JSONObject) objOpt).optString("select");
                strOptString.getClass();
                cVar.m39531a(strOptString);
                Object objOpt2 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt2 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString2 = ((JSONObject) objOpt2).optString("un_select");
                strOptString2.getClass();
                cVar.m39533b(strOptString2);
                arrayList.add(cVar);
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CloudRouteTabModel", "parseRouteTabColor: arrayList = " + arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private final ArrayList<d> m39514c(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<d> arrayList = new ArrayList<>();
        if (jSONObject != null && !TextUtils.isEmpty(jSONObject.toString()) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("tag_icon")) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                d dVar = new d();
                Object objOpt = jSONArrayOptJSONArray.opt(i10);
                if (objOpt == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString = ((JSONObject) objOpt).optString("select_url");
                strOptString.getClass();
                dVar.m39536a(strOptString);
                Object objOpt2 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt2 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString2 = ((JSONObject) objOpt2).optString("unselect_url");
                strOptString2.getClass();
                dVar.m39538b(strOptString2);
                Object objOpt3 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt3 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                dVar.m39535a(((JSONObject) objOpt3).optInt("play_count"));
                arrayList.add(dVar);
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CloudRouteTabModel", "parseRouteTabIcon: arrayList = " + arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private final ArrayList<b> m39515d(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<b> arrayList = new ArrayList<>();
        if (jSONObject != null && !TextUtils.isEmpty(jSONObject.toString()) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("tag_types")) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                b bVar = new b();
                Object objOpt = jSONArrayOptJSONArray.opt(i10);
                if (objOpt == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt = ((JSONObject) objOpt).optInt("id");
                Object objOpt2 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt2 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt2 = ((JSONObject) objOpt2).optInt("tab", 15);
                Object objOpt3 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt3 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt3 = ((JSONObject) objOpt3).optInt("color");
                ArrayList<c> arrayList2 = f35886c;
                d dVar = null;
                c cVar = (arrayList2 == null || arrayList2.size() <= iOptInt3) ? null : arrayList2.get(iOptInt3);
                Object objOpt4 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt4 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt4 = ((JSONObject) objOpt4).optInt("icon");
                ArrayList<d> arrayList3 = f35885b;
                if (arrayList3 != null && arrayList3.size() > iOptInt4) {
                    dVar = arrayList3.get(iOptInt4);
                }
                bVar.m39523a(iOptInt);
                bVar.m39527b(iOptInt2);
                bVar.m39524a(cVar);
                bVar.m39525a(dVar);
                arrayList.add(bVar);
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CloudRouteTabModel", "parseRouteTabTag: arrayList = " + arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private final ArrayList<a> m39516e(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<a> arrayList = new ArrayList<>();
        if (jSONObject != null && !TextUtils.isEmpty(jSONObject.toString()) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("du_tip_text_color")) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                a aVar = new a();
                Object objOpt = jSONArrayOptJSONArray.opt(i10);
                if (objOpt == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString = ((JSONObject) objOpt).optString("day_color");
                strOptString.getClass();
                aVar.m39520a(strOptString);
                Object objOpt2 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt2 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString2 = ((JSONObject) objOpt2).optString("night_color");
                strOptString2.getClass();
                aVar.m39521b(strOptString2);
                arrayList.add(aVar);
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CloudRouteTabModel", "parseTipTextColor: arrayList = " + arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private int f35891a;

        /* JADX INFO: renamed from: b */
        private c f35892b;

        /* JADX INFO: renamed from: c */
        private d f35893c;

        /* JADX INFO: renamed from: d */
        private int f35894d;

        public b(int i10, c cVar, d dVar, int i11) {
            this();
            this.f35891a = i10;
            this.f35892b = cVar;
            this.f35893c = dVar;
            this.f35894d = i11;
        }

        /* JADX INFO: renamed from: a */
        public final void m39523a(int i10) {
            this.f35891a = i10;
        }

        /* JADX INFO: renamed from: b */
        public final d m39526b() {
            return this.f35893c;
        }

        /* JADX INFO: renamed from: c */
        public final int m39528c() {
            return this.f35891a;
        }

        /* JADX INFO: renamed from: d */
        public final int m39529d() {
            return this.f35894d;
        }

        public String toString() {
            return "RouteTabTag(id=" + this.f35891a + ", color=" + this.f35892b + ", icon=" + this.f35893c + ", tabType=" + this.f35894d + ')';
        }

        /* JADX INFO: renamed from: a */
        public final c m39522a() {
            return this.f35892b;
        }

        /* JADX INFO: renamed from: b */
        public final void m39527b(int i10) {
            this.f35894d = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m39524a(c cVar) {
            this.f35892b = cVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m39525a(d dVar) {
            this.f35893c = dVar;
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.b$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private String f35895a;

        /* JADX INFO: renamed from: b */
        private String f35896b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2) {
            this();
            str.getClass();
            str2.getClass();
            this.f35895a = str;
            this.f35896b = str2;
        }

        /* JADX INFO: renamed from: a */
        public final void m39531a(String str) {
            str.getClass();
            this.f35895a = str;
        }

        /* JADX INFO: renamed from: b */
        public final void m39533b(String str) {
            str.getClass();
            this.f35896b = str;
        }

        public String toString() {
            return "RouteTabTagColor(selectColor='" + this.f35895a + "', unselectColor='" + this.f35896b + "')";
        }

        /* JADX INFO: renamed from: a */
        public final String m39530a() {
            return this.f35895a;
        }

        /* JADX INFO: renamed from: b */
        public final String m39532b() {
            return this.f35896b;
        }

        public c() {
            this.f35895a = "#FF000000";
            this.f35896b = "#FFFFFFFF";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.b$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private String f35897a;

        /* JADX INFO: renamed from: b */
        private String f35898b;

        /* JADX INFO: renamed from: c */
        private int f35899c;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, int i10) {
            this();
            str.getClass();
            str2.getClass();
            this.f35897a = str;
            this.f35898b = str2;
            this.f35899c = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m39536a(String str) {
            str.getClass();
            this.f35897a = str;
        }

        /* JADX INFO: renamed from: b */
        public final void m39538b(String str) {
            str.getClass();
            this.f35898b = str;
        }

        /* JADX INFO: renamed from: c */
        public final String m39539c() {
            return this.f35898b;
        }

        public String toString() {
            return "RouteTabTagIcon(selectUrl='" + this.f35897a + "', unselectUrl='" + this.f35898b + "', playCount=" + this.f35899c + ')';
        }

        /* JADX INFO: renamed from: a */
        public final int m39534a() {
            return this.f35899c;
        }

        /* JADX INFO: renamed from: b */
        public final String m39537b() {
            return this.f35897a;
        }

        /* JADX INFO: renamed from: a */
        public final void m39535a(int i10) {
            this.f35899c = i10;
        }

        public d() {
            this.f35897a = "";
            this.f35898b = "";
            this.f35899c = 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m39518a(JSONObject jSONObject) {
        jSONObject.getClass();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("yellow_tips");
            JSONObject jSONObject3 = jSONObject.getJSONObject("route_tab_settings");
            m39516e(jSONObject2);
            f35885b = m39514c(jSONObject3);
            f35886c = m39513b(jSONObject3);
            f35887d = m39515d(jSONObject3);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                StringBuilder sb2 = new StringBuilder("parseJson: exception: ");
                e10.printStackTrace();
                sb2.append(C20221e0.f100007a);
                LogUtil.m37974e("CloudRouteTabModel", sb2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final b m39517a(int i10) {
        ArrayList<b> arrayList = f35887d;
        if (arrayList != null && i10 >= 0 && arrayList.size() > i10) {
            ArrayList<b> arrayList2 = f35887d;
            arrayList2.getClass();
            return arrayList2.get(i10);
        }
        if (f35888e.size() == 0) {
            m39512a();
        }
        if (i10 < 0 || f35888e.size() <= i10) {
            return null;
        }
        return f35888e.get(i10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m39519a(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
