package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.google.android.gms.ads.internal.client.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p370he.C14257b1;
import p370he.C14272g1;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class x82 {

    /* JADX INFO: renamed from: q */
    public static final Pattern f59647q = Pattern.compile("\\?");

    /* JADX INFO: renamed from: a */
    public final ly0 f59648a;

    /* JADX INFO: renamed from: b */
    public final Context f59649b;

    /* JADX INFO: renamed from: c */
    public final VersionInfoParcel f59650c;

    /* JADX INFO: renamed from: d */
    public final t53 f59651d;

    /* JADX INFO: renamed from: e */
    public final Executor f59652e;

    /* JADX INFO: renamed from: f */
    public final ScheduledExecutorService f59653f;

    /* JADX INFO: renamed from: g */
    public final String f59654g;

    /* JADX INFO: renamed from: h */
    public final hb3 f59655h;

    /* JADX INFO: renamed from: i */
    public final e22 f59656i;

    /* JADX INFO: renamed from: j */
    public final nd3 f59657j;

    /* JADX INFO: renamed from: k */
    public final yh1 f59658k;

    /* JADX INFO: renamed from: l */
    public final Object f59659l = new Object();

    /* JADX INFO: renamed from: m */
    public String f59660m;

    /* JADX INFO: renamed from: n */
    public List f59661n;

    /* JADX INFO: renamed from: o */
    public Bundle f59662o;

    /* JADX INFO: renamed from: p */
    public final im0 f59663p;

    public x82(ly0 ly0Var, Context context, VersionInfoParcel versionInfoParcel, t53 t53Var, Executor executor, String str, hb3 hb3Var, e22 e22Var, im0 im0Var, vb2 vb2Var, ScheduledExecutorService scheduledExecutorService, nd3 nd3Var, yh1 yh1Var) {
        this.f59648a = ly0Var;
        this.f59649b = context;
        this.f59650c = versionInfoParcel;
        this.f59651d = t53Var;
        this.f59652e = executor;
        this.f59654g = str;
        this.f59655h = hb3Var;
        ly0Var.mo46766c();
        this.f59656i = e22Var;
        this.f59663p = im0Var;
        this.f59653f = scheduledExecutorService;
        this.f59657j = nd3Var;
        this.f59658k = yh1Var;
    }

    /* JADX INFO: renamed from: j */
    public static final String m57759j(String str) {
        try {
            return new JSONObject(str).optString("request_id", "");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x022e A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:21:0x007c, B:23:0x009a, B:25:0x00a2, B:27:0x00af, B:29:0x00c9, B:33:0x00f9, B:36:0x0105, B:38:0x010d, B:40:0x0113, B:44:0x011c, B:53:0x0154, B:47:0x0130, B:52:0x013f, B:55:0x0159, B:32:0x00e3, B:56:0x016d, B:63:0x018a, B:66:0x0192, B:70:0x01b4, B:72:0x01c9, B:76:0x01ea, B:78:0x01ff, B:81:0x0213, B:83:0x0219, B:84:0x0226, B:86:0x0228, B:89:0x0231, B:88:0x022e, B:77:0x01f4, B:73:0x01dc, B:69:0x01a0, B:60:0x017a, B:61:0x017f), top: B:112:0x007c, inners: #1, #3 }] */
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m57760a() {
        String strOptString;
        int i10;
        List listAsList;
        String string;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43744X2)).booleanValue()) {
            this.f59662o = this.f59651d.f56843t;
            this.f59656i.m48502f(s12.SCAR_PRELOADER_READY.m55406a(), C19070s.m92449o().mo89628b());
        }
        String strM51114b = this.f59651d.f56827d.zzx;
        if (!TextUtils.isEmpty(strM51114b)) {
            String strM57759j = m57759j(strM51114b);
            s30 s30Var = b40.f43998l8;
            if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() && strM57759j.isEmpty()) {
                int iLastIndexOf = strM51114b.lastIndexOf("&request_id=");
                strM57759j = iLastIndexOf != -1 ? strM51114b.substring(iLastIndexOf + 12) : "";
            }
            if (TextUtils.isEmpty(strM57759j)) {
                return jf4.m51320c(new wi2(15, "Invalid ad string."));
            }
            synchronized (this.f59659l) {
                try {
                    C14257b1 c14257b1Mo46757C = this.f59648a.mo46757C();
                    e22 e22Var = this.f59656i;
                    String strM74981b = c14257b1Mo46757C.m74981b(strM57759j, e22Var);
                    String str = null;
                    if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() && !TextUtils.isEmpty(strM74981b)) {
                        try {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(strM74981b).optJSONObject("extras");
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString2 = jSONObjectOptJSONObject.optString("query_info_type", "");
                                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44034n8)).booleanValue()) {
                                    listAsList = Arrays.asList(((String) C19327a0.m93451c().m58502d(b40.f44052o8)).split(SystemInfoUtil.COMMA));
                                } else {
                                    listAsList = Arrays.asList(((String) C19327a0.m93451c().m58502d(b40.f44016m8)).split(SystemInfoUtil.COMMA));
                                }
                                if (listAsList.contains(C14272g1.m74997b(strOptString2))) {
                                    int iLastIndexOf2 = strM51114b.lastIndexOf("&");
                                    String strSubstring = iLastIndexOf2 != -1 ? strM51114b.substring(0, iLastIndexOf2) : null;
                                    if (!TextUtils.isEmpty(strSubstring)) {
                                        try {
                                            byte[] bArrDecode = Base64.decode(strSubstring, 11);
                                            byte[] bytes = strM57759j.getBytes(StandardCharsets.UTF_8);
                                            if (TextUtils.isEmpty(strM74981b)) {
                                                string = null;
                                            } else {
                                                try {
                                                    string = new JSONObject(strM74981b).getString("arek");
                                                } catch (JSONException e10) {
                                                    C21183m1.m98902k("Failed to get key from QueryJSONMap".concat(e10.toString()));
                                                    C19070s.m92446l().m57511l(e10, "CryptoUtils.getKeyFromQueryJsonMap");
                                                    string = null;
                                                }
                                            }
                                            strM51114b = j63.m51114b(bArrDecode, bytes, string, e22Var);
                                        } catch (IllegalArgumentException e11) {
                                            C21183m1.m98902k("Failed to decode the adResponse. ".concat(e11.toString()));
                                            C19070s.m92446l().m57511l(e11, "PreloadedLoader.decryptAdResponseIfNecessary");
                                        }
                                    }
                                }
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    if (TextUtils.isEmpty(strM51114b)) {
                        strOptString = "";
                    } else {
                        try {
                            strOptString = new JSONObject(strM51114b).optString("render_id", "");
                        } catch (JSONException unused2) {
                            strOptString = "";
                        }
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        i10 = 0;
                    } else {
                        String str2 = "";
                        try {
                            str2 = new String(Base64.decode(strOptString, 0), StandardCharsets.UTF_8);
                        } catch (IllegalArgumentException e12) {
                            C21183m1.m98902k("Ad grouping: Has render_id, but not base64 encoded: ".concat(String.valueOf(strOptString)));
                            C19070s.m92446l().m57511l(e12, "PreloadedLoader.decodeRenderId");
                        }
                        List listM57268g = w64.m57262a(u54.m56421d(':')).m57268g(str2);
                        if (listM57268g.size() == 2) {
                            str = (String) listM57268g.get(0);
                            i10 = Integer.parseInt((String) listM57268g.get(1));
                        } else {
                            C21183m1.m98902k("Ad grouping: Has render_id, but invalid format: ".concat(String.valueOf(strOptString)));
                            i10 = 0;
                        }
                    }
                    Pair pair = str != null ? new Pair(str, Integer.valueOf(i10)) : new Pair("", 0);
                    String str3 = (String) pair.first;
                    int iIntValue = ((Integer) pair.second).intValue();
                    if (TextUtils.isEmpty(str3) || iIntValue <= 0) {
                        c14257b1Mo46757C.m74982c(strM57759j);
                    } else {
                        if (c14257b1Mo46757C.m74983d(strM57759j, str3)) {
                            return jf4.m51320c(new wi2(10, "The ad has already been shown."));
                        }
                        if (!c14257b1Mo46757C.m74984e(strM57759j, str3, iIntValue)) {
                            c14257b1Mo46757C.m74982c(strM57759j);
                        }
                    }
                    if (!TextUtils.isEmpty(strM74981b)) {
                        return m57766g(strM51114b, m57768i(strM74981b));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        zzc zzcVar = this.f59651d.f56827d.zzs;
        if (zzcVar != null) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43855d8)).booleanValue()) {
                String str4 = zzcVar.zza;
                String str5 = zzcVar.zzb;
                String strM57759j2 = m57759j(str4);
                String strM57759j3 = m57759j(str5);
                if (TextUtils.isEmpty(strM57759j3) || !strM57759j2.equals(strM57759j3)) {
                    this.f59656i.m48499c().put("ridmm", SpeechSynthesizer.PARAM_OPEN_UPLOG);
                } else {
                    this.f59648a.mo46757C().m74982c(strM57759j2);
                    this.f59656i.m48499c().put("request_id", strM57759j2);
                }
            }
            return m57766g(zzcVar.zza, m57768i(zzcVar.zzb));
        }
        return jf4.m51320c(new wi2(14, "Mismatch request IDs."));
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceFutureC16850n m57761b(gf0 gf0Var, JSONObject jSONObject) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43744X2)).booleanValue()) {
            this.f59656i.m48502f(s12.SCAR_PRELOADER_PROCESSING_DONE.m55406a(), C19070s.m92449o().mo89628b());
        }
        return gf0Var.mo49707b(jSONObject);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m57762c(JSONObject jSONObject) {
        h53 h53Var = new h53(this.f59651d);
        String string = jSONObject.toString();
        return jf4.m51318a(new l53(h53Var, k53.m51662a(new StringReader(string), this.f59662o)));
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String m57763d(sb2 sb2Var) throws wi2 {
        m57767h(s12.RENDERING_ADSTRING_TYPE2_FETCH_START);
        int i10 = 0;
        int i11 = -1;
        while (true) {
            try {
                if (i10 >= ((Integer) C19327a0.m93451c().m58502d(b40.f44142t8)).intValue()) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 40);
                    sb2.append("Received HTTP error code from ad server:");
                    sb2.append(i11);
                    throw new wi2(1, sb2.toString());
                }
                tb2 tb2VarM56495b = new ub2(this.f59649b, this.f59650c.afmaVersion, this.f59663p, Binder.getCallingUid(), null).mo48183a(sb2Var);
                int i12 = tb2VarM56495b.f56932a;
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44160u8)).booleanValue()) {
                    this.f59656i.m48500d("fr", String.valueOf(i10));
                }
                if (i12 == 200) {
                    m57767h(s12.RENDERING_ADSTRING_TYPE2_FETCH_END);
                    return tb2VarM56495b.f56934c;
                }
                i10++;
                i11 = i12;
            } catch (Exception e10) {
                throw new wi2(1, e10.getMessage() == null ? "Fetch failed." : e10.getMessage(), e10);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceFutureC16850n m57764e(List list, Exception exc) {
        wi2 wi2Var;
        C19070s.m92446l().m57512m(exc, "PreloadedLoader.getTypeTwoAdResponseString");
        if (exc instanceof TimeoutException) {
            wi2Var = new wi2(1, "Timed out waiting for ad response.");
        } else if (exc instanceof wi2) {
            wi2Var = (wi2) exc;
        } else {
            wi2Var = new wi2(1, exc.getMessage() == null ? "Fetch failed." : exc.getMessage());
        }
        String message = wi2Var.getMessage() == null ? "" : wi2Var.getMessage();
        if (list != null && !list.isEmpty()) {
            String str = "0.6.0.0";
            if (!TextUtils.isEmpty(message)) {
                if (message.contains("Timed out waiting for ad response.")) {
                    message = "timeout";
                    str = "0.2.0.0";
                } else if (message.contains("Received HTTP error code from ad server:")) {
                    List listM57268g = w64.m57262a(u54.m56421d(':')).m57268g(message);
                    if (listM57268g.size() == 2) {
                        message = (String) listM57268g.get(1);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(jd3.m51264c(jd3.m51264c((String) it.next(), "@gw_adnetstatus@", str), "@error_code@", message));
            }
            this.f59657j.m53394a(arrayList, null);
        }
        return jf4.m51320c(wi2Var);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ yh1 m57765f() {
        return this.f59658k;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceFutureC16850n m57766g(String str, final String str2) {
        InterfaceFutureC16850n interfaceFutureC16850nM51318a;
        String str3;
        String str4 = "";
        if (TextUtils.isEmpty(str)) {
            return jf4.m51320c(new wi2(15, "Invalid ad string."));
        }
        Context context = this.f59649b;
        xa3 xa3VarM57782f = xa3.m57782f(context, 11);
        xa3VarM57782f.mo48174k();
        qf0 qf0VarM50327b = C19070s.m92456v().m50327b(context, this.f59650c, this.f59648a.mo46761G());
        kf0 kf0Var = nf0.f53311a;
        final gf0 gf0VarM54682a = qf0VarM50327b.m54682a("google.afma.response.normalize", kf0Var, kf0Var);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44070p8)).booleanValue()) {
            try {
                str3 = str;
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    this.f59660m = jSONObject.optString("fetch_url", "");
                    this.f59661n = C21195q0.m98951a(new JSONObject(jSONObject.optString("settings", "")).getJSONArray("nofill_urls"), null);
                } catch (JSONException unused) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("Invalid ad response.");
                }
            } catch (JSONException unused2) {
                str3 = str;
            }
            String string = this.f59660m;
            final List list = this.f59661n;
            if (TextUtils.isEmpty(string)) {
                interfaceFutureC16850nM51318a = jf4.m51318a(str3);
                this.f59656i.m48500d("sst", "1");
            } else {
                this.f59656i.m48500d("sst", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                String str5 = (String) C19327a0.m93451c().m58502d(b40.f44106r8);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44088q8)).booleanValue()) {
                    List listM57268g = w64.m57263b(f59647q).m57268g(string);
                    if (listM57268g.size() < 2) {
                        interfaceFutureC16850nM51318a = jf4.m51320c(new wi2(1, "Invalid fetch URL."));
                    } else {
                        str4 = (String) listM57268g.get(1);
                        C19070s.m92441g();
                        string = Uri.parse(string).buildUpon().query(null).build().toString();
                        final sb2 sb2Var = new sb2(string, 60000, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5, false);
                        interfaceFutureC16850nM51318a = (ze4) jf4.m51325h((ze4) jf4.m51326i(ze4.m58686C(kq0.f51517a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.u82
                            @Override // java.util.concurrent.Callable
                            public final /* synthetic */ Object call() {
                                return this.f57827a.m57763d(sb2Var);
                            }
                        })), ((Integer) C19327a0.m93451c().m58502d(b40.f44124s8)).intValue(), TimeUnit.MILLISECONDS, this.f59653f), Exception.class, new pe4() { // from class: com.google.android.gms.internal.ads.v82
                            @Override // com.google.android.gms.internal.ads.pe4
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                                return this.f58376a.m57764e(list, (Exception) obj);
                            }
                        }, this.f59652e);
                    }
                } else {
                    final sb2 sb2Var2 = new sb2(string, 60000, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5, false);
                    interfaceFutureC16850nM51318a = (ze4) jf4.m51325h((ze4) jf4.m51326i(ze4.m58686C(kq0.f51517a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.u82
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return this.f57827a.m57763d(sb2Var2);
                        }
                    })), ((Integer) C19327a0.m93451c().m58502d(b40.f44124s8)).intValue(), TimeUnit.MILLISECONDS, this.f59653f), Exception.class, new pe4() { // from class: com.google.android.gms.internal.ads.v82
                        @Override // com.google.android.gms.internal.ads.pe4
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                            return this.f58376a.m57764e(list, (Exception) obj);
                        }
                    }, this.f59652e);
                }
            }
        } else {
            interfaceFutureC16850nM51318a = jf4.m51318a(str);
            this.f59656i.m48500d("sst", "1");
        }
        pe4 pe4Var = new pe4(this) { // from class: com.google.android.gms.internal.ads.w82
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) throws JSONException {
                String str6 = (String) obj;
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                String str7 = str2;
                try {
                    jSONObject4.put("headers", new JSONObject());
                    jSONObject4.put("body", str6);
                    jSONObject3.put("base_url", "");
                    jSONObject3.put("signals", new JSONObject(str7));
                    jSONObject2.put("request", jSONObject3);
                    jSONObject2.put("response", jSONObject4);
                    jSONObject2.put("flags", new JSONObject());
                    return jf4.m51318a(jSONObject2);
                } catch (JSONException e10) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e10.getCause())));
                }
            }
        };
        Executor executor = this.f59652e;
        InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(jf4.m51327j(jf4.m51327j(interfaceFutureC16850nM51318a, pe4Var, executor), new pe4() { // from class: com.google.android.gms.internal.ads.r82
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f55395a.m57761b(gf0VarM54682a, (JSONObject) obj);
            }
        }, executor), new pe4() { // from class: com.google.android.gms.internal.ads.s82
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f56299a.m57762c((JSONObject) obj);
            }
        }, executor);
        gb3.m49675d(interfaceFutureC16850nM51327j, this.f59655h, xa3VarM57782f);
        jf4.m51336s(interfaceFutureC16850nM51327j, new q82(this), kq0.f51524h);
        return interfaceFutureC16850nM51327j;
    }

    /* JADX INFO: renamed from: h */
    public final void m57767h(s12 s12Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44160u8)).booleanValue()) {
            this.f59656i.m48502f(s12Var.m55406a(), C19070s.m92449o().mo89628b());
        }
    }

    /* JADX INFO: renamed from: i */
    public final String m57768i(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && NetworkUtil.NETWORK_CLASS_UNKNOWN.equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.f59654g));
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            String strConcat = "Failed to update the ad types for rendering. ".concat(e10.toString());
            int i10 = C21183m1.f102850b;
            C0195o.m907f(strConcat);
            return str;
        }
    }
}
