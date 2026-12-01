package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ak3 extends vj3 {

    /* JADX INFO: renamed from: a */
    public final String f42815a;

    /* JADX INFO: renamed from: b */
    public final boolean f42816b;

    /* JADX INFO: renamed from: c */
    public final boolean f42817c;

    /* JADX INFO: renamed from: d */
    public final long f42818d;

    /* JADX INFO: renamed from: e */
    public final long f42819e;

    public /* synthetic */ ak3(String str, boolean z10, boolean z11, boolean z12, long j10, boolean z13, long j11, byte[] bArr) {
        this.f42815a = str;
        this.f42816b = z10;
        this.f42817c = z11;
        this.f42818d = j10;
        this.f42819e = j11;
    }

    @Override // com.google.android.gms.internal.ads.vj3
    /* JADX INFO: renamed from: a */
    public final String mo46310a() {
        return this.f42815a;
    }

    @Override // com.google.android.gms.internal.ads.vj3
    /* JADX INFO: renamed from: b */
    public final boolean mo46311b() {
        return this.f42816b;
    }

    @Override // com.google.android.gms.internal.ads.vj3
    /* JADX INFO: renamed from: c */
    public final boolean mo46312c() {
        return this.f42817c;
    }

    @Override // com.google.android.gms.internal.ads.vj3
    /* JADX INFO: renamed from: d */
    public final boolean mo46313d() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.vj3
    /* JADX INFO: renamed from: e */
    public final long mo46314e() {
        return this.f42818d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vj3) {
            vj3 vj3Var = (vj3) obj;
            if (this.f42815a.equals(vj3Var.mo46310a()) && this.f42816b == vj3Var.mo46311b() && this.f42817c == vj3Var.mo46312c()) {
                vj3Var.mo46313d();
                if (this.f42818d == vj3Var.mo46314e()) {
                    vj3Var.mo46315f();
                    if (this.f42819e == vj3Var.mo46316g()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.vj3
    /* JADX INFO: renamed from: f */
    public final boolean mo46315f() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.vj3
    /* JADX INFO: renamed from: g */
    public final long mo46316g() {
        return this.f42819e;
    }

    public final int hashCode() {
        return ((((((((((((this.f42815a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f42816b ? 1237 : 1231)) * 1000003) ^ (true != this.f42817c ? 1237 : 1231)) * 1000003) ^ 1237) * 1000003) ^ ((int) this.f42818d)) * 1000003) ^ 1237) * 1000003) ^ ((int) this.f42819e);
    }

    public final String toString() {
        boolean z10 = this.f42816b;
        int length = String.valueOf(z10).length();
        boolean z11 = this.f42817c;
        int length2 = String.valueOf(z11).length();
        long j10 = this.f42818d;
        int length3 = String.valueOf(j10).length();
        long j11 = this.f42819e;
        int length4 = String.valueOf(j11).length();
        String str = this.f42815a;
        StringBuilder sb2 = new StringBuilder(str.length() + 56 + length + 32 + length2 + 57 + length3 + 61 + length4 + 1);
        sb2.append("AdShield2Options{clientVersion=");
        sb2.append(str);
        sb2.append(", shouldGetAdvertisingId=");
        sb2.append(z10);
        sb2.append(", isGooglePlayServicesAvailable=");
        sb2.append(z11);
        sb2.append(", enableQuerySignalsTimeout=false, querySignalsTimeoutMs=");
        sb2.append(j10);
        sb2.append(", enableQuerySignalsCache=false, querySignalsCacheTtlSeconds=");
        sb2.append(j11);
        sb2.append("}");
        return sb2.toString();
    }
}
