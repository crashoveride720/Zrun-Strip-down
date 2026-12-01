package com.google.android.gms.internal.ads;

import ae.AbstractC0203w;
import ae.C0195o;
import ae.C0201u;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.ccg.C11902a;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p382i1.C14452r;
import p501o.C16618c;
import p657ud.C19053b;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p680vd.C19327a0;
import p680vd.C19466x;
import p680vd.InterfaceC19326a;
import p756yd.InterfaceC20623b;
import p781zd.C21148d2;
import p781zd.C21183m1;
import p781zd.C21195q0;
import p781zd.InterfaceC21192p0;

/* JADX INFO: loaded from: classes4.dex */
public final class tb0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final C19053b f56920a;

    /* JADX INFO: renamed from: b */
    public final j22 f56921b;

    /* JADX INFO: renamed from: d */
    public final gj0 f56923d;

    /* JADX INFO: renamed from: e */
    public final qd2 f56924e;

    /* JADX INFO: renamed from: f */
    public final r41 f56925f;

    /* JADX INFO: renamed from: g */
    public final rd1 f56926g;

    /* JADX INFO: renamed from: h */
    public final gd1 f56927h;

    /* JADX INFO: renamed from: c */
    public C0201u f56922c = null;

    /* JADX INFO: renamed from: i */
    public InterfaceC20623b f56928i = null;

    /* JADX INFO: renamed from: j */
    public final tf4 f56929j = kq0.f51524h;

    public tb0(C19053b c19053b, gj0 gj0Var, qd2 qd2Var, j22 j22Var, r41 r41Var, rd1 rd1Var, gd1 gd1Var) {
        this.f56920a = c19053b;
        this.f56923d = gj0Var;
        this.f56924e = qd2Var;
        this.f56921b = j22Var;
        this.f56925f = r41Var;
        this.f56926g = rd1Var;
        this.f56927h = gd1Var;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m56067b(Map map) {
        return "1".equals(map.get("custom_close"));
    }

    /* JADX INFO: renamed from: c */
    public static int m56068c(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        return C11807bt.f67028aL.equalsIgnoreCase(str) ? 14 : -1;
    }

    /* JADX INFO: renamed from: d */
    public static Uri m56069d(Context context, C9017gs c9017gs, Uri uri, View view, Activity activity, x53 x53Var) {
        if (c9017gs != null) {
            try {
                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43670Sd)).booleanValue() || x53Var == null) {
                    if (c9017gs.m49855e(uri)) {
                        return c9017gs.m49854d(uri, context, view, activity);
                    }
                } else if (c9017gs.m49855e(uri)) {
                    return x53Var.m57726a(uri, context, view, activity);
                }
            } catch (C9054hs unused) {
            } catch (Exception e10) {
                C19070s.m92446l().m57511l(e10, "OpenGmsgHandler.maybeAddClickSignalsToUri");
            }
        }
        return uri;
    }

    /* JADX INFO: renamed from: e */
    public static Uri m56070e(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") == null) {
                return uri;
            }
            return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
        } catch (UnsupportedOperationException e10) {
            String strValueOf = String.valueOf(uri.toString());
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error adding click uptime parameter to url: ".concat(strValueOf), e10);
            return uri;
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m56071m(boolean z10) {
        gj0 gj0Var = this.f56923d;
        if (gj0Var != null) {
            gj0Var.m49738i(z10);
        }
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        r41 r41Var;
        InterfaceC19326a interfaceC19326a = (InterfaceC19326a) obj;
        String str = (String) map.get(C11807bt.f67030aN);
        Map map2 = new HashMap();
        sv0 sv0Var = (sv0) interfaceC19326a;
        if (sv0Var.mo51491A() != null) {
            map2 = sv0Var.mo51491A().f60786w0;
        }
        String strM57048a = vo0.m57048a(str, sv0Var.getContext(), true, map2);
        String str2 = (String) map.get(C11807bt.f67018aB);
        if (str2 == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Action missing from an open GMSG.");
            return;
        }
        C19053b c19053b = this.f56920a;
        if (c19053b == null || c19053b.m92397b()) {
            jf4.m51336s((((Boolean) C19327a0.m93451c().m58502d(b40.f43617Pb)).booleanValue() && (r41Var = this.f56925f) != null && r41.m54950c(strM57048a)) ? r41Var.m54952b(strM57048a, C19466x.m93629h()) : jf4.m51318a(strM57048a), new ob0(this, map, interfaceC19326a, str2), this.f56929j);
        } else {
            c19053b.m92398c(strM57048a);
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m56073g(String str, String str2, Bundle bundle) {
        j22 j22Var = this.f56921b;
        if (j22Var == null) {
            return;
        }
        String strEncodeToString = bundle != null ? Base64.encodeToString(C19466x.m93622a().m873w(bundle, new JSONObject()).toString().getBytes(), 1) : null;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43671Se)).booleanValue()) {
            i22 i22VarM51083a = j22Var.m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, str);
            if (str2 != null) {
                i22VarM51083a.m50570c("gqi", str2);
            }
            if (strEncodeToString != null) {
                i22VarM51083a.m50570c("hsoe", strEncodeToString);
            }
            i22VarM51083a.m50573f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x035f  */
    /* JADX WARN: Code duplicated, block: B:197:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:198:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:211:0x050e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0514  */
    /* JADX WARN: Code duplicated, block: B:214:0x0539  */
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final void m56072f(String str, InterfaceC19326a interfaceC19326a, Map map, String str2) throws URISyntaxException {
        String str3;
        boolean zM58515b;
        Intent uri;
        int i10;
        HashMap map2;
        boolean z10;
        String string;
        boolean z11;
        Bundle bundleM98962l;
        rd1 rd1Var;
        Map map3 = map;
        sv0 sv0Var = (sv0) interfaceC19326a;
        z43 z43VarMo51491A = sv0Var.mo51491A();
        c53 c53VarMo47972f0 = sv0Var.mo47972f0();
        boolean zM48062a = false;
        if (z43VarMo51491A == null || c53VarMo47972f0 == null) {
            str3 = "";
            zM58515b = false;
        } else {
            str3 = c53VarMo47972f0.f45117b;
            zM58515b = z43VarMo51491A.m58515b();
        }
        boolean z12 = (((Boolean) C19327a0.m93451c().m58502d(b40.f44236yc)).booleanValue() && map3.containsKey("sc") && ((String) map3.get("sc")).equals("0")) ? false : true;
        boolean z13 = ((Boolean) C19327a0.m93451c().m58502d(b40.f43467Ge)).booleanValue() && map3.containsKey("ig_cl") && ((String) map3.get("ig_cl")).equals(SpeechSynthesizer.PARAM_OPEN_UPLOG);
        if ("expand".equalsIgnoreCase(str2)) {
            if (sv0Var.mo54437m0()) {
                int i11 = C21183m1.f102850b;
                C0195o.m907f("Cannot expand WebView that is already expanded.");
                return;
            } else {
                m56071m(false);
                ((lx0) interfaceC19326a).mo52526O(m56067b(map3), m56068c(map3), z12);
                return;
            }
        }
        if ("webapp".equalsIgnoreCase(str2)) {
            m56071m(false);
            boolean z14 = ((Boolean) C19327a0.m93451c().m58502d(b40.f43602Od)).booleanValue() && Objects.equals(map3.get("is_allowed_for_lock_screen"), "1");
            if (str != null) {
                ((lx0) interfaceC19326a).mo52527Q(m56067b(map3), m56068c(map3), str, z12, z14);
                return;
            } else {
                ((lx0) interfaceC19326a).mo52523F(m56067b(map3), m56068c(map3), (String) map3.get("html"), (String) map3.get("baseurl"), z12);
                return;
            }
        }
        if ("chrome_custom_tab".equalsIgnoreCase(str2)) {
            Context context = sv0Var.getContext();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43730W5)).booleanValue()) {
                C21183m1.m98902k("User opt out chrome custom tab.");
                m56074h(10);
            } else {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43611P5)).booleanValue()) {
                    String strM83276c = C16618c.m83276c(context, null);
                    if (strM83276c != null && !context.getPackageName().equals(strM83276c)) {
                        zM48062a = true;
                    }
                } else {
                    zM48062a = d50.m48062a(context);
                }
                if (zM48062a) {
                    m56071m(true);
                    if (TextUtils.isEmpty(str)) {
                        int i12 = C21183m1.f102850b;
                        C0195o.m907f("Cannot open browser with null or empty url");
                        m56074h(7);
                        return;
                    }
                    Uri uriM56070e = m56070e(m56069d(sv0Var.getContext(), sv0Var.mo54039i0(), Uri.parse(str), sv0Var.mo54455y(), sv0Var.mo50473I0(), sv0Var.mo54416a0()));
                    if (zM58515b && this.f56924e != null && m56076j(interfaceC19326a, sv0Var.getContext(), uriM56070e.toString(), str3)) {
                        return;
                    }
                    this.f56928i = new pb0(this);
                    lx0 lx0Var = (lx0) interfaceC19326a;
                    String string2 = uriM56070e.toString();
                    InterfaceC20623b interfaceC20623b = this.f56928i;
                    Bundle bundle = new Bundle();
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43713V5)).booleanValue()) {
                        if (map3.containsKey("cct_init_h")) {
                            try {
                                bundle.putInt(C11807bt.f67029aM, Integer.parseInt((String) map3.get("cct_init_h")));
                            } catch (NumberFormatException e10) {
                                C21183m1.m98903l("Invalid cct initial height parameter.", e10);
                                C19070s.m92446l().m57511l(e10, "OpenGmsgHandler.getChromeCustomTabConfigBundle");
                            }
                        }
                        if (map3.containsKey("cct_bp")) {
                            try {
                                bundle.putInt("cbp", Integer.parseInt((String) map3.get("cct_bp")));
                            } catch (NumberFormatException e11) {
                                C21183m1.m98903l("Invalid cct close button position parameter.", e11);
                                C19070s.m92446l().m57511l(e11, "OpenGmsgHandler.getChromeCustomTabConfigBundle");
                            }
                        }
                    }
                    lx0Var.mo52524M(new zzc(null, string2, null, null, null, null, null, null, BinderC19072b.m92462n1(interfaceC20623b).asBinder(), true, bundle), z12, z13, str3);
                    return;
                }
                m56074h(4);
            }
            map3.put("use_first_package", SpeechSynthesizer.PARAM_OPEN_UPLOG);
            map3.put("use_running_process", SpeechSynthesizer.PARAM_OPEN_UPLOG);
            m56078l(interfaceC19326a, map3, zM58515b, str3, z12, z13);
            return;
        }
        InterfaceC19326a interfaceC19326a2 = interfaceC19326a;
        if ("app".equalsIgnoreCase(str2) && SpeechSynthesizer.PARAM_OPEN_UPLOG.equalsIgnoreCase((String) map3.get("system_browser"))) {
            m56078l(interfaceC19326a2, map3, zM58515b, str3, z12, z13);
            return;
        }
        boolean z15 = z13;
        boolean z16 = zM58515b;
        String str4 = str3;
        if ("open_app".equalsIgnoreCase(str2)) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43564M9)).booleanValue()) {
                m56071m(true);
                String str5 = (String) map3.get("p");
                if (str5 == null) {
                    int i13 = C21183m1.f102850b;
                    C0195o.m907f("Package name missing from open app action.");
                    return;
                }
                if (z16 && this.f56924e != null && m56076j(interfaceC19326a2, sv0Var.getContext(), str5, str4)) {
                    return;
                }
                PackageManager packageManager = sv0Var.getContext().getPackageManager();
                if (packageManager == null) {
                    int i14 = C21183m1.f102850b;
                    C0195o.m907f("Cannot get package manager from open app action.");
                    return;
                } else {
                    Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str5);
                    if (launchIntentForPackage != null) {
                        ((lx0) interfaceC19326a2).mo52524M(new zzc(launchIntentForPackage, this.f56928i), z12, z15, str4);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        m56071m(true);
        String str6 = (String) map3.get("intent_url");
        if (TextUtils.isEmpty(str6)) {
            uri = null;
        } else {
            try {
                uri = Intent.parseUri(str6, 0);
            } catch (URISyntaxException e12) {
                String strValueOf = String.valueOf(str6);
                int i15 = C21183m1.f102850b;
                C0195o.m905d("Error parsing the url: ".concat(strValueOf), e12);
                uri = null;
            }
        }
        if (uri == null || uri.getData() == null) {
            i10 = 4;
        } else {
            Uri data = uri.getData();
            if (Uri.EMPTY.equals(data)) {
                i10 = 4;
            } else {
                Uri uriM56070e2 = m56070e(m56069d(sv0Var.getContext(), sv0Var.mo54039i0(), data, sv0Var.mo54455y(), sv0Var.mo50473I0(), sv0Var.mo54416a0()));
                if (TextUtils.isEmpty(uri.getType())) {
                    i10 = 4;
                } else {
                    i10 = 4;
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43581N9)).booleanValue()) {
                        uri.setDataAndType(uriM56070e2, uri.getType());
                    }
                }
                uri.setData(uriM56070e2);
            }
        }
        boolean z17 = ((Boolean) C19327a0.m93451c().m58502d(b40.f43947ia)).booleanValue() && "intent_async".equalsIgnoreCase(str2) && map3.containsKey("event_id");
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43552Le)).booleanValue() && (rd1Var = this.f56926g) != null) {
            rd1Var.m55097a();
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43603Oe)).booleanValue() && this.f56927h != null && map3.get("hf") != null && ((String) map3.get("hf")).equals(SpeechSynthesizer.REQUEST_HTTP_DNS_ON) && map3.get("hstp") != null) {
            try {
                String str7 = (String) map3.get("hstp");
                String str8 = (String) map3.get("hsr");
                String str9 = (String) map3.get("hseqp");
                boolean zEquals = ((String) map3.getOrDefault("hsat", SpeechSynthesizer.PARAM_CLOSE_UPLOG)).equals(SpeechSynthesizer.PARAM_OPEN_UPLOG);
                if (str8 != null && str9 != null) {
                    if (TextUtils.isEmpty(str9)) {
                        bundleM98962l = null;
                    } else {
                        try {
                            bundleM98962l = C21195q0.m98962l(new JSONObject(str9));
                        } catch (JSONException e13) {
                            int i16 = C21183m1.f102850b;
                            if (C0195o.m911j(i10)) {
                                Log.i("Ads", "Failed to parse extra query params", e13);
                            }
                            C19070s.m92446l().m57511l(e13, "OpenGmsgHandler.parseHsdpExtraQueryParams");
                            bundleM98962l = null;
                        }
                    }
                    this.f56927h.m49692c(((sv0) interfaceC19326a2).getContext(), str7, str8, bundleM98962l, zEquals, new qb0(this, str4));
                    if (z12) {
                        try {
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43620Pe)).booleanValue()) {
                                ((gn1) interfaceC19326a2).mo47612E();
                            }
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43637Qe)).booleanValue()) {
                                interfaceC19326a2.mo45060B();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            z11 = true;
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43688Te)).booleanValue()) {
                                al0.m46325e(sv0Var.getContext()).mo46331b(th, "HsdpServiceUnsampled.invokeOpen");
                            } else {
                                al0.m46323c(sv0Var.getContext()).mo46331b(th, "HsdpService.invokeOpen");
                            }
                            z12 = z11;
                            map2 = new HashMap();
                            if (z17) {
                                rb0 rb0Var = new rb0(this, z12, interfaceC19326a2, map2, map3);
                                interfaceC19326a2 = interfaceC19326a2;
                                map3 = map3;
                                this.f56928i = rb0Var;
                                z10 = false;
                            } else {
                                z10 = z12;
                            }
                            if (uri != null) {
                                if (z16) {
                                }
                                ((lx0) interfaceC19326a2).mo52524M(new zzc(uri, this.f56928i), z10, z15, str4);
                                return;
                            }
                            if (TextUtils.isEmpty(str)) {
                                string = str;
                            } else {
                                string = m56070e(m56069d(sv0Var.getContext(), sv0Var.mo54039i0(), Uri.parse(str), sv0Var.mo54455y(), sv0Var.mo50473I0(), sv0Var.mo54416a0())).toString();
                            }
                            if (z16) {
                            }
                            ((lx0) interfaceC19326a2).mo52524M(new zzc((String) map3.get(C11807bt.f67025aI), string, (String) map3.get("m"), (String) map3.get("p"), (String) map3.get(C11807bt.f67028aL), (String) map3.get("f"), (String) map3.get("e"), this.f56928i), z10, z15, str4);
                        }
                    }
                    return;
                }
                C21183m1.m98902k("HSDP service parameters missing.");
            } catch (Throwable th3) {
                th = th3;
                z11 = z12;
            }
        }
        map2 = new HashMap();
        if (z17) {
            rb0 rb0Var2 = new rb0(this, z12, interfaceC19326a2, map2, map3);
            interfaceC19326a2 = interfaceC19326a2;
            map3 = map3;
            this.f56928i = rb0Var2;
            z10 = false;
        } else {
            z10 = z12;
        }
        if (uri != null) {
            if (z16 || this.f56924e == null || !m56076j(interfaceC19326a2, sv0Var.getContext(), uri.getData().toString(), str4)) {
                ((lx0) interfaceC19326a2).mo52524M(new zzc(uri, this.f56928i), z10, z15, str4);
                return;
            } else {
                if (z17) {
                    map2.put((String) map3.get("event_id"), Boolean.TRUE);
                    ((sd0) interfaceC19326a2).mo54430i("openIntentAsync", map2);
                    return;
                }
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            string = m56070e(m56069d(sv0Var.getContext(), sv0Var.mo54039i0(), Uri.parse(str), sv0Var.mo54455y(), sv0Var.mo50473I0(), sv0Var.mo54416a0())).toString();
        } else {
            string = str;
        }
        if (z16 || this.f56924e == null || !m56076j(interfaceC19326a2, sv0Var.getContext(), string, str4)) {
            ((lx0) interfaceC19326a2).mo52524M(new zzc((String) map3.get(C11807bt.f67025aI), string, (String) map3.get("m"), (String) map3.get("p"), (String) map3.get(C11807bt.f67028aL), (String) map3.get("f"), (String) map3.get("e"), this.f56928i), z10, z15, str4);
        } else if (z17) {
            map2.put((String) map3.get("event_id"), Boolean.TRUE);
            ((sd0) interfaceC19326a2).mo54430i("openIntentAsync", map2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x006e, code lost:
    
        if (((java.lang.Boolean) p680vd.C19327a0.m93451c().m58502d(com.google.android.gms.internal.ads.b40.f43839ca)).booleanValue() != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d8, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT < 33 ? ((java.lang.Boolean) p680vd.C19327a0.m93451c().m58502d(com.google.android.gms.internal.ads.b40.f43751X9)).booleanValue() : ((java.lang.Boolean) p680vd.C19327a0.m93451c().m58502d(com.google.android.gms.internal.ads.b40.f43734W9)).booleanValue()) != false) goto L54;
     */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m56076j(InterfaceC19326a interfaceC19326a, Context context, String str, String str2) {
        jk0 jk0Var;
        AbstractC0203w abstractC0203w;
        j22 j22Var = this.f56921b;
        if (j22Var != null) {
            ce2.m47740c6(context, j22Var, this.f56924e, str2, "offline_open");
        }
        if (C19070s.m92446l().m57523x(context)) {
            if (this.f56922c == null) {
                this.f56922c = new C0201u(context.getApplicationContext(), null);
            }
            this.f56924e.m54669e(this.f56922c, str2);
            return false;
        }
        sv0 sv0Var = (sv0) interfaceC19326a;
        z43 z43VarMo51491A = sv0Var.mo51491A();
        boolean z10 = (z43VarMo51491A == null || (abstractC0203w = z43VarMo51491A.f60790y0) == null || abstractC0203w.mo897c()) ? false : true;
        boolean z11 = (z43VarMo51491A == null || (jk0Var = z43VarMo51491A.f60748d0) == null || !jk0Var.f50859a || jk0Var.f50860b == null || !jk0Var.f50861c) ? false : true;
        if (!z10) {
            if (z11) {
            }
            C19070s.m92441g();
            InterfaceC21192p0 interfaceC21192p0M98816c = C21148d2.m98816c(context);
            C19070s.m92441g();
            boolean zM75547a = C14452r.m75546b(context).m75547a();
            boolean zMo98875f = C19070s.m92444j().mo98875f(context, "offline_notification_channel");
            boolean z12 = sv0Var.mo53638b().m50097g() && sv0Var.mo50473I0() == null;
            if (!zM75547a) {
                C19070s.m92441g();
                if (!C14452r.m75546b(context).m75547a()) {
                }
                m56077k(context, str2, "notifications_disabled");
                return false;
            }
            if (zMo98875f) {
                m56077k(context, str2, "notification_channel_disabled");
                return false;
            }
            if (interfaceC21192p0M98816c == null) {
                m56077k(context, str2, "work_manager_unavailable");
                return false;
            }
            if (z12) {
                m56077k(context, str2, "ad_no_activity");
                return false;
            }
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43700U9)).booleanValue()) {
                m56077k(context, str2, "notification_flow_disabled");
                return false;
            }
            if (sv0Var.mo54404P() == null || sv0Var.mo50473I0() == null) {
                ((lx0) interfaceC19326a).mo52525N(str2, str, 14);
            } else {
                de2 de2VarM48696e = ee2.m48696e();
                de2VarM48696e.mo48191a(sv0Var.mo50473I0());
                de2VarM48696e.mo48192b(null);
                de2VarM48696e.mo48193c(str2);
                de2VarM48696e.mo48194d(str);
                try {
                    sv0Var.mo54404P().m97242d6(de2VarM48696e.mo48195e());
                } catch (Exception e10) {
                    m56077k(context, str2, e10.getMessage());
                    return false;
                }
            }
            interfaceC19326a.mo45060B();
            return true;
        }
        j22 j22Var2 = this.f56921b;
        if (j22Var2 != null) {
            ce2.m47740c6(context, j22Var2, this.f56924e, str2, "onfs");
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final void m56077k(Context context, String str, String str2) {
        qd2 qd2Var = this.f56924e;
        qd2Var.m54670g(str);
        j22 j22Var = this.f56921b;
        if (j22Var != null) {
            ce2.m47741d6(context, j22Var, qd2Var, str, "dialog_not_shown", p94.m54187b("dialog_not_shown_reason", str2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0152  */
    /* JADX WARN: Code duplicated, block: B:9:0x0089  */
    /* JADX INFO: renamed from: l */
    public final void m56078l(InterfaceC19326a interfaceC19326a, Map map, boolean z10, String str, boolean z11, boolean z12) {
        boolean z13;
        Uri uriBuild;
        sv0 sv0Var;
        Intent intentM55608d;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo resolveInfoM55606b;
        m56071m(true);
        sv0 sv0Var2 = (sv0) interfaceC19326a;
        Context context = sv0Var2.getContext();
        C9017gs c9017gsMo54039i0 = sv0Var2.mo54039i0();
        View viewMo54455y = sv0Var2.mo54455y();
        x53 x53VarMo54416a0 = sv0Var2.mo54416a0();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str2 = (String) map.get(C11807bt.f67030aN);
        if (TextUtils.isEmpty(str2)) {
            sv0Var = sv0Var2;
            intentM55608d = null;
        } else {
            Uri uriM56070e = m56070e(m56069d(context, c9017gsMo54039i0, Uri.parse(str2), viewMo54455y, null, x53VarMo54416a0));
            boolean z14 = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean z15 = Boolean.parseBoolean((String) map.get("use_running_process"));
            if (Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                z13 = true;
            } else if (((Boolean) C19327a0.m93451c().m58502d(b40.f43543L5)).booleanValue()) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (SpeechSynthesizer.REQUEST_PROTOCOL_HTTP.equalsIgnoreCase(uriM56070e.getScheme())) {
                uriBuild = uriM56070e.buildUpon().scheme(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS).build();
            } else {
                uriBuild = SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equalsIgnoreCase(uriM56070e.getScheme()) ? uriM56070e.buildUpon().scheme(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP).build() : null;
            }
            ArrayList arrayList = new ArrayList();
            Intent intentM55605a = sb0.m55605a(uriM56070e, context, c9017gsMo54039i0, viewMo54455y, x53VarMo54416a0);
            Intent intentM55605a2 = sb0.m55605a(uriBuild, context, c9017gsMo54039i0, viewMo54455y, x53VarMo54416a0);
            if (z13) {
                C19070s.m92441g();
                C21148d2.m98815b0(context, intentM55605a);
                C19070s.m92441g();
                C21148d2.m98815b0(context, intentM55605a2);
            }
            ResolveInfo resolveInfoM55607c = sb0.m55607c(intentM55605a, arrayList, context, c9017gsMo54039i0, viewMo54455y, x53VarMo54416a0);
            if (resolveInfoM55607c != null) {
                intentM55608d = sb0.m55608d(intentM55605a, resolveInfoM55607c, context, c9017gsMo54039i0, viewMo54455y, x53VarMo54416a0);
            } else {
                if (intentM55605a2 != null && (resolveInfoM55606b = sb0.m55606b(intentM55605a2, context, c9017gsMo54039i0, viewMo54455y, x53VarMo54416a0)) != null) {
                    intentM55608d = sb0.m55608d(intentM55605a, resolveInfoM55606b, context, c9017gsMo54039i0, viewMo54455y, x53VarMo54416a0);
                    if (sb0.m55606b(intentM55608d, context, c9017gsMo54039i0, viewMo54455y, x53VarMo54416a0) == null) {
                    }
                }
                if (arrayList.isEmpty()) {
                    sv0Var = sv0Var2;
                } else if (!z15 || activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                    sv0Var = sv0Var2;
                    if (z14) {
                        intentM55608d = sb0.m55608d(intentM55605a, (ResolveInfo) arrayList.get(0), context, c9017gsMo54039i0, viewMo54455y, x53VarMo54416a0);
                    }
                } else {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size) {
                            ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i10);
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                int i11 = i10 + 1;
                                if (it.hasNext()) {
                                    sv0Var = sv0Var2;
                                    if (it.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                                        intentM55608d = sb0.m55608d(intentM55605a, resolveInfo, context, c9017gsMo54039i0, viewMo54455y, x53VarMo54416a0);
                                    } else {
                                        sv0Var2 = sv0Var;
                                    }
                                } else {
                                    i10 = i11;
                                }
                            }
                        } else {
                            sv0Var = sv0Var2;
                            if (z14) {
                                intentM55608d = sb0.m55608d(intentM55605a, (ResolveInfo) arrayList.get(0), context, c9017gsMo54039i0, viewMo54455y, x53VarMo54416a0);
                            }
                        }
                    }
                }
                intentM55608d = intentM55605a;
            }
            sv0Var = sv0Var2;
        }
        if (!z10 || this.f56924e == null || intentM55608d == null || !m56076j(interfaceC19326a, sv0Var.getContext(), intentM55608d.getData().toString(), str)) {
            try {
                ((lx0) interfaceC19326a).mo52524M(new zzc(intentM55608d, this.f56928i), z11, z12, str);
            } catch (ActivityNotFoundException e10) {
                String message = e10.getMessage();
                int i12 = C21183m1.f102850b;
                C0195o.m907f(message);
            }
        }
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void m56074h(int i10) {
        j22 j22Var;
        String str;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43594O5)).booleanValue() || (j22Var = this.f56921b) == null) {
            return;
        }
        i22 i22VarM51083a = j22Var.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, "cct_action");
        switch (i10) {
            case 2:
                str = "CONTEXT_NOT_AN_ACTIVITY";
                break;
            case 3:
                str = "CONTEXT_NULL";
                break;
            case 4:
                str = "CCT_NOT_SUPPORTED";
                break;
            case 5:
                str = "CCT_READY_TO_OPEN";
                break;
            case 6:
                str = "ACTIVITY_NOT_FOUND";
                break;
            case 7:
                str = "EMPTY_URL";
                break;
            case 8:
                str = "UNKNOWN";
                break;
            case 9:
                str = "WRONG_EXP_SETUP";
                break;
            default:
                str = "OPT_OUT";
                break;
        }
        i22VarM51083a.m50570c("cct_open_status", str);
        i22VarM51083a.m50571d();
    }
}
