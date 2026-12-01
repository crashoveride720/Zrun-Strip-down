package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ag0 implements xb0 {

    /* JADX INFO: renamed from: a */
    public final qq0 f42735a;

    public ag0(cg0 cg0Var, qq0 qq0Var) {
        Objects.requireNonNull(cg0Var);
        this.f42735a = qq0Var;
    }

    @Override // com.google.android.gms.internal.ads.xb0
    /* JADX INFO: renamed from: a */
    public final void mo46220a(JSONObject jSONObject) {
        try {
            this.f42735a.m54791c(jSONObject);
        } catch (IllegalStateException unused) {
        } catch (JSONException e10) {
            this.f42735a.m54792d(e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.xb0
    /* JADX INFO: renamed from: o */
    public final void mo46221o(String str) {
        qq0 qq0Var = this.f42735a;
        try {
            if (str == null) {
                qq0Var.m54792d(new ff0());
            } else {
                qq0Var.m54792d(new ff0(str));
            }
        } catch (IllegalStateException unused) {
        }
    }
}
