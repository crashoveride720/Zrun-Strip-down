package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class k34 extends s34 {

    /* JADX INFO: renamed from: a */
    public final String f51113a;

    /* JADX INFO: renamed from: b */
    public final String f51114b;

    public /* synthetic */ k34(String str, String str2, byte[] bArr) {
        this.f51113a = str;
        this.f51114b = str2;
    }

    @Override // com.google.android.gms.internal.ads.s34
    /* JADX INFO: renamed from: a */
    public final String mo51607a() {
        return this.f51113a;
    }

    @Override // com.google.android.gms.internal.ads.s34
    /* JADX INFO: renamed from: b */
    public final String mo51608b() {
        return this.f51114b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s34) {
            s34 s34Var = (s34) obj;
            String str = this.f51113a;
            if (str != null ? str.equals(s34Var.mo51607a()) : s34Var.mo51607a() == null) {
                String str2 = this.f51114b;
                if (str2 != null ? str2.equals(s34Var.mo51608b()) : s34Var.mo51608b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f51113a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f51114b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f51113a;
        int length = String.valueOf(str).length();
        String str2 = this.f51114b;
        StringBuilder sb2 = new StringBuilder(length + 50 + String.valueOf(str2).length() + 1);
        sb2.append("OverlayDisplayDismissRequest{sessionToken=");
        sb2.append(str);
        sb2.append(", appId=");
        sb2.append(str2);
        sb2.append("}");
        return sb2.toString();
    }
}
