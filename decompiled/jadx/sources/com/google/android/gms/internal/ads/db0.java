package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.analytics.pro.C11807bt;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21183m1;
import p781zd.C21207u0;

/* JADX INFO: loaded from: classes4.dex */
public final class db0 {

    /* JADX INFO: renamed from: a */
    public static final eb0 f45804a = new eb0() { // from class: com.google.android.gms.internal.ads.cb0
        @Override // com.google.android.gms.internal.ads.eb0
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo46122a(Object obj, Map map) {
            hx0 hx0Var = (hx0) obj;
            eb0 eb0Var = db0.f45804a;
            String str = (String) map.get("urls");
            if (TextUtils.isEmpty(str)) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("URLs missing in canOpenURLs GMSG.");
                return;
            }
            String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
            HashMap map2 = new HashMap();
            PackageManager packageManager = hx0Var.getContext().getPackageManager();
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split(";", 2);
                boolean z10 = true;
                if (packageManager.resolveActivity(new Intent(strArrSplit2.length > 1 ? strArrSplit2[1].trim() : "android.intent.action.VIEW", Uri.parse(strArrSplit2[0].trim())), 65536) == null) {
                    z10 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z10);
                map2.put(str2, boolValueOf);
                StringBuilder sb2 = new StringBuilder(str2.length() + 14 + boolValueOf.toString().length());
                sb2.append("/canOpenURLs;");
                sb2.append(str2);
                sb2.append(";");
                sb2.append(boolValueOf);
                C21183m1.m98902k(sb2.toString());
            }
            ((sd0) hx0Var).mo54430i("openableURLs", map2);
        }
    };

    /* JADX INFO: renamed from: b */
    public static final eb0 f45805b = new eb0() { // from class: com.google.android.gms.internal.ads.ta0
        @Override // com.google.android.gms.internal.ads.eb0
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo46122a(Object obj, Map map) {
            hx0 hx0Var = (hx0) obj;
            eb0 eb0Var = db0.f45804a;
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43564M9)).booleanValue()) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("canOpenAppGmsgHandler disabled.");
                return;
            }
            String str = (String) map.get(C11807bt.f67107o);
            if (TextUtils.isEmpty(str)) {
                int i11 = C21183m1.f102850b;
                C0195o.m907f("Package name missing in canOpenApp GMSG.");
                return;
            }
            HashMap map2 = new HashMap();
            Boolean boolValueOf = Boolean.valueOf(hx0Var.getContext().getPackageManager().getLaunchIntentForPackage(str) != null);
            map2.put(str, boolValueOf);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 13 + boolValueOf.toString().length());
            sb2.append("/canOpenApp;");
            sb2.append(str);
            sb2.append(";");
            sb2.append(boolValueOf);
            C21183m1.m98902k(sb2.toString());
            ((sd0) hx0Var).mo54430i("openableApp", map2);
        }
    };

    /* JADX INFO: renamed from: c */
    public static final eb0 f45806c = new eb0() { // from class: com.google.android.gms.internal.ads.ua0
        @Override // com.google.android.gms.internal.ads.eb0
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo46122a(Object obj, Map map) {
            db0.m48148e((hx0) obj, map);
        }
    };

    /* JADX INFO: renamed from: d */
    public static final eb0 f45807d = new ka0();

    /* JADX INFO: renamed from: e */
    public static final eb0 f45808e = new ma0();

    /* JADX INFO: renamed from: f */
    public static final eb0 f45809f = new eb0() { // from class: com.google.android.gms.internal.ads.za0
        @Override // com.google.android.gms.internal.ads.eb0
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo46122a(Object obj, Map map) {
            hx0 hx0Var = (hx0) obj;
            eb0 eb0Var = db0.f45804a;
            String str = (String) map.get(C11807bt.f67030aN);
            if (str == null) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("URL missing from httpTrack GMSG.");
                return;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43900g)).booleanValue() && str.isEmpty()) {
                int i11 = C21183m1.f102850b;
                C0195o.m907f("URL is empty from httpTrack GMSG.");
            } else {
                jv0 jv0Var = (jv0) hx0Var;
                new C21207u0(hx0Var.getContext(), ((px0) hx0Var).mo50860f().afmaVersion, str, null, jv0Var.mo51491A() != null ? jv0Var.mo51491A().f60788x0 : null).mo54002b();
            }
        }
    };

    /* JADX INFO: renamed from: g */
    public static final eb0 f45810g = new na0();

    /* JADX INFO: renamed from: h */
    public static final eb0 f45811h = new oa0();

    /* JADX INFO: renamed from: i */
    public static final eb0 f45812i = new eb0() { // from class: com.google.android.gms.internal.ads.ab0
        @Override // com.google.android.gms.internal.ads.eb0
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo46122a(Object obj, Map map) {
            ox0 ox0Var = (ox0) obj;
            eb0 eb0Var = db0.f45804a;
            String str = (String) map.get("tx");
            String str2 = (String) map.get("ty");
            String str3 = (String) map.get("td");
            try {
                int i10 = Integer.parseInt(str);
                int i11 = Integer.parseInt(str2);
                int i12 = Integer.parseInt(str3);
                C9017gs c9017gsMo54039i0 = ox0Var.mo54039i0();
                if (c9017gsMo54039i0 != null) {
                    c9017gsMo54039i0.m49852b().mo47241a(i10, i11, i12);
                }
            } catch (NumberFormatException unused) {
                int i13 = C21183m1.f102850b;
                C0195o.m907f("Could not parse touch parameters from gmsg.");
            }
        }
    };

    /* JADX INFO: renamed from: j */
    public static final eb0 f45813j = new pa0();

    /* JADX INFO: renamed from: k */
    public static final eb0 f45814k = new qa0();

    /* JADX INFO: renamed from: l */
    public static final eb0 f45815l = new kt0();

    /* JADX INFO: renamed from: m */
    public static final eb0 f45816m = new lt0();

    /* JADX INFO: renamed from: n */
    public static final eb0 f45817n = new w90();

    /* JADX INFO: renamed from: o */
    public static final yb0 f45818o = new yb0();

    /* JADX INFO: renamed from: p */
    public static final eb0 f45819p = new ra0();

    /* JADX INFO: renamed from: q */
    public static final eb0 f45820q = new sa0();

    /* JADX INFO: renamed from: r */
    public static final eb0 f45821r = new x90();

    /* JADX INFO: renamed from: s */
    public static final eb0 f45822s = new y90();

    /* JADX INFO: renamed from: t */
    public static final eb0 f45823t = new z90();

    /* JADX INFO: renamed from: u */
    public static final eb0 f45824u = new aa0();

    /* JADX INFO: renamed from: v */
    public static final eb0 f45825v = new ba0();

    /* JADX INFO: renamed from: w */
    public static final eb0 f45826w = new ca0();

    /* JADX INFO: renamed from: x */
    public static final eb0 f45827x = new da0();

    /* JADX INFO: renamed from: y */
    public static final eb0 f45828y = new ea0();

    /* JADX INFO: renamed from: z */
    public static final eb0 f45829z = new fa0();

    /* JADX INFO: renamed from: A */
    public static final eb0 f45801A = new ga0();

    /* JADX INFO: renamed from: B */
    public static final eb0 f45802B = new ia0();

    /* JADX INFO: renamed from: C */
    public static final eb0 f45803C = new ja0();

    /* JADX INFO: renamed from: a */
    public static InterfaceFutureC16850n m48144a(sv0 sv0Var, String str) {
        Uri uriM49854d = Uri.parse(str);
        try {
            C9017gs c9017gsMo54039i0 = sv0Var.mo54039i0();
            x53 x53VarMo54416a0 = sv0Var.mo54416a0();
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43670Sd)).booleanValue() || x53VarMo54416a0 == null) {
                if (c9017gsMo54039i0 != null && c9017gsMo54039i0.m49851a(uriM49854d)) {
                    uriM49854d = c9017gsMo54039i0.m49854d(uriM49854d, sv0Var.getContext(), sv0Var.mo54455y(), sv0Var.mo50473I0());
                }
            } else if (c9017gsMo54039i0 != null && c9017gsMo54039i0.m49851a(uriM49854d)) {
                uriM49854d = x53VarMo54416a0.m57726a(uriM49854d, sv0Var.getContext(), sv0Var.mo54455y(), sv0Var.mo50473I0());
            }
        } catch (C9054hs unused) {
            String strConcat = "Unable to append parameter to URL: ".concat(str);
            int i10 = C21183m1.f102850b;
            C0195o.m907f(strConcat);
        }
        Map map = new HashMap();
        if (sv0Var.mo51491A() != null) {
            map = sv0Var.mo51491A().f60786w0;
        }
        final String strM57049b = vo0.m57049b(uriM49854d, sv0Var.getContext(), map);
        long jLongValue = ((Long) d60.f45751e.m53280e()).longValue();
        if (jLongValue <= 0 || jLongValue > 263305000) {
            return jf4.m51318a(strM57049b);
        }
        ze4 ze4VarM58686C = ze4.m58686C(sv0Var.mo54441p0());
        va0 va0Var = new x54() { // from class: com.google.android.gms.internal.ads.va0
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                Throwable th2 = (Throwable) obj;
                eb0 eb0Var = db0.f45804a;
                if (!((Boolean) d60.f45755i.m53280e()).booleanValue()) {
                    return "failure_click_attok";
                }
                C19070s.m92446l().m57511l(th2, "prepareClickUrl.attestation1");
                return "failure_click_attok";
            }
        };
        tf4 tf4Var = kq0.f51524h;
        return (ze4) jf4.m51324g((ze4) jf4.m51328k((ze4) jf4.m51324g(ze4VarM58686C, Throwable.class, va0Var, tf4Var), new x54() { // from class: com.google.android.gms.internal.ads.wa0
            /* JADX WARN: Code duplicated, block: B:16:0x004f  */
            /* JADX WARN: Code duplicated, block: B:19:0x0059  */
            /* JADX WARN: Code duplicated, block: B:21:0x0067  */
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                String str2;
                String str3;
                Uri uri;
                String str4 = (String) obj;
                eb0 eb0Var = db0.f45804a;
                String strReplace = strM57049b;
                if (str4 != null) {
                    if (((Boolean) d60.f45752f.m53280e()).booleanValue()) {
                        String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                        String host = Uri.parse(strReplace).getHost();
                        for (int i11 = 0; i11 < 3; i11++) {
                            if (host.endsWith(strArr[i11])) {
                                str2 = (String) d60.f45747a.m53280e();
                                str3 = (String) d60.f45748b.m53280e();
                                if (!TextUtils.isEmpty(str2)) {
                                    strReplace = strReplace.replace(str2, str4);
                                }
                                if (!TextUtils.isEmpty(str3)) {
                                    uri = Uri.parse(strReplace);
                                    if (!TextUtils.isEmpty(uri.getQueryParameter(str3))) {
                                        break;
                                    }
                                    return uri.buildUpon().appendQueryParameter(str3, str4).toString();
                                }
                                break;
                            }
                        }
                    } else {
                        str2 = (String) d60.f45747a.m53280e();
                        str3 = (String) d60.f45748b.m53280e();
                        if (!TextUtils.isEmpty(str2)) {
                            strReplace = strReplace.replace(str2, str4);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            uri = Uri.parse(strReplace);
                            if (!TextUtils.isEmpty(uri.getQueryParameter(str3))) {
                                return uri.buildUpon().appendQueryParameter(str3, str4).toString();
                            }
                        }
                    }
                }
                return strReplace;
            }
        }, tf4Var), Throwable.class, new x54() { // from class: com.google.android.gms.internal.ads.xa0
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                Throwable th2 = (Throwable) obj;
                eb0 eb0Var = db0.f45804a;
                if (((Boolean) d60.f45755i.m53280e()).booleanValue()) {
                    C19070s.m92446l().m57511l(th2, "prepareClickUrl.attestation2");
                }
                return strM57049b;
            }
        }, tf4Var);
    }

    /* JADX INFO: renamed from: b */
    public static eb0 m48145b(final gn1 gn1Var, final r41 r41Var) {
        return new eb0() { // from class: com.google.android.gms.internal.ads.ya0
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                sv0 sv0Var = (sv0) obj;
                db0.m48146c(map, gn1Var);
                final String str = (String) map.get(C11807bt.f67030aN);
                if (str == null) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("URL missing from click GMSG.");
                    return;
                }
                final r41 r41Var2 = r41Var;
                ze4 ze4VarM58686C = ze4.m58686C(db0.m48144a(sv0Var, str));
                pe4 pe4Var = new pe4() { // from class: com.google.android.gms.internal.ads.bb0
                    @Override // com.google.android.gms.internal.ads.pe4
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj2) {
                        r41 r41Var3;
                        String str2 = (String) obj2;
                        eb0 eb0Var = db0.f45804a;
                        return (((Boolean) C19327a0.m93451c().m58502d(b40.f43617Pb)).booleanValue() && (r41Var3 = r41Var2) != null && r41.m54950c(str)) ? r41Var3.m54952b(str2, C19466x.m93629h()) : jf4.m51318a(str2);
                    }
                };
                tf4 tf4Var = kq0.f51517a;
                jf4.m51336s((ze4) jf4.m51327j(ze4VarM58686C, pe4Var, tf4Var), new ha0(sv0Var), tf4Var);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static void m48146c(Map map, gn1 gn1Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44254zc)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("1") && gn1Var != null) {
            gn1Var.mo47612E();
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m48148e(hx0 hx0Var, Map map) {
        Intent uri;
        PackageManager packageManager = hx0Var.getContext().getPackageManager();
        try {
            try {
                JSONArray jSONArray = new JSONObject((String) map.get("data")).getJSONArray("intents");
                JSONObject jSONObject = new JSONObject();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                        String strOptString = jSONObject2.optString("id");
                        String strOptString2 = jSONObject2.optString(C11807bt.f67030aN);
                        String strOptString3 = jSONObject2.optString(C11807bt.f67025aI);
                        String strOptString4 = jSONObject2.optString("m");
                        String strOptString5 = jSONObject2.optString("p");
                        String strOptString6 = jSONObject2.optString(C11807bt.f67028aL);
                        String strOptString7 = jSONObject2.optString("intent_url");
                        ResolveInfo resolveInfoResolveActivity = null;
                        if (TextUtils.isEmpty(strOptString7)) {
                            uri = null;
                        } else {
                            try {
                                uri = Intent.parseUri(strOptString7, 0);
                            } catch (URISyntaxException e10) {
                                String strValueOf = String.valueOf(strOptString7);
                                int i11 = C21183m1.f102850b;
                                C0195o.m905d("Error parsing the url: ".concat(strValueOf), e10);
                                uri = null;
                            }
                        }
                        if (uri == null) {
                            uri = new Intent();
                            if (!TextUtils.isEmpty(strOptString2)) {
                                uri.setData(Uri.parse(strOptString2));
                            }
                            if (!TextUtils.isEmpty(strOptString3)) {
                                uri.setAction(strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                uri.setType(strOptString4);
                            }
                            if (!TextUtils.isEmpty(strOptString5)) {
                                uri.setPackage(strOptString5);
                            }
                            if (!TextUtils.isEmpty(strOptString6)) {
                                String[] strArrSplit = strOptString6.split(WatchConstant.FAT_FS_ROOT, 2);
                                if (strArrSplit.length == 2) {
                                    uri.setComponent(new ComponentName(strArrSplit[0], strArrSplit[1]));
                                }
                            }
                        }
                        Intent intent = uri;
                        try {
                            resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
                        } catch (NullPointerException e11) {
                            C19070s.m92446l().m57511l(e11, intent.toString());
                        }
                        try {
                            jSONObject.put(strOptString, resolveInfoResolveActivity != null);
                        } catch (JSONException e12) {
                            int i12 = C21183m1.f102850b;
                            C0195o.m905d("Error constructing openable urls response.", e12);
                        }
                    } catch (JSONException e13) {
                        int i13 = C21183m1.f102850b;
                        C0195o.m905d("Error parsing the intent data.", e13);
                    }
                }
                ((sd0) hx0Var).mo54432j("openableIntents", jSONObject);
            } catch (JSONException unused) {
                ((sd0) hx0Var).mo54432j("openableIntents", new JSONObject());
            }
        } catch (JSONException unused2) {
            ((sd0) hx0Var).mo54432j("openableIntents", new JSONObject());
        }
    }
}
