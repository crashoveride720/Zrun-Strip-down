package com.google.android.gms.internal.ads;

import ae.C0195o;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public final class tf3 extends kn0 {

    /* JADX INFO: renamed from: a */
    public en0 f56988a;

    /* JADX INFO: renamed from: b */
    public be3 f56989b;

    /* JADX INFO: renamed from: c */
    public String f56990c;

    public tf3(en0 en0Var, be3 be3Var, String str) {
        this.f56988a = en0Var;
        this.f56989b = be3Var;
        this.f56990c = str;
    }

    @Override // com.google.android.gms.internal.ads.ln0
    /* JADX INFO: renamed from: a */
    public final void mo50163a(zze zzeVar) {
        be3 be3Var = this.f56989b;
        if (this.f56988a == null || be3Var == null) {
            return;
        }
        String string = zzeVar.zzb().toString();
        String str = this.f56990c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 51 + String.valueOf(str).length());
        sb2.append("Failed to load rewarded ad with error: ");
        sb2.append(string);
        sb2.append(", adUnitId: ");
        sb2.append(str);
        C0195o.m907f(sb2.toString());
        ((bf3) be3Var).f44438b.m53864i(zzeVar);
        this.f56988a = null;
        this.f56989b = null;
        this.f56990c = null;
    }

    @Override // com.google.android.gms.internal.ads.ln0
    /* JADX INFO: renamed from: c */
    public final void mo50164c(int i10) {
        this.f56988a = null;
        this.f56989b = null;
        this.f56990c = null;
    }

    @Override // com.google.android.gms.internal.ads.ln0
    /* JADX INFO: renamed from: i */
    public final void mo50165i() {
        be3 be3Var = this.f56989b;
        en0 en0Var = this.f56988a;
        if (en0Var == null || be3Var == null) {
            return;
        }
        be3Var.m46931a(en0Var);
        this.f56988a = null;
        this.f56989b = null;
        this.f56990c = null;
    }
}
