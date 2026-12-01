package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19053b;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class cv1 {

    /* JADX INFO: renamed from: a */
    public final tf4 f45552a;

    /* JADX INFO: renamed from: b */
    public final sv1 f45553b;

    /* JADX INFO: renamed from: c */
    public final xv1 f45554c;

    /* JADX INFO: renamed from: d */
    public final e22 f45555d;

    public cv1(tf4 tf4Var, sv1 sv1Var, xv1 xv1Var, e22 e22Var) {
        this.f45552a = tf4Var;
        this.f45553b = sv1Var;
        this.f45554c = xv1Var;
        this.f45555d = e22Var;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m47955f(JSONObject jSONObject) {
        return jSONObject.optInt("template_id") == 3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00fa  */
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m47956a(final l53 l53Var, final z43 z43Var, final JSONObject jSONObject, C19053b c19053b, ho0 ho0Var) {
        InterfaceFutureC16850n interfaceFutureC16850nM51318a;
        JSONArray jSONArrayOptJSONArray;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43744X2)).booleanValue()) {
            this.f45555d.m48502f(s12.RENDERING_NATIVE_ASSETS_LOADING_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        final InterfaceFutureC16850n interfaceFutureC16850nSubmit = this.f45552a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.bv1
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f44747a.m47957b(l53Var, z43Var, jSONObject);
            }
        });
        m47960e(interfaceFutureC16850nSubmit, s12.NATIVE_ASSETS_LOADING_BASIC_END);
        sv1 sv1Var = this.f45553b;
        final InterfaceFutureC16850n interfaceFutureC16850nM55872b = sv1Var.m55872b(jSONObject, "images", s12.NATIVE_ASSETS_LOADING_IMAGE_START);
        m47960e(interfaceFutureC16850nM55872b, s12.NATIVE_ASSETS_LOADING_IMAGE_END);
        c53 c53Var = l53Var.f51866b.f51171b;
        final InterfaceFutureC16850n interfaceFutureC16850nM55873c = sv1Var.m55873c(jSONObject, "images", z43Var, c53Var, c19053b, ho0Var);
        m47960e(interfaceFutureC16850nM55873c, s12.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_END);
        final InterfaceFutureC16850n interfaceFutureC16850nM55871a = sv1Var.m55871a(jSONObject, "secondary_image", s12.NATIVE_ASSETS_LOADING_LOGO_START);
        m47960e(interfaceFutureC16850nM55871a, s12.NATIVE_ASSETS_LOADING_LOGO_END);
        final InterfaceFutureC16850n interfaceFutureC16850nM55871a2 = sv1Var.m55871a(jSONObject, "app_icon", s12.NATIVE_ASSETS_LOADING_ICON_START);
        m47960e(interfaceFutureC16850nM55871a2, s12.NATIVE_ASSETS_LOADING_ICON_END);
        final InterfaceFutureC16850n interfaceFutureC16850nM55874d = sv1Var.m55874d(jSONObject, "attribution", s12.NATIVE_ASSETS_LOADING_ATTRIBUTION_START);
        m47960e(interfaceFutureC16850nM55874d, s12.NATIVE_ASSETS_LOADING_ATTRIBUTION_END);
        final InterfaceFutureC16850n interfaceFutureC16850nM55877g = sv1Var.m55877g(jSONObject, z43Var, c53Var, c19053b, ho0Var);
        m47960e(interfaceFutureC16850nM55877g, s12.NATIVE_ASSETS_LOADING_VIDEO_END);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43844cf)).booleanValue() || !jSONObject.has("video")) {
            interfaceFutureC16850nM51318a = jf4.m51318a(new Bundle());
            break;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject.has("flags") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("flags")) != null) {
            int i10 = 0;
            while (true) {
                if (i10 < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject2.optString("key").equals("afma_video_player_type")) {
                        i10++;
                    } else {
                        try {
                            if (Integer.parseInt(jSONObjectOptJSONObject2.optString("value")) == 3) {
                                interfaceFutureC16850nM51318a = this.f45553b.m55876f(interfaceFutureC16850nM55877g);
                                m47960e(interfaceFutureC16850nM51318a, s12.NATIVE_ASSETS_LOADING_MEDIA_END);
                                break;
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                interfaceFutureC16850nM51318a = jf4.m51318a(new Bundle());
                break;
            }
        }
        interfaceFutureC16850nM51318a = jf4.m51318a(new Bundle());
        break;
        final InterfaceFutureC16850n interfaceFutureC16850nM57996a = this.f45554c.m57996a(jSONObject, "custom_assets");
        m47960e(interfaceFutureC16850nM57996a, s12.NATIVE_ASSETS_LOADING_CUSTOM_END);
        final InterfaceFutureC16850n interfaceFutureC16850nM55875e = this.f45553b.m55875e(jSONObject, c19053b, ho0Var);
        m47960e(interfaceFutureC16850nM55875e, s12.NATIVE_ASSETS_LOADING_OMID_END);
        ArrayList arrayList = new ArrayList();
        arrayList.add(interfaceFutureC16850nSubmit);
        arrayList.add(interfaceFutureC16850nM55872b);
        arrayList.add(interfaceFutureC16850nM55873c);
        arrayList.add(interfaceFutureC16850nM55871a);
        arrayList.add(interfaceFutureC16850nM55871a2);
        arrayList.add(interfaceFutureC16850nM55874d);
        arrayList.add(interfaceFutureC16850nM55877g);
        arrayList.add(interfaceFutureC16850nM51318a);
        arrayList.add(interfaceFutureC16850nM57996a);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43425E6)).booleanValue() || m47955f(jSONObject)) {
            arrayList.add(interfaceFutureC16850nM55875e);
        }
        final InterfaceFutureC16850n interfaceFutureC16850n = interfaceFutureC16850nM51318a;
        return jf4.m51331n(arrayList).m50329a(new Callable() { // from class: com.google.android.gms.internal.ads.av1
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f43063a.m47958c(interfaceFutureC16850nSubmit, interfaceFutureC16850nM55872b, interfaceFutureC16850nM55871a2, interfaceFutureC16850nM55871a, interfaceFutureC16850nM55874d, jSONObject, interfaceFutureC16850nM55877g, interfaceFutureC16850n, interfaceFutureC16850nM55873c, interfaceFutureC16850nM55875e, interfaceFutureC16850nM57996a);
            }
        }, this.f45552a);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gs1 m47957b(l53 l53Var, z43 z43Var, JSONObject jSONObject) throws wi2 {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43832c3)).booleanValue()) {
            this.f45555d.m48502f(s12.NATIVE_ASSETS_LOADING_BASIC_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        gs1 gs1Var = new gs1();
        gs1Var.m49876A(jSONObject.optInt("template_id", -1));
        gs1Var.m49892Y(jSONObject.optString("custom_template_id"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings");
        gs1Var.m49911i0(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("omid_partner_name") : null);
        t53 t53Var = l53Var.f51865a.f49108a;
        if (!t53Var.f56831h.contains(Integer.toString(gs1Var.m49915k0()))) {
            int iM49915k0 = gs1Var.m49915k0();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM49915k0).length() + 21);
            sb2.append("Invalid template ID: ");
            sb2.append(iM49915k0);
            throw new wi2(1, sb2.toString());
        }
        if (gs1Var.m49915k0() == 3) {
            if (gs1Var.m49925s() == null) {
                throw new wi2(1, "No custom template id for custom template ad response.");
            }
            if (!t53Var.f56832i.contains(gs1Var.m49925s())) {
                throw new wi2(1, "Unexpected custom template id in the response.");
            }
        }
        gs1Var.m49889V(jSONObject.optDouble("rating", -1.0d));
        String strOptString = jSONObject.optString("headline", null);
        if (z43Var.f60727M) {
            C19070s.m92441g();
            String strM98814b = C21148d2.m98814b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(strM98814b).length() + 3 + String.valueOf(strOptString).length());
            sb3.append(strM98814b);
            sb3.append(" : ");
            sb3.append(strOptString);
            strOptString = sb3.toString();
        }
        gs1Var.m49905f0("headline", strOptString);
        gs1Var.m49905f0("body", jSONObject.optString("body", null));
        gs1Var.m49905f0("call_to_action", jSONObject.optString("call_to_action", null));
        gs1Var.m49905f0("store", jSONObject.optString("store", null));
        gs1Var.m49905f0("price", jSONObject.optString("price", null));
        gs1Var.m49905f0("advertiser", jSONObject.optString("advertiser", null));
        return gs1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ gs1 m47958c(InterfaceFutureC16850n interfaceFutureC16850n, InterfaceFutureC16850n interfaceFutureC16850n2, InterfaceFutureC16850n interfaceFutureC16850n3, InterfaceFutureC16850n interfaceFutureC16850n4, InterfaceFutureC16850n interfaceFutureC16850n5, JSONObject jSONObject, InterfaceFutureC16850n interfaceFutureC16850n6, InterfaceFutureC16850n interfaceFutureC16850n7, InterfaceFutureC16850n interfaceFutureC16850n8, InterfaceFutureC16850n interfaceFutureC16850n9, InterfaceFutureC16850n interfaceFutureC16850n10) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43744X2)).booleanValue()) {
            this.f45555d.m48502f(s12.RENDERING_NATIVE_ASSETS_LOADING_END.m55406a(), C19070s.m92449o().mo89628b());
        }
        gs1 gs1Var = (gs1) interfaceFutureC16850n.get();
        gs1Var.m49884Q((List) interfaceFutureC16850n2.get());
        gs1Var.m49890W((t70) interfaceFutureC16850n3.get());
        gs1Var.m49891X((t70) interfaceFutureC16850n4.get());
        gs1Var.m49883P((l70) interfaceFutureC16850n5.get());
        gs1Var.m49885R(sv1.m55868l(jSONObject));
        gs1Var.m49886S(sv1.m55867k(jSONObject));
        sv0 sv0Var = (sv0) interfaceFutureC16850n6.get();
        if (sv0Var != null) {
            gs1Var.m49893Z(sv0Var);
            gs1Var.m49887T(sv0Var.mo54455y());
            gs1Var.m49882O(sv0Var.mo50849H0());
        }
        gs1Var.m49908h().putAll((Bundle) interfaceFutureC16850n7.get());
        sv0 sv0Var2 = (sv0) interfaceFutureC16850n8.get();
        if (sv0Var2 != null) {
            gs1Var.m49895a0(sv0Var2);
            gs1Var.m49888U(sv0Var2.mo54455y());
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43425E6)).booleanValue() || m47955f(jSONObject)) {
            sv0 sv0Var3 = (sv0) interfaceFutureC16850n9.get();
            if (sv0Var3 != null) {
                gs1Var.m49897b0(sv0Var3);
            }
        } else {
            gs1Var.m49899c0(interfaceFutureC16850n9);
            gs1Var.m49903e0(new qq0());
        }
        for (uv1 uv1Var : (List) interfaceFutureC16850n10.get()) {
            int i10 = uv1Var.f58127a;
            String str = uv1Var.f58128b;
            if (i10 != 1) {
                gs1Var.m49907g0(str, uv1Var.f58130d);
            } else {
                gs1Var.m49905f0(str, uv1Var.f58129c);
            }
        }
        return gs1Var;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ e22 m47959d() {
        return this.f45555d;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC16850n m47960e(InterfaceFutureC16850n interfaceFutureC16850n, s12 s12Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43832c3)).booleanValue()) {
            jf4.m51336s(interfaceFutureC16850n, new zu1(this, s12Var), this.f45552a);
        }
        return interfaceFutureC16850n;
    }
}
