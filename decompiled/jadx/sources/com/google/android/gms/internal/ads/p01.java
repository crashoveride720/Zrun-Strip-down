package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class p01 implements w32 {

    /* JADX INFO: renamed from: a */
    public final Long f54151a;

    /* JADX INFO: renamed from: b */
    public final String f54152b;

    /* JADX INFO: renamed from: c */
    public final b01 f54153c;

    /* JADX INFO: renamed from: d */
    public final r01 f54154d;

    public p01(b01 b01Var, r01 r01Var, Long l10, String str) {
        this.f54153c = b01Var;
        this.f54154d = r01Var;
        this.f54151a = l10;
        this.f54152b = str;
    }

    @Override // com.google.android.gms.internal.ads.w32
    /* JADX INFO: renamed from: k */
    public final f42 mo54067k() {
        long jLongValue = this.f54151a.longValue();
        r01 r01Var = this.f54154d;
        return g42.m49593a(jLongValue, r01Var.m54908b(), r01Var.m54907a(), this.f54153c, this.f54152b);
    }

    @Override // com.google.android.gms.internal.ads.w32
    /* JADX INFO: renamed from: p */
    public final j42 mo54068p() {
        long jLongValue = this.f54151a.longValue();
        r01 r01Var = this.f54154d;
        return k42.m51645a(jLongValue, r01Var.m54908b(), r01Var.m54907a(), this.f54153c, this.f54152b);
    }
}
