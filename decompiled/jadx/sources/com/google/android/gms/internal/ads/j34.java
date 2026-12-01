package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class j34 extends r34 {

    /* JADX INFO: renamed from: a */
    public String f50612a;

    /* JADX INFO: renamed from: b */
    public String f50613b;

    @Override // com.google.android.gms.internal.ads.r34
    /* JADX INFO: renamed from: a */
    public final r34 mo51097a(String str) {
        this.f50612a = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.r34
    /* JADX INFO: renamed from: b */
    public final r34 mo51098b(String str) {
        this.f50613b = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.r34
    /* JADX INFO: renamed from: c */
    public final s34 mo51099c() {
        return new k34(this.f50612a, this.f50613b, null);
    }
}
