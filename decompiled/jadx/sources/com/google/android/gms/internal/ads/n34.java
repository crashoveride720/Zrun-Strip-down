package com.google.android.gms.internal.ads;

import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class n34 extends p44 {

    /* JADX INFO: renamed from: a */
    public int f53096a;

    /* JADX INFO: renamed from: b */
    public String f53097b;

    /* JADX INFO: renamed from: c */
    public int f53098c;

    /* JADX INFO: renamed from: d */
    public Boolean f53099d;

    /* JADX INFO: renamed from: e */
    public byte f53100e;

    @Override // com.google.android.gms.internal.ads.p44
    /* JADX INFO: renamed from: a */
    public final p44 mo53260a(int i10) {
        this.f53096a = i10;
        this.f53100e = (byte) (this.f53100e | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.p44
    /* JADX INFO: renamed from: b */
    public final p44 mo53261b(String str) {
        this.f53097b = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.p44
    /* JADX INFO: renamed from: c */
    public final p44 mo53262c(int i10) {
        this.f53098c = i10;
        this.f53100e = (byte) (this.f53100e | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.p44
    /* JADX INFO: renamed from: d */
    public final p44 mo53263d(Boolean bool) {
        this.f53099d = bool;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.p44
    /* JADX INFO: renamed from: e */
    public final q44 mo53264e() {
        if (this.f53100e == 3) {
            return new o34(this.f53096a, this.f53097b, this.f53098c, this.f53099d, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f53100e & 1) == 0) {
            sb2.append(" statusCode");
        }
        if ((this.f53100e & 2) == 0) {
            sb2.append(" uiMode");
        }
        C18248r0.m88772a("Missing required properties:".concat(sb2.toString()));
        return null;
    }
}
