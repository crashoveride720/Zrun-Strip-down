package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public final class pa3 implements km1, hf1, om1 {

    /* JADX INFO: renamed from: a */
    public final hb3 f54357a;

    /* JADX INFO: renamed from: b */
    public final xa3 f54358b;

    public pa3(Context context, hb3 hb3Var) {
        this.f54357a = hb3Var;
        this.f54358b = xa3.m57782f(context, 13);
    }

    @Override // com.google.android.gms.internal.ads.km1
    /* JADX INFO: renamed from: H0 */
    public final void mo48665H0() {
        if (((Boolean) x50.f59553d.m53280e()).booleanValue()) {
            this.f54358b.mo48174k();
        }
    }

    @Override // com.google.android.gms.internal.ads.km1
    /* JADX INFO: renamed from: e */
    public final void mo48667e() {
    }

    @Override // com.google.android.gms.internal.ads.hf1
    /* JADX INFO: renamed from: h */
    public final void mo47624h(zze zzeVar) {
        if (((Boolean) x50.f59553d.m53280e()).booleanValue()) {
            hb3 hb3Var = this.f54357a;
            xa3 xa3Var = this.f54358b;
            xa3Var.mo48166L(zzeVar.zza().toString());
            xa3Var.mo48168a(false);
            hb3Var.m50289a(xa3Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.om1
    /* JADX INFO: renamed from: k */
    public final void mo47883k() {
        if (((Boolean) x50.f59553d.m53280e()).booleanValue()) {
            hb3 hb3Var = this.f54357a;
            xa3 xa3Var = this.f54358b;
            xa3Var.mo48168a(true);
            hb3Var.m50289a(xa3Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.om1
    /* JADX INFO: renamed from: p */
    public final void mo47884p() {
    }
}
