package com.google.android.gms.internal.ads;

import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class vl3 extends bm3 {

    /* JADX INFO: renamed from: a */
    public String f58561a;

    /* JADX INFO: renamed from: b */
    public byte f58562b;

    /* JADX INFO: renamed from: c */
    public int f58563c;

    /* JADX INFO: renamed from: d */
    public int f58564d;

    @Override // com.google.android.gms.internal.ads.bm3
    /* JADX INFO: renamed from: a */
    public final bm3 mo47065a(boolean z10) {
        this.f58562b = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.bm3
    /* JADX INFO: renamed from: b */
    public final cm3 mo47066b() {
        if (this.f58562b == 1 && this.f58561a != null && this.f58563c != 0 && this.f58564d != 0) {
            return new wl3(this.f58561a, false, this.f58563c, null, this.f58564d, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f58561a == null) {
            sb2.append(" fileOwner");
        }
        if (this.f58562b == 0) {
            sb2.append(" hasDifferentDmaOwner");
        }
        if (this.f58563c == 0) {
            sb2.append(" fileChecks");
        }
        if (this.f58564d == 0) {
            sb2.append(" filePurpose");
        }
        C18248r0.m88772a("Missing required properties:".concat(sb2.toString()));
        return null;
    }

    @Override // com.google.android.gms.internal.ads.bm3
    /* JADX INFO: renamed from: c */
    public final bm3 mo47067c(int i10) {
        this.f58563c = i10;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.bm3
    /* JADX INFO: renamed from: d */
    public final bm3 mo47068d(int i10) {
        this.f58564d = 1;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final bm3 m57012e(String str) {
        this.f58561a = "";
        return this;
    }
}
