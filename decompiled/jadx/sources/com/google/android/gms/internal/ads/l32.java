package com.google.android.gms.internal.ads;

import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class l32 extends q32 {

    /* JADX INFO: renamed from: a */
    public long f51794a;

    /* JADX INFO: renamed from: b */
    public int f51795b;

    /* JADX INFO: renamed from: c */
    public byte f51796c;

    @Override // com.google.android.gms.internal.ads.q32
    /* JADX INFO: renamed from: a */
    public final q32 mo52129a(long j10) {
        this.f51794a = j10;
        this.f51796c = (byte) (this.f51796c | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.q32
    /* JADX INFO: renamed from: b */
    public final q32 mo52130b(int i10) {
        this.f51795b = i10;
        this.f51796c = (byte) (this.f51796c | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.q32
    /* JADX INFO: renamed from: c */
    public final r32 mo52131c() {
        if (this.f51796c == 3) {
            return new m32(this.f51794a, this.f51795b, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f51796c & 1) == 0) {
            sb2.append(" id");
        }
        if ((this.f51796c & 2) == 0) {
            sb2.append(" eventType");
        }
        C18248r0.m88772a("Missing required properties:".concat(sb2.toString()));
        return null;
    }
}
