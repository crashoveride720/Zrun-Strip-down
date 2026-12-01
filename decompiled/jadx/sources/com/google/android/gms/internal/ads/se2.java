package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Objects;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class se2 implements te2 {
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ ye2 m55622k(String str, String str2, String str3, ue2 ue2Var, String str4, WebView webView, String str5, String str6, ve2 ve2Var) {
        pg3 pg3VarM54260a = pg3.m54260a("Google", str2);
        og3 og3VarM55625n = m55625n("javascript");
        hg3 hg3VarM55627p = m55627p(ue2Var.toString());
        og3 og3Var = og3.NONE;
        if (og3VarM55625n == og3Var) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Omid html session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (hg3VarM55627p == null) {
            String strConcat = "Omid html session error; Unable to parse creative type: ".concat(ue2Var.toString());
            int i11 = C21183m1.f102850b;
            C0195o.m907f(strConcat);
            return null;
        }
        og3 og3VarM55625n2 = m55625n(str4);
        if (hg3VarM55627p != hg3.VIDEO || og3VarM55625n2 != og3Var) {
            bg3 bg3VarM46961a = bg3.m46961a(pg3VarM54260a, webView, str5, "");
            return new ye2(zf3.m58696e(ag3.m46224a(hg3VarM55627p, m55626o(ve2Var.toString()), og3VarM55625n, og3VarM55625n2, true), bg3VarM46961a), bg3VarM46961a);
        }
        String strValueOf = String.valueOf(str4);
        int i12 = C21183m1.f102850b;
        C0195o.m907f("Omid html session error; Video events owner unknown for video creative: ".concat(strValueOf));
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ ye2 m55623l(String str, String str2, String str3, String str4, ue2 ue2Var, WebView webView, String str5, String str6, ve2 ve2Var) {
        pg3 pg3VarM54260a = pg3.m54260a(str, str2);
        og3 og3VarM55625n = m55625n("javascript");
        og3 og3VarM55625n2 = m55625n(str4);
        hg3 hg3VarM55627p = m55627p(ue2Var.toString());
        og3 og3Var = og3.NONE;
        if (og3VarM55625n == og3Var) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Omid js session error; Unable to parse impression owner: javascript");
            return null;
        }
        if (hg3VarM55627p == null) {
            String strConcat = "Omid js session error; Unable to parse creative type: ".concat(ue2Var.toString());
            int i11 = C21183m1.f102850b;
            C0195o.m907f(strConcat);
            return null;
        }
        if (hg3VarM55627p != hg3.VIDEO || og3VarM55625n2 != og3Var) {
            bg3 bg3VarM46962b = bg3.m46962b(pg3VarM54260a, webView, str5, "");
            return new ye2(zf3.m58696e(ag3.m46224a(hg3VarM55627p, m55626o(ve2Var.toString()), og3VarM55625n, og3VarM55625n2, true), bg3VarM46962b), bg3VarM46962b);
        }
        String strValueOf = String.valueOf(str4);
        int i12 = C21183m1.f102850b;
        C0195o.m907f("Omid js session error; Video events owner unknown for video creative: ".concat(strValueOf));
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final ye2 m55624m(final String str, final WebView webView, String str2, String str3, final String str4, String str5, final ve2 ve2Var, final ue2 ue2Var, final String str6) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44212x6)).booleanValue() || !wf3.m57379b()) {
            return null;
        }
        final String str7 = "javascript";
        final String str8 = "Google";
        final String str9 = "";
        return (ye2) m55628q(new re2(str8, str, str7, ue2Var, str4, webView, str6, str9, ve2Var) { // from class: com.google.android.gms.internal.ads.ie2

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f49851b;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ ue2 f49853d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f49854e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ WebView f49855f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ String f49856g;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ve2 f49858i;

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f49850a = "Google";

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f49852c = "javascript";

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ String f49857h = "";

            {
                this.f49851b = str;
                this.f49853d = ue2Var;
                this.f49854e = str4;
                this.f49855f = webView;
                this.f49856g = str6;
                this.f49858i = ve2Var;
            }

            @Override // com.google.android.gms.internal.ads.re2
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo50318k() {
                return se2.m55622k(this.f49850a, this.f49851b, this.f49852c, this.f49853d, this.f49854e, this.f49855f, this.f49856g, this.f49857h, this.f49858i);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public static og3 m55625n(String str) {
        if ("native".equals(str)) {
            return og3.NATIVE;
        }
        return "javascript".equals(str) ? og3.JAVASCRIPT : og3.NONE;
    }

    /* JADX INFO: renamed from: o */
    public static kg3 m55626o(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1104128070) {
            if (iHashCode != 1318088141) {
                if (iHashCode == 1988248512 && str.equals("onePixel")) {
                    return kg3.ONE_PIXEL;
                }
            } else if (str.equals("definedByJavascript")) {
                return kg3.DEFINED_BY_JAVASCRIPT;
            }
        } else if (str.equals("beginToRender")) {
            return kg3.BEGIN_TO_RENDER;
        }
        return kg3.UNSPECIFIED;
    }

    /* JADX INFO: renamed from: p */
    public static hg3 m55627p(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -382745961) {
            if (str.equals("htmlDisplay")) {
                return hg3.HTML_DISPLAY;
            }
            return null;
        }
        if (iHashCode == 112202875) {
            if (str.equals("video")) {
                return hg3.VIDEO;
            }
            return null;
        }
        if (iHashCode == 714893483 && str.equals("nativeDisplay")) {
            return hg3.NATIVE_DISPLAY;
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static final Object m55628q(re2 re2Var) {
        try {
            return re2Var.mo50318k();
        } catch (RuntimeException e10) {
            C19070s.m92446l().m57512m(e10, "omid exception");
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m55629r(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e10) {
            C19070s.m92446l().m57512m(e10, "omid exception");
        }
    }

    @Override // com.google.android.gms.internal.ads.te2
    /* JADX INFO: renamed from: a */
    public final void mo55630a(final ng3 ng3Var, final View view) {
        m55629r(new Runnable() { // from class: com.google.android.gms.internal.ads.pe2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                ng3Var.m53467f(view, jg3.NOT_VISIBLE, "Ad overlay");
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.te2
    /* JADX INFO: renamed from: b */
    public final void mo55631b(final ng3 ng3Var, final mg3 mg3Var) {
        m55629r(new Runnable() { // from class: com.google.android.gms.internal.ads.oe2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                ng3Var.m53464c(mg3Var);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.te2
    /* JADX INFO: renamed from: c */
    public final void mo55632c(final zf3 zf3Var) {
        m55629r(new Runnable() { // from class: com.google.android.gms.internal.ads.ke2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44212x6)).booleanValue() && wf3.m57379b()) {
                    zf3Var.mo48205c();
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.te2
    /* JADX INFO: renamed from: d */
    public final void mo55633d(final zf3 zf3Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44212x6)).booleanValue() && wf3.m57379b()) {
            Objects.requireNonNull(zf3Var);
            m55629r(new Runnable() { // from class: com.google.android.gms.internal.ads.ge2
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zf3Var.mo48203a();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.te2
    /* JADX INFO: renamed from: e */
    public final ye2 mo55634e(final String str, final WebView webView, String str2, String str3, final String str4, final String str5, final ve2 ve2Var, final ue2 ue2Var, final String str6) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44212x6)).booleanValue() || !wf3.m57379b()) {
            return null;
        }
        final String str7 = "";
        final String str8 = "javascript";
        return (ye2) m55628q(new re2(str5, str, str8, str4, ue2Var, webView, str6, str7, ve2Var) { // from class: com.google.android.gms.internal.ads.je2

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f50755a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f50756b;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ String f50758d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ue2 f50759e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ WebView f50760f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ String f50761g;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ve2 f50763i;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f50757c = "javascript";

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ String f50762h = "";

            {
                this.f50758d = str4;
                this.f50759e = ue2Var;
                this.f50760f = webView;
                this.f50761g = str6;
                this.f50763i = ve2Var;
            }

            @Override // com.google.android.gms.internal.ads.re2
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo50318k() {
                return se2.m55623l(this.f50755a, this.f50756b, this.f50757c, this.f50758d, this.f50759e, this.f50760f, this.f50761g, this.f50762h, this.f50763i);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.te2
    /* JADX INFO: renamed from: f */
    public final ng3 mo55635f(final VersionInfoParcel versionInfoParcel, final WebView webView, boolean z10) {
        final boolean z11 = true;
        return (ng3) m55628q(new re2(webView, z11) { // from class: com.google.android.gms.internal.ads.ne2

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ WebView f53287b;

            @Override // com.google.android.gms.internal.ads.re2
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo50318k() {
                VersionInfoParcel versionInfoParcel2 = this.f53286a;
                int i10 = versionInfoParcel2.buddyApkVersion;
                int i11 = versionInfoParcel2.clientJarVersion;
                StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 1 + String.valueOf(i11).length());
                sb2.append(i10);
                sb2.append(".");
                sb2.append(i11);
                return ng3.m53462b(pg3.m54260a("Google", sb2.toString()), this.f53287b, true);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.te2
    /* JADX INFO: renamed from: g */
    public final boolean mo55636g(final Context context) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44212x6)).booleanValue()) {
            Boolean bool = (Boolean) m55628q(new re2() { // from class: com.google.android.gms.internal.ads.qe2
                @Override // com.google.android.gms.internal.ads.re2
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Object mo50318k() {
                    if (wf3.m57379b()) {
                        return Boolean.TRUE;
                    }
                    wf3.m57378a(context);
                    return Boolean.valueOf(wf3.m57379b());
                }
            });
            return bool != null && bool.booleanValue();
        }
        int i10 = C21183m1.f102850b;
        C0195o.m907f("Omid flag is disabled");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.te2
    /* JADX INFO: renamed from: h */
    public final String mo55637h(Context context) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44212x6)).booleanValue()) {
            return (String) m55628q(new re2() { // from class: com.google.android.gms.internal.ads.he2
                @Override // com.google.android.gms.internal.ads.re2
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Object mo50318k() {
                    return "a.1.6.9-google_20260729";
                }
            });
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.te2
    /* JADX INFO: renamed from: i */
    public final void mo55638i(final zf3 zf3Var, final View view) {
        m55629r(new Runnable() { // from class: com.google.android.gms.internal.ads.le2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44212x6)).booleanValue() && wf3.m57379b()) {
                    zf3Var.mo48206d(view, jg3.NOT_VISIBLE, "Ad overlay");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.te2
    /* JADX INFO: renamed from: j */
    public final void mo55639j(final zf3 zf3Var, final View view) {
        m55629r(new Runnable() { // from class: com.google.android.gms.internal.ads.me2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44212x6)).booleanValue() && wf3.m57379b()) {
                    zf3Var.mo48204b(view);
                }
            }
        });
    }
}
