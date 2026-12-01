package com.baidu.navisdk.module.pronavi.model;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import kotlin.jvm.internal.C15509j;
import org.json.JSONObject;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5251g {

    /* JADX INFO: renamed from: f */
    public static final b f25637f = new b(null);

    /* JADX INFO: renamed from: a */
    private String f25638a;

    /* JADX INFO: renamed from: b */
    private int f25639b = 1000;

    /* JADX INFO: renamed from: c */
    private int f25640c;

    /* JADX INFO: renamed from: d */
    private c f25641d;

    /* JADX INFO: renamed from: e */
    private a f25642e;

    /* JADX INFO: renamed from: a */
    public final void m24909a(String str) {
        this.f25638a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m24910b() {
        return this.f25638a;
    }

    /* JADX INFO: renamed from: c */
    public final int m24913c() {
        return this.f25639b;
    }

    /* JADX INFO: renamed from: d */
    public final void m24917d(int i10) {
        this.f25640c = i10;
    }

    /* JADX INFO: renamed from: e */
    public final int m24919e() {
        return this.f25640c;
    }

    /* JADX INFO: renamed from: f */
    public final void m24922f(int i10) {
    }

    /* JADX INFO: renamed from: f */
    public final void m24923f(String str) {
    }

    /* JADX INFO: renamed from: g */
    public final void m24924g(int i10) {
    }

    /* JADX INFO: renamed from: g */
    public final void m24925g(String str) {
    }

    /* JADX INFO: renamed from: h */
    public final void m24926h(int i10) {
    }

    /* JADX INFO: renamed from: h */
    public final void m24927h(String str) {
    }

    /* JADX INFO: renamed from: i */
    public final void m24928i(String str) {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.g$a */
    public static final class a {

        /* JADX INFO: renamed from: g */
        public static final C21521a f25643g = new C21521a(null);

        /* JADX INFO: renamed from: a */
        private int f25644a;

        /* JADX INFO: renamed from: b */
        private String f25645b;

        /* JADX INFO: renamed from: c */
        private int f25646c;

        /* JADX INFO: renamed from: d */
        private int f25647d;

        /* JADX INFO: renamed from: e */
        private String f25648e;

        /* JADX INFO: renamed from: f */
        private String f25649f;

        /* JADX INFO: renamed from: a */
        public final int m24929a() {
            return this.f25646c;
        }

        /* JADX INFO: renamed from: b */
        public final void m24933b(int i10) {
            this.f25644a = i10;
        }

        /* JADX INFO: renamed from: c */
        public final int m24935c() {
            return this.f25644a;
        }

        /* JADX INFO: renamed from: d */
        public final String m24938d() {
            return this.f25645b;
        }

        /* JADX INFO: renamed from: e */
        public final String m24939e() {
            return this.f25649f;
        }

        /* JADX INFO: renamed from: f */
        public final int m24940f() {
            return this.f25647d;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.g$a$a, reason: collision with other inner class name */
        public static final class C21521a {
            public /* synthetic */ C21521a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m24941a(String str) {
                a aVar = new a();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    aVar.m24933b(jSONObject.optInt("PatternId"));
                    aVar.m24934b(jSONObject.optString("ServiceName"));
                    aVar.m24930a(jSONObject.optInt("IconId"));
                    aVar.m24936c(jSONObject.optInt("TextType"));
                    aVar.m24931a(jSONObject.optString("MainText"));
                    aVar.m24937c(jSONObject.optString("SubText"));
                    return aVar;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return aVar;
                }
            }

            private C21521a() {
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m24930a(int i10) {
            this.f25646c = i10;
        }

        /* JADX INFO: renamed from: b */
        public final void m24934b(String str) {
            this.f25645b = str;
        }

        /* JADX INFO: renamed from: c */
        public final void m24936c(int i10) {
            this.f25647d = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m24931a(String str) {
            this.f25648e = str;
        }

        /* JADX INFO: renamed from: b */
        public final String m24932b() {
            return this.f25648e;
        }

        /* JADX INFO: renamed from: c */
        public final void m24937c(String str) {
            this.f25649f = str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.g$c */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final a f25650c = new a(null);

        /* JADX INFO: renamed from: a */
        private double f25651a;

        /* JADX INFO: renamed from: b */
        private double f25652b;

        /* JADX INFO: renamed from: a */
        public final double m24943a() {
            return this.f25651a;
        }

        /* JADX INFO: renamed from: b */
        public final double m24945b() {
            return this.f25652b;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m24947c() {
            return this.f25651a > 0.0d && this.f25652b > 0.0d;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.g$c$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final c m24948a(String str) {
                c cVar = new c();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("x");
                    strOptString.getClass();
                    cVar.m24944a(Double.parseDouble(strOptString));
                    String strOptString2 = jSONObject.optString("y");
                    strOptString2.getClass();
                    cVar.m24946b(Double.parseDouble(strOptString2));
                    return cVar;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return cVar;
                }
            }

            private a() {
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m24944a(double d10) {
            this.f25651a = d10;
        }

        /* JADX INFO: renamed from: b */
        public final void m24946b(double d10) {
            this.f25652b = d10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.g$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final a f25653a = new a(null);

        /* JADX INFO: renamed from: a */
        public final void m24949a(int i10) {
        }

        /* JADX INFO: renamed from: a */
        public final void m24950a(String str) {
        }

        /* JADX INFO: renamed from: b */
        public final void m24951b(int i10) {
        }

        /* JADX INFO: renamed from: b */
        public final void m24952b(String str) {
        }

        /* JADX INFO: renamed from: c */
        public final void m24953c(int i10) {
        }

        /* JADX INFO: renamed from: c */
        public final void m24954c(String str) {
        }

        /* JADX INFO: renamed from: d */
        public final void m24955d(int i10) {
        }

        /* JADX INFO: renamed from: d */
        public final void m24956d(String str) {
        }

        /* JADX INFO: renamed from: e */
        public final void m24957e(int i10) {
        }

        /* JADX INFO: renamed from: e */
        public final void m24958e(String str) {
        }

        /* JADX INFO: renamed from: f */
        public final void m24959f(int i10) {
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.g$d$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final d m24960a(String str) {
                d dVar = new d();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    dVar.m24951b(jSONObject.optInt("AllTotalNum"));
                    dVar.m24949a(jSONObject.optInt("AllFreeNum"));
                    dVar.m24950a(jSONObject.optString("AllFreeTitle"));
                    dVar.m24955d(jSONObject.optInt("FastTotalNum"));
                    dVar.m24953c(jSONObject.optInt("FastFreeNum"));
                    dVar.m24956d(jSONObject.optString("FastFreeTitle"));
                    dVar.m24959f(jSONObject.optInt("SlowTotalNum"));
                    dVar.m24957e(jSONObject.optInt("SlowFreeNum"));
                    dVar.m24958e(jSONObject.optString("SlowFreeTitle"));
                    dVar.m24952b(jSONObject.optString("Brand"));
                    dVar.m24954c(jSONObject.optString("ChargeFee"));
                    return dVar;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return dVar;
                }
            }

            private a() {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.g$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public static final a f25654a = new a(null);

        /* JADX INFO: renamed from: a */
        public final void m24961a(String str) {
        }

        /* JADX INFO: renamed from: b */
        public final void m24962b(String str) {
        }

        /* JADX INFO: renamed from: c */
        public final void m24963c(String str) {
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.g$e$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final e m24964a(String str) {
                e eVar = new e();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    eVar.m24962b(jSONObject.optString("OidNum"));
                    eVar.m24961a(jSONObject.optString("Brand"));
                    eVar.m24963c(jSONObject.optString("oidPrice"));
                    return eVar;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return eVar;
                }
            }

            private a() {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.g$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C5251g m24942a(String str) {
            C5251g c5251g = new C5251g();
            if (str == null || C19614g0.m93923o0(str)) {
                return c5251g;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                c5251g.m24915c(jSONObject.getString("Name"));
                c5251g.m24924g(jSONObject.getInt(JNISearchConst.JNI_SHOP_OPEN_TIME_COLOR));
                c5251g.m24925g(jSONObject.optString("ServiceUid"));
                c5251g.m24904a(jSONObject.optInt("BindLinkIndex"));
                c5251g.m24912b(jSONObject.optString("InSwid"));
                c5251g.m24928i(jSONObject.optString("UsageRateTitle"));
                c5251g.m24922f(jSONObject.optInt("OidWaitTime"));
                c5251g.m24921e(jSONObject.optString("OidWaitTimeTitle"));
                c5251g.m24920e(jSONObject.optInt("NEWaitTime"));
                c5251g.m24918d(jSONObject.optString("NEWaitTimeTitle"));
                c5251g.m24923f(jSONObject.optString("ServiceExtTitle"));
                c5251g.m24927h(jSONObject.optString("SpecialTag"));
                c5251g.m24926h(jSONObject.optInt("UserType"));
                c5251g.m24909a(jSONObject.optString("DynamicTitle"));
                c5251g.m24914c(jSONObject.optInt("DynamicTitleStatus"));
                c5251g.m24908a(e.f25654a.m24964a(jSONObject.optString("OidShowInfo")));
                c5251g.m24907a(d.f25653a.m24960a(jSONObject.optString("NEShowInfo")));
                c5251g.m24911b(jSONObject.optInt(JNISearchConst.JNI_DISTANCE));
                c5251g.m24917d(jSONObject.optInt("NeServiceArea"));
                c5251g.m24906a(c.f25650c.m24948a(jSONObject.optString("Loc")));
                c5251g.m24905a(a.f25643g.m24941a(jSONObject.optString("BubbleInfo")));
                return c5251g;
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m24907a(d dVar) {
    }

    /* JADX INFO: renamed from: b */
    public final void m24912b(String str) {
    }

    /* JADX INFO: renamed from: c */
    public final void m24915c(String str) {
    }

    /* JADX INFO: renamed from: d */
    public final void m24918d(String str) {
    }

    /* JADX INFO: renamed from: e */
    public final void m24921e(String str) {
    }

    /* JADX INFO: renamed from: a */
    public final void m24908a(e eVar) {
    }

    /* JADX INFO: renamed from: b */
    public final void m24911b(int i10) {
    }

    /* JADX INFO: renamed from: c */
    public final void m24914c(int i10) {
        this.f25639b = i10;
    }

    /* JADX INFO: renamed from: d */
    public final c m24916d() {
        return this.f25641d;
    }

    /* JADX INFO: renamed from: e */
    public final void m24920e(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final void m24904a(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final void m24906a(c cVar) {
        this.f25641d = cVar;
    }

    /* JADX INFO: renamed from: a */
    public final a m24903a() {
        return this.f25642e;
    }

    /* JADX INFO: renamed from: a */
    public final void m24905a(a aVar) {
        this.f25642e = aVar;
    }
}
