package com.google.android.gms.internal.ads;

import ae.C0192l;
import ae.C0195o;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.view.C0762c1;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.C2923a0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p657ud.C19053b;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.InterfaceC19326a;
import p756yd.BinderC20655x;
import p756yd.C20656y;
import p756yd.InterfaceC20626c0;
import p756yd.InterfaceC20629e;
import p781zd.C21148d2;
import p781zd.C21183m1;
import se.InterfaceC18477p;

/* JADX INFO: loaded from: classes4.dex */
public class ew0 extends WebViewClient implements tx0 {

    /* JADX INFO: renamed from: I */
    public static final /* synthetic */ int f47152I = 0;

    /* JADX INFO: renamed from: A */
    public kd1 f47153A;

    /* JADX INFO: renamed from: B */
    public boolean f47154B;

    /* JADX INFO: renamed from: C */
    public boolean f47155C;

    /* JADX INFO: renamed from: D */
    public int f47156D;

    /* JADX INFO: renamed from: E */
    public boolean f47157E;

    /* JADX INFO: renamed from: G */
    public final ce2 f47159G;

    /* JADX INFO: renamed from: H */
    public View.OnAttachStateChangeListener f47160H;

    /* JADX INFO: renamed from: a */
    public final sv0 f47161a;

    /* JADX INFO: renamed from: b */
    public final C9396qz f47162b;

    /* JADX INFO: renamed from: e */
    public InterfaceC19326a f47165e;

    /* JADX INFO: renamed from: f */
    public InterfaceC20626c0 f47166f;

    /* JADX INFO: renamed from: g */
    public rx0 f47167g;

    /* JADX INFO: renamed from: h */
    public sx0 f47168h;

    /* JADX INFO: renamed from: i */
    public t90 f47169i;

    /* JADX INFO: renamed from: j */
    public v90 f47170j;

    /* JADX INFO: renamed from: k */
    public gn1 f47171k;

    /* JADX INFO: renamed from: l */
    public boolean f47172l;

    /* JADX INFO: renamed from: m */
    public boolean f47173m;

    /* JADX INFO: renamed from: q */
    public boolean f47177q;

    /* JADX INFO: renamed from: r */
    public boolean f47178r;

    /* JADX INFO: renamed from: s */
    public boolean f47179s;

    /* JADX INFO: renamed from: t */
    public boolean f47180t;

    /* JADX INFO: renamed from: u */
    public InterfaceC20629e f47181u;

    /* JADX INFO: renamed from: v */
    public lj0 f47182v;

    /* JADX INFO: renamed from: w */
    public C19053b f47183w;

    /* JADX INFO: renamed from: y */
    public ho0 f47185y;

    /* JADX INFO: renamed from: z */
    public j22 f47186z;

    /* JADX INFO: renamed from: c */
    public final HashMap f47163c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Object f47164d = new Object();

    /* JADX INFO: renamed from: n */
    public int f47174n = 0;

    /* JADX INFO: renamed from: o */
    public String f47175o = "";

    /* JADX INFO: renamed from: p */
    public String f47176p = "";

    /* JADX INFO: renamed from: x */
    public gj0 f47184x = null;

    /* JADX INFO: renamed from: F */
    public final HashSet f47158F = new HashSet(Arrays.asList(((String) C19327a0.m93451c().m58502d(b40.f43697U6)).split(SystemInfoUtil.COMMA)));

    public ew0(sv0 sv0Var, C9396qz c9396qz, boolean z10, lj0 lj0Var, gj0 gj0Var, ce2 ce2Var) {
        this.f47162b = c9396qz;
        this.f47161a = sv0Var;
        this.f47177q = z10;
        this.f47182v = lj0Var;
        this.f47159G = ce2Var;
    }

