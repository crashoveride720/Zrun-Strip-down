package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class m32 extends r32 {

    /* JADX INFO: renamed from: a */
    public final long f52401a;

    /* JADX INFO: renamed from: b */
    public final int f52402b;

    public /* synthetic */ m32(long j10, int i10, byte[] bArr) {
        this.f52401a = j10;
        this.f52402b = i10;
    }

    @Override // com.google.android.gms.internal.ads.r32
    /* JADX INFO: renamed from: a */
    public final long mo52612a() {
        return this.f52401a;
    }

    @Override // com.google.android.gms.internal.ads.r32
    /* JADX INFO: renamed from: b */
    public final int mo52613b() {
        return this.f52402b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r32) {
            r32 r32Var = (r32) obj;
            if (this.f52401a == r32Var.mo52612a() && this.f52402b == r32Var.mo52613b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f52401a;
        return ((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f52402b;
    }

    public final String toString() {
        long j10 = this.f52401a;
        int length = String.valueOf(j10).length();
        int i10 = this.f52402b;
        StringBuilder sb2 = new StringBuilder(length + 34 + String.valueOf(i10).length() + 1);
        sb2.append("OnDeviceStorageKey{id=");
        sb2.append(j10);
        sb2.append(", eventType=");
        sb2.append(i10);
        sb2.append("}");
        return sb2.toString();
    }
}
