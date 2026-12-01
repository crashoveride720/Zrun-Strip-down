package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p515od.C16756i;
import p518og.InterfaceFutureC16850n;
import p657ud.C19052a;
import p657ud.C19053b;
import p657ud.C19070s;
import p680vd.BinderC19428q3;
import p680vd.C19327a0;
import p781zd.C21183m1;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class sv1 {

    /* JADX INFO: renamed from: a */
    public final Context f56625a;

    /* JADX INFO: renamed from: b */
    public final xu1 f56626b;

    /* JADX INFO: renamed from: c */
    public final C9017gs f56627c;

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel f56628d;

    /* JADX INFO: renamed from: e */
    public final C19052a f56629e;

    /* JADX INFO: renamed from: f */
    public final C9396qz f56630f;

    /* JADX INFO: renamed from: g */
    public final Executor f56631g;

    /* JADX INFO: renamed from: h */
    public final zzbmv f56632h;

    /* JADX INFO: renamed from: i */
    public final lw1 f56633i;

    /* JADX INFO: renamed from: j */
    public final bz1 f56634j;

    /* JADX INFO: renamed from: k */
    public final ScheduledExecutorService f56635k;

    /* JADX INFO: renamed from: l */
    public final vx1 f56636l;

    /* JADX INFO: renamed from: m */
    public final j22 f56637m;

    /* JADX INFO: renamed from: n */
    public final nd3 f56638n;

    /* JADX INFO: renamed from: o */
    public final qd2 f56639o;

    /* JADX INFO: renamed from: p */
    public final ce2 f56640p;

    /* JADX INFO: renamed from: q */
    public final x53 f56641q;

    /* JADX INFO: renamed from: r */
    public final e22 f56642r;

    /* JADX INFO: renamed from: s */
    public final n32 f56643s;

    /* JADX INFO: renamed from: t */
    public final gd1 f56644t;

    public sv1(Context context, xu1 xu1Var, C9017gs c9017gs, VersionInfoParcel versionInfoParcel, C19052a c19052a, C9396qz c9396qz, Executor executor, t53 t53Var, lw1 lw1Var, bz1 bz1Var, ScheduledExecutorService scheduledExecutorService, j22 j22Var, nd3 nd3Var, qd2 qd2Var, vx1 vx1Var, ce2 ce2Var, x53 x53Var, e22 e22Var, n32 n32Var, gd1 gd1Var) {
        this.f56625a = context;
        this.f56626b = xu1Var;
        this.f56627c = c9017gs;
        this.f56628d = versionInfoParcel;
        this.f56629e = c19052a;
        this.f56630f = c9396qz;
        this.f56631g = executor;
        this.f56632h = t53Var.f56833j;
        this.f56633i = lw1Var;
        this.f56634j = bz1Var;
        this.f56635k = scheduledExecutorService;
        this.f56637m = j22Var;
        this.f56638n = nd3Var;
        this.f56639o = qd2Var;
        this.f56636l = vx1Var;
        this.f56640p = ce2Var;
        this.f56641q = x53Var;
        this.f56642r = e22Var;
        this.f56643s = n32Var;
        this.f56644t = gd1Var;
    }

    /* JADX INFO: renamed from: k */
    public static final BinderC19428q3 m55867k(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("mute");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("default_reason")) == null) {
            return null;
        }
        return m55870s(jSONObjectOptJSONObject);
    }

    /* JADX INFO: renamed from: l */
    public static final List m55868l(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mute");
        if (jSONObjectOptJSONObject == null) {
            return m94.m52735r();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("reasons");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return m94.m52735r();
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            BinderC19428q3 binderC19428q3M55870s = m55870s(jSONArrayOptJSONArray.optJSONObject(i10));
            if (binderC19428q3M55870s != null) {
                arrayList.add(binderC19428q3M55870s);
            }
        }
        return m94.m52742y(arrayList);
    }

    /* JADX INFO: renamed from: o */
    public static Integer m55869o(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public static final BinderC19428q3 m55870s(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("reason");
        String strOptString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return new BinderC19428q3(strOptString, strOptString2);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m55871a(JSONObject jSONObject, String str, s12 s12Var) {
        return m55882n(jSONObject.optJSONObject(str), this.f56632h.zzb, s12Var);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m55872b(JSONObject jSONObject, String str, s12 s12Var) {
        zzbmv zzbmvVar = this.f56632h;
        return m55881m(jSONObject.optJSONArray("images"), zzbmvVar.zzb, zzbmvVar.zzd, s12Var);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n m55873c(JSONObject jSONObject, String str, final z43 z43Var, final c53 c53Var, final C19053b c19053b, final ho0 ho0Var) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43600Ob)).booleanValue()) {
            return jf4.m51318a(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return jf4.m51318a(null);
        }
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
        if (jSONObjectOptJSONObject == null) {
            return jf4.m51318a(null);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43870e5)).booleanValue()) {
            if (jSONObjectOptJSONObject.has((String) C19327a0.m93451c().m58502d(b40.f43888f5))) {
                return jf4.m51318a(null);
            }
        }
        final String strOptString = jSONObjectOptJSONObject.optString("base_url");
        final String strOptString2 = jSONObjectOptJSONObject.optString("html");
        final zzr zzrVarM55885r = m55885r(jSONObjectOptJSONObject.optInt("width", 0), jSONObjectOptJSONObject.optInt("height", 0));
        if (TextUtils.isEmpty(strOptString2)) {
            return jf4.m51318a(null);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43832c3)).booleanValue()) {
            this.f56642r.m48502f(s12.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        final InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(jf4.m51318a(null), new pe4() { // from class: com.google.android.gms.internal.ads.iv1
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f50091a.m55878h(zzrVarM55885r, z43Var, c53Var, c19053b, ho0Var, strOptString, strOptString2, obj);
            }
        }, kq0.f51522f);
        InterfaceFutureC16850n interfaceFutureC16850nM51327j2 = jf4.m51327j(interfaceFutureC16850nM51327j, new pe4() { // from class: com.google.android.gms.internal.ads.jv1
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) throws wi2 {
                if (((sv0) obj) != null) {
                    return interfaceFutureC16850nM51327j;
                }
                throw new wi2(1, "Retrieve Web View from image ad response failed.");
            }
        }, kq0.f51524h);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43850d3)).booleanValue()) {
            nq0.m53596a(interfaceFutureC16850nM51327j2, "NativeAssetsLoader.loadImageHtml", this.f56631g);
        }
        return interfaceFutureC16850nM51327j2;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceFutureC16850n m55874d(JSONObject jSONObject, String str, s12 s12Var) {
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
        if (jSONObjectOptJSONObject == null) {
            return jf4.m51318a(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("images");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("image");
        if (jSONArrayOptJSONArray == null && jSONObjectOptJSONObject2 != null) {
            jSONArrayOptJSONArray = new JSONArray();
            jSONArrayOptJSONArray.put(jSONObjectOptJSONObject2);
        }
        return m55884q("NativeAssetsLoader.loadAttributionInfo", jSONObjectOptJSONObject.optBoolean("require"), jf4.m51328k(m55881m(jSONArrayOptJSONArray, false, true, s12Var), new x54() { // from class: com.google.android.gms.internal.ads.kv1
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f51688a.m55879i(jSONObjectOptJSONObject, (List) obj);
            }
        }, this.f56631g), null);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC16850n m55875e(JSONObject jSONObject, final C19053b c19053b, final ho0 ho0Var) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject.optBoolean("enable_omid") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings")) != null) {
            final String strOptString = jSONObjectOptJSONObject.optString("omid_html");
            if (TextUtils.isEmpty(strOptString)) {
                return jf4.m51318a(null);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43832c3)).booleanValue()) {
                this.f56642r.m48502f(s12.NATIVE_ASSETS_LOADING_OMID_START.m55406a(), C19070s.m92449o().mo89628b());
            }
            InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(jf4.m51318a(null), new pe4() { // from class: com.google.android.gms.internal.ads.lv1
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                    return this.f52239a.m55880j(strOptString, ho0Var, c19053b, obj);
                }
            }, kq0.f51522f);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43850d3)).booleanValue()) {
                nq0.m53596a(interfaceFutureC16850nM51327j, "NativeAssetsLoader.omidWebView", this.f56631g);
            }
            return interfaceFutureC16850nM51327j;
        }
        return jf4.m51318a(null);
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceFutureC16850n m55876f(InterfaceFutureC16850n interfaceFutureC16850n) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43832c3)).booleanValue()) {
            this.f56642r.m48502f(s12.NATIVE_ASSETS_LOADING_MEDIA_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        qq0 qq0Var = new qq0();
        jf4.m51336s(interfaceFutureC16850n, new gv1(this, qq0Var), kq0.f51522f);
        return qq0Var;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceFutureC16850n m55877g(JSONObject jSONObject, z43 z43Var, c53 c53Var, C19053b c19053b, ho0 ho0Var) {
        sv1 sv1Var;
        InterfaceFutureC16850n interfaceFutureC16850nM52490a;
        JSONObject jSONObjectM98959i = C21195q0.m98959i(jSONObject, "html_containers", "instream");
        if (jSONObjectM98959i != null) {
            return m55883p(jSONObjectM98959i, z43Var, c53Var, c19053b, ho0Var);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject == null) {
            return jf4.m51318a(null);
        }
        String strOptString = jSONObjectOptJSONObject.optString("vast_xml");
        boolean z10 = ((Boolean) C19327a0.m93451c().m58502d(b40.f43583Nb)).booleanValue() && jSONObjectOptJSONObject.has("html");
        if (TextUtils.isEmpty(strOptString) && !z10) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Required field 'vast_xml' or 'html' is missing");
            return jf4.m51318a(null);
        }
        if (z10) {
            sv1Var = this;
            interfaceFutureC16850nM52490a = sv1Var.m55883p(jSONObjectOptJSONObject, z43Var, c53Var, c19053b, ho0Var);
        } else {
            sv1Var = this;
            interfaceFutureC16850nM52490a = sv1Var.f56633i.m52490a(jSONObjectOptJSONObject, c19053b, ho0Var);
        }
        return m55884q(true != z10 ? "NativeAssetsLoader.loadVideoView" : "NativeAssetsLoader.loadVideoHtml", false, jf4.m51326i(interfaceFutureC16850nM52490a, ((Integer) C19327a0.m93451c().m58502d(b40.f43712V4)).intValue(), TimeUnit.SECONDS, sv1Var.f56635k), null);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceFutureC16850n m55878h(zzr zzrVar, z43 z43Var, c53 c53Var, C19053b c19053b, ho0 ho0Var, String str, String str2, Object obj) throws iw0 {
        n32 n32Var;
        sv0 sv0VarM47411a = this.f56634j.m47411a(zzrVar, z43Var, c53Var);
        final oq0 oq0VarM53973f = oq0.m53973f(sv0VarM47411a);
        sx1 sx1VarM57185a = this.f56636l.m57185a();
        tx0 tx0VarMo54418b0 = sv0VarM47411a.mo54418b0();
        s30 s30Var = b40.f43553Lf;
        tx0VarMo54418b0.mo48893I(sx1VarM57185a, sx1VarM57185a, sx1VarM57185a, sx1VarM57185a, sx1VarM57185a, false, null, !((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() ? new C19053b(this.f56625a, null, null) : c19053b, null, true != ((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() ? null : ho0Var, this.f56639o, this.f56638n, this.f56637m, null, sx1VarM57185a, null, null, null, null, null, null, null, this.f56644t);
        sv0VarM47411a.mo54429h1("/getNativeAdViewSignals", db0.f45822s);
        sv0VarM47411a.mo54429h1("/getNativeClickMeta", db0.f45823t);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43750X8)).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43784Z8)).booleanValue() && (n32Var = this.f56643s) != null) {
                sv0VarM47411a.mo54429h1("/onDeviceStorageEvent", new nb0(n32Var));
            }
        }
        sv0VarM47411a.mo54418b0().mo48930p(true);
        sv0VarM47411a.mo54418b0().mo48907R(new rx0() { // from class: com.google.android.gms.internal.ads.qv1
            @Override // com.google.android.gms.internal.ads.rx0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46580a(boolean z10, int i10, String str3, String str4) {
                oq0 oq0Var = oq0VarM53973f;
                if (z10) {
                    oq0Var.m53974g();
                    return;
                }
                int length = String.valueOf(i10).length();
                StringBuilder sb2 = new StringBuilder(length + 58 + String.valueOf(str3).length() + 15 + String.valueOf(str4).length());
                sb2.append("Image Web View failed to load. Error code: ");
                sb2.append(i10);
                sb2.append(", Description: ");
                sb2.append(str3);
                sb2.append(", Failing URL: ");
                sb2.append(str4);
                oq0Var.m54792d(new wi2(1, sb2.toString()));
            }
        });
        sv0VarM47411a.mo54431i1(str, str2, null);
        return oq0VarM53973f;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ b70 m55879i(JSONObject jSONObject, List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        String strOptString = jSONObject.optString(TextBundle.TEXT_ENTRY);
        Integer numM55869o = m55869o(jSONObject, "bg_color");
        Integer numM55869o2 = m55869o(jSONObject, "text_color");
        int iOptInt = jSONObject.optInt("text_size", -1);
        boolean zOptBoolean = jSONObject.optBoolean("allow_pub_rendering");
        int iOptInt2 = jSONObject.optInt("animation_ms", 1000);
        return new b70(strOptString, list, numM55869o, numM55869o2, iOptInt > 0 ? Integer.valueOf(iOptInt) : null, jSONObject.optInt("presentation_ms", 4000) + iOptInt2, this.f56632h.zze, zOptBoolean);
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceFutureC16850n m55880j(String str, ho0 ho0Var, C19053b c19053b, Object obj) throws iw0 {
        C19070s.m92442h();
        Context context = this.f56625a;
        ce2 ce2Var = this.f56640p;
        sv0 sv0VarM51503a = jw0.m51503a(context, gy0.m50092b(), "native-omid", false, false, this.f56627c, null, this.f56628d, null, null, this.f56629e, this.f56630f, null, null, ce2Var, this.f56641q, this.f56637m);
        final oq0 oq0VarM53973f = oq0.m53973f(sv0VarM51503a);
        sv0VarM51503a.mo54418b0().mo48907R(new rx0() { // from class: com.google.android.gms.internal.ads.pv1
            @Override // com.google.android.gms.internal.ads.rx0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46580a(boolean z10, int i10, String str2, String str3) {
                oq0VarM53973f.m53974g();
            }
        });
        sv0VarM51503a.loadData(Base64.encodeToString(str.getBytes(), 1), "text/html", "base64");
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43553Lf)).booleanValue()) {
            if (ho0Var != null) {
                sv0VarM51503a.mo54418b0().mo48938w(ho0Var);
            }
            sv0VarM51503a.mo54418b0().mo48933r1(c19053b);
        }
        return oq0VarM53973f;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceFutureC16850n m55881m(JSONArray jSONArray, boolean z10, boolean z11, s12 s12Var) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return jf4.m51318a(Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList();
        int length = z11 ? jSONArray.length() : 1;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43832c3)).booleanValue()) {
            this.f56642r.m48502f(s12Var.m55406a(), C19070s.m92449o().mo89628b());
        }
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(m55882n(jSONArray.optJSONObject(i10), z10, null));
        }
        return jf4.m51328k(jf4.m51330m(arrayList), new x54() { // from class: com.google.android.gms.internal.ads.rv1
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                ArrayList arrayList2 = new ArrayList();
                for (e70 e70Var : (List) obj) {
                    if (e70Var != null) {
                        arrayList2.add(e70Var);
                    }
                }
                return arrayList2;
            }
        }, this.f56631g);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX INFO: renamed from: n */
    public final InterfaceFutureC16850n m55882n(JSONObject jSONObject, boolean z10, s12 s12Var) {
        HashMap map;
        if (jSONObject == null) {
            return jf4.m51318a(null);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43870e5)).booleanValue()) {
            if (jSONObject.has((String) C19327a0.m93451c().m58502d(b40.f43888f5))) {
                HashMap map2 = new HashMap();
                for (String str : ((String) C19327a0.m93451c().m58502d(b40.f43906g5)).split(SystemInfoUtil.COMMA)) {
                    try {
                        map2.put(str, jSONObject.getString(str));
                    } catch (JSONException unused) {
                    }
                }
                map = map2;
            } else {
                map = null;
            }
        } else {
            map = null;
        }
        final String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString) && map == null) {
            return jf4.m51318a(null);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43832c3)).booleanValue() && s12Var != null) {
            this.f56642r.m48502f(s12Var.m55406a(), C19070s.m92449o().mo89628b());
        }
        final double dOptDouble = jSONObject.optDouble("scale", 1.0d);
        boolean zOptBoolean = jSONObject.optBoolean("is_transparent", true);
        final int iOptInt = jSONObject.optInt("width", -1);
        final int iOptInt2 = jSONObject.optInt("height", -1);
        if (z10 || map != null) {
            return jf4.m51318a(new e70(null, Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2, map));
        }
        return m55884q("NativeAssetsLoader.loadImage", jSONObject.optBoolean("require"), jf4.m51328k(this.f56626b.m57977a(strOptString, dOptDouble, zOptBoolean), new x54() { // from class: com.google.android.gms.internal.ads.hv1
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return new e70(new BitmapDrawable(Resources.getSystem(), (Bitmap) obj), Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2, null);
            }
        }, this.f56631g), null);
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceFutureC16850n m55883p(JSONObject jSONObject, z43 z43Var, c53 c53Var, C19053b c19053b, ho0 ho0Var) {
        final InterfaceFutureC16850n interfaceFutureC16850nM52491b = this.f56633i.m52491b(jSONObject.optString("base_url"), jSONObject.optString("html"), z43Var, c53Var, m55885r(jSONObject.optInt("width", 0), jSONObject.optInt("height", 0)), c19053b, ho0Var);
        return jf4.m51327j(interfaceFutureC16850nM52491b, new pe4() { // from class: com.google.android.gms.internal.ads.mv1
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) throws wi2 {
                sv0 sv0Var = (sv0) obj;
                if (sv0Var != null) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43798a5)).booleanValue() || sv0Var.mo50849H0() != null) {
                        return interfaceFutureC16850nM52491b;
                    }
                }
                throw new wi2(1, "Retrieve video view in html5 ad response failed.");
            }
        }, kq0.f51524h);
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceFutureC16850n m55884q(String str, boolean z10, final InterfaceFutureC16850n interfaceFutureC16850n, Object obj) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43850d3)).booleanValue()) {
            nq0.m53596a(interfaceFutureC16850n, str, this.f56631g);
        }
        if (z10) {
            return jf4.m51327j(interfaceFutureC16850n, new pe4() { // from class: com.google.android.gms.internal.ads.ov1
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj2) {
                    return obj2 != null ? interfaceFutureC16850n : jf4.m51320c(new wi2(1, "Retrieve required value in native ad response failed."));
                }
            }, kq0.f51524h);
        }
        final Object obj2 = null;
        return jf4.m51325h(interfaceFutureC16850n, Exception.class, new pe4(obj2) { // from class: com.google.android.gms.internal.ads.nv1
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj3) {
                C21183m1.m98903l("Error during loading assets.", (Exception) obj3);
                return jf4.m51318a(null);
            }
        }, kq0.f51524h);
    }

    /* JADX INFO: renamed from: r */
    public final zzr m55885r(int i10, int i11) {
        if (i10 == 0) {
            if (i11 == 0) {
                return zzr.zzb();
            }
            i10 = 0;
        }
        return new zzr(this.f56625a, new C16756i(i10, i11));
    }
}
