package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class p34 extends s44 {

    /* JADX INFO: renamed from: a */
    public String f54199a;

    /* JADX INFO: renamed from: b */
    public String f54200b;

    @Override // com.google.android.gms.internal.ads.s44
    /* JADX INFO: renamed from: a */
    public final s44 mo54101a(String str) {
        this.f54199a = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.s44
    /* JADX INFO: renamed from: b */
    public final s44 mo54102b(String str) {
        this.f54200b = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.s44
    /* JADX INFO: renamed from: c */
    public final t44 mo54103c() {
        return new q34(this.f54199a, this.f54200b, null);
    }
}
