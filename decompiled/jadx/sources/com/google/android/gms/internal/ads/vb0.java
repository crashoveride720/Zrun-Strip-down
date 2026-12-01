package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class vb0 implements xb0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WeakReference f58395a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f58396b;

    public vb0(yb0 yb0Var, WeakReference weakReference, String str) {
        this.f58395a = weakReference;
        this.f58396b = str;
        Objects.requireNonNull(yb0Var);
    }

    @Override // com.google.android.gms.internal.ads.xb0
    /* JADX INFO: renamed from: a */
    public final void mo46220a(JSONObject jSONObject) {
        qq0 qq0Var = (qq0) this.f58395a.get();
        if (qq0Var != null) {
            qq0Var.m54791c(jSONObject);
        } else {
            yb0.m58180e("rl_gc_cleanup", this.f58396b);
        }
    }

    @Override // com.google.android.gms.internal.ads.xb0
    /* JADX INFO: renamed from: o */
    public final void mo46221o(String str) {
        qq0 qq0Var = (qq0) this.f58395a.get();
        if (qq0Var != null) {
            qq0Var.m54792d(new ff0(str));
        } else {
            yb0.m58180e("rl_gc_cleanup", this.f58396b);
        }
    }
}
