package com.baidu.navisdk.module.newguide.settings.voice;

import android.text.TextUtils;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.voice.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5176c {

    /* JADX INFO: renamed from: Z */
    public static final b f25107Z = new b(null);

    /* JADX INFO: renamed from: A */
    private boolean f25108A;

    /* JADX INFO: renamed from: B */
    private int f25109B;

    /* JADX INFO: renamed from: C */
    private int f25110C;

    /* JADX INFO: renamed from: D */
    private int f25111D;

    /* JADX INFO: renamed from: E */
    private int f25112E;

    /* JADX INFO: renamed from: F */
    private int f25113F;

    /* JADX INFO: renamed from: G */
    private String f25114G;

    /* JADX INFO: renamed from: H */
    private int f25115H;

    /* JADX INFO: renamed from: I */
    private String f25116I;

    /* JADX INFO: renamed from: J */
    private String f25117J;

    /* JADX INFO: renamed from: K */
    private boolean f25118K;

    /* JADX INFO: renamed from: L */
    private String f25119L;

    /* JADX INFO: renamed from: M */
    private final long f25120M;

    /* JADX INFO: renamed from: N */
    private final int f25121N;

    /* JADX INFO: renamed from: O */
    private int f25122O;

    /* JADX INFO: renamed from: R */
    private boolean f25125R;

    /* JADX INFO: renamed from: S */
    private String f25126S;

    /* JADX INFO: renamed from: T */
    private boolean f25127T;

    /* JADX INFO: renamed from: U */
    private String f25128U;

    /* JADX INFO: renamed from: V */
    private String f25129V;

    /* JADX INFO: renamed from: W */
    private String f25130W;

    /* JADX INFO: renamed from: X */
    private String f25131X;

    /* JADX INFO: renamed from: Y */
    private boolean f25132Y;

    /* JADX INFO: renamed from: a */
    private String f25133a;

    /* JADX INFO: renamed from: b */
    private String f25134b;

    /* JADX INFO: renamed from: c */
    private String f25135c;

    /* JADX INFO: renamed from: e */
    private String f25137e;

    /* JADX INFO: renamed from: f */
    private String f25138f;

    /* JADX INFO: renamed from: g */
    private String f25139g;

    /* JADX INFO: renamed from: h */
    private boolean f25140h;

    /* JADX INFO: renamed from: i */
    private String f25141i;

    /* JADX INFO: renamed from: j */
    private int f25142j;

    /* JADX INFO: renamed from: k */
    private String f25143k;

    /* JADX INFO: renamed from: l */
    private int f25144l;

    /* JADX INFO: renamed from: m */
    private int f25145m;

    /* JADX INFO: renamed from: n */
    private String f25146n;

    /* JADX INFO: renamed from: o */
    private String f25147o;

    /* JADX INFO: renamed from: p */
    private String f25148p;

    /* JADX INFO: renamed from: q */
    private String f25149q;

    /* JADX INFO: renamed from: r */
    private String f25150r;

    /* JADX INFO: renamed from: s */
    private String f25151s;

    /* JADX INFO: renamed from: u */
    private boolean f25153u;

    /* JADX INFO: renamed from: v */
    private String f25154v;

    /* JADX INFO: renamed from: w */
    private String f25155w;

    /* JADX INFO: renamed from: x */
    private String f25156x;

    /* JADX INFO: renamed from: y */
    private String f25157y;

    /* JADX INFO: renamed from: z */
    private String f25158z;

    /* JADX INFO: renamed from: P */
    private boolean f25123P = true;

    /* JADX INFO: renamed from: Q */
    private final ArrayList<String> f25124Q = new ArrayList<>();

    /* JADX INFO: renamed from: t */
    private c f25152t = new c(this);

    /* JADX INFO: renamed from: d */
    private a f25136d = new a();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C15526s.m79938b(C5176c.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj != null) {
            C5176c c5176c = (C5176c) obj;
            return C15526s.m79938b(this.f25133a, c5176c.f25133a) && C15526s.m79938b(this.f25134b, c5176c.f25134b) && C15526s.m79938b(this.f25135c, c5176c.f25135c) && !this.f25136d.equals(c5176c.f25136d) && C15526s.m79938b(this.f25137e, c5176c.f25137e) && C15526s.m79938b(this.f25138f, c5176c.f25138f) && C15526s.m79938b(this.f25139g, c5176c.f25139g) && this.f25140h == c5176c.f25140h && C15526s.m79938b(this.f25141i, c5176c.f25141i) && this.f25142j == c5176c.f25142j && C15526s.m79938b(this.f25143k, c5176c.f25143k) && this.f25144l == c5176c.f25144l && this.f25145m == c5176c.f25145m && C15526s.m79938b(this.f25146n, c5176c.f25146n) && C15526s.m79938b(this.f25147o, c5176c.f25147o) && C15526s.m79938b(this.f25148p, c5176c.f25148p) && C15526s.m79938b(this.f25149q, c5176c.f25149q) && C15526s.m79938b(this.f25150r, c5176c.f25150r) && C15526s.m79938b(this.f25151s, c5176c.f25151s) && !this.f25152t.equals(c5176c.f25152t) && this.f25153u == c5176c.f25153u && C15526s.m79938b(this.f25154v, c5176c.f25154v) && C15526s.m79938b(this.f25155w, c5176c.f25155w) && C15526s.m79938b(this.f25156x, c5176c.f25156x) && C15526s.m79938b(this.f25157y, c5176c.f25157y) && C15526s.m79938b(this.f25158z, c5176c.f25158z) && this.f25108A == c5176c.f25108A && this.f25109B == c5176c.f25109B && this.f25110C == c5176c.f25110C && this.f25111D == c5176c.f25111D && this.f25112E == c5176c.f25112E && this.f25113F == c5176c.f25113F && C15526s.m79938b(this.f25114G, c5176c.f25114G) && this.f25115H == c5176c.f25115H && C15526s.m79938b(this.f25116I, c5176c.f25116I) && C15526s.m79938b(this.f25117J, c5176c.f25117J) && this.f25118K == c5176c.f25118K && C15526s.m79938b(this.f25119L, c5176c.f25119L) && this.f25120M == c5176c.f25120M && this.f25121N == c5176c.f25121N && this.f25122O == c5176c.f25122O && this.f25123P == c5176c.f25123P && C15526s.m79938b(this.f25124Q, c5176c.f25124Q) && this.f25125R == c5176c.f25125R && C15526s.m79938b(this.f25126S, c5176c.f25126S) && this.f25127T == c5176c.f25127T && C15526s.m79938b(this.f25128U, c5176c.f25128U) && C15526s.m79938b(this.f25129V, c5176c.f25129V) && C15526s.m79938b(this.f25130W, c5176c.f25130W) && C15526s.m79938b(this.f25131X, c5176c.f25131X);
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.module.newguide.settings.voice.NavVoiceDataBean");
        return false;
    }

    public int hashCode() {
        String str = this.f25133a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f25134b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f25135c;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f25136d.hashCode()) * 31;
        String str4 = this.f25137e;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f25138f;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f25139g;
        int iHashCode6 = (((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.f25140h)) * 31;
        String str7 = this.f25141i;
        int iHashCode7 = (((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.f25142j) * 31;
        String str8 = this.f25143k;
        int iHashCode8 = (((((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.f25144l) * 31) + this.f25145m) * 31;
        String str9 = this.f25146n;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.f25147o;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.f25148p;
        int iHashCode11 = (iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.f25149q;
        int iHashCode12 = (iHashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.f25150r;
        int iHashCode13 = (iHashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.f25151s;
        int iHashCode14 = (((((iHashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31) + this.f25152t.hashCode()) * 31) + Boolean.hashCode(this.f25153u)) * 31;
        String str15 = this.f25154v;
        int iHashCode15 = (iHashCode14 + (str15 != null ? str15.hashCode() : 0)) * 31;
        String str16 = this.f25155w;
        int iHashCode16 = (iHashCode15 + (str16 != null ? str16.hashCode() : 0)) * 31;
        String str17 = this.f25156x;
        int iHashCode17 = (iHashCode16 + (str17 != null ? str17.hashCode() : 0)) * 31;
        String str18 = this.f25157y;
        int iHashCode18 = (iHashCode17 + (str18 != null ? str18.hashCode() : 0)) * 31;
        String str19 = this.f25158z;
        int iHashCode19 = (((((((((((((iHashCode18 + (str19 != null ? str19.hashCode() : 0)) * 31) + Boolean.hashCode(this.f25108A)) * 31) + this.f25109B) * 31) + this.f25110C) * 31) + this.f25111D) * 31) + this.f25112E) * 31) + this.f25113F) * 31;
        String str20 = this.f25114G;
        int iHashCode20 = (((iHashCode19 + (str20 != null ? str20.hashCode() : 0)) * 31) + this.f25115H) * 31;
        String str21 = this.f25116I;
        int iHashCode21 = (iHashCode20 + (str21 != null ? str21.hashCode() : 0)) * 31;
        String str22 = this.f25117J;
        int iHashCode22 = (((iHashCode21 + (str22 != null ? str22.hashCode() : 0)) * 31) + Boolean.hashCode(this.f25118K)) * 31;
        String str23 = this.f25119L;
        int iHashCode23 = (((((((((((((iHashCode22 + (str23 != null ? str23.hashCode() : 0)) * 31) + Long.hashCode(this.f25120M)) * 31) + this.f25121N) * 31) + this.f25122O) * 31) + Boolean.hashCode(this.f25123P)) * 31) + this.f25124Q.hashCode()) * 31) + Boolean.hashCode(this.f25125R)) * 31;
        String str24 = this.f25126S;
        int iHashCode24 = (((iHashCode23 + (str24 != null ? str24.hashCode() : 0)) * 31) + Boolean.hashCode(this.f25127T)) * 31;
        String str25 = this.f25128U;
        int iHashCode25 = (iHashCode24 + (str25 != null ? str25.hashCode() : 0)) * 31;
        String str26 = this.f25129V;
        int iHashCode26 = (iHashCode25 + (str26 != null ? str26.hashCode() : 0)) * 31;
        String str27 = this.f25130W;
        int iHashCode27 = (iHashCode26 + (str27 != null ? str27.hashCode() : 0)) * 31;
        String str28 = this.f25131X;
        return iHashCode27 + (str28 != null ? str28.hashCode() : 0);
    }

    public String toString() {
        return "NavVoiceDataBean(id=" + this.f25133a + ", name=" + this.f25134b + ", voiceUrl=" + this.f25135c + ", audition=" + this.f25136d + ", imageUrl=" + this.f25137e + ", topImageUrl=" + this.f25138f + ", gifUrl=" + this.f25139g + ", isChecked=" + this.f25140h + ", pic=" + this.f25141i + ", imageType=" + this.f25142j + ", videoUrl=" + this.f25143k + ", downloadNum=" + this.f25144l + ", size=" + this.f25145m + ", md5=" + this.f25146n + ", videoMd5=" + this.f25147o + ", voiceTag=" + this.f25148p + ", symbol=" + this.f25149q + ", link=" + this.f25150r + ", heat=" + this.f25151s + ", download=" + this.f25152t + ", isRecommend=" + this.f25153u + ", recommendImageUrl=" + this.f25154v + ", listenUrl=" + this.f25155w + ", userIcon=" + this.f25156x + ", rankFloat=" + this.f25157y + ", userName=" + this.f25158z + ", isVip=" + this.f25108A + ", produceStatus=" + this.f25109B + ", isPublished=" + this.f25110C + ", remainTime=" + this.f25111D + ", queueNum=" + this.f25112E + ", tagLevel=" + this.f25113F + ", typeName=" + this.f25114G + ", updateStatus=" + this.f25115H + ", checkFailReason=" + this.f25116I + ", makingFailReason=" + this.f25117J + ", isPersonalizeVoice=" + this.f25118K + ", fatherId=" + this.f25119L + ", timeStamp=" + this.f25120M + ", voiceType=" + this.f25121N + ", currentScene=" + this.f25122O + ", isCanDownload=" + this.f25123P + ", personalizeTag=" + this.f25124Q + ", isHighPerformance=" + this.f25125R + ", videoListSubHead=" + this.f25126S + ", isShow=" + this.f25127T + ", attribute=" + this.f25128U + ", state=" + this.f25129V + ", category=" + this.f25130W + ", shareUrl=" + this.f25131X + ", isVirtualMan=" + this.f25132Y + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.voice.c$a */
    public static final class a implements Serializable {

        /* JADX INFO: renamed from: d */
        public static final C21520a f25159d = new C21520a(null);

        /* JADX INFO: renamed from: a */
        private String f25160a;

        /* JADX INFO: renamed from: b */
        private String f25161b;

        /* JADX INFO: renamed from: c */
        private String f25162c;

        /* JADX INFO: renamed from: a */
        public final String m24359a() {
            if (TextUtils.isEmpty(this.f25162c)) {
                return !TextUtils.isEmpty(this.f25160a) ? this.f25160a : this.f25161b;
            }
            return this.f25162c;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.voice.c$a$a, reason: collision with other inner class name */
        public static final class C21520a {
            public /* synthetic */ C21520a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m24360a(String str) {
                a aVar = new a();
                if (TextUtils.isEmpty(str)) {
                    return aVar;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    aVar.f25162c = jSONObject.optString("mp3");
                    aVar.f25161b = jSONObject.optString("OGG");
                    aVar.f25160a = jSONObject.optString("wav");
                    return aVar;
                } catch (JSONException unused) {
                    EnumC7268i.PRO_NAV.m38116c("NavVoiceDataBean", "json parse error");
                    return aVar;
                }
            }

            private C21520a() {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.voice.c$c */
    public final class c implements Serializable {

        /* JADX INFO: renamed from: a */
        private int f25163a;

        /* JADX INFO: renamed from: b */
        private int f25164b = 0;

        public c(C5176c c5176c) {
        }

        /* JADX INFO: renamed from: a */
        public final void m24368a(int i10) {
            this.f25163a = i10;
        }

        /* JADX INFO: renamed from: b */
        public final void m24369b(int i10) {
            this.f25164b = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!C15526s.m79938b(c.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            if (obj != null) {
                c cVar = (c) obj;
                return this.f25163a == cVar.f25163a && this.f25164b == cVar.f25164b;
            }
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.module.newguide.settings.voice.NavVoiceDataBean.VoiceDownloadBean");
            return false;
        }

        public int hashCode() {
            return (this.f25163a * 31) + this.f25164b;
        }

        public String toString() {
            return "DownloadBean{progress=" + this.f25163a + ", status=" + this.f25164b + '}';
        }

        /* JADX INFO: renamed from: a */
        public final int m24367a() {
            return this.f25164b;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.voice.c$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final void m24361a(C5176c c5176c, String str) {
            if (c5176c == null || TextUtils.isEmpty(str)) {
                return;
            }
            Iterator it = C19614g0.m93879P0(str, new String[]{JNISearchConst.LAYER_ID_DIVIDER}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                c5176c.f25124Q.add((String) it.next());
            }
        }

        /* JADX INFO: renamed from: b */
        public final C5176c m24365b(String str) {
            C5176c c5176c = new C5176c();
            try {
                JSONObject jSONObject = new JSONObject(str);
                c5176c.f25133a = jSONObject.optString("id", "");
                c5176c.f25134b = jSONObject.optString("name");
                c5176c.f25135c = jSONObject.optString("voice_url");
                c5176c.f25137e = jSONObject.optString("image_url");
                c5176c.f25142j = jSONObject.optInt(RouteGuideParams.RGKey.ExpandMap.StreetImageType);
                c5176c.f25141i = jSONObject.optString("pic");
                c5176c.f25143k = jSONObject.optString("video_url");
                c5176c.f25144l = jSONObject.optInt("download_num");
                c5176c.f25148p = jSONObject.optString("description", "");
                c5176c.f25145m = jSONObject.optInt(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
                c5176c.f25146n = jSONObject.optString("md5");
                c5176c.f25147o = jSONObject.optString("video_md5");
                c5176c.f25150r = jSONObject.optString("link");
                c5176c.f25151s = jSONObject.optString("heat");
                c5176c.f25154v = jSONObject.optString("recommend_image_url");
                c5176c.f25139g = jSONObject.optString("gif_url");
                c5176c.f25131X = jSONObject.optString("detail_url");
                c5176c.f25136d = a.f25159d.m24360a(jSONObject.optString("child_voices"));
                c5176c.f25155w = jSONObject.optString("listen_url");
                if (TextUtils.isEmpty(c5176c.m24353e())) {
                    c5176c.f25155w = c5176c.f25136d.m24359a();
                }
                c5176c.f25156x = jSONObject.optString("user_icon");
                c5176c.f25157y = jSONObject.optString("float");
                c5176c.f25158z = jSONObject.optString("username");
                c5176c.f25108A = jSONObject.optInt("is_vip", 0) == 1;
                c5176c.f25109B = jSONObject.optInt("produce_status", 4);
                c5176c.f25110C = jSONObject.optInt("is_published", 0);
                c5176c.f25111D = jSONObject.optInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainTime);
                c5176c.f25112E = jSONObject.optInt("queue_num");
                c5176c.f25115H = jSONObject.optInt("is_can_update", 0);
                c5176c.f25138f = jSONObject.optString("top_image_url");
                c5176c.f25117J = jSONObject.optString("produce_reason");
                c5176c.f25116I = jSONObject.optString("check_reason");
                c5176c.f25118K = jSONObject.optInt("is_spec", 0) == 1;
                c5176c.m24346a(jSONObject.optString("base_id"));
                String strOptString = jSONObject.optString("spec_tag");
                strOptString.getClass();
                m24361a(c5176c, strOptString);
                c5176c.f25123P = jSONObject.optInt("is_can_download", 1) == 1;
                c5176c.f25126S = jSONObject.optString("subhead");
                c5176c.f25125R = jSONObject.optBoolean("is_high_performance", false);
                c5176c.f25127T = jSONObject.optInt("show_type") == 1;
                c5176c.m24347a(jSONObject.optInt("is_aivoice", 0) == 1 || jSONObject.optInt("voice_type") == 8);
                String strOptString2 = jSONObject.optString("share_url");
                if (!TextUtils.isEmpty(strOptString2)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString2);
                    c5176c.f25128U = jSONObject2.optString("attributes");
                    c5176c.f25130W = jSONObject2.optString("type");
                    c5176c.f25129V = jSONObject2.optString("spread");
                }
                return c5176c;
            } catch (JSONException unused) {
                EnumC7268i.PRO_NAV.m38116c("NavVoiceDataBean", "jsonObject parse error");
                return c5176c;
            }
        }

        /* JADX INFO: renamed from: c */
        public final ArrayList<C5176c> m24366c(String str) {
            str.getClass();
            ArrayList<C5176c> arrayList = new ArrayList<>();
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    arrayList.add(m24365b(jSONArray.getString(i10)));
                }
            } catch (JSONException e10) {
                EnumC7268i enumC7268i = EnumC7268i.VOICE_PAGE;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("NavVoiceDataBean", "createListFromJson(), data = " + str + " e = " + e10);
                }
            }
            return arrayList;
        }

        private b() {
        }

        /* JADX INFO: renamed from: a */
        public final C5176c m24363a(String str) {
            str.getClass();
            if (C19614g0.m93923o0(str)) {
                return null;
            }
            try {
                return m24365b(new JSONObject(str).getString("data"));
            } catch (JSONException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public final C5176c m24362a() {
            C5176c c5176c = new C5176c();
            c5176c.m24351c("默认女声");
            c5176c.m24349b("putonghua99");
            c5176c.m24345a(22544384);
            c5176c.f25130W = "官方";
            c5176c.m24348b().m24369b(4);
            c5176c.m24348b().m24368a(100);
            return c5176c;
        }

        /* JADX INFO: renamed from: a */
        public final C5176c m24364a(List<C5176c> list, String str) {
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (TextUtils.equals(list.get(i10).m24350c(), str)) {
                    return list.get(i10);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final String m24354f() {
        return this.f25134b;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m24355g() {
        return this.f25132Y;
    }

    /* JADX INFO: renamed from: c */
    public final String m24350c() {
        return this.f25133a;
    }

    /* JADX INFO: renamed from: d */
    public final String m24352d() {
        return this.f25137e;
    }

    /* JADX INFO: renamed from: e */
    public final String m24353e() {
        return this.f25155w;
    }

    /* JADX INFO: renamed from: b */
    public final c m24348b() {
        return this.f25152t;
    }

    /* JADX INFO: renamed from: c */
    public final void m24351c(String str) {
        this.f25134b = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m24346a(String str) {
        this.f25119L = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m24349b(String str) {
        this.f25133a = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m24347a(boolean z10) {
        this.f25132Y = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m24345a(int i10) {
        this.f25145m = i10;
    }

    /* JADX INFO: renamed from: a */
    public final String m24344a() {
        return this.f25130W;
    }
}
