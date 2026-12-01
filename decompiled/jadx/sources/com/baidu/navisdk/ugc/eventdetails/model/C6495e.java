package com.baidu.navisdk.ugc.eventdetails.model;

import android.text.TextUtils;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.umeng.analytics.pro.C11791bd;
import java.util.ArrayList;
import java.util.Arrays;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.e */
/* JADX INFO: loaded from: classes2.dex */
public class C6495e {

    /* JADX INFO: renamed from: a */
    public int f30164a;

    /* JADX INFO: renamed from: b */
    public int f30165b;

    /* JADX INFO: renamed from: c */
    public int f30166c;

    /* JADX INFO: renamed from: d */
    public boolean f30167d;

    /* JADX INFO: renamed from: e */
    public long f30168e;

    /* JADX INFO: renamed from: f */
    public String f30169f;

    /* JADX INFO: renamed from: g */
    public String f30170g;

    /* JADX INFO: renamed from: h */
    public ArrayList<a> f30171h;

    /* JADX INFO: renamed from: i */
    public ArrayList<a> f30172i;

    /* JADX INFO: renamed from: j */
    public ArrayList<a> f30173j;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f30174a;

        /* JADX INFO: renamed from: b */
        public long f30175b;

        /* JADX INFO: renamed from: c */
        public String f30176c;

        /* JADX INFO: renamed from: e */
        public String f30178e;

        /* JADX INFO: renamed from: f */
        public boolean f30179f;

        /* JADX INFO: renamed from: g */
        public String f30180g;

        /* JADX INFO: renamed from: h */
        public String[] f30181h;

        /* JADX INFO: renamed from: i */
        public long f30182i;

        /* JADX INFO: renamed from: j */
        public long f30183j;

        /* JADX INFO: renamed from: k */
        public long f30184k;

        /* JADX INFO: renamed from: l */
        public int f30185l;

        /* JADX INFO: renamed from: m */
        public int f30186m;

        /* JADX INFO: renamed from: n */
        public int f30187n;

        /* JADX INFO: renamed from: o */
        public boolean f30188o;

        /* JADX INFO: renamed from: p */
        public b f30189p;

        /* JADX INFO: renamed from: d */
        public int f30177d = 0;

        /* JADX INFO: renamed from: q */
        public boolean f30190q = false;

        /* JADX INFO: renamed from: r */
        public int f30191r = 0;

        public String toString() {
            return "Comment{showTime='" + this.f30174a + "', sourceTime=" + this.f30175b + ", user='" + this.f30176c + "', userLevel=" + this.f30177d + ", picUrl='" + this.f30178e + "', isLocalPic=" + this.f30179f + ", content='" + this.f30180g + "', labels=" + Arrays.toString(this.f30181h) + ", id=" + this.f30182i + ", encryptId=" + this.f30183j + ", groupId=" + this.f30184k + ", useful=" + this.f30185l + ", useless=" + this.f30186m + ", voted=" + this.f30187n + ", videoInfo=" + this.f30189p + '}';
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m31992a(JSONObject jSONObject, boolean z10) {
        ArrayList<a> arrayList;
        ArrayList<a> arrayList2;
        ArrayList<a> arrayList3;
        if (jSONObject == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_EventDetails", "EventCommentsData parseCommentsData dataObject is null");
            }
            return false;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UgcModule_EventDetails", "EventCommentsData parseCommentsData data:" + jSONObject.toString());
        }
        try {
            this.f30164a = jSONObject.optInt("total_num");
            this.f30165b = jSONObject.optInt("total_page");
            int iOptInt = jSONObject.optInt("next_page");
            this.f30166c = iOptInt;
            this.f30167d = iOptInt == 1;
            this.f30168e = jSONObject.optLong("last_comment_id");
            this.f30169f = jSONObject.optString("top_ids");
            this.f30170g = jSONObject.optString("good_ids");
            ArrayList<a> arrayListM31990a = m31990a(jSONObject, "good_list", 2);
            if (z10 && (arrayList3 = this.f30171h) != null) {
                arrayList3.clear();
            }
            if (arrayListM31990a != null && arrayListM31990a.size() > 0) {
                if (this.f30171h == null) {
                    this.f30171h = new ArrayList<>(2);
                }
                this.f30171h.addAll(arrayListM31990a);
            }
            ArrayList<a> arrayListM31990a2 = m31990a(jSONObject, "top_list", 1);
            if (z10 && (arrayList2 = this.f30172i) != null) {
                arrayList2.clear();
            }
            if (arrayListM31990a2 != null && arrayListM31990a2.size() > 0) {
                if (this.f30172i == null) {
                    this.f30172i = new ArrayList<>(2);
                }
                this.f30172i.addAll(arrayListM31990a2);
            }
            ArrayList<a> arrayListM31990a3 = m31990a(jSONObject, "comment_list", 0);
            if (z10 && (arrayList = this.f30173j) != null) {
                arrayList.clear();
            }
            if (arrayListM31990a3 != null && arrayListM31990a3.size() > 0) {
                if (this.f30173j == null) {
                    this.f30173j = new ArrayList<>(8);
                }
                this.f30173j.addAll(arrayListM31990a3);
            }
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i3 = EnumC7268i.UGC;
            if (enumC7268i3.m38117c()) {
                enumC7268i3.m38116c("UgcModule_EventDetails", "EventCommentsData " + e10.toString());
            }
            return false;
        }
    }

