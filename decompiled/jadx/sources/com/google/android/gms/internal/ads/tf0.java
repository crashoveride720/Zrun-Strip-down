package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class tf0 implements xb0 {

    /* JADX INFO: renamed from: a */
    public final ve0 f56981a;

    /* JADX INFO: renamed from: b */
    public final qq0 f56982b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ uf0 f56983c;

    public tf0(uf0 uf0Var, ve0 ve0Var, qq0 qq0Var) {
        Objects.requireNonNull(uf0Var);
        this.f56983c = uf0Var;
        this.f56981a = ve0Var;
        this.f56982b = qq0Var;
    }

    @Override // com.google.android.gms.internal.ads.xb0
    /* JADX INFO: renamed from: a */
    public final void mo46220a(JSONObject jSONObject) {
        try {
            try {
                this.f56982b.m54791c(this.f56983c.m56579d().mo50706a(jSONObject));
            } catch (IllegalStateException unused) {
            } catch (JSONException e10) {
                this.f56982b.m54792d(e10);
            }
        } finally {
            this.f56981a.m56951g();
        }
    }

    @Override // com.google.android.gms.internal.ads.xb0
    /* JADX INFO: renamed from: o */
    public final void mo46221o(String str) {
        qq0 qq0Var = this.f56982b;
        try {
            if (str == null) {
                qq0Var.m54792d(new ff0());
            } else {
                qq0Var.m54792d(new ff0(str));
            }
        } catch (IllegalStateException unused) {
        } finally {
            this.f56981a.m56951g();
        }
    }
}
