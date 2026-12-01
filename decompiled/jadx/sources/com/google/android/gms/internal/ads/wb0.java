package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class wb0 implements xb0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qq0 f58995a;

    public wb0(yb0 yb0Var, qq0 qq0Var) {
        this.f58995a = qq0Var;
        Objects.requireNonNull(yb0Var);
    }

    @Override // com.google.android.gms.internal.ads.xb0
    /* JADX INFO: renamed from: a */
    public final void mo46220a(JSONObject jSONObject) {
        this.f58995a.m54791c(jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.xb0
    /* JADX INFO: renamed from: o */
    public final void mo46221o(String str) {
        this.f58995a.m54792d(new ff0(str));
    }
}
