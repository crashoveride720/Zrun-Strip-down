package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11807bt;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes4.dex */
public final class mb2 implements jf0 {
    @Override // com.google.android.gms.internal.ads.jf0
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo51304b(Object obj) throws JSONException {
        nb2 nb2Var = (nb2) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43735Wa)).booleanValue()) {
            cm0 cm0Var = nb2Var.f53242c;
            jSONObject2.put("ad_request_url", cm0Var.m47847e());
            jSONObject2.put("ad_request_post_body", cm0Var.m47846d());
        }
        cm0 cm0Var2 = nb2Var.f53242c;
        jSONObject2.put("base_url", cm0Var2.m47845c());
        jSONObject2.put("signals", nb2Var.f53241b);
        tb2 tb2Var = nb2Var.f53240a;
        jSONObject3.put("body", tb2Var.f56934c);
        jSONObject3.put("headers", C19466x.m93622a().m872v(tb2Var.f56933b));
        jSONObject3.put("response_code", tb2Var.f56932a);
        jSONObject3.put(C11807bt.f67042aZ, tb2Var.f56935d);
        jSONObject.put("request", jSONObject2);
        jSONObject.put("response", jSONObject3);
        jSONObject.put("flags", cm0Var2.m47850h());
        return jSONObject;
    }
}
