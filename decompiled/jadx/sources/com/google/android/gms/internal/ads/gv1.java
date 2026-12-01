package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.Bundle;
import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class gv1 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ qq0 f48822a;

    public gv1(sv1 sv1Var, qq0 qq0Var) {
        this.f48822a = qq0Var;
        Objects.requireNonNull(sv1Var);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        int i10 = C21183m1.f102850b;
        C0195o.m904c("Failed to load media data due to video view load failure.");
        this.f48822a.m54792d(th2);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        sv0 sv0Var = (sv0) obj;
        final qq0 qq0Var = this.f48822a;
        if (sv0Var == null) {
            qq0Var.m54792d(new wi2(1, "Missing webview from video view future."));
        } else {
            sv0Var.mo54429h1("/video", new it0(new ht0() { // from class: com.google.android.gms.internal.ads.fv1
                @Override // com.google.android.gms.internal.ads.ht0
                /* JADX INFO: renamed from: h */
                public final /* synthetic */ void mo49451h(String str) {
                    Bundle bundle = new Bundle();
                    bundle.putString("mediaUrl", str);
                    qq0Var.m54791c(bundle);
                }
            }));
            sv0Var.mo54402D();
        }
    }
}
