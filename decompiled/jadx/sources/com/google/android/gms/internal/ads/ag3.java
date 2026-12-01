package com.google.android.gms.internal.ads;

import org.json.JSONObject;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class ag3 {

    /* JADX INFO: renamed from: a */
    public final og3 f42738a;

    /* JADX INFO: renamed from: b */
    public final og3 f42739b;

    /* JADX INFO: renamed from: c */
    public final boolean f42740c;

    /* JADX INFO: renamed from: d */
    public final hg3 f42741d;

    /* JADX INFO: renamed from: e */
    public final kg3 f42742e;

    public ag3(hg3 hg3Var, kg3 kg3Var, og3 og3Var, og3 og3Var2, boolean z10) {
        this.f42741d = hg3Var;
        this.f42742e = kg3Var;
        this.f42738a = og3Var;
        this.f42739b = og3Var2;
        this.f42740c = z10;
    }

    /* JADX INFO: renamed from: a */
    public static ag3 m46224a(hg3 hg3Var, kg3 kg3Var, og3 og3Var, og3 og3Var2, boolean z10) {
        if (og3Var == og3.NONE) {
            C16412h0.m82600a("Impression owner is none");
            return null;
        }
        if (hg3Var == hg3.DEFINED_BY_JAVASCRIPT && og3Var == og3.NATIVE) {
            C16412h0.m82600a("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            return null;
        }
        if (kg3Var != kg3.DEFINED_BY_JAVASCRIPT || og3Var != og3.NATIVE) {
            return new ag3(hg3Var, kg3Var, og3Var, og3Var2, z10);
        }
        C16412h0.m82600a("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m46225b() {
        JSONObject jSONObject = new JSONObject();
        oi3.m53893c(jSONObject, "impressionOwner", this.f42738a);
        oi3.m53893c(jSONObject, "mediaEventsOwner", this.f42739b);
        oi3.m53893c(jSONObject, "creativeType", this.f42741d);
        oi3.m53893c(jSONObject, "impressionType", this.f42742e);
        oi3.m53893c(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.f42740c));
        return jSONObject;
    }
}
