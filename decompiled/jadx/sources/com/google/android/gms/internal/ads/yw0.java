package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.umeng.ccg.C11902a;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19052a;
import p657ud.C19070s;
import p657ud.InterfaceC19064m;
import p680vd.C19327a0;
import p680vd.C19466x;
import p695w5.C19665f;
import p695w5.C19666g;
import p756yd.BinderC20655x;
import p781zd.C21137b;
import p781zd.C21148d2;
import p781zd.C21159g1;
import p781zd.C21175k1;
import p781zd.C21183m1;
import se.InterfaceC18477p;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class yw0 extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, sv0 {

    /* JADX INFO: renamed from: d0 */
    public static final /* synthetic */ int f60528d0 = 0;

    /* JADX INFO: renamed from: A */
    public bx0 f60529A;

    /* JADX INFO: renamed from: B */
    public boolean f60530B;

    /* JADX INFO: renamed from: C */
    public boolean f60531C;

    /* JADX INFO: renamed from: D */
    public g70 f60532D;

    /* JADX INFO: renamed from: E */
    public d70 f60533E;

    /* JADX INFO: renamed from: F */
    public InterfaceC8985fy f60534F;

    /* JADX INFO: renamed from: G */
    public int f60535G;

    /* JADX INFO: renamed from: H */
    public int f60536H;

    /* JADX INFO: renamed from: I */
    public o40 f60537I;

    /* JADX INFO: renamed from: J */
    public final o40 f60538J;

    /* JADX INFO: renamed from: K */
    public o40 f60539K;

    /* JADX INFO: renamed from: L */
    public final p40 f60540L;

    /* JADX INFO: renamed from: M */
    public int f60541M;

    /* JADX INFO: renamed from: N */
    public BinderC20655x f60542N;

    /* JADX INFO: renamed from: O */
    public boolean f60543O;

    /* JADX INFO: renamed from: P */
    public final C21175k1 f60544P;

    /* JADX INFO: renamed from: Q */
    public int f60545Q;

    /* JADX INFO: renamed from: R */
    public int f60546R;

    /* JADX INFO: renamed from: S */
    public int f60547S;

    /* JADX INFO: renamed from: T */
    public int f60548T;

    /* JADX INFO: renamed from: U */
    public int f60549U;

    /* JADX INFO: renamed from: V */
    public Map f60550V;

    /* JADX INFO: renamed from: W */
    public final WindowManager f60551W;

    /* JADX INFO: renamed from: a */
    public final yx0 f60552a;

    /* JADX INFO: renamed from: a0 */
    public final C9396qz f60553a0;

    /* JADX INFO: renamed from: b */
    public final C9017gs f60554b;

    /* JADX INFO: renamed from: b0 */
    public boolean f60555b0;

    /* JADX INFO: renamed from: c */
    public final x53 f60556c;

    /* JADX INFO: renamed from: c0 */
    public final AtomicBoolean f60557c0;

    /* JADX INFO: renamed from: d */
    public final j50 f60558d;

    /* JADX INFO: renamed from: e */
    public final VersionInfoParcel f60559e;

    /* JADX INFO: renamed from: f */
    public InterfaceC19064m f60560f;

    /* JADX INFO: renamed from: g */
    public final C19052a f60561g;

    /* JADX INFO: renamed from: h */
    public final DisplayMetrics f60562h;

    /* JADX INFO: renamed from: i */
    public final float f60563i;

    /* JADX INFO: renamed from: j */
    public z43 f60564j;

    /* JADX INFO: renamed from: k */
    public c53 f60565k;

    /* JADX INFO: renamed from: l */
    public boolean f60566l;

    /* JADX INFO: renamed from: m */
    public boolean f60567m;

    /* JADX INFO: renamed from: n */
    public ew0 f60568n;

    /* JADX INFO: renamed from: o */
    public BinderC20655x f60569o;

    /* JADX INFO: renamed from: p */
    public ye2 f60570p;

    /* JADX INFO: renamed from: q */
    public we2 f60571q;

    /* JADX INFO: renamed from: r */
    public gy0 f60572r;

    /* JADX INFO: renamed from: s */
    public final String f60573s;

    /* JADX INFO: renamed from: t */
    public boolean f60574t;

    /* JADX INFO: renamed from: u */
    public boolean f60575u;

    /* JADX INFO: renamed from: v */
    public boolean f60576v;

    /* JADX INFO: renamed from: w */
    public boolean f60577w;

    /* JADX INFO: renamed from: x */
    public Boolean f60578x;

    /* JADX INFO: renamed from: y */
    public boolean f60579y;

    /* JADX INFO: renamed from: z */
    public final String f60580z;

    public yw0(yx0 yx0Var, gy0 gy0Var, String str, boolean z10, boolean z11, C9017gs c9017gs, j50 j50Var, VersionInfoParcel versionInfoParcel, r40 r40Var, InterfaceC19064m interfaceC19064m, C19052a c19052a, C9396qz c9396qz, z43 z43Var, c53 c53Var, x53 x53Var) {
        c53 c53Var2;
        super(yx0Var);
        this.f60566l = false;
        this.f60567m = false;
        this.f60579y = true;
        this.f60580z = "";
        this.f60545Q = -1;
        this.f60546R = -1;
        this.f60547S = -1;
        this.f60548T = -1;
        this.f60549U = -1;
        this.f60557c0 = new AtomicBoolean(false);
        this.f60552a = yx0Var;
        this.f60572r = gy0Var;
        this.f60573s = str;
        this.f60576v = z10;
        this.f60554b = c9017gs;
        this.f60556c = x53Var;
        this.f60558d = j50Var;
        this.f60559e = versionInfoParcel;
        this.f60560f = interfaceC19064m;
        this.f60561g = c19052a;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.f60551W = windowManager;
        C19070s.m92441g();
        DisplayMetrics displayMetricsM98825g0 = C21148d2.m98825g0(windowManager);
        this.f60562h = displayMetricsM98825g0;
        this.f60563i = displayMetricsM98825g0.density;
        this.f60553a0 = c9396qz;
        this.f60564j = z43Var;
        this.f60565k = c53Var;
        this.f60544P = new C21175k1(yx0Var.m58426b(), this, this, null);
        this.f60555b0 = false;
        setBackgroundColor(0);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44219xd)).booleanValue()) {
            setSoundEffectsEnabled(false);
        }
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Unable to enable Javascript.", e10);
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44201wd)).booleanValue()) {
            settings.setMixedContentMode(1);
        } else {
            settings.setMixedContentMode(2);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44041nf)).booleanValue()) {
            settings.setGeolocationEnabled(false);
        }
        settings.setUserAgentString(C19070s.m92441g().m98852P(yx0Var, versionInfoParcel.afmaVersion));
        C19070s.m92441g();
        C21148d2.m98813a0(getContext(), settings);
        setDownloadListener(this);
        m58400G1();
        addJavascriptInterface(new gx0(this, new fx0() { // from class: com.google.android.gms.internal.ads.ex0
            @Override // com.google.android.gms.internal.ads.fx0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo48950a(Uri uri) {
                ew0 ew0VarM58414w1 = ((yw0) this).m58414w1();
                if (ew0VarM58414w1 != null) {
                    ew0VarM58414w1.mo48889G(uri);
                } else {
                    int i11 = C21183m1.f102850b;
                    C0195o.m904c("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
                }
            }
        }), "googleAdsJsInterface");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        m58405L1();
        p40 p40Var = new p40(new r40(true, "make_wv", this.f60573s));
        this.f60540L = p40Var;
        p40Var.m54106c().m54945a(null);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue() && (c53Var2 = this.f60565k) != null && c53Var2.f45117b != null) {
            p40Var.m54106c().m54948d("gqi", this.f60565k.f45117b);
        }
        p40Var.m54106c();
        o40 o40VarM54944f = r40.m54944f();
        this.f60538J = o40VarM54944f;
        p40Var.m54104a("native:view_create", o40VarM54944f);
        this.f60539K = null;
        this.f60537I = null;
        C21159g1.m98870a().m98871b(yx0Var);
        C19070s.m92446l().m57514o();
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.jv0
    /* JADX INFO: renamed from: A */
    public final z43 mo51491A() {
        return this.f60564j;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: A0 */
    public final void mo54399A0(boolean z10) {
        this.f60555b0 = true;
    }

    /* JADX INFO: renamed from: A1 */
    public final /* synthetic */ void m58394A1(String str) {
        super.loadUrl("about:blank");
    }

    @Override // p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final void mo45060B() {
        ew0 ew0Var = this.f60568n;
        if (ew0Var != null) {
            ew0Var.mo45060B();
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: B0 */
    public final void mo54400B0(int i10) {
        if (i10 == 0) {
            p40 p40Var = this.f60540L;
            i40.m50581a(p40Var.m54106c(), this.f60538J, "aebb2");
        }
        m58399F1();
        p40 p40Var2 = this.f60540L;
        p40Var2.m54106c();
        p40Var2.m54106c().m54948d("close_type", String.valueOf(i10));
        HashMap map = new HashMap(2);
        map.put("closetype", String.valueOf(i10));
        map.put("version", this.f60559e.afmaVersion);
        mo54430i("onhide", map);
    }

    /* JADX INFO: renamed from: B1 */
    public final /* synthetic */ int m58395B1() {
        return this.f60536H;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: C0 */
    public final void mo54401C0(boolean z10) {
        this.f60568n.m48929o(z10);
    }

    /* JADX INFO: renamed from: C1 */
    public final /* synthetic */ void m58396C1(int i10) {
        this.f60536H = i10;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: D */
    public final void mo54402D() {
        if (this.f60537I == null) {
            p40 p40Var = this.f60540L;
            i40.m50581a(p40Var.m54106c(), this.f60538J, "aes2");
            p40Var.m54106c();
            o40 o40VarM54944f = r40.m54944f();
            this.f60537I = o40VarM54944f;
            p40Var.m54104a("native:view_show", o40VarM54944f);
        }
        HashMap map = new HashMap(1);
        map.put("version", this.f60559e.afmaVersion);
        mo54430i("onshow", map);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: D0 */
    public final void mo50846D0(boolean z10) {
        this.f60568n.m48928n(false);
    }

    /* JADX INFO: renamed from: D1 */
    public final synchronized void m58397D1(String str) {
        final String str2 = "about:blank";
        try {
            C21148d2.f102776l.post(new Runnable(str2) { // from class: com.google.android.gms.internal.ads.tw0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f57429b = "about:blank";

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f57428a.m58394A1(this.f57429b);
                }
            });
        } catch (Throwable th2) {
            C19070s.m92446l().m57511l(th2, "AdWebViewImpl.loadUrlUnsafe");
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Could not call loadUrl in destroy(). ", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: E */
    public final void mo47612E() {
        ew0 ew0Var = this.f60568n;
        if (ew0Var != null) {
            ew0Var.mo47612E();
        }
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: E0 */
    public final void mo50847E0(boolean z10, long j10) {
        HashMap map = new HashMap(2);
        map.put("success", true != z10 ? "0" : "1");
        map.put("duration", Long.toString(j10));
        mo54430i("onCacheAccessComplete", map);
    }

    /* JADX INFO: renamed from: E1 */
    public final synchronized void m58398E1() {
        Boolean boolM57506g = C19070s.m92446l().m57506g();
        this.f60578x = boolM57506g;
        if (boolM57506g == null) {
            try {
                evaluateJavascript("(function(){})()", null);
                m58412u1(Boolean.TRUE);
            } catch (IllegalStateException unused) {
                m58412u1(Boolean.FALSE);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.lx0
    /* JADX INFO: renamed from: F */
    public final void mo52523F(boolean z10, int i10, String str, String str2, boolean z11) {
        this.f60568n.m48905O0(z10, i10, str, str2, z11);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: F0 */
    public final synchronized void mo54403F0() {
        C21183m1.m98902k("Destroying WebView!");
        m58403J1();
        C21148d2.f102776l.post(new rw0(this));
    }

    /* JADX INFO: renamed from: F1 */
    public final void m58399F1() {
        i40.m50581a(this.f60540L.m54106c(), this.f60538J, "aeh2");
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: G0 */
    public final xr0 mo50848G0() {
        return null;
    }

    /* JADX INFO: renamed from: G1 */
    public final synchronized void m58400G1() {
        z43 z43Var = this.f60564j;
        if (z43Var != null && z43Var.f60766m0) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Disabling hardware acceleration on an overlay.");
            m58401H1();
            return;
        }
        if (!this.f60576v && !this.f60572r.m50097g()) {
            int i11 = C21183m1.f102850b;
            C0195o.m902a("Enabling hardware acceleration on an AdView.");
            m58402I1();
            return;
        }
        int i12 = C21183m1.f102850b;
        C0195o.m902a("Enabling hardware acceleration on an overlay.");
        m58402I1();
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: H0 */
    public final synchronized bx0 mo50849H0() {
        return this.f60529A;
    }

    /* JADX INFO: renamed from: H1 */
    public final synchronized void m58401H1() {
        try {
            if (!this.f60577w) {
                setLayerType(1, null);
            }
            this.f60577w = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.hx0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: I0 */
    public final Activity mo50473I0() {
        return this.f60552a.m58426b();
    }

    /* JADX INFO: renamed from: I1 */
    public final synchronized void m58402I1() {
        try {
            if (this.f60577w) {
                setLayerType(0, null);
            }
            this.f60577w = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: J0 */
    public final C19052a mo50850J0() {
        return this.f60561g;
    }

    /* JADX INFO: renamed from: J1 */
    public final synchronized void m58403J1() {
        if (this.f60543O) {
            return;
        }
        this.f60543O = true;
        C19070s.m92446l().m57515p();
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: K0 */
    public final void mo50851K0() {
        BinderC20655x binderC20655xMo54404P = mo54404P();
        if (binderC20655xMo54404P != null) {
            binderC20655xMo54404P.m97253x();
        }
    }

    /* JADX INFO: renamed from: K1 */
    public final synchronized void m58404K1() {
        try {
            Map map = this.f60550V;
            if (map != null) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((xt0) it.next()).release();
                }
            }
            this.f60550V = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: L0 */
    public final o40 mo50852L0() {
        return this.f60538J;
    }

    /* JADX INFO: renamed from: L1 */
    public final void m58405L1() {
        p40 p40Var = this.f60540L;
        if (p40Var == null) {
            return;
        }
        r40 r40VarM54106c = p40Var.m54106c();
        g40 g40VarM57504e = C19070s.m92446l().m57504e();
        if (g40VarM57504e != null) {
            g40VarM57504e.m49586b(r40VarM54106c);
        }
    }

    @Override // com.google.android.gms.internal.ads.lx0
    /* JADX INFO: renamed from: M */
    public final void mo52524M(zzc zzcVar, boolean z10, boolean z11, String str) {
        this.f60568n.m48890G0(zzcVar, z10, z11, str);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: M0 */
    public final synchronized String mo50853M0() {
        return this.f60580z;
    }

    /* JADX INFO: renamed from: M1 */
    public final void m58406M1(boolean z10) {
        HashMap map = new HashMap();
        map.put("isVisible", true != z10 ? "0" : "1");
        mo54430i("onAdVisibilityChanged", map);
    }

    @Override // com.google.android.gms.internal.ads.lx0
    /* JADX INFO: renamed from: N */
    public final void mo52525N(String str, String str2, int i10) {
        this.f60568n.m48897K0(str, str2, 14);
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: N0 */
    public final p40 mo50854N0() {
        return this.f60540L;
    }

    /* JADX INFO: renamed from: N1 */
    public final void m58407N1() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43365Ag)).booleanValue() && this.f60557c0.compareAndSet(false, true)) {
            long jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f43383Bg)).longValue();
            if (jLongValue > 0) {
                C21148d2.f102776l.postDelayed(new xw0(this), jLongValue);
            } else {
                mo54402D();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.lx0
    /* JADX INFO: renamed from: O */
    public final void mo52526O(boolean z10, int i10, boolean z11) {
        this.f60568n.m48899L0(z10, i10, z11);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: O0 */
    public final synchronized String mo50855O0() {
        c53 c53Var = this.f60565k;
        if (c53Var == null) {
            return null;
        }
        return c53Var.f45117b;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: P */
    public final synchronized BinderC20655x mo54404P() {
        return this.f60569o;
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: P0 */
    public final synchronized void mo50856P0(int i10) {
        this.f60541M = i10;
    }

    @Override // com.google.android.gms.internal.ads.lx0
    /* JADX INFO: renamed from: Q */
    public final void mo52527Q(boolean z10, int i10, String str, boolean z11, boolean z12) {
        this.f60568n.m48901M0(z10, i10, str, z11, z12);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: R0 */
    public final int mo50857R0() {
        return getMeasuredHeight();
    }

    @Override // p657ud.InterfaceC19064m
    /* JADX INFO: renamed from: S */
    public final synchronized void mo54405S() {
        InterfaceC19064m interfaceC19064m = this.f60560f;
        if (interfaceC19064m != null) {
            interfaceC19064m.mo54405S();
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: S0 */
    public final boolean mo54406S0(final boolean z10, final int i10) {
        destroy();
        InterfaceC9359pz interfaceC9359pz = new InterfaceC9359pz() { // from class: com.google.android.gms.internal.ads.uw0
            @Override // com.google.android.gms.internal.ads.InterfaceC9359pz
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46920a(y20 y20Var) {
                int i11 = yw0.f60528d0;
                e20 e20VarM49031h0 = f20.m49031h0();
                boolean zM48494A = e20VarM49031h0.m48494A();
                boolean z11 = z10;
                if (zM48494A != z11) {
                    e20VarM49031h0.m48495B(z11);
                }
                e20VarM49031h0.m48496C(i10);
                y20Var.m58080H(e20VarM49031h0.m48133v());
            }
        };
        C9396qz c9396qz = this.f60553a0;
        c9396qz.m54891b(interfaceC9359pz);
        c9396qz.m54892c(10003);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: T */
    public final void mo47621T() {
        ew0 ew0Var = this.f60568n;
        if (ew0Var != null) {
            ew0Var.mo47621T();
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: T0 */
    public final synchronized void mo54407T0(boolean z10) {
        try {
            boolean z11 = this.f60576v;
            this.f60576v = z10;
            m58400G1();
            if (z10 != z11) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43521K0)).booleanValue()) {
                    if (!this.f60572r.m50097g()) {
                    }
                }
                new mj0(this, "").m52847f(true != z10 ? "default" : "expanded");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p657ud.InterfaceC19064m
    /* JADX INFO: renamed from: U */
    public final synchronized void mo54408U() {
        InterfaceC19064m interfaceC19064m = this.f60560f;
        if (interfaceC19064m != null) {
            interfaceC19064m.mo54408U();
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: U0 */
    public final void mo54409U0(String str, InterfaceC18477p interfaceC18477p) {
        ew0 ew0Var = this.f60568n;
        if (ew0Var != null) {
            ew0Var.m48920i(str, interfaceC18477p);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9356pw
    /* JADX INFO: renamed from: V */
    public final void mo46348V(C9318ow c9318ow) {
        boolean z10;
        synchronized (this) {
            z10 = c9318ow.f54092j;
            this.f60530B = z10;
        }
        m58406M1(z10);
        if (z10) {
            m58407N1();
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: V0 */
    public final void mo54410V0(z43 z43Var, c53 c53Var) {
        this.f60564j = z43Var;
        this.f60565k = c53Var;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: W0 */
    public final synchronized void mo54411W0(int i10) {
        BinderC20655x binderC20655x = this.f60569o;
        if (binderC20655x != null) {
            binderC20655x.m97240c0(i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (r10.f60549U != r9) goto L28;
     */
    /* JADX INFO: renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m58408X() {
        int iM852c;
        int iM852c2;
        boolean z10 = false;
        if (this.f60568n.mo48895J0() || this.f60568n.m48915c0()) {
            C19466x.m93622a();
            DisplayMetrics displayMetrics = this.f60562h;
            int iM852c3 = C0186f.m852c(displayMetrics, displayMetrics.widthPixels);
            C19466x.m93622a();
            int iM852c4 = C0186f.m852c(displayMetrics, displayMetrics.heightPixels);
            Activity activityM58426b = this.f60552a.m58426b();
            if (activityM58426b == null || activityM58426b.getWindow() == null) {
                iM852c = iM852c3;
                iM852c2 = iM852c4;
            } else {
                C19070s.m92441g();
                int[] iArrM98844v = C21148d2.m98844v(activityM58426b);
                C19466x.m93622a();
                iM852c = C0186f.m852c(displayMetrics, iArrM98844v[0]);
                C19466x.m93622a();
                iM852c2 = C0186f.m852c(displayMetrics, iArrM98844v[1]);
            }
            C19070s.m92441g();
            int rotation = this.f60551W.getDefaultDisplay().getRotation();
            if (this.f60546R == iM852c3 && this.f60545Q == iM852c4 && this.f60547S == iM852c && this.f60548T == iM852c2) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43555M0)).booleanValue()) {
                }
            }
            if (this.f60546R == iM852c3 && this.f60545Q == iM852c4) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43555M0)).booleanValue() && this.f60549U != rotation) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            this.f60546R = iM852c3;
            this.f60545Q = iM852c4;
            this.f60547S = iM852c;
            this.f60548T = iM852c2;
            this.f60549U = rotation;
            new mj0(this, "").m52848g(iM852c3, iM852c4, iM852c, iM852c2, displayMetrics.density, rotation);
            return z10;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: X0 */
    public final synchronized void mo54413X0(we2 we2Var) {
        this.f60571q = we2Var;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: Y0 */
    public final synchronized void mo54414Y0(g70 g70Var) {
        this.f60532D = g70Var;
    }

    /* JADX INFO: renamed from: Z */
    public final synchronized void m58409Z(String str) {
        if (!mo54439o0()) {
            loadUrl(str);
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: Z0 */
    public final void mo54415Z0() {
        if (this.f60539K == null) {
            p40 p40Var = this.f60540L;
            p40Var.m54106c();
            o40 o40VarM54944f = r40.m54944f();
            this.f60539K = o40VarM54944f;
            p40Var.m54104a("native:view_load", o40VarM54944f);
        }
    }

    @Override // com.google.android.gms.internal.ads.fe0
    /* JADX INFO: renamed from: a */
    public final void mo49203a(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + String.valueOf(str2).length() + 2);
        sb2.append(str);
        sb2.append("(");
        sb2.append(str2);
        sb2.append(");");
        m58411t1(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: a0 */
    public final x53 mo54416a0() {
        return this.f60556c;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: a1 */
    public final synchronized void mo54417a1(ye2 ye2Var) {
        this.f60570p = ye2Var;
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.nx0
    /* JADX INFO: renamed from: b */
    public final synchronized gy0 mo53638b() {
        return this.f60572r;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: b0 */
    public final /* synthetic */ tx0 mo54418b0() {
        return this.f60568n;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: b1 */
    public final synchronized void mo54419b1(boolean z10) {
        BinderC20655x binderC20655x = this.f60569o;
        if (binderC20655x != null) {
            binderC20655x.m97244g6(this.f60568n.mo48895J0(), z10);
        } else {
            this.f60574t = z10;
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: c */
    public final synchronized we2 mo54420c() {
        return this.f60571q;
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: c0 */
    public final void mo50858c0(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: c1 */
    public final synchronized void mo54421c1(boolean z10, int i10) {
        if (z10) {
            try {
                setBackgroundColor(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        BinderC20655x binderC20655x = this.f60569o;
        if (binderC20655x != null) {
            binderC20655x.m97245h6(z10, i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: d */
    public final void mo54422d() {
        HashMap map = new HashMap(3);
        map.put("app_muted", String.valueOf(C19070s.m92447m().m98786d()));
        map.put("app_volume", String.valueOf(C19070s.m92447m().m98784b()));
        map.put("device_volume", String.valueOf(C21137b.m98781e(getContext())));
        mo54430i("volume", map);
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: d0 */
    public final synchronized void mo50859d0(String str, xt0 xt0Var) {
        try {
            if (this.f60550V == null) {
                this.f60550V = new HashMap();
            }
            this.f60550V.put(str, xt0Var);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: d1 */
    public final synchronized BinderC20655x mo54423d1() {
        return this.f60542N;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.sv0
    public final synchronized void destroy() {
        try {
            m58405L1();
            this.f60544P.m98889c();
            BinderC20655x binderC20655x = this.f60569o;
            if (binderC20655x != null) {
                binderC20655x.m97248k();
                this.f60569o.mo47021g();
                this.f60569o = null;
            }
            this.f60570p = null;
            this.f60571q = null;
            this.f60568n.m48921j();
            this.f60534F = null;
            this.f60560f = null;
            setOnClickListener(null);
            setOnTouchListener(null);
            if (this.f60575u) {
                return;
            }
            C19070s.m92436b().m54379e(this);
            m58404K1();
            this.f60575u = true;
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43379Bc)).booleanValue()) {
                C21183m1.m98902k("Destroying the WebView immediately...");
                mo54403F0();
                return;
            }
            Activity activityM58426b = this.f60552a.m58426b();
            if (activityM58426b != null && activityM58426b.isDestroyed()) {
                C21183m1.m98902k("Destroying the WebView immediately...");
                mo54403F0();
            } else {
                C21183m1.m98902k("Initiating WebView self destruct sequence in 3...");
                C21183m1.m98902k("Loading blank page in WebView, 2...");
                m58397D1("about:blank");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.fe0
    /* JADX INFO: renamed from: e */
    public final void mo49204e(String str, JSONObject jSONObject) {
        mo49203a(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: e0 */
    public final void mo54424e0() {
        m58399F1();
        HashMap map = new HashMap(1);
        map.put("version", this.f60559e.afmaVersion);
        mo54430i("onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: e1 */
    public final void mo54425e1(String str, eb0 eb0Var) {
        ew0 ew0Var = this.f60568n;
        if (ew0Var != null) {
            ew0Var.m48918g(str, eb0Var);
        }
    }

    @Override // android.webkit.WebView
    public final synchronized void evaluateJavascript(final String str, final ValueCallback valueCallback) {
        if (mo54439o0()) {
            int i10 = C21183m1.f102850b;
            C0195o.m910i("#004 The webview is destroyed. Ignoring action.", null);
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                return;
            }
            return;
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43397Cc)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
            super.evaluateJavascript(str, valueCallback);
        } else {
            kq0.f51522f.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.ww0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f59394a.m58415y1(str, valueCallback);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.px0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: f */
    public final VersionInfoParcel mo50860f() {
        return this.f60559e;
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.cx0
    /* JADX INFO: renamed from: f0 */
    public final c53 mo47972f0() {
        return this.f60565k;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: f1 */
    public final synchronized void mo54426f1(BinderC20655x binderC20655x) {
        this.f60542N = binderC20655x;
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                try {
                    if (!this.f60575u) {
                        this.f60568n.m48921j();
                        C19070s.m92436b().m54379e(this);
                        m58404K1();
                        m58403J1();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            super.finalize();
        } catch (Throwable th3) {
            super.finalize();
            throw th3;
        }
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: g */
    public final synchronized int mo50861g() {
        return this.f60541M;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: g0 */
    public final synchronized boolean mo54427g0() {
        return this.f60579y;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: g1 */
    public final synchronized void mo54428g1(d70 d70Var) {
        this.f60533E = d70Var;
    }

    @Override // com.google.android.gms.internal.ads.fe0, com.google.android.gms.internal.ads.td0
    /* JADX INFO: renamed from: h */
    public final void mo48688h(String str) {
        m58411t1(str);
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: h0 */
    public final synchronized void mo50862h0(bx0 bx0Var) {
        if (this.f60529A == null) {
            this.f60529A = bx0Var;
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Attempt to create multiple AdWebViewVideoControllers.");
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: h1 */
    public final void mo54429h1(String str, eb0 eb0Var) {
        ew0 ew0Var = this.f60568n;
        if (ew0Var != null) {
            ew0Var.m48916e(str, eb0Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.sd0
    /* JADX INFO: renamed from: i */
    public final void mo54430i(String str, Map map) {
        try {
            mo54432j(str, C19466x.m93622a().m872v(map));
        } catch (JSONException unused) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.ox0
    /* JADX INFO: renamed from: i0 */
    public final C9017gs mo54039i0() {
        return this.f60554b;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: i1 */
    public final synchronized void mo54431i1(String str, String str2, String str3) throws Throwable {
        Throwable th2;
        String str4;
        try {
            try {
                if (mo54439o0()) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("#004 The webview is destroyed. Ignoring action.");
                    return;
                }
                String str5 = (String) C19327a0.m93451c().m58502d(b40.f43504J0);
                JSONObject jSONObject = new JSONObject();
                try {
                    try {
                        jSONObject.put("version", str5);
                        jSONObject.put(C11902a.f67836u, "Google Mobile Ads");
                        jSONObject.put("sdkVersion", "12.4.51-000");
                        str4 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (JSONException e10) {
                    int i11 = C21183m1.f102850b;
                    C0195o.m908g("Unable to build MRAID_ENV", e10);
                    str4 = null;
                }
                super.loadDataWithBaseURL(str, mx0.m53171a(str2, str4), "text/html", "UTF-8", null);
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.sd0
    /* JADX INFO: renamed from: j */
    public final void mo54432j(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String string = jSONObject.toString();
        StringBuilder sb2 = new StringBuilder("(window.AFMA_ReceiveMessage || function() {})('");
        sb2.append(str);
        sb2.append("',");
        sb2.append(string);
        sb2.append(");");
        String string2 = sb2.toString();
        int i10 = C21183m1.f102850b;
        C0195o.m902a("Dispatching AFMA event: ".concat(string2));
        m58411t1(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: j0 */
    public final synchronized boolean mo54433j0() {
        return this.f60574t;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: j1 */
    public final void mo54434j1() {
        setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: k0 */
    public final void mo50863k0(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: k1 */
    public final boolean mo54435k1() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: l0 */
    public final synchronized void mo54436l0(InterfaceC8985fy interfaceC8985fy) {
        this.f60534F = interfaceC8985fy;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.sv0
    public final synchronized void loadData(String str, String str2, String str3) {
        if (!mo54439o0()) {
            super.loadData(str, str2, str3);
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.sv0
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) throws Throwable {
        try {
            try {
                if (!mo54439o0()) {
                    super.loadDataWithBaseURL(str, str2, str3, str4, str5);
                } else {
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("#004 The webview is destroyed. Ignoring action.");
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.sv0
    public final synchronized void loadUrl(final String str) {
        if (mo54439o0()) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        try {
            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.sw0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f56663a.m58416z1(str);
                }
            });
        } catch (Throwable th2) {
            C19070s.m92446l().m57511l(th2, "AdWebViewImpl.loadUrl");
            int i11 = C21183m1.f102850b;
            C0195o.m908g("Could not call loadUrl. ", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: m0 */
    public final synchronized boolean mo54437m0() {
        return this.f60576v;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: n0 */
    public final synchronized InterfaceC8985fy mo54438n0() {
        return this.f60534F;
    }

    /* JADX INFO: renamed from: n1 */
    public final synchronized void m58410n1(String str, ValueCallback valueCallback) {
        if (!mo54439o0()) {
            evaluateJavascript(str, null);
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: o0 */
    public final synchronized boolean mo54439o0() {
        return this.f60575u;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: o1 */
    public final synchronized boolean mo54440o1() {
        return this.f60535G > 0;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final synchronized void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            if (!mo54439o0()) {
                this.f60544P.m98890d();
            }
            if (this.f60555b0) {
                onResume();
                this.f60555b0 = false;
            }
            boolean z10 = this.f60530B;
            ew0 ew0Var = this.f60568n;
            if (ew0Var != null && ew0Var.m48915c0()) {
                if (!this.f60531C) {
                    this.f60568n.m48940z0();
                    this.f60568n.m48886D0();
                    this.f60531C = true;
                }
                m58408X();
                z10 = true;
            }
            m58406M1(z10);
            if (z10) {
                m58407N1();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ew0 ew0Var;
        synchronized (this) {
            try {
                if (!mo54439o0()) {
                    this.f60544P.m98891e();
                }
                super.onDetachedFromWindow();
                if (this.f60531C && (ew0Var = this.f60568n) != null && ew0Var.m48915c0() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                    this.f60568n.m48940z0();
                    this.f60568n.m48886D0();
                    this.f60531C = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m58406M1(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43686Tc)).booleanValue() && getContext() != null) {
                intent.setPackage(getContext().getPackageName());
            }
            C19070s.m92441g();
            C21148d2.m98847y(getContext(), intent);
        } catch (ActivityNotFoundException e10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(str4).length());
            sb2.append("Couldn't find an Activity to view url/mimetype: ");
            sb2.append(str);
            sb2.append(" / ");
            sb2.append(str4);
            String string = sb2.toString();
            int i10 = C21183m1.f102850b;
            C0195o.m902a(string);
            C19070s.m92446l().m57511l(e10, "AdWebViewImpl.onDownloadStart: ".concat(String.valueOf(str)));
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (mo54439o0()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue > LlmConfig.TEMPERATURE_MIN && !canScrollVertically(-1)) {
                return false;
            }
            if (axisValue < LlmConfig.TEMPERATURE_MIN && !canScrollVertically(1)) {
                return false;
            }
            if (axisValue2 > LlmConfig.TEMPERATURE_MIN && !canScrollHorizontally(-1)) {
                return false;
            }
            if (axisValue2 < LlmConfig.TEMPERATURE_MIN && !canScrollHorizontally(1)) {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean zM58408X = m58408X();
        BinderC20655x binderC20655xMo54404P = mo54404P();
        if (binderC20655xMo54404P == null || !zM58408X) {
            return;
        }
        binderC20655xMo54404P.m97241c6();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0083 A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:10:0x0010, B:12:0x0016, B:14:0x001a, B:17:0x0024, B:19:0x002c, B:22:0x0031, B:24:0x0039, B:26:0x004b, B:29:0x0050, B:31:0x0057, B:35:0x0061, B:38:0x0066, B:41:0x0077, B:49:0x008f, B:43:0x007e, B:46:0x0083, B:52:0x009c, B:54:0x00a4, B:56:0x00b6, B:59:0x00bb, B:61:0x00d7, B:63:0x00df, B:62:0x00db, B:66:0x00e4, B:68:0x00ec, B:71:0x00f7, B:80:0x011b, B:82:0x0122, B:86:0x0129, B:88:0x013b, B:90:0x0149, B:94:0x0156, B:97:0x015b, B:99:0x01d0, B:100:0x01d3, B:102:0x01da, B:107:0x01e7, B:109:0x01ed, B:110:0x01f0, B:112:0x01f4, B:113:0x01fd, B:116:0x0208), top: B:121:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final synchronized void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15 = 0;
        if (mo54439o0()) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (!isInEditMode() && !this.f60576v && !this.f60572r.m50098h()) {
            if (this.f60572r.m50100j()) {
                super.onMeasure(i10, i11);
                return;
            }
            if (this.f60572r.m50099i()) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43763Y4)).booleanValue()) {
                    super.onMeasure(i10, i11);
                    return;
                }
                bx0 bx0VarMo50849H0 = mo50849H0();
                float fMo46978M0 = bx0VarMo50849H0 != null ? bx0VarMo50849H0.mo46978M0() : 0.0f;
                if (fMo46978M0 == LlmConfig.TEMPERATURE_MIN) {
                    super.onMeasure(i10, i11);
                    return;
                }
                int size = View.MeasureSpec.getSize(i10);
                int size2 = View.MeasureSpec.getSize(i11);
                float f10 = size2 * fMo46978M0;
                int i16 = (int) (size / fMo46978M0);
                if (size2 != 0) {
                    i12 = (int) f10;
                    if (size == 0) {
                        i15 = size;
                    } else if (i12 != 0) {
                        i16 = (int) (i12 / fMo46978M0);
                        i13 = size2;
                        i14 = i12;
                        i15 = i14;
                    }
                    i13 = size2;
                    i14 = i12;
                } else if (i16 != 0) {
                    i14 = (int) (i16 * fMo46978M0);
                    i15 = size;
                    i13 = i16;
                } else {
                    size2 = 0;
                    i12 = (int) f10;
                    if (size == 0) {
                        i15 = size;
                    } else if (i12 != 0) {
                        i16 = (int) (i12 / fMo46978M0);
                        i13 = size2;
                        i14 = i12;
                        i15 = i14;
                    }
                    i13 = size2;
                    i14 = i12;
                }
                setMeasuredDimension(Math.min(i14, i15), Math.min(i16, i13));
                return;
            }
            if (this.f60572r.m50096f()) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43924h5)).booleanValue()) {
                    super.onMeasure(i10, i11);
                    return;
                }
                mo54429h1("/contentHeight", new qw0(this));
                m58411t1("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");
                float f11 = this.f60562h.density;
                int size3 = View.MeasureSpec.getSize(i10);
                int i17 = this.f60536H;
                setMeasuredDimension(size3, i17 != -1 ? (int) (i17 * f11) : View.MeasureSpec.getSize(i11));
                return;
            }
            if (this.f60572r.m50097g()) {
                DisplayMetrics displayMetrics = this.f60562h;
                setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                return;
            }
            int mode = View.MeasureSpec.getMode(i10);
            int size4 = View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size5 = View.MeasureSpec.getSize(i11);
            int i18 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size4 : Integer.MAX_VALUE;
            int i19 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? size5 : Integer.MAX_VALUE;
            gy0 gy0Var = this.f60572r;
            boolean z10 = gy0Var.f48885c > i18 || gy0Var.f48884b > i19;
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43527K6)).booleanValue()) {
                gy0 gy0Var2 = this.f60572r;
                float f12 = gy0Var2.f48885c;
                float f13 = this.f60563i;
                z10 &= f12 / f13 <= ((float) i18) / f13 && ((float) gy0Var2.f48884b) / f13 <= ((float) i19) / f13;
            }
            if (!z10) {
                if (getVisibility() != 8) {
                    setVisibility(0);
                }
                if (!this.f60567m) {
                    this.f60553a0.m54892c(10002);
                    this.f60567m = true;
                }
                gy0 gy0Var3 = this.f60572r;
                setMeasuredDimension(gy0Var3.f48885c, gy0Var3.f48884b);
                return;
            }
            gy0 gy0Var4 = this.f60572r;
            float f14 = gy0Var4.f48885c;
            float f15 = this.f60563i;
            int i20 = (int) (f14 / f15);
            int i21 = (int) (gy0Var4.f48884b / f15);
            int i22 = (int) (size4 / f15);
            int i23 = (int) (size5 / f15);
            StringBuilder sb2 = new StringBuilder(String.valueOf(i20).length() + 36 + String.valueOf(i21).length() + 18 + String.valueOf(i22).length() + 1 + String.valueOf(i23).length() + 4);
            sb2.append("Not enough space to show ad. Needs ");
            sb2.append(i20);
            sb2.append("x");
            sb2.append(i21);
            sb2.append(" dp, but only has ");
            sb2.append(i22);
            sb2.append("x");
            sb2.append(i23);
            sb2.append(" dp.");
            String string = sb2.toString();
            int i24 = C21183m1.f102850b;
            C0195o.m907f(string);
            if (getVisibility() != 8) {
                setVisibility(4);
            }
            setMeasuredDimension(0, 0);
            if (this.f60566l) {
                return;
            }
            this.f60553a0.m54892c(10001);
            this.f60566l = true;
            return;
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.sv0
    public final void onPause() {
        if (mo54439o0()) {
            return;
        }
        try {
            super.onPause();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44220xe)).booleanValue() && C19666g.m94096a("MUTE_AUDIO")) {
                int i10 = C21183m1.f102850b;
                C0195o.m902a("Muting webview");
                C19665f.m94094j(this, true);
            }
        } catch (Exception e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m905d("Could not pause webview.", e10);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43363Ae)).booleanValue()) {
                C19070s.m92446l().m57511l(e10, "AdWebViewImpl.onPause");
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.sv0
    public final void onResume() {
        if (mo54439o0()) {
            return;
        }
        try {
            super.onResume();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44220xe)).booleanValue() && C19666g.m94096a("MUTE_AUDIO")) {
                int i10 = C21183m1.f102850b;
                C0195o.m902a("Unmuting webview");
                C19665f.m94094j(this, false);
            }
        } catch (Exception e10) {
            int i11 = C21183m1.f102850b;
            C0195o.m905d("Could not resume webview.", e10);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43363Ae)).booleanValue()) {
                C19070s.m92446l().m57511l(e10, "AdWebViewImpl.onResume");
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10 = ((Boolean) C19327a0.m93451c().m58502d(b40.f43457G4)).booleanValue() && this.f60568n.m48923k0();
        if ((!this.f60568n.m48915c0() || this.f60568n.m48937v0()) && !z10) {
            C9017gs c9017gs = this.f60554b;
            if (c9017gs != null) {
                c9017gs.m49853c(motionEvent);
            }
            j50 j50Var = this.f60558d;
            if (j50Var != null) {
                j50Var.m51104a(motionEvent);
            }
        } else {
            synchronized (this) {
                try {
                    g70 g70Var = this.f60532D;
                    if (g70Var != null) {
                        g70Var.mo48352a(motionEvent);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (mo54439o0()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: p0 */
    public final InterfaceFutureC16850n mo54441p0() {
        j50 j50Var = this.f60558d;
        return j50Var == null ? jf4.m51318a(null) : j50Var.m51105b();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: p1 */
    public final synchronized g70 mo54442p1() {
        return this.f60532D;
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: q */
    public final synchronized void mo50864q() {
        d70 d70Var = this.f60533E;
        if (d70Var != null) {
            d70Var.mo48099k();
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: q0 */
    public final void mo54443q0() {
        this.f60544P.m98888b();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: q1 */
    public final WebViewClient mo54444q1() {
        return this.f60568n;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: r */
    public final Context mo54445r() {
        return this.f60552a.m58427c();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: r0 */
    public final void mo54446r0() {
        C21183m1.m98902k("Cannot add text view to inner AdWebView");
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: s0 */
    public final synchronized ye2 mo54447s0() {
        return this.f60570p;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: s1 */
    public final synchronized void mo54448s1(boolean z10) {
        this.f60579y = z10;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.sv0
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof ew0) {
            this.f60568n = (ew0) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (mo54439o0()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Could not stop loading webview.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: t */
    public final int mo50865t() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: t0 */
    public final void mo54449t0(Context context) {
        yx0 yx0Var = this.f60552a;
        yx0Var.setBaseContext(context);
        this.f60544P.m98887a(yx0Var.m58426b());
    }

    /* JADX INFO: renamed from: t1 */
    public final void m58411t1(String str) {
        if (m58413v1() == null) {
            m58398E1();
        }
        if (m58413v1().booleanValue()) {
            m58410n1(str, null);
        } else {
            m58409Z("javascript:".concat(str));
        }
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: u0 */
    public final synchronized String mo54450u0() {
        return this.f60573s;
    }

    /* JADX INFO: renamed from: u1 */
    public final void m58412u1(Boolean bool) {
        synchronized (this) {
            this.f60578x = bool;
        }
        C19070s.m92446l().m57505f(bool);
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: v */
    public final List mo54451v() {
        return new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: v0 */
    public final void mo50866v0(int i10) {
    }

    /* JADX INFO: renamed from: v1 */
    public final synchronized Boolean m58413v1() {
        return this.f60578x;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: w0 */
    public final synchronized void mo54452w0(boolean z10) {
        BinderC20655x binderC20655x;
        int i10 = this.f60535G + (true != z10 ? -1 : 1);
        this.f60535G = i10;
        if (i10 > 0 || (binderC20655x = this.f60569o) == null) {
            return;
        }
        binderC20655x.m97254y();
    }

    /* JADX INFO: renamed from: w1 */
    public final ew0 m58414w1() {
        return this.f60568n;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: x */
    public final WebView mo54453x() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: x0 */
    public final synchronized void mo54454x0(BinderC20655x binderC20655x) {
        this.f60569o = binderC20655x;
    }

    @Override // com.google.android.gms.internal.ads.sv0, com.google.android.gms.internal.ads.qx0
    /* JADX INFO: renamed from: y */
    public final View mo54455y() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.sv0
    /* JADX INFO: renamed from: y0 */
    public final synchronized void mo54456y0(gy0 gy0Var) {
        this.f60572r = gy0Var;
        requestLayout();
    }

    /* JADX INFO: renamed from: y1 */
    public final /* synthetic */ void m58415y1(String str, ValueCallback valueCallback) {
        super.evaluateJavascript(str, valueCallback);
    }

    @Override // com.google.android.gms.internal.ads.is0
    /* JADX INFO: renamed from: z0 */
    public final synchronized xt0 mo50867z0(String str) {
        Map map = this.f60550V;
        if (map == null) {
            return null;
        }
        return (xt0) map.get(str);
    }

    /* JADX INFO: renamed from: z1 */
    public final /* synthetic */ void m58416z1(String str) {
        super.loadUrl(str);
    }
}