    public String toString() {
        return "EventCommentsData{totalNum=" + this.f30164a + ", totalPage=" + this.f30165b + ", nextPage=" + this.f30166c + ", hasNextPage=" + this.f30167d + ", lastCommentId=" + this.f30168e + ", topIds=" + this.f30169f + ", goodIds" + this.f30170g + ", topList=" + this.f30172i + ", commentList=" + this.f30173j + '}';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.e$b */
    public static class b {

        /* JADX INFO: renamed from: c */
        public int f30194c;

        /* JADX INFO: renamed from: a */
        public String f30192a = null;

        /* JADX INFO: renamed from: b */
        public String f30193b = null;

        /* JADX INFO: renamed from: d */
        public String f30195d = null;

        /* JADX INFO: renamed from: e */
        public String f30196e = null;

        /* JADX INFO: renamed from: a */
        public void m31994a(b bVar) {
            if (bVar == null) {
                return;
            }
            this.f30192a = bVar.f30192a;
            this.f30193b = bVar.f30193b;
            this.f30194c = bVar.f30194c;
            this.f30196e = bVar.f30196e;
            this.f30195d = bVar.f30195d;
        }

        /* JADX INFO: renamed from: b */
        public void m31995b() {
            if (TextUtils.isEmpty(this.f30196e)) {
                try {
                    C7294v.m38312a(this.f30193b);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            } else {
                try {
                    C7294v.m38312a(this.f30196e);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
            if (TextUtils.isEmpty(this.f30195d)) {
                try {
                    C7294v.m38312a(this.f30192a);
                    return;
                } catch (Throwable th4) {
                    th4.printStackTrace();
                    return;
                }
            }
            try {
                C7294v.m38312a(this.f30195d);
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: c */
        public String m31996c() {
            if (!TextUtils.isEmpty(this.f30192a) && !TextUtils.isEmpty(this.f30193b)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("video_url", this.f30192a);
                    jSONObject.put("cover_url", this.f30193b);
                    jSONObject.put("duration", this.f30194c);
                    return jSONObject.toString();
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public boolean m31997d() {
            return (TextUtils.isEmpty(this.f30192a) || TextUtils.isEmpty(this.f30193b)) ? false : true;
        }

        public String toString() {
            return "VideoInfo{videoUrl='" + this.f30192a + "', coverUrl='" + this.f30193b + "', duration=" + this.f30194c + '}';
        }

        /* JADX INFO: renamed from: a */
        public void m31993a() {
            this.f30192a = null;
            this.f30193b = null;
            this.f30194c = 0;
            this.f30195d = null;
            this.f30196e = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<a> m31990a(JSONObject jSONObject, String str, int i10) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArray;
        ArrayList<a> arrayList = null;
        if (jSONObject != null && !TextUtils.isEmpty(str) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            arrayList = new ArrayList<>(length);
            for (int i11 = 0; i11 < length; i11++) {
                a aVar = new a();
                aVar.f30190q = false;
                aVar.f30191r = i10;
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                aVar.f30174a = jSONObject2.getString("show_time");
                aVar.f30175b = jSONObject2.optLong("sourcetime");
                aVar.f30176c = jSONObject2.getString(C11791bd.f66940m);
                aVar.f30177d = jSONObject2.optInt("user_level");
                if (jSONObject2.has("event_pic")) {
                    aVar.f30178e = jSONObject2.getString("event_pic");
                    aVar.f30179f = false;
                }
                aVar.f30180g = jSONObject2.getString("content");
                if (jSONObject2.has(AnnotatedPrivateKey.LABEL) && (jSONArray = jSONObject2.getJSONArray(AnnotatedPrivateKey.LABEL)) != null) {
                    aVar.f30181h = new String[jSONArray.length()];
                    for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                        aVar.f30181h[i12] = jSONArray.getString(i12);
                    }
                }
                aVar.f30182i = jSONObject2.optLong("id");
                aVar.f30183j = jSONObject2.optLong("id_encrypt");
                aVar.f30184k = jSONObject2.optLong("groupid");
                aVar.f30185l = jSONObject2.optInt("useful");
                aVar.f30186m = jSONObject2.optInt("useless");
                int iOptInt = jSONObject2.optInt("voted");
                aVar.f30187n = iOptInt;
                aVar.f30188o = iOptInt == 1;
                if (jSONObject2.has("video_info") && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("video_info")) != null) {
                    b bVar = new b();
                    aVar.f30189p = bVar;
                    bVar.f30193b = jSONObjectOptJSONObject.optString("cover_url");
                    aVar.f30189p.f30192a = jSONObjectOptJSONObject.optString("video_url");
                    aVar.f30189p.f30194c = jSONObjectOptJSONObject.optInt("duration");
                }
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m31991a() {
        this.f30164a = 0;
        this.f30165b = 0;
        this.f30166c = 0;
        this.f30167d = false;
        this.f30168e = 0L;
        this.f30169f = null;
        this.f30170g = null;
        ArrayList<a> arrayList = this.f30171h;
        if (arrayList != null) {
            arrayList.clear();
            this.f30171h = null;
        }
        ArrayList<a> arrayList2 = this.f30172i;
        if (arrayList2 != null) {
            arrayList2.clear();
            this.f30172i = null;
        }
        ArrayList<a> arrayList3 = this.f30173j;
        if (arrayList3 != null) {
            arrayList3.clear();
            this.f30173j = null;
        }
    }
}
