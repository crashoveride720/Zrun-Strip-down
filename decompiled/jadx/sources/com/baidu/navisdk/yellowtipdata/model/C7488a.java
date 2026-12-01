package com.baidu.navisdk.yellowtipdata.model;

import android.text.TextUtils;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.yellowtipdata.model.data.C7492a;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7488a {

    /* JADX INFO: renamed from: b */
    private static ArrayList<a> f35859b;

    /* JADX INFO: renamed from: c */
    private static ArrayList<d> f35860c;

    /* JADX INFO: renamed from: d */
    private static ArrayList<b> f35861d;

    /* JADX INFO: renamed from: e */
    private static ArrayList<c> f35862e;

    /* JADX INFO: renamed from: f */
    private static ArrayList<C7492a> f35863f;

    /* JADX INFO: renamed from: a */
    public static final C7488a f35858a = new C7488a();

    /* JADX INFO: renamed from: g */
    private static ArrayList<a> f35864g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    private static ArrayList<a> f35865h = new ArrayList<>();

    /* JADX INFO: renamed from: i */
    private static ArrayList<a> f35866i = new ArrayList<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private int f35867a;

        /* JADX INFO: renamed from: b */
        private d f35868b;

        /* JADX INFO: renamed from: c */
        private ArrayList<c> f35869c;

        /* JADX INFO: renamed from: d */
        private b f35870d;

        /* JADX INFO: renamed from: e */
        private String f35871e;

        /* JADX INFO: renamed from: f */
        private C7492a f35872f;

        /* JADX INFO: renamed from: g */
        private int f35873g;

        /* JADX INFO: renamed from: h */
        private int f35874h;

        /* JADX INFO: renamed from: i */
        private int f35875i;

        /* JADX INFO: renamed from: j */
        private int f35876j;

        public a(int i10, d dVar, ArrayList<c> arrayList, b bVar, String str, C7492a c7492a, int i11, int i12, int i13, int i14) {
            str.getClass();
            this.f35867a = i10;
            this.f35868b = dVar;
            this.f35869c = arrayList;
            this.f35870d = bVar;
            this.f35871e = str;
            this.f35872f = c7492a;
            this.f35873g = i11;
            this.f35874h = i12;
            this.f35875i = i13;
            this.f35876j = i14;
        }

        /* JADX INFO: renamed from: a */
        public final int m39510a() {
            return this.f35873g;
        }

        /* JADX INFO: renamed from: b */
        public final int m39511b() {
            return this.f35867a;
        }

        public String toString() {
            return "ResultBottomBtn(id=" + this.f35867a + ", uiType=" + this.f35868b + ", subscripts=" + this.f35869c + ", subscriptControl=" + this.f35870d + ", text='" + this.f35871e + "', clickAction=" + this.f35872f + ", fromType=" + this.f35873g + ", tab=" + this.f35874h + ", cal_type=" + this.f35875i + ", location=" + this.f35876j + ')';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private int f35877a;

        /* JADX INFO: renamed from: b */
        private int f35878b;

        public b(int i10, int i11) {
            this.f35877a = i10;
            this.f35878b = i11;
        }

        public String toString() {
            return "ResultBottomBtnSubControl(displayControl=" + this.f35877a + ", playCount=" + this.f35878b + ')';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private String f35879a;

        /* JADX INFO: renamed from: b */
        private String f35880b;

        public c(String str, String str2) {
            str.getClass();
            str2.getClass();
            this.f35879a = str;
            this.f35880b = str2;
        }

        public String toString() {
            return "ResultBottomBtnSubscript(iconUrl='" + this.f35879a + "', playText='" + this.f35880b + "')";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.a$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private String f35881a;

        /* JADX INFO: renamed from: b */
        private String f35882b;

        /* JADX INFO: renamed from: c */
        private int f35883c;

        public d(String str, String str2, int i10) {
            str.getClass();
            str2.getClass();
            this.f35881a = str;
            this.f35882b = str2;
            this.f35883c = i10;
        }

        public String toString() {
            return "ResultBottomBtnUi(iconUrl='" + this.f35881a + "', darkIconUrl='" + this.f35882b + "', playCount=" + this.f35883c + ')';
        }
    }

    private C7488a() {
    }

    /* JADX INFO: renamed from: b */
    private final ArrayList<C7492a> m39504b(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<C7492a> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(jSONObject.toString()) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("btn_click_actions")) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i10);
                if (objOpt == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt = ((JSONObject) objOpt).optInt("key");
                Object objOpt2 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt2 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString = ((JSONObject) objOpt2).optString("value");
                strOptString.getClass();
                arrayList.add(new C7492a(iOptInt, strOptString, ""));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private final ArrayList<b> m39505c(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<b> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(jSONObject.toString()) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("btn_subscript_control")) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i10);
                if (objOpt == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt = ((JSONObject) objOpt).optInt("play_count");
                Object objOpt2 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt2 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                arrayList.add(new b(((JSONObject) objOpt2).optInt("display_control"), iOptInt));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private final ArrayList<c> m39506d(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<c> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(jSONObject.toString()) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("btn_subscript_ui")) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i10);
                if (objOpt == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString = ((JSONObject) objOpt).optString("icon");
                Object objOpt2 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt2 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString2 = ((JSONObject) objOpt2).optString("play_text");
                strOptString.getClass();
                strOptString2.getClass();
                arrayList.add(new c(strOptString, strOptString2));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private final ArrayList<d> m39507e(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<d> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(jSONObject.toString()) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("btn_ui")) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i10);
                if (objOpt == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString = ((JSONObject) objOpt).optString("url");
                Object objOpt2 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt2 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString2 = ((JSONObject) objOpt2).optString("dark_url");
                Object objOpt3 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt3 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt = ((JSONObject) objOpt3).optInt("play_count");
                strOptString.getClass();
                strOptString2.getClass();
                arrayList.add(new d(strOptString, strOptString2, iOptInt));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    private final ArrayList<a> m39508f(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<a> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(jSONObject.toString()) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("btn_types")) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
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
                int i11 = -1;
                int iOptInt2 = ((JSONObject) objOpt2).optInt("ui", -1);
                ArrayList<d> arrayList2 = f35860c;
                d dVar = (arrayList2 == null || arrayList2.size() <= iOptInt2) ? null : arrayList2.get(iOptInt2);
                Object objOpt3 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt3 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                JSONArray jSONArrayOptJSONArray2 = ((JSONObject) objOpt3).optJSONArray("subscript");
                ArrayList arrayList3 = new ArrayList();
                ArrayList<c> arrayList4 = f35862e;
                if (arrayList4 != null && jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    int i12 = 0;
                    while (i12 < length2) {
                        Object objOpt4 = jSONArrayOptJSONArray2.opt(i12);
                        if (objOpt4 == null) {
                            C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                            return null;
                        }
                        int iOptInt3 = ((JSONObject) objOpt4).optInt("id", i11);
                        if (arrayList4.size() > iOptInt3) {
                            arrayList3.add(arrayList4.get(iOptInt3));
                        }
                        i12++;
                        i11 = -1;
                    }
                }
                Object objOpt5 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt5 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt4 = ((JSONObject) objOpt5).optInt("subscript_control");
                ArrayList<b> arrayList5 = f35861d;
                b bVar = (arrayList5 == null || arrayList5.size() <= iOptInt4) ? null : arrayList5.get(iOptInt4);
                Object objOpt6 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt6 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                String strOptString = ((JSONObject) objOpt6).optString(TextBundle.TEXT_ENTRY);
                Object objOpt7 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt7 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt5 = ((JSONObject) objOpt7).optInt("click_action");
                ArrayList<C7492a> arrayList6 = f35863f;
                C7492a c7492a = (arrayList6 == null || arrayList6.size() <= iOptInt5) ? null : arrayList6.get(iOptInt5);
                Object objOpt8 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt8 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt6 = ((JSONObject) objOpt8).optInt("from_type");
                Object objOpt9 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt9 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt7 = ((JSONObject) objOpt9).optInt("tab");
                Object objOpt10 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt10 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt8 = ((JSONObject) objOpt10).optInt("cal_type");
                Object objOpt11 = jSONArrayOptJSONArray.opt(i10);
                if (objOpt11 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                int iOptInt9 = ((JSONObject) objOpt11).optInt("location");
                strOptString.getClass();
                arrayList.add(new a(iOptInt, dVar, arrayList3, bVar, strOptString, c7492a, iOptInt6, iOptInt7, iOptInt8, iOptInt9));
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CloudResultBottomModel", "parseResultBottomBtn: arrayList = " + arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m39509a(JSONObject jSONObject) {
        jSONObject.getClass();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("route_result_bottom_btn");
            jSONObject2.getClass();
            f35860c = m39507e(jSONObject2);
            f35861d = m39505c(jSONObject2);
            f35862e = m39506d(jSONObject2);
            f35863f = m39504b(jSONObject2);
            f35859b = m39508f(jSONObject2);
            m39503a();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CloudResultBottomModel", "parseJson: exception: " + e10.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final a m39502a(int i10) {
        ArrayList<a> arrayList = f35859b;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (arrayList.get(i11).m39511b() == i10) {
                return arrayList.get(i11);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private final void m39503a() {
        int size;
        ArrayList<a> arrayList = f35859b;
        if (arrayList == null || 1 > (size = arrayList.size())) {
            return;
        }
        int i10 = 1;
        while (true) {
            a aVarM39502a = f35858a.m39502a(i10);
            if (aVarM39502a != null) {
                if (aVarM39502a.m39510a() == 1) {
                    f35864g.add(aVarM39502a);
                } else {
                    f35865h.add(aVarM39502a);
                }
                f35866i.add(aVarM39502a);
            }
            if (i10 == size) {
                return;
            } else {
                i10++;
            }
        }
    }
}