    /* JADX INFO: renamed from: Q */
    public static WebResourceResponse m48881Q() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43403D1)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    /* JADX INFO: renamed from: X */
    public static final boolean m48882X(sv0 sv0Var) {
        return sv0Var.mo51491A() != null && sv0Var.mo51491A().m58515b();
    }

    /* JADX INFO: renamed from: Z */
    public static final boolean m48883Z(boolean z10, sv0 sv0Var) {
        return (!z10 || sv0Var.mo53638b().m50097g() || sv0Var.mo54450u0().equals("interstitial_mb")) ? false : true;
    }

    @Override // p680vd.InterfaceC19326a
    /* JADX INFO: renamed from: B */
    public final void mo45060B() {
        InterfaceC19326a interfaceC19326a = this.f47165e;
        if (interfaceC19326a != null) {
            interfaceC19326a.mo45060B();
        }
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: C */
    public final void mo48884C(int i10, int i11, boolean z10) {
        lj0 lj0Var = this.f47182v;
        if (lj0Var != null) {
            lj0Var.m52311h(i10, i11);
        }
        gj0 gj0Var = this.f47184x;
        if (gj0Var != null) {
            gj0Var.m49739j(i10, i11, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: D */
    public final j22 mo48885D() {
        return this.f47186z;
    }

    /* JADX INFO: renamed from: D0 */
    public final ViewTreeObserver.OnScrollChangedListener m48886D0() {
        synchronized (this.f47164d) {
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: E */
    public final void mo47612E() {
        gn1 gn1Var = this.f47171k;
        if (gn1Var != null) {
            gn1Var.mo47612E();
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m48887E0() {
        if (this.f47167g != null && ((this.f47154B && this.f47156D <= 0) || this.f47155C || this.f47173m)) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue()) {
                sv0 sv0Var = this.f47161a;
                if (sv0Var.mo50854N0() != null) {
                    i40.m50581a(sv0Var.mo50854N0().m54106c(), sv0Var.mo50852L0(), "awfllc");
                }
            }
            rx0 rx0Var = this.f47167g;
            boolean z10 = false;
            if (!this.f47155C && !this.f47173m) {
                z10 = true;
            }
            rx0Var.mo46580a(z10, this.f47174n, this.f47175o, this.f47176p);
            this.f47167g = null;
        }
        this.f47161a.mo54415Z0();
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: G */
    public final void mo48889G(Uri uri) {
        C21183m1.m98902k("Received GMSG: ".concat(String.valueOf(uri)));
        HashMap map = this.f47163c;
        String path = uri.getPath();
        List list = (List) map.get(path);
        if (path == null || list == null) {
            C21183m1.m98902k("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43698U7)).booleanValue() || C19070s.m92446l().m57504e() == null) {
                return;
            }
            final String strSubstring = (path == null || path.length() < 2) ? "null" : path.substring(1);
            kq0.f51517a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.bw0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() throws Throwable {
                    int i10 = ew0.f47152I;
                    C19070s.m92446l().m57504e().m49589e(strSubstring);
                }
            });
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43680T6)).booleanValue() && this.f47158F.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) C19327a0.m93451c().m58502d(b40.f43714V6)).intValue()) {
                C21183m1.m98902k("Parsing gmsg query params on BG thread: ".concat(path));
                jf4.m51336s(C19070s.m92441g().m98853Q(uri), new vv0(this, list, path, uri), kq0.f51522f);
                return;
            }
        }
        C19070s.m92441g();
        m48900M(C21148d2.m98842t(uri), list, path);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m48890G0(zzc zzcVar, boolean z10, boolean z11, String str) {
        sv0 sv0Var = this.f47161a;
        boolean zMo54437m0 = sv0Var.mo54437m0();
        boolean z12 = false;
        boolean z13 = m48883Z(zMo54437m0, sv0Var) || z11;
        if (z13 || !z10) {
            z12 = true;
        }
        m48913a(new AdOverlayInfoParcel(zzcVar, z13 ? null : this.f47165e, zMo54437m0 ? null : this.f47166f, this.f47181u, sv0Var.mo50860f(), sv0Var, z12 ? null : this.f47171k, str));
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: H0 */
    public final C19053b mo48892H0() {
        return this.f47183w;
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: I */
    public final void mo48893I(InterfaceC19326a interfaceC19326a, t90 t90Var, InterfaceC20626c0 interfaceC20626c0, v90 v90Var, InterfaceC20629e interfaceC20629e, boolean z10, hb0 hb0Var, C19053b c19053b, nj0 nj0Var, ho0 ho0Var, qd2 qd2Var, nd3 nd3Var, j22 j22Var, cc0 cc0Var, gn1 gn1Var, bc0 bc0Var, ub0 ub0Var, fb0 fb0Var, r41 r41Var, n32 n32Var, rd1 rd1Var, kd1 kd1Var, gd1 gd1Var) {
        C19053b c19053b2 = c19053b == null ? new C19053b(this.f47161a.getContext(), ho0Var, null) : c19053b;
        sv0 sv0Var = this.f47161a;
        this.f47184x = new gj0(sv0Var, nj0Var);
        this.f47185y = ho0Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43556M1)).booleanValue()) {
            m48916e("/adMetadata", new s90(t90Var));
        }
        if (v90Var != null) {
            m48916e("/appEvent", new u90(v90Var));
        }
        m48916e("/backButton", db0.f45813j);
        m48916e("/refresh", db0.f45814k);
        m48916e("/canOpenApp", db0.f45805b);
        m48916e("/canOpenURLs", db0.f45804a);
        m48916e("/canOpenIntents", db0.f45806c);
        m48916e("/close", db0.f45807d);
        m48916e("/customClose", db0.f45808e);
        m48916e("/instrument", db0.f45817n);
        m48916e("/delayPageLoaded", db0.f45819p);
        m48916e("/delayPageClosed", db0.f45820q);
        m48916e("/getLocationInfo", db0.f45821r);
        m48916e("/log", db0.f45810g);
        m48916e("/mraid", new lb0(c19053b2, this.f47184x, nj0Var));
        lj0 lj0Var = this.f47182v;
        if (lj0Var != null) {
            m48916e("/mraidLoaded", lj0Var);
        }
        C19053b c19053b3 = c19053b2;
        m48916e("/open", new tb0(c19053b3, this.f47184x, qd2Var, j22Var, r41Var, rd1Var, gd1Var));
        m48916e("/precache", new yt0());
        m48916e("/touch", db0.f45812i);
        m48916e("/video", db0.f45815l);
        m48916e("/videoMeta", db0.f45816m);
        if (qd2Var == null || nd3Var == null) {
            m48916e("/click", db0.m48145b(gn1Var, r41Var));
            m48916e("/httpTrack", db0.f45809f);
        } else {
            m48916e("/click", e63.m48569a(qd2Var, nd3Var, r41Var, gn1Var));
            m48916e("/httpTrack", e63.m48570b(qd2Var, nd3Var));
        }
        if (C19070s.m92438d().m56283b(sv0Var.getContext())) {
            Map map = new HashMap();
            if (sv0Var.mo51491A() != null) {
                map = sv0Var.mo51491A().f60786w0;
            }
            m48916e("/logScionEvent", new kb0(sv0Var.getContext(), map));
        }
        if (hb0Var != null) {
            m48916e("/setInterstitialProperties", new gb0(hb0Var));
        }
        if (cc0Var != null) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue()) {
                m48916e("/inspectorNetworkExtras", cc0Var);
            }
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43735Wa)).booleanValue() && bc0Var != null) {
            m48916e("/shareSheet", bc0Var);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43750X8)).booleanValue() && n32Var != null) {
            m48916e("/onDeviceStorageEvent", new nb0(n32Var));
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43822bb)).booleanValue() && ub0Var != null) {
            m48916e("/inspectorOutOfContextTest", ub0Var);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43912gb)).booleanValue() && fb0Var != null) {
            m48916e("/inspectorStorage", fb0Var);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44147td)).booleanValue()) {
            m48916e("/bindPlayStoreOverlay", db0.f45824u);
            m48916e("/presentPlayStoreOverlay", db0.f45825v);
            m48916e("/expandPlayStoreOverlay", db0.f45826w);
            m48916e("/collapsePlayStoreOverlay", db0.f45827x);
            m48916e("/closePlayStoreOverlay", db0.f45828y);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44174v4)).booleanValue()) {
            m48916e("/setPAIDPersonalizationEnabled", db0.f45801A);
            m48916e("/resetPAID", db0.f45829z);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43585Nd)).booleanValue() && sv0Var.mo51491A() != null && sv0Var.mo51491A().f60776r0) {
            m48916e("/writeToLocalStorage", db0.f45802B);
            m48916e("/clearLocalStorageKeys", db0.f45803C);
        }
        this.f47165e = interfaceC19326a;
        this.f47166f = interfaceC20626c0;
        this.f47169i = t90Var;
        this.f47170j = v90Var;
        this.f47181u = interfaceC20629e;
        this.f47183w = c19053b3;
        this.f47171k = gn1Var;
        this.f47186z = j22Var;
        this.f47153A = kd1Var;
        this.f47172l = z10;
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: J0 */
    public final boolean mo48895J0() {
        boolean z10;
        synchronized (this.f47164d) {
            z10 = this.f47177q;
        }
        return z10;
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ void m48896K(View view, ho0 ho0Var, int i10) {
        m48902N(view, ho0Var, 10);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m48897K0(String str, String str2, int i10) {
        ce2 ce2Var = this.f47159G;
        sv0 sv0Var = this.f47161a;
        m48913a(new AdOverlayInfoParcel(sv0Var, sv0Var.mo50860f(), str, str2, 14, ce2Var));
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: L */
    public final void mo48898L(sx0 sx0Var) {
        this.f47168h = sx0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.google.android.gms.internal.ads.uj0] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX INFO: renamed from: L0 */
    public final void m48899L0(boolean z10, int i10, boolean z11) {
        InterfaceC19326a interfaceC19326a;
        gn1 gn1Var;
        sv0 sv0Var = this.f47161a;
        boolean zM48883Z = m48883Z(sv0Var.mo54437m0(), sv0Var);
        boolean z12 = true;
        if (!zM48883Z && z11) {
            z12 = false;
        }
        if (zM48883Z) {
            interfaceC19326a = null;
            gn1Var = null;
        } else {
            interfaceC19326a = this.f47165e;
            gn1Var = null;
        }
        gn1 gn1Var2 = gn1Var;
        m48913a(new AdOverlayInfoParcel(interfaceC19326a, this.f47166f, this.f47181u, sv0Var, z10, i10, sv0Var.mo50860f(), z12 ? gn1Var2 : this.f47171k, m48882X(sv0Var) ? this.f47159G : gn1Var2));
    }

    /* JADX INFO: renamed from: M0 */
    public final void m48901M0(boolean z10, int i10, String str, boolean z11, boolean z12) {
        sv0 sv0Var = this.f47161a;
        boolean zMo54437m0 = sv0Var.mo54437m0();
        boolean zM48883Z = m48883Z(zMo54437m0, sv0Var);
        boolean z13 = true;
        if (!zM48883Z && z11) {
            z13 = false;
        }
        InterfaceC19326a interfaceC19326a = zM48883Z ? null : this.f47165e;
        dw0 dw0Var = zMo54437m0 ? null : new dw0(sv0Var, this.f47166f);
        t90 t90Var = this.f47169i;
        ce2 ce2Var = null;
        v90 v90Var = this.f47170j;
        boolean z14 = z13;
        dw0 dw0Var2 = dw0Var;
        InterfaceC20629e interfaceC20629e = this.f47181u;
        VersionInfoParcel versionInfoParcelMo50860f = sv0Var.mo50860f();
        gn1 gn1Var = z14 ? null : this.f47171k;
        if (m48882X(sv0Var)) {
            ce2Var = this.f47159G;
        }
        m48913a(new AdOverlayInfoParcel(interfaceC19326a, dw0Var2, t90Var, v90Var, interfaceC20629e, sv0Var, z10, i10, str, versionInfoParcelMo50860f, gn1Var, ce2Var, z12));
    }

    /* JADX INFO: renamed from: N */
    public final void m48902N(final View view, final ho0 ho0Var, final int i10) {
        if (!ho0Var.zzc() || i10 <= 0) {
            return;
        }
        ho0Var.mo48294b(view);
        if (ho0Var.zzc()) {
            C21148d2.f102776l.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.cw0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f45562a.m48931q(view, ho0Var, i10);
                }
            }, 100L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: N0 */
    public final void mo48903N0() {
        ho0 ho0Var = this.f47185y;
        if (ho0Var != null) {
            sv0 sv0Var = this.f47161a;
            WebView webViewMo54453x = sv0Var.mo54453x();
            if (C0762c1.m3982S(webViewMo54453x)) {
                m48902N(webViewMo54453x, ho0Var, 10);
                return;
            }
            m48904O();
            tv0 tv0Var = new tv0(this, ho0Var);
            this.f47160H = tv0Var;
            ((View) sv0Var).addOnAttachStateChangeListener(tv0Var);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m48904O() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f47160H;
        if (onAttachStateChangeListener == null) {
            return;
        }
        ((View) this.f47161a).removeOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    /* JADX INFO: renamed from: O0 */
    public final void m48905O0(boolean z10, int i10, String str, String str2, boolean z11) {
        sv0 sv0Var = this.f47161a;
        boolean zMo54437m0 = sv0Var.mo54437m0();
        boolean zM48883Z = m48883Z(zMo54437m0, sv0Var);
        boolean z12 = true;
        if (!zM48883Z && z11) {
            z12 = false;
        }
        InterfaceC19326a interfaceC19326a = zM48883Z ? null : this.f47165e;
        dw0 dw0Var = zMo54437m0 ? null : new dw0(sv0Var, this.f47166f);
        t90 t90Var = this.f47169i;
        ce2 ce2Var = null;
        v90 v90Var = this.f47170j;
        boolean z13 = z12;
        dw0 dw0Var2 = dw0Var;
        InterfaceC20629e interfaceC20629e = this.f47181u;
        VersionInfoParcel versionInfoParcelMo50860f = sv0Var.mo50860f();
        gn1 gn1Var = z13 ? null : this.f47171k;
        if (m48882X(sv0Var)) {
            ce2Var = this.f47159G;
        }
        m48913a(new AdOverlayInfoParcel(interfaceC19326a, dw0Var2, t90Var, v90Var, interfaceC20629e, sv0Var, z10, i10, str, str2, versionInfoParcelMo50860f, gn1Var, ce2Var));
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: Q0 */
    public final void mo48906Q0() {
        C9396qz c9396qz = this.f47162b;
        if (c9396qz != null) {
            c9396qz.m54892c(10005);
        }
        this.f47155C = true;
        this.f47174n = 10004;
        this.f47175o = "Page loaded delay cancel.";
        m48887E0();
        this.f47161a.destroy();
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: R */
    public final void mo48907R(rx0 rx0Var) {
        this.f47167g = rx0Var;
    }

    /* JADX INFO: renamed from: S */
    public final WebResourceResponse m48908S(String str, Map map) throws Throwable {
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(BNMapObserver.EventMapView.EVENT_CLICKED_BASE_POI_LAYER);
            int i10 = 0;
            while (true) {
                i10++;
                WebResourceResponse webResourceResponseMo98861c = null;
                if (i10 > 20) {
                    TrafficStats.clearThreadStatsTag();
                    C2923a0.m12816a("Too many redirects (20)");
                    return null;
                }
                int i11 = dm3.f46057a;
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(10000);
                uRLConnectionOpenConnection.setReadTimeout(10000);
                for (Map.Entry entry : map.entrySet()) {
                    uRLConnectionOpenConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    throw new IOException("Invalid protocol.");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                C21148d2 c21148d2M92441g = C19070s.m92441g();
                try {
                    sv0 sv0Var = this.f47161a;
                    c21148d2M92441g.m98849M(sv0Var.getContext(), sv0Var.mo50860f().afmaVersion, false, httpURLConnection, false, 60000);
                    C0192l c0192l = new C0192l(null);
                    c0192l.m885a(httpURLConnection, null);
                    int responseCode = httpURLConnection.getResponseCode();
                    c0192l.m887c(httpURLConnection, responseCode);
                    if (responseCode < 300 || responseCode >= 400) {
                        C19070s.m92441g();
                        C19070s.m92441g();
                        String contentType = httpURLConnection.getContentType();
                        String strTrim = "";
                        String strTrim2 = TextUtils.isEmpty(contentType) ? "" : contentType.split(";")[0].trim();
                        C19070s.m92441g();
                        String contentType2 = httpURLConnection.getContentType();
                        if (!TextUtils.isEmpty(contentType2)) {
                            String[] strArrSplit = contentType2.split(";");
                            if (strArrSplit.length != 1) {
                                for (int i12 = 1; i12 < strArrSplit.length; i12++) {
                                    if (strArrSplit[i12].trim().startsWith("charset")) {
                                        String[] strArrSplit2 = strArrSplit[i12].trim().split("=");
                                        if (strArrSplit2.length > 1) {
                                            strTrim = strArrSplit2[1].trim();
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        String str2 = strTrim;
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        HashMap map2 = new HashMap(headerFields.size());
                        for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                            if (entry2.getKey() != null && entry2.getValue() != null && !entry2.getValue().isEmpty()) {
                                map2.put(entry2.getKey(), entry2.getValue().get(0));
                            }
                        }
                        webResourceResponseMo98861c = C19070s.m92444j().mo98861c(strTrim2, str2, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), map2, httpURLConnection.getInputStream());
                    } else {
                        String headerField = httpURLConnection.getHeaderField("Location");
                        if (headerField == null) {
                            throw new IOException("Missing Location header in redirect");
                        }
                        if (!headerField.startsWith("tel:")) {
                            URL url2 = new URL(url, headerField);
                            String protocol = url2.getProtocol();
                            if (protocol == null) {
                                int i13 = C21183m1.f102850b;
                                C0195o.m907f("Protocol is null");
                                webResourceResponseMo98861c = m48881Q();
                            } else if (protocol.equals(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP) || protocol.equals(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS)) {
                                StringBuilder sb2 = new StringBuilder(headerField.length() + 15);
                                sb2.append("Redirecting to ");
                                sb2.append(headerField);
                                String string = sb2.toString();
                                int i14 = C21183m1.f102850b;
                                C0195o.m902a(string);
                                httpURLConnection.disconnect();
                                url = url2;
                            } else {
                                StringBuilder sb3 = new StringBuilder(protocol.length() + 20);
                                sb3.append("Unsupported scheme: ");
                                sb3.append(protocol);
                                String string2 = sb3.toString();
                                int i15 = C21183m1.f102850b;
                                C0195o.m907f(string2);
                                webResourceResponseMo98861c = m48881Q();
                            }
                        }
                    }
                    TrafficStats.clearThreadStatsTag();
                    return webResourceResponseMo98861c;
                } catch (Throwable th2) {
                    th = th2;
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: T */
    public final void mo47621T() {
        gn1 gn1Var = this.f47171k;
        if (gn1Var != null) {
            gn1Var.mo47621T();
        }
    }

    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void m48900M(Map map, List list, String str) {
        if (C21183m1.m98904m()) {
            C21183m1.m98902k("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                String str3 = (String) map.get(str2);
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(str3).length());
                sb2.append("  ");
                sb2.append(str2);
                sb2.append(": ");
                sb2.append(str3);
                C21183m1.m98902k(sb2.toString());
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((eb0) it.next()).mo46122a(this.f47161a, map);
        }
    }

    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final /* synthetic */ void m48894J(boolean z10, long j10) {
        this.f47161a.mo50847E0(z10, j10);
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: W */
    public final void mo48911W(r41 r41Var) {
        m48919h("/click");
        m48916e("/click", db0.m48145b(this.f47171k, r41Var));
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: Y */
    public final void mo48912Y(r41 r41Var, qd2 qd2Var, j22 j22Var) {
        m48919h("/open");
        m48916e("/open", new tb0(this.f47183w, this.f47184x, qd2Var, j22Var, r41Var, null, null));
    }

    /* JADX INFO: renamed from: a */
    public final void m48913a(AdOverlayInfoParcel adOverlayInfoParcel) {
        zzc zzcVar;
        gj0 gj0Var = this.f47184x;
        boolean zM49740k = gj0Var != null ? gj0Var.m49740k() : false;
        C19070s.m92440f();
        C20656y.m97256a(this.f47161a.getContext(), adOverlayInfoParcel, !zM49740k, this.f47186z);
        ho0 ho0Var = this.f47185y;
        if (ho0Var != null) {
            String str = adOverlayInfoParcel.zzl;
            if (str == null && (zzcVar = adOverlayInfoParcel.zza) != null) {
                str = zzcVar.zzb;
            }
            ho0Var.mo48298o(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: b */
    public final void mo48914b() {
        synchronized (this.f47164d) {
            this.f47172l = false;
            this.f47177q = true;
            kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.aw0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    sv0 sv0Var = this.f43081a.f47161a;
                    sv0Var.mo54443q0();
                    BinderC20655x binderC20655xMo54404P = sv0Var.mo54404P();
                    if (binderC20655xMo54404P != null) {
                        binderC20655xMo54404P.m97250m();
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m48915c0() {
        boolean z10;
        synchronized (this.f47164d) {
            z10 = this.f47178r;
        }
        return z10;
    }

    /* JADX INFO: renamed from: e */
    public final void m48916e(String str, eb0 eb0Var) {
        synchronized (this.f47164d) {
            try {
                HashMap map = this.f47163c;
                List copyOnWriteArrayList = (List) map.get(str);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList();
                    map.put(str, copyOnWriteArrayList);
                }
                copyOnWriteArrayList.add(eb0Var);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: f */
    public final void mo48917f() {
        this.f47156D--;
        m48887E0();
    }

    /* JADX INFO: renamed from: g */
    public final void m48918g(String str, eb0 eb0Var) {
        synchronized (this.f47164d) {
            try {
                List list = (List) this.f47163c.get(str);
                if (list == null) {
                    return;
                }
                list.remove(eb0Var);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m48919h(String str) {
        synchronized (this.f47164d) {
            try {
                List list = (List) this.f47163c.get(str);
                if (list == null) {
                    return;
                }
                list.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m48920i(String str, InterfaceC18477p interfaceC18477p) {
        synchronized (this.f47164d) {
            try {
                List<eb0> list = (List) this.f47163c.get(str);
                if (list == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (eb0 eb0Var : list) {
                    if (interfaceC18477p.apply(eb0Var)) {
                        arrayList.add(eb0Var);
                    }
                }
                list.removeAll(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m48921j() {
        ho0 ho0Var = this.f47185y;
        if (ho0Var != null) {
            ho0Var.mo48292G0();
            this.f47185y = null;
        }
        m48904O();
        synchronized (this.f47164d) {
            try {
                this.f47163c.clear();
                this.f47165e = null;
                this.f47166f = null;
                this.f47167g = null;
                this.f47168h = null;
                this.f47169i = null;
                this.f47170j = null;
                this.f47172l = false;
                this.f47177q = false;
                this.f47178r = false;
                this.f47179s = false;
                this.f47181u = null;
                this.f47183w = null;
                this.f47182v = null;
                gj0 gj0Var = this.f47184x;
                if (gj0Var != null) {
                    gj0Var.m49738i(true);
                    this.f47184x = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02e1 A[Catch: NoClassDefFoundError -> 0x0022, Exception -> 0x0025, TryCatch #12 {Exception -> 0x0025, NoClassDefFoundError -> 0x0022, blocks: (B:3:0x000e, B:5:0x001b, B:10:0x0028, B:12:0x0038, B:14:0x003f, B:16:0x004d, B:18:0x006c, B:20:0x0085, B:22:0x009c, B:23:0x009f, B:25:0x00a2, B:28:0x00be, B:30:0x00d2, B:33:0x00ed, B:78:0x01cb, B:50:0x017d, B:97:0x02c7, B:100:0x02db, B:102:0x02e1, B:104:0x02ef, B:86:0x0246, B:87:0x0279, B:85:0x0218, B:49:0x0150, B:32:0x00e0, B:88:0x027a, B:90:0x0284, B:92:0x028a, B:94:0x02bd), top: B:112:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:83:0x020d A[Catch: all -> 0x01be, TryCatch #12 {all -> 0x01be, blocks: (B:71:0x01a3, B:73:0x01b5, B:77:0x01c1, B:81:0x01fb, B:83:0x020d, B:84:0x0214), top: B:111:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02c7 A[Catch: NoClassDefFoundError -> 0x0022, Exception -> 0x0025, TryCatch #12 {Exception -> 0x0025, NoClassDefFoundError -> 0x0022, blocks: (B:3:0x000e, B:5:0x001b, B:10:0x0028, B:12:0x0038, B:14:0x003f, B:16:0x004d, B:18:0x006c, B:20:0x0085, B:22:0x009c, B:23:0x009f, B:25:0x00a2, B:28:0x00be, B:30:0x00d2, B:33:0x00ed, B:78:0x01cb, B:50:0x017d, B:97:0x02c7, B:100:0x02db, B:102:0x02e1, B:104:0x02ef, B:86:0x0246, B:87:0x0279, B:85:0x0218, B:49:0x0150, B:32:0x00e0, B:88:0x027a, B:90:0x0284, B:92:0x028a, B:94:0x02bd), top: B:112:0x000e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final WebResourceResponse m48922k(String str, Map map) throws Throwable {
        WebResourceResponse webResourceResponse;
        int i10;
        InputStream inputStreamZzb;
        Long l10;
        final boolean z10;
        final boolean z11;
        final boolean z12;
        StringBuilder sb2;
        try {
            Map map2 = new HashMap();
            sv0 sv0Var = this.f47161a;
            if (sv0Var.mo51491A() != null) {
                map2 = sv0Var.mo51491A().f60786w0;
            }
            String strM57048a = vo0.m57048a(str, sv0Var.getContext(), this.f47157E, map2);
            if (!strM57048a.equals(str)) {
                return m48908S(strM57048a, map);
            }
            Parcelable.Creator<zzbic> creator = zzbic.CREATOR;
            zzbic zzbicVarZza = zzbic.zza(Uri.parse(str));
            if (zzbicVarZza != null) {
                HashMap map3 = new HashMap();
                map3.put("Access-Control-Allow-Origin", "*");
                map3.put("Access-Control-Expose-Headers", "*");
                Uri uri = Uri.parse(str);
                if (uri.getQueryParameterNames().contains("range")) {
                    List listM57268g = w64.m57262a(u54.m56421d('-')).m57268g(uri.getQueryParameter("range"));
                    if (listM57268g.size() == 2) {
                        int i11 = Integer.parseInt((String) listM57268g.get(0));
                        int i12 = Integer.parseInt((String) listM57268g.get(1)) + 1;
                        if (i11 > 0) {
                            zzbicVarZza.zzh = i11;
                        }
                        i10 = i12 - i11;
                    } else {
                        i10 = -1;
                    }
                } else {
                    i10 = -1;
                }
                String str2 = "X-Afma-Gcache-CachedBytes";
                webResourceResponse = null;
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44247z5)).booleanValue()) {
                    zzbicVarZza.zzi = y64.m58145a(sv0Var.mo50855O0());
                    zzbicVarZza.zzj = sv0Var.mo50861g();
                    if (zzbicVarZza.zzg) {
                        l10 = (Long) C19327a0.m93451c().m58502d(b40.f43372B5);
                    } else {
                        l10 = (Long) C19327a0.m93451c().m58502d(b40.f43354A5);
                    }
                    try {
                        long jLongValue = l10.longValue();
                        long jMo89627a = C19070s.m92449o().mo89627a();
                        C19070s.m92434D();
                        Future futureM53688a = C9284nz.m53688a(sv0Var.getContext(), zzbicVarZza);
                        try {
                            C9321oz c9321oz = (C9321oz) futureM53688a.get(jLongValue, TimeUnit.MILLISECONDS);
                            try {
                                try {
                                    map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(c9321oz.m54050c()));
                                    map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(c9321oz.m54051d()));
                                    map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(c9321oz.m54053f()));
                                    map3.put("X-Afma-Gcache-CachedBytes", Long.toString(c9321oz.m54052e()));
                                    inputStreamZzb = c9321oz.m54049b();
                                    if (i10 != -1) {
                                        try {
                                            inputStreamZzb = oc4.m53799b(inputStreamZzb, i10);
                                        } catch (InterruptedException e10) {
                                            e = e10;
                                            z12 = true;
                                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43424E5)).booleanValue()) {
                                                C19070s.m92446l().m57511l(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureM53688a.cancel(true);
                                            Thread.currentThread().interrupt();
                                            final long jMo89627a2 = C19070s.m92449o().mo89627a() - jMo89627a;
                                            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.yv0
                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    this.f60512a.m48891H(z12, jMo89627a2);
                                                }
                                            });
                                            sb2 = new StringBuilder(String.valueOf(jMo89627a2).length() + 24);
                                            sb2.append("Cache connection took ");
                                            sb2.append(jMo89627a2);
                                            sb2.append("ms");
                                        } catch (ExecutionException e11) {
                                            e = e11;
                                            z11 = true;
                                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43424E5)).booleanValue()) {
                                                C19070s.m92446l().m57511l(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureM53688a.cancel(true);
                                            final long jMo89627a3 = C19070s.m92449o().mo89627a() - jMo89627a;
                                            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.xv0
                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    this.f59904a.m48888F(z11, jMo89627a3);
                                                }
                                            });
                                            sb2 = new StringBuilder(String.valueOf(jMo89627a3).length() + 24);
                                            sb2.append("Cache connection took ");
                                            sb2.append(jMo89627a3);
                                            sb2.append("ms");
                                        } catch (TimeoutException e12) {
                                            e = e12;
                                            z11 = true;
                                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43424E5)).booleanValue()) {
                                                C19070s.m92446l().m57511l(e, "AdWebViewClient.interceptRequest.gcache");
                                            }
                                            futureM53688a.cancel(true);
                                            final long jMo89627a4 = C19070s.m92449o().mo89627a() - jMo89627a;
                                            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.xv0
                                                @Override // java.lang.Runnable
                                                public final /* synthetic */ void run() {
                                                    this.f59904a.m48888F(z11, jMo89627a4);
                                                }
                                            });
                                            sb2 = new StringBuilder(String.valueOf(jMo89627a4).length() + 24);
                                            sb2.append("Cache connection took ");
                                            sb2.append(jMo89627a4);
                                            sb2.append("ms");
                                        }
                                    }
                                    final long jMo89627a5 = C19070s.m92449o().mo89627a() - jMo89627a;
                                    final boolean z13 = true;
                                    C21148d2.f102776l.post(new Runnable(z13, jMo89627a5) { // from class: com.google.android.gms.internal.ads.wv0

                                        /* JADX INFO: renamed from: b */
                                        public final /* synthetic */ long f59382b;

                                        {
                                            this.f59382b = jMo89627a5;
                                        }

                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.f59381a.m48935t(true, this.f59382b);
                                        }
                                    });
                                    sb2 = new StringBuilder(String.valueOf(jMo89627a5).length() + 24);
                                    sb2.append("Cache connection took ");
                                    sb2.append(jMo89627a5);
                                    sb2.append("ms");
                                } catch (Throwable th2) {
                                    th = th2;
                                    z10 = 1;
                                    final long jMo89627a6 = C19070s.m92449o().mo89627a() - jMo89627a;
                                    C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zv0
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.f61308a.m48894J(z10, jMo89627a6);
                                        }
                                    });
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(jMo89627a6).length() + 24);
                                    sb3.append("Cache connection took ");
                                    sb3.append(jMo89627a6);
                                    sb3.append("ms");
                                    C21183m1.m98902k(sb3.toString());
                                    throw th;
                                }
                            } catch (InterruptedException e13) {
                                e = e13;
                                inputStreamZzb = null;
                            } catch (ExecutionException e14) {
                                e = e14;
                                inputStreamZzb = null;
                                z11 = true;
                                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43424E5)).booleanValue()) {
                                    C19070s.m92446l().m57511l(e, "AdWebViewClient.interceptRequest.gcache");
                                }
                                futureM53688a.cancel(true);
                                final long jMo89627a7 = C19070s.m92449o().mo89627a() - jMo89627a;
                                C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.xv0
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.f59904a.m48888F(z11, jMo89627a7);
                                    }
                                });
                                sb2 = new StringBuilder(String.valueOf(jMo89627a7).length() + 24);
                                sb2.append("Cache connection took ");
                                sb2.append(jMo89627a7);
                                sb2.append("ms");
                                C21183m1.m98902k(sb2.toString());
                                if (inputStreamZzb != null) {
                                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZzb);
                                }
                                if (C0192l.m880j()) {
                                }
                            } catch (TimeoutException e15) {
                                e = e15;
                                inputStreamZzb = null;
                                z11 = true;
                                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43424E5)).booleanValue()) {
                                    C19070s.m92446l().m57511l(e, "AdWebViewClient.interceptRequest.gcache");
                                }
                                futureM53688a.cancel(true);
                                final long jMo89627a8 = C19070s.m92449o().mo89627a() - jMo89627a;
                                C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.xv0
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.f59904a.m48888F(z11, jMo89627a8);
                                    }
                                });
                                sb2 = new StringBuilder(String.valueOf(jMo89627a8).length() + 24);
                                sb2.append("Cache connection took ");
                                sb2.append(jMo89627a8);
                                sb2.append("ms");
                                C21183m1.m98902k(sb2.toString());
                                if (inputStreamZzb != null) {
                                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZzb);
                                }
                                if (C0192l.m880j()) {
                                }
                            }
                        } catch (InterruptedException e16) {
                            e = e16;
                            inputStreamZzb = null;
                            z12 = false;
                        } catch (ExecutionException e17) {
                            e = e17;
                            inputStreamZzb = null;
                            z11 = false;
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43424E5)).booleanValue()) {
                                C19070s.m92446l().m57511l(e, "AdWebViewClient.interceptRequest.gcache");
                            }
                            futureM53688a.cancel(true);
                            final long jMo89627a9 = C19070s.m92449o().mo89627a() - jMo89627a;
                            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.xv0
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    this.f59904a.m48888F(z11, jMo89627a9);
                                }
                            });
                            sb2 = new StringBuilder(String.valueOf(jMo89627a9).length() + 24);
                            sb2.append("Cache connection took ");
                            sb2.append(jMo89627a9);
                            sb2.append("ms");
                            C21183m1.m98902k(sb2.toString());
                            if (inputStreamZzb != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZzb);
                            }
                            if (C0192l.m880j()) {
                            }
                        } catch (TimeoutException e18) {
                            e = e18;
                            inputStreamZzb = null;
                            z11 = false;
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43424E5)).booleanValue()) {
                                C19070s.m92446l().m57511l(e, "AdWebViewClient.interceptRequest.gcache");
                            }
                            futureM53688a.cancel(true);
                            final long jMo89627a10 = C19070s.m92449o().mo89627a() - jMo89627a;
                            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.xv0
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    this.f59904a.m48888F(z11, jMo89627a10);
                                }
                            });
                            sb2 = new StringBuilder(String.valueOf(jMo89627a10).length() + 24);
                            sb2.append("Cache connection took ");
                            sb2.append(jMo89627a10);
                            sb2.append("ms");
                            C21183m1.m98902k(sb2.toString());
                            if (inputStreamZzb != null) {
                                return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZzb);
                            }
                            if (C0192l.m880j()) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z10 = 0;
                        }
                        C21183m1.m98902k(sb2.toString());
                    } catch (Throwable th4) {
                        th = th4;
                        z10 = str2;
                    }
                } else {
                    zzbhz zzbhzVarM58832c = C19070s.m92448n().m58832c(zzbicVarZza);
                    if (zzbhzVarM58832c == null || !zzbhzVarM58832c.zza()) {
                        inputStreamZzb = null;
                    } else {
                        map3.put("X-Afma-Gcache-HasAdditionalMetadataFromReadV2", Boolean.toString(zzbhzVarM58832c.zzd()));
                        map3.put("X-Afma-Gcache-IsGcacheHit", Boolean.toString(zzbhzVarM58832c.zzg()));
                        map3.put("X-Afma-Gcache-IsDownloaded", Boolean.toString(zzbhzVarM58832c.zze()));
                        map3.put("X-Afma-Gcache-CachedBytes", Long.toString(zzbhzVarM58832c.zzf()));
                        inputStreamZzb = zzbhzVarM58832c.zzb();
                        if (i10 != -1) {
                            inputStreamZzb = oc4.m53799b(inputStreamZzb, i10);
                        }
                    }
                }
                if (inputStreamZzb != null) {
                    return new WebResourceResponse("", "", 200, "OK", map3, inputStreamZzb);
                }
            } else {
                webResourceResponse = null;
            }
            return (C0192l.m880j() || !((Boolean) a60.f42600b.m53280e()).booleanValue()) ? webResourceResponse : m48908S(str, map);
        } catch (Exception e19) {
            e = e19;
            C19070s.m92446l().m57511l(e, "AdWebViewClient.interceptRequest");
            return m48881Q();
        } catch (NoClassDefFoundError e20) {
            e = e20;
            C19070s.m92446l().m57511l(e, "AdWebViewClient.interceptRequest");
            return m48881Q();
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m48923k0() {
        boolean z10;
        synchronized (this.f47164d) {
            z10 = this.f47179s;
        }
        return z10;
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: l */
    public final void mo48924l() {
        synchronized (this.f47164d) {
        }
        this.f47156D++;
        m48887E0();
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: l1 */
    public final void mo48925l1(z43 z43Var) {
        sv0 sv0Var = this.f47161a;
        if (C19070s.m92438d().m56283b(sv0Var.getContext())) {
            m48919h("/logScionEvent");
            new HashMap();
            m48916e("/logScionEvent", new kb0(sv0Var.getContext(), z43Var.f60786w0));
        }
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: m */
    public final void mo48926m(kd1 kd1Var) {
        this.f47153A = kd1Var;
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: m1 */
    public final void mo48927m1(r41 r41Var, qd2 qd2Var, nd3 nd3Var) {
        m48919h("/click");
        if (qd2Var == null || nd3Var == null) {
            m48916e("/click", db0.m48145b(this.f47171k, r41Var));
        } else {
            m48916e("/click", e63.m48569a(qd2Var, nd3Var, r41Var, this.f47171k));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m48928n(boolean z10) {
        this.f47172l = false;
    }

    /* JADX INFO: renamed from: o */
    public final void m48929o(boolean z10) {
        this.f47157E = z10;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        C21183m1.m98902k("Loading resource: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            mo48889G(uri);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        synchronized (this.f47164d) {
            try {
                sv0 sv0Var = this.f47161a;
                if (sv0Var.mo54439o0()) {
                    C21183m1.m98902k("Blank page loaded, 1...");
                    sv0Var.mo54403F0();
                    return;
                }
                this.f47154B = true;
                sx0 sx0Var = this.f47168h;
                if (sx0Var != null) {
                    sx0Var.mo50464k();
                    this.f47168h = null;
                }
                m48887E0();
                sv0 sv0Var2 = this.f47161a;
                if (sv0Var2.mo54404P() != null) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43602Od)).booleanValue()) {
                        sv0Var2.mo54404P().m97249k6(str);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        this.f47173m = true;
        this.f47174n = i10;
        this.f47175o = str;
        this.f47176p = str2;
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: p */
    public final void mo48930p(boolean z10) {
        synchronized (this.f47164d) {
            this.f47179s = true;
        }
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m48931q(View view, ho0 ho0Var, int i10) {
        m48902N(view, ho0Var, i10 - 1);
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: r */
    public final kd1 mo48932r() {
        return this.f47153A;
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: r1 */
    public final void mo48933r1(C19053b c19053b) {
        this.f47183w = c19053b;
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: s */
    public final void mo48934s(boolean z10) {
        synchronized (this.f47164d) {
            this.f47180t = z10;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return m48922k(str, Collections.EMPTY_MAP);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case PoiResult.Contents.GUILD_BUTTON_FIELD_NUMBER /* 85 */:
            case PoiResult.Contents.BOUND_FIELD_NUMBER /* 86 */:
            case 87:
            case PoiResult.Contents.GROUP_TYPE_FIELD_NUMBER /* 88 */:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C21183m1.m98902k("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri uriM49854d = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uriM49854d.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriM49854d.getHost())) {
            mo48889G(uriM49854d);
        } else {
            if (this.f47172l && webView == this.f47161a.mo54453x()) {
                String scheme = uriM49854d.getScheme();
                if (SpeechSynthesizer.REQUEST_PROTOCOL_HTTP.equalsIgnoreCase(scheme) || SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equalsIgnoreCase(scheme)) {
                    InterfaceC19326a interfaceC19326a = this.f47165e;
                    if (interfaceC19326a != null) {
                        interfaceC19326a.mo45060B();
                        ho0 ho0Var = this.f47185y;
                        if (ho0Var != null) {
                            ho0Var.mo48298o(str);
                        }
                        this.f47165e = null;
                    }
                    gn1 gn1Var = this.f47171k;
                    if (gn1Var != null) {
                        gn1Var.mo47612E();
                        this.f47171k = null;
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            }
            sv0 sv0Var = this.f47161a;
            if (sv0Var.mo54453x().willNotDraw()) {
                C0195o.m907f("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
            } else {
                try {
                    C9017gs c9017gsMo54039i0 = sv0Var.mo54039i0();
                    x53 x53VarMo54416a0 = sv0Var.mo54416a0();
                    if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43670Sd)).booleanValue() || x53VarMo54416a0 == null) {
                        if (c9017gsMo54039i0 != null && c9017gsMo54039i0.m49851a(uriM49854d)) {
                            uriM49854d = c9017gsMo54039i0.m49854d(uriM49854d, sv0Var.getContext(), (View) sv0Var, sv0Var.mo50473I0());
                        }
                    } else if (c9017gsMo54039i0 != null && c9017gsMo54039i0.m49851a(uriM49854d)) {
                        uriM49854d = x53VarMo54416a0.m57726a(uriM49854d, sv0Var.getContext(), (View) sv0Var, sv0Var.mo50473I0());
                    }
                } catch (C9054hs unused) {
                    C0195o.m907f("Unable to append parameter to URL: ".concat(String.valueOf(str)));
                }
                C19053b c19053b = this.f47183w;
                if (c19053b == null || c19053b.m92397b()) {
                    zzc zzcVar = new zzc("android.intent.action.VIEW", uriM49854d.toString(), null, null, null, null, null, null);
                    sv0 sv0Var2 = this.f47161a;
                    m48890G0(zzcVar, true, false, sv0Var2 != null ? sv0Var2.mo50855O0() : "");
                } else {
                    c19053b.m92398c(str);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ void m48935t(boolean z10, long j10) {
        m48894J(true, j10);
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: u */
    public final void mo48936u(boolean z10) {
        synchronized (this.f47164d) {
            this.f47178r = true;
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m48937v0() {
        boolean z10;
        synchronized (this.f47164d) {
            z10 = this.f47180t;
        }
        return z10;
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: w */
    public final void mo48938w(ho0 ho0Var) {
        this.f47185y = ho0Var;
    }

    @Override // com.google.android.gms.internal.ads.tx0
    /* JADX INFO: renamed from: z */
    public final void mo48939z(int i10, int i11) {
        gj0 gj0Var = this.f47184x;
        if (gj0Var != null) {
            gj0Var.m49741l(i10, i11);
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final ViewTreeObserver.OnGlobalLayoutListener m48940z0() {
        synchronized (this.f47164d) {
        }
        return null;
    }
}
