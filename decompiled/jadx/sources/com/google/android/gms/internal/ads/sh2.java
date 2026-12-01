package com.google.android.gms.internal.ads;

import android.content.Context;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19053b;
import p657ud.C19070s;
import p680vd.C19327a0;
import se.C18476o;

/* JADX INFO: loaded from: classes4.dex */
public final class sh2 implements mh2 {

    /* JADX INFO: renamed from: a */
    public final nq1 f56439a;

    /* JADX INFO: renamed from: b */
    public final tf4 f56440b;

    /* JADX INFO: renamed from: c */
    public final cv1 f56441c;

    /* JADX INFO: renamed from: d */
    public final t63 f56442d;

    /* JADX INFO: renamed from: e */
    public final vx1 f56443e;

    /* JADX INFO: renamed from: f */
    public final e22 f56444f;

    /* JADX INFO: renamed from: g */
    public final VersionInfoParcel f56445g;

    /* JADX INFO: renamed from: h */
    public final Context f56446h;

    /* JADX INFO: renamed from: i */
    public final eo0 f56447i;

    public sh2(nq1 nq1Var, tf4 tf4Var, cv1 cv1Var, t63 t63Var, vx1 vx1Var, e22 e22Var, VersionInfoParcel versionInfoParcel, Context context, eo0 eo0Var) {
        this.f56445g = versionInfoParcel;
        this.f56446h = context;
        this.f56447i = eo0Var;
        this.f56439a = nq1Var;
        this.f56440b = tf4Var;
        this.f56441c = cv1Var;
        this.f56442d = t63Var;
        this.f56443e = vx1Var;
        this.f56444f = e22Var;
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46986a(final l53 l53Var, final z43 z43Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43744X2)).booleanValue()) {
            this.f56444f.m48502f(s12.RENDERING_NATIVE_ADS_NATIVE_JS_WEBVIEW_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        InterfaceFutureC16850n interfaceFutureC16850nM56024b = this.f56442d.m56024b();
        pe4 pe4Var = new pe4() { // from class: com.google.android.gms.internal.ads.rh2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f55622a.m55664c(z43Var, (px1) obj);
            }
        };
        tf4 tf4Var = this.f56440b;
        return jf4.m51327j(jf4.m51327j(interfaceFutureC16850nM56024b, pe4Var, tf4Var), new pe4() { // from class: com.google.android.gms.internal.ads.nh2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f53340a.m55665d(l53Var, z43Var, (JSONArray) obj);
            }
        }, tf4Var);
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: b */
    public final boolean mo46987b(l53 l53Var, z43 z43Var) {
        e53 e53Var = z43Var.f60777s;
        return (e53Var == null || e53Var.f46769c == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m55664c(z43 z43Var, final px1 px1Var) throws JSONException {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43744X2)).booleanValue()) {
            this.f56444f.m48502f(s12.RENDERING_NATIVE_ADS_PREPROCESS_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isNonagon", true);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43964ja)).booleanValue() && C18476o.m89661f()) {
            jSONObject.put("skipDeepLinkValidation", true);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("response", z43Var.f60777s.f46769c);
        jSONObject2.put("sdk_params", jSONObject);
        return jf4.m51327j(px1Var.m54461c("google.afma.nativeAds.preProcessJson", jSONObject2), new pe4() { // from class: com.google.android.gms.internal.ads.oh2
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f53894a.m55666e(px1Var, (JSONObject) obj);
            }
        }, this.f56440b);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceFutureC16850n m55665d(l53 l53Var, z43 z43Var, JSONArray jSONArray) {
        if (jSONArray.length() == 0) {
            return jf4.m51320c(new g72(3));
        }
        int i10 = l53Var.f51865a.f49108a.f56835l;
        if (i10 <= 1) {
            return jf4.m51328k(m55668g(l53Var, z43Var, jSONArray.getJSONObject(0)), new x54() { // from class: com.google.android.gms.internal.ads.ph2
                @Override // com.google.android.gms.internal.ads.x54
                public final /* synthetic */ Object apply(Object obj) {
                    return Collections.singletonList(jf4.m51318a((as1) obj));
                }
            }, this.f56440b);
        }
        int length = jSONArray.length();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43778Z2)).booleanValue()) {
            this.f56444f.m48500d("nsl", String.valueOf(length));
        }
        this.f56442d.m56023a(Math.min(length, i10));
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 < length) {
                arrayList.add(m55668g(l53Var, z43Var, jSONArray.getJSONObject(i11)));
            } else {
                arrayList.add(jf4.m51320c(new g72(3)));
            }
        }
        return jf4.m51318a(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceFutureC16850n m55666e(px1 px1Var, JSONObject jSONObject) throws ff0 {
        this.f56442d.m56025c(jf4.m51318a(px1Var));
        if (!jSONObject.optBoolean("success")) {
            throw new ff0("process json failed");
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43744X2)).booleanValue()) {
            this.f56444f.m48502f(s12.RENDERING_NATIVE_ADS_PREPROCESS_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        return jf4.m51318a(jSONObject.getJSONObject(BodyData.TYPE_JSON).getJSONArray("ads"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final /* synthetic */ as1 m55667f(InterfaceFutureC16850n interfaceFutureC16850n, InterfaceFutureC16850n interfaceFutureC16850n2, l53 l53Var, z43 z43Var, JSONObject jSONObject, C19053b c19053b, ho0 ho0Var) throws Throwable {
        gs1 gs1Var = (gs1) interfaceFutureC16850n.get();
        px1 px1Var = (px1) interfaceFutureC16850n2.get();
        s30 s30Var = b40.f43761Y2;
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f56444f.m48502f(s12.RENDERING_WEBVIEW_CREATION_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        hs1 hs1VarMo53601d = this.f56439a.mo53601d(new w91(l53Var, z43Var, null), new rs1(gs1Var), new br1(jSONObject, px1Var, c19053b, ho0Var));
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            long jMo89628b = C19070s.m92449o().mo89628b();
            e22 e22Var = this.f56444f;
            e22Var.m48502f(s12.RENDERING_AD_COMPONENT_CREATION_END.m55406a(), jMo89628b);
            e22Var.m48502f(s12.RENDERING_CONFIGURE_WEBVIEW_START.m55406a(), jMo89628b);
        }
        hs1VarMo53601d.mo50427i().m47386b();
        hs1VarMo53601d.mo50428j().m52067a(px1Var);
        hs1VarMo53601d.mo50429k().m48403a(gs1Var.m49926t());
        hs1VarMo53601d.mo50430l().m56797a(this.f56443e, gs1Var.m49927u());
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            this.f56444f.m48502f(s12.RENDERING_CONFIGURE_WEBVIEW_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        return hs1VarMo53601d.mo51061h();
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceFutureC16850n m55668g(final l53 l53Var, final z43 z43Var, final JSONObject jSONObject) {
        C19053b c19053b;
        ho0 ho0Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43761Y2)).booleanValue()) {
            this.f56444f.m48502f(s12.RENDERING_WEBVIEW_CREATION_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        final InterfaceFutureC16850n interfaceFutureC16850nM56024b = this.f56442d.m56024b();
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43553Lf)).booleanValue();
        Context context = this.f56446h;
        if (zBooleanValue) {
            ho0 ho0VarM52276a = le1.m52276a(context, this.f56445g, z43Var, this.f56447i);
            c19053b = new C19053b(context, ho0VarM52276a, null);
            ho0Var = ho0VarM52276a;
        } else {
            c19053b = new C19053b(context, null, null);
            ho0Var = null;
        }
        final C19053b c19053b2 = c19053b;
        final ho0 ho0Var2 = ho0Var;
        final InterfaceFutureC16850n interfaceFutureC16850nM47956a = this.f56441c.m47956a(l53Var, z43Var, jSONObject, c19053b2, ho0Var2);
        return jf4.m51332o(interfaceFutureC16850nM56024b, interfaceFutureC16850nM47956a).m50329a(new Callable() { // from class: com.google.android.gms.internal.ads.qh2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f54985a.m55667f(interfaceFutureC16850nM47956a, interfaceFutureC16850nM56024b, l53Var, z43Var, jSONObject, c19053b2, ho0Var2);
            }
        }, this.f56440b);
    }
}
