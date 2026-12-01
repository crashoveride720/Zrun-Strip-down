package com.baidu.navisdk.model.datastruct.chargestation;

import android.os.Bundle;
import android.os.Parcelable;
import com.baidu.entity.pb.DynamicBoard;
import com.baidu.entity.pb.RectBoard;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.model.datastruct.destrec.C4887c;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p057b.C3582i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p765yn.C20803r;
import p765yn.C20808w;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4878b implements Serializable {

    /* JADX INFO: renamed from: E */
    public static final b f23093E = new b(null);

    /* JADX INFO: renamed from: B */
    private boolean f23095B;

    /* JADX INFO: renamed from: D */
    private String f23097D;

    /* JADX INFO: renamed from: a */
    private String f23098a;

    /* JADX INFO: renamed from: c */
    private String f23100c;

    /* JADX INFO: renamed from: d */
    private String f23101d;

    /* JADX INFO: renamed from: e */
    private String f23102e;

    /* JADX INFO: renamed from: i */
    private int f23106i;

    /* JADX INFO: renamed from: j */
    private C4873b f23107j;

    /* JADX INFO: renamed from: k */
    private C7505c f23108k;

    /* JADX INFO: renamed from: l */
    private GeoPoint f23109l;

    /* JADX INFO: renamed from: n */
    private boolean f23111n;

    /* JADX INFO: renamed from: o */
    private int f23112o;

    /* JADX INFO: renamed from: s */
    private String f23116s;

    /* JADX INFO: renamed from: v */
    private int f23119v;

    /* JADX INFO: renamed from: w */
    private boolean f23120w;

    /* JADX INFO: renamed from: x */
    private boolean f23121x;

    /* JADX INFO: renamed from: z */
    private boolean f23123z;

    /* JADX INFO: renamed from: b */
    private List<C4887c> f23099b = C20803r.m97725l();

    /* JADX INFO: renamed from: f */
    private final ArrayList<d> f23103f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    private final ArrayList<Object> f23104g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    private int f23105h = -2;

    /* JADX INFO: renamed from: m */
    private int f23110m = -1;

    /* JADX INFO: renamed from: p */
    private final ArrayList<String> f23113p = new ArrayList<>();

    /* JADX INFO: renamed from: q */
    private int f23114q = -1;

    /* JADX INFO: renamed from: r */
    private final c f23115r = new c();

    /* JADX INFO: renamed from: t */
    private final e f23117t = new e();

    /* JADX INFO: renamed from: u */
    private a f23118u = new a();

    /* JADX INFO: renamed from: y */
    private boolean f23122y = true;

    /* JADX INFO: renamed from: A */
    private int f23094A = -1;

    /* JADX INFO: renamed from: C */
    private ArrayList<Integer> f23096C = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m22074a(List<C4887c> list) {
        list.getClass();
        this.f23099b = list;
    }

    /* JADX INFO: renamed from: b */
    public final void m22078b(String str) {
        this.f23116s = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m22081c(int i10) {
        this.f23112o = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m22086d(String str) {
        this.f23098a = str;
    }

    /* JADX INFO: renamed from: e */
    public final void m22089e(int i10) {
        this.f23114q = i10;
    }

    /* JADX INFO: renamed from: f */
    public final int m22090f() {
        return this.f23112o;
    }

    /* JADX INFO: renamed from: g */
    public final void m22093g(int i10) {
        this.f23106i = i10;
    }

    /* JADX INFO: renamed from: h */
    public final GeoPoint m22094h() {
        return this.f23109l;
    }

    /* JADX INFO: renamed from: i */
    public final int m22095i() {
        return this.f23105h;
    }

    /* JADX INFO: renamed from: j */
    public final ArrayList<Integer> m22096j() {
        return this.f23096C;
    }

    /* JADX INFO: renamed from: k */
    public final ArrayList<d> m22097k() {
        return this.f23103f;
    }

    /* JADX INFO: renamed from: l */
    public final String m22098l() {
        return this.f23100c;
    }

    /* JADX INFO: renamed from: m */
    public final int m22099m() {
        return this.f23119v;
    }

    /* JADX INFO: renamed from: n */
    public final String m22100n() {
        return this.f23116s;
    }

    /* JADX INFO: renamed from: o */
    public final C7505c m22101o() {
        return this.f23108k;
    }

    /* JADX INFO: renamed from: p */
    public final int m22102p() {
        return this.f23106i;
    }

    /* JADX INFO: renamed from: q */
    public final e m22103q() {
        return this.f23117t;
    }

    /* JADX INFO: renamed from: r */
    public final String m22104r() {
        return this.f23098a;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m22105s() {
        return this.f23111n;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m22106t() {
        int i10 = this.f23112o;
        return i10 == 4 || i10 == 5;
    }

    public String toString() {
        return "CsInfo(uid=" + this.f23098a + ", name=" + this.f23100c + ", distance=" + this.f23101d + ", time=" + this.f23102e + ", labels=" + this.f23103f + ", details=" + this.f23104g + ", groupId=" + this.f23105h + ", recommendFlag=" + this.f23106i + ", mapGData=" + this.f23107j + ", point=" + this.f23108k + ", geoPoint=" + this.f23109l + ", addDist=" + this.f23110m + ", isApproach=" + this.f23111n + ", extendFlag=" + this.f23112o + ", extendInfo=" + this.f23113p + ", linkIdx=" + this.f23114q + ", dynamicInfo=" + this.f23115r + ", nextUid=" + this.f23116s + ", staticInfo=" + this.f23117t + ", apertureInfo=" + this.f23118u + ", navStateFlag=" + this.f23119v + ", isB4NavStateShow=" + this.f23120w + ", isNavStateShow=" + this.f23121x + ", isRecGroup=" + this.f23122y + ", isRecommend=" + this.f23123z + ", brandType=" + this.f23094A + ", isServiceArea=" + this.f23095B + ", imageLabelIds=" + this.f23096C + ", talosStream=" + this.f23097D + "), destRecBoardDataList=" + this.f23099b;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m22107u() {
        return this.f23121x;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m22108v() {
        return this.f23122y;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m22109w() {
        return this.f23095B;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b$a */
    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a */
        private int f23124a = -1;

        /* JADX INFO: renamed from: b */
        private int f23125b = -1;

        static {
            new C21516a(null);
        }

        /* JADX INFO: renamed from: a */
        public final void m22110a(int i10) {
            this.f23125b = i10;
        }

        /* JADX INFO: renamed from: b */
        public final void m22111b(int i10) {
            this.f23124a = i10;
        }

        public String toString() {
            return "ApertureInfo(radius=" + this.f23124a + ", patternId=" + this.f23125b + ')';
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b$a$a, reason: collision with other inner class name */
        public static final class C21516a {
            public /* synthetic */ C21516a(C15509j c15509j) {
                this();
            }

            private C21516a() {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b$c */
    public static final class c implements Serializable {

        /* JADX INFO: renamed from: a */
        private int f23126a = -1;

        /* JADX INFO: renamed from: b */
        private int f23127b = -1;

        /* JADX INFO: renamed from: c */
        private int f23128c = -1;

        /* JADX INFO: renamed from: d */
        private int f23129d = -1;

        /* JADX INFO: renamed from: e */
        private int f23130e = -1;

        /* JADX INFO: renamed from: f */
        private int f23131f = -1;

        /* JADX INFO: renamed from: g */
        private int f23132g = -1;

        /* JADX INFO: renamed from: h */
        private int f23133h = -1;

        /* JADX INFO: renamed from: i */
        private int f23134i = -1;

        /* JADX INFO: renamed from: j */
        private int f23135j = -1;

        /* JADX INFO: renamed from: k */
        private String f23136k;

        /* JADX INFO: renamed from: l */
        private String f23137l;

        /* JADX INFO: renamed from: m */
        private int f23138m;

        /* JADX INFO: renamed from: n */
        private int f23139n;

        /* JADX INFO: renamed from: o */
        private int f23140o;

        /* JADX INFO: renamed from: p */
        private String f23141p;

        static {
            new a(null);
        }

        /* JADX INFO: renamed from: a */
        public final void m22115a(int i10) {
            this.f23127b = i10;
        }

        /* JADX INFO: renamed from: b */
        public final void m22118b(int i10) {
            this.f23128c = i10;
        }

        /* JADX INFO: renamed from: c */
        public final void m22121c(int i10) {
            this.f23130e = i10;
        }

        /* JADX INFO: renamed from: d */
        public final void m22124d(int i10) {
            this.f23129d = i10;
        }

        /* JADX INFO: renamed from: e */
        public final String m22125e() {
            return this.f23136k;
        }

        /* JADX INFO: renamed from: f */
        public final void m22128f(int i10) {
            this.f23133h = i10;
        }

        /* JADX INFO: renamed from: g */
        public final void m22130g(int i10) {
            this.f23132g = i10;
        }

        /* JADX INFO: renamed from: h */
        public final int m22131h() {
            return this.f23134i;
        }

        /* JADX INFO: renamed from: i */
        public final int m22133i() {
            return this.f23131f;
        }

        /* JADX INFO: renamed from: j */
        public final int m22135j() {
            return this.f23126a;
        }

        /* JADX INFO: renamed from: k */
        public final void m22137k(int i10) {
            this.f23134i = i10;
        }

        /* JADX INFO: renamed from: l */
        public final void m22138l(int i10) {
            this.f23131f = i10;
        }

        /* JADX INFO: renamed from: m */
        public final void m22139m(int i10) {
            this.f23126a = i10;
        }

        public String toString() {
            return "DynamicInfo(waterDropId=" + this.f23126a + ", cornerId=" + this.f23127b + ", detourDistance=" + this.f23128c + ", distanceFromMe=" + this.f23129d + ", detourTime=" + this.f23130e + ", timeFromMe=" + this.f23131f + ", fastTotal=" + this.f23132g + ", fastFree=" + this.f23133h + ", slowTotal=" + this.f23134i + ", slowFree=" + this.f23135j + ", panelContent=" + this.f23136k + ", panelLabel=" + this.f23137l + ", downHighKeyCs=" + this.f23138m + ", reliable=" + this.f23139n + ", queueTime=" + this.f23140o + ", queueText=" + this.f23141p + ')';
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b$c$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            private a() {
            }
        }

        /* JADX INFO: renamed from: a */
        public final int m22114a() {
            return this.f23129d;
        }

        /* JADX INFO: renamed from: b */
        public final void m22119b(String str) {
            this.f23137l = str;
        }

        /* JADX INFO: renamed from: c */
        public final int m22120c() {
            return this.f23133h;
        }

        /* JADX INFO: renamed from: d */
        public final int m22123d() {
            return this.f23132g;
        }

        /* JADX INFO: renamed from: e */
        public final void m22126e(int i10) {
            this.f23138m = i10;
        }

        /* JADX INFO: renamed from: f */
        public final String m22127f() {
            return this.f23137l;
        }

        /* JADX INFO: renamed from: g */
        public final int m22129g() {
            return this.f23135j;
        }

        /* JADX INFO: renamed from: h */
        public final void m22132h(int i10) {
            this.f23140o = i10;
        }

        /* JADX INFO: renamed from: i */
        public final void m22134i(int i10) {
            this.f23139n = i10;
        }

        /* JADX INFO: renamed from: j */
        public final void m22136j(int i10) {
            this.f23135j = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m22116a(String str) {
            this.f23136k = str;
        }

        /* JADX INFO: renamed from: b */
        public final int m22117b() {
            return this.f23138m;
        }

        /* JADX INFO: renamed from: c */
        public final void m22122c(String str) {
            this.f23141p = str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b$d */
    public static final class d implements Serializable {

        /* JADX INFO: renamed from: a */
        private String f23142a;

        /* JADX INFO: renamed from: b */
        private int f23143b;

        static {
            new a(null);
        }

        /* JADX INFO: renamed from: a */
        public final int m22140a() {
            return this.f23143b;
        }

        /* JADX INFO: renamed from: b */
        public final String m22141b() {
            return this.f23142a;
        }

        public String toString() {
            return "Label(text=" + this.f23142a + ", hlStatus=" + this.f23143b + ')';
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b$d$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            private a() {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b$e */
    public static final class e implements Serializable {

        /* JADX INFO: renamed from: l */
        private String f23156l;

        /* JADX INFO: renamed from: m */
        private String f23157m;

        /* JADX INFO: renamed from: p */
        private boolean f23160p;

        /* JADX INFO: renamed from: q */
        private boolean f23161q;

        /* JADX INFO: renamed from: r */
        private float f23162r;

        /* JADX INFO: renamed from: s */
        private float f23163s;

        /* JADX INFO: renamed from: t */
        private int f23164t;

        /* JADX INFO: renamed from: u */
        private ArrayList<f> f23165u;

        /* JADX INFO: renamed from: v */
        private String f23166v;

        /* JADX INFO: renamed from: w */
        private String f23167w;

        /* JADX INFO: renamed from: x */
        private boolean f23168x;

        /* JADX INFO: renamed from: y */
        private String f23169y;

        /* JADX INFO: renamed from: z */
        private String f23170z;

        /* JADX INFO: renamed from: a */
        private int f23145a = -1;

        /* JADX INFO: renamed from: b */
        private int f23146b = -1;

        /* JADX INFO: renamed from: c */
        private int f23147c = -1;

        /* JADX INFO: renamed from: d */
        private int f23148d = -1;

        /* JADX INFO: renamed from: e */
        private float f23149e = -1.0f;

        /* JADX INFO: renamed from: f */
        private float f23150f = -1.0f;

        /* JADX INFO: renamed from: g */
        private float f23151g = -1.0f;

        /* JADX INFO: renamed from: h */
        private float f23152h = -1.0f;

        /* JADX INFO: renamed from: i */
        private float f23153i = -1.0f;

        /* JADX INFO: renamed from: j */
        private int f23154j = -1;

        /* JADX INFO: renamed from: k */
        private int f23155k = -1;

        /* JADX INFO: renamed from: n */
        private int f23158n = -1;

        /* JADX INFO: renamed from: o */
        private int f23159o = -1;

        /* JADX INFO: renamed from: A */
        private ArrayList<String> f23144A = new ArrayList<>();

        static {
            new a(null);
        }

        /* JADX INFO: renamed from: a */
        public final void m22144a(int i10) {
            this.f23146b = i10;
        }

        /* JADX INFO: renamed from: b */
        public final void m22150b(int i10) {
            this.f23145a = i10;
        }

        /* JADX INFO: renamed from: c */
        public final void m22155c(int i10) {
            this.f23147c = i10;
        }

        /* JADX INFO: renamed from: d */
        public final void m22159d(float f10) {
            this.f23150f = f10;
        }

        /* JADX INFO: renamed from: e */
        public final void m22163e(float f10) {
            this.f23153i = f10;
        }

        /* JADX INFO: renamed from: f */
        public final int m22166f() {
            return this.f23147c;
        }

        /* JADX INFO: renamed from: g */
        public final void m22171g(float f10) {
            this.f23151g = f10;
        }

        /* JADX INFO: renamed from: h */
        public final void m22174h(int i10) {
            this.f23148d = i10;
        }

        /* JADX INFO: renamed from: i */
        public final int m22175i() {
            return this.f23148d;
        }

        /* JADX INFO: renamed from: j */
        public final ArrayList<f> m22177j() {
            return this.f23165u;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m22178k() {
            return this.f23161q;
        }

        /* JADX INFO: renamed from: l */
        public final boolean m22179l() {
            return this.f23160p;
        }

        public String toString() {
            return "StaticInfo(chargeTime=" + this.f23145a + ", chargePower=" + this.f23146b + ", fastChargePower=" + this.f23147c + ", slowChargePower=" + this.f23148d + ", chargeFee=" + this.f23149e + ", fastChargeFee=" + this.f23150f + ", slowChargeFee=" + this.f23151g + ", serviceFee=" + this.f23152h + ", parkFee=" + this.f23153i + ", openTimeStart=" + this.f23154j + ", openTimeEnd=" + this.f23155k + ", usageRate=" + this.f23156l + ", usageNum=" + this.f23157m + ", preDistance=" + this.f23158n + ", passDistance=" + this.f23159o + ", isStar=" + this.f23160p + ", isDiscount=" + this.f23161q + ", disChargeFee=" + this.f23162r + ", disServiceFee=" + this.f23163s + ", starRat=" + this.f23164t + ", tag=" + this.f23165u + ", parkingFee=" + this.f23166v + ", hcTime=" + this.f23167w + ", isBaiduApply=" + this.f23168x + ", posInfo=" + this.f23169y + ", brandInfo=" + this.f23170z + ", equity=" + this.f23144A + ')';
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b$e$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            private a() {
            }
        }

        /* JADX INFO: renamed from: a */
        public final float m22142a() {
            return this.f23149e;
        }

        /* JADX INFO: renamed from: b */
        public final int m22148b() {
            return this.f23146b;
        }

        /* JADX INFO: renamed from: c */
        public final void m22157c(boolean z10) {
            this.f23160p = z10;
        }

        /* JADX INFO: renamed from: d */
        public final void m22160d(int i10) {
            this.f23155k = i10;
        }

        /* JADX INFO: renamed from: e */
        public final void m22164e(int i10) {
            this.f23154j = i10;
        }

        /* JADX INFO: renamed from: f */
        public final void m22167f(float f10) {
            this.f23152h = f10;
        }

        /* JADX INFO: renamed from: g */
        public final float m22170g() {
            return this.f23153i;
        }

        /* JADX INFO: renamed from: h */
        public final float m22173h() {
            return this.f23152h;
        }

        /* JADX INFO: renamed from: i */
        public final void m22176i(int i10) {
            this.f23164t = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m22143a(float f10) {
            this.f23149e = f10;
        }

        /* JADX INFO: renamed from: b */
        public final void m22152b(boolean z10) {
            this.f23161q = z10;
        }

        /* JADX INFO: renamed from: c */
        public final float m22153c() {
            return this.f23162r;
        }

        /* JADX INFO: renamed from: d */
        public final float m22158d() {
            return this.f23163s;
        }

        /* JADX INFO: renamed from: e */
        public final void m22165e(String str) {
            this.f23157m = str;
        }

        /* JADX INFO: renamed from: f */
        public final void m22169f(String str) {
            this.f23156l = str;
        }

        /* JADX INFO: renamed from: g */
        public final void m22172g(int i10) {
            this.f23158n = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m22146a(ArrayList<f> arrayList) {
            this.f23165u = arrayList;
        }

        /* JADX INFO: renamed from: b */
        public final void m22149b(float f10) {
            this.f23162r = f10;
        }

        /* JADX INFO: renamed from: c */
        public final void m22154c(float f10) {
            this.f23163s = f10;
        }

        /* JADX INFO: renamed from: d */
        public final void m22161d(String str) {
            this.f23169y = str;
        }

        /* JADX INFO: renamed from: e */
        public final ArrayList<String> m22162e() {
            return this.f23144A;
        }

        /* JADX INFO: renamed from: f */
        public final void m22168f(int i10) {
            this.f23159o = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m22147a(boolean z10) {
            this.f23168x = z10;
        }

        /* JADX INFO: renamed from: b */
        public final void m22151b(String str) {
            this.f23167w = str;
        }

        /* JADX INFO: renamed from: c */
        public final void m22156c(String str) {
            this.f23166v = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m22145a(String str) {
            this.f23170z = str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b$f */
    public static final class f implements Serializable {

        /* JADX INFO: renamed from: a */
        private String f23171a;

        /* JADX INFO: renamed from: b */
        private String f23172b;

        static {
            new a(null);
        }

        /* JADX INFO: renamed from: a */
        public final void m22180a(String str) {
            this.f23171a = str;
        }

        /* JADX INFO: renamed from: b */
        public final void m22181b(String str) {
            this.f23172b = str;
        }

        public String toString() {
            return "Tag(text=" + this.f23171a + ", value=" + this.f23172b + ')';
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b$f$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            private a() {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.b$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4878b m22113a(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            C4878b c4878b = new C4878b();
            c4878b.m22086d(bundle.getString("uid", ""));
            c4878b.m22078b(bundle.getString("next_cs_uid", ""));
            c4878b.m22073a(bundle.getString("name", ""));
            c4878b.m22093g(bundle.getInt("recommend_flag", -1));
            c4878b.m22085d(bundle.getInt("group_no", -2));
            c4878b.m22075a(bundle.getInt("wayp_flag", 0) == 1);
            c4878b.m22081c(bundle.getInt("extend_flag", 0));
            String[] stringArray = bundle.getStringArray("extend_info");
            if (stringArray != null) {
                C20808w.m97741B(c4878b.m22092g(), stringArray);
            }
            int[] intArray = bundle.getIntArray("imageLabelIds");
            if (intArray != null) {
                for (int i10 : intArray) {
                    c4878b.m22096j().add(Integer.valueOf(i10));
                }
            }
            c4878b.m22091f(bundle.getInt("state_flag", 0));
            c4878b.m22079b(bundle.getBoolean("rp_state_show", false));
            c4878b.m22083c(bundle.getBoolean("navi_state_show", false));
            a aVarM22076b = c4878b.m22076b();
            aVarM22076b.m22111b(bundle.getInt("aperture_radius", -1));
            aVarM22076b.m22110a(bundle.getInt("aperture_pattern_id", -1));
            c cVarM22088e = c4878b.m22088e();
            cVarM22088e.m22139m(bundle.getInt("icon_id", -1));
            cVarM22088e.m22115a(bundle.getInt("cornerid", -1));
            cVarM22088e.m22118b(bundle.getInt("detour_distance", -1));
            cVarM22088e.m22121c(bundle.getInt("detour_time", -1));
            cVarM22088e.m22124d(bundle.getInt("distance_from_me", -1));
            cVarM22088e.m22138l(bundle.getInt("time_from_me", -1));
            cVarM22088e.m22130g(bundle.getInt("fast_total", -1));
            cVarM22088e.m22128f(bundle.getInt("fast_free", -1));
            cVarM22088e.m22137k(bundle.getInt("slow_total", -1));
            cVarM22088e.m22136j(bundle.getInt("slow_free", -1));
            cVarM22088e.m22119b(bundle.getString("panel_label", ""));
            cVarM22088e.m22116a(bundle.getString("panel_content", ""));
            if (cVarM22088e.m22120c() == 99999) {
                cVarM22088e.m22128f(-1);
            }
            if (cVarM22088e.m22129g() == 99999) {
                cVarM22088e.m22136j(-1);
            }
            cVarM22088e.m22126e(bundle.getInt("downhigh_key_cs"));
            cVarM22088e.m22134i(bundle.getInt("reliable", 0));
            cVarM22088e.m22132h(bundle.getInt("queueing_time", 0));
            cVarM22088e.m22122c(bundle.getString("queueing_text", null));
            e eVarM22103q = c4878b.m22103q();
            eVarM22103q.m22165e(bundle.getString("static_usage_num", null));
            eVarM22103q.m22169f(bundle.getString("static_usage_rate", null));
            eVarM22103q.m22150b(bundle.getInt("charge_time", -1));
            eVarM22103q.m22144a(bundle.getInt("charge_power", -1));
            eVarM22103q.m22155c(bundle.getInt("fast_charge_power", -1));
            eVarM22103q.m22174h(bundle.getInt("slow_charge_power", -1));
            eVarM22103q.m22164e(bundle.getInt("open_time_start", -1));
            eVarM22103q.m22160d(bundle.getInt("open_time_end", -1));
            eVarM22103q.m22172g(bundle.getInt("pre_distance", -1));
            eVarM22103q.m22168f(bundle.getInt("pass_distance", -1));
            eVarM22103q.m22143a(bundle.getFloat("pre_charge_fee", -1.0f));
            eVarM22103q.m22159d(bundle.getFloat("static_fast_charge_fee", -1.0f));
            eVarM22103q.m22171g(bundle.getFloat("static_slow_charge_fee", -1.0f));
            eVarM22103q.m22167f(bundle.getFloat("static_service_fee", -1.0f));
            eVarM22103q.m22163e(bundle.getFloat("static_park_fee", -1.0f));
            eVarM22103q.m22157c(bundle.getBoolean("isStar"));
            eVarM22103q.m22152b(bundle.getBoolean("isDiscount"));
            eVarM22103q.m22149b(bundle.getFloat("disChargeFee"));
            eVarM22103q.m22154c(bundle.getFloat("disServiceFee"));
            eVarM22103q.m22176i(bundle.getInt("static_star_rat"));
            C4878b.f23093E.m22112a(eVarM22103q, bundle);
            eVarM22103q.m22156c(bundle.getString("static_parking_fee"));
            eVarM22103q.m22151b(bundle.getString("static_hc_time"));
            eVarM22103q.m22147a(bundle.getBoolean("isBaiduApply", false));
            eVarM22103q.m22161d(bundle.getString("static_posInfo", null));
            eVarM22103q.m22145a(bundle.getString("static_brandInfo", null));
            String[] stringArray2 = bundle.getStringArray("static_equity");
            if (stringArray2 != null) {
                C20808w.m97741B(eVarM22103q.m22162e(), stringArray2);
            }
            c4878b.m22070a(bundle.getInt(RouteGuideParams.RGKey.ExpandMap.AddDistance, -1));
            c4878b.m22089e(bundle.getInt("link_idx", -1));
            c4878b.m22072a(new C7505c(bundle.getDouble("pointX", 0.0d), bundle.getDouble("pointY", 0.0d)));
            C7505c c7505cM22101o = c4878b.m22101o();
            if (c7505cM22101o != null) {
                Bundle bundleM38261b = C7286r.m38261b(c7505cM22101o.m39801c(), c7505cM22101o.m39802d());
                c4878b.m22071a(new GeoPoint(bundleM38261b.getInt("LLx", Integer.MIN_VALUE), bundleM38261b.getInt("LLy", Integer.MIN_VALUE)));
            }
            c4878b.m22087d(c4878b.m22102p() == 1);
            c4878b.m22082c(bundle.getString("talos_stream", null));
            c4878b.m22077b(bundle.getInt("dist_to_dest", -1));
            byte[] byteArray = bundle.getByteArray("dynamic_board");
            if (byteArray != null) {
                List boardsList = DynamicBoard.parseFrom(byteArray).getBoardsList();
                boardsList.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it = boardsList.iterator();
                while (it.hasNext()) {
                    C4887c c4887cM22271a = C4887c.f23227f.m22271a((RectBoard) it.next());
                    if (c4887cM22271a != null) {
                        arrayList.add(c4887cM22271a);
                    }
                }
                c4878b.m22074a(arrayList);
            }
            return c4878b;
        }

        private b() {
        }

        /* JADX INFO: renamed from: a */
        private final void m22112a(e eVar, Bundle bundle) {
            if (bundle.containsKey("tagsBundleArrKey")) {
                Parcelable[] parcelableArray = bundle.getParcelableArray("tagsBundleArrKey");
                if (parcelableArray != null) {
                    Bundle[] bundleArr = (Bundle[]) parcelableArray;
                    if (bundleArr.length == 0) {
                        return;
                    }
                    eVar.m22146a(new ArrayList<>(bundleArr.length));
                    for (Bundle bundle2 : bundleArr) {
                        f fVar = new f();
                        fVar.m22180a(bundle2.getString("static_tag_text", null));
                        fVar.m22181b(bundle2.getString("static_tag_value", null));
                        ArrayList<f> arrayListM22177j = eVar.m22177j();
                        if (arrayListM22177j != null) {
                            arrayListM22177j.add(fVar);
                        }
                    }
                    return;
                }
                C3582i.m15514a("null cannot be cast to non-null type kotlin.Array<android.os.Bundle>");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m22077b(int i10) {
    }

    /* JADX INFO: renamed from: c */
    public final void m22083c(boolean z10) {
        this.f23121x = z10;
    }

    /* JADX INFO: renamed from: d */
    public final List<C4887c> m22084d() {
        return this.f23099b;
    }

    /* JADX INFO: renamed from: e */
    public final c m22088e() {
        return this.f23115r;
    }

    /* JADX INFO: renamed from: f */
    public final void m22091f(int i10) {
        this.f23119v = i10;
    }

    /* JADX INFO: renamed from: g */
    public final ArrayList<String> m22092g() {
        return this.f23113p;
    }

    /* JADX INFO: renamed from: b */
    public final a m22076b() {
        return this.f23118u;
    }

    /* JADX INFO: renamed from: c */
    public final int m22080c() {
        return this.f23094A;
    }

    /* JADX INFO: renamed from: d */
    public final void m22085d(int i10) {
        this.f23105h = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m22079b(boolean z10) {
        this.f23120w = z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m22082c(String str) {
        this.f23097D = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m22087d(boolean z10) {
        this.f23123z = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m22073a(String str) {
        this.f23100c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m22072a(C7505c c7505c) {
        this.f23108k = c7505c;
    }

    /* JADX INFO: renamed from: a */
    public final void m22071a(GeoPoint geoPoint) {
        this.f23109l = geoPoint;
    }

    /* JADX INFO: renamed from: a */
    public final int m22069a() {
        return this.f23110m;
    }

    /* JADX INFO: renamed from: a */
    public final void m22070a(int i10) {
        this.f23110m = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m22075a(boolean z10) {
        this.f23111n = z10;
    }
}
