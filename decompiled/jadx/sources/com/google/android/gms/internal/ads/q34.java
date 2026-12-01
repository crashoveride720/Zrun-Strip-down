package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class q34 extends t44 {

    /* JADX INFO: renamed from: a */
    public final String f54790a;

    /* JADX INFO: renamed from: b */
    public final String f54791b;

    public /* synthetic */ q34(String str, String str2, byte[] bArr) {
        this.f54790a = str;
        this.f54791b = str2;
    }

    @Override // com.google.android.gms.internal.ads.t44
    /* JADX INFO: renamed from: a */
    public final String mo54557a() {
        return this.f54790a;
    }

    @Override // com.google.android.gms.internal.ads.t44
    /* JADX INFO: renamed from: b */
    public final String mo54558b() {
        return this.f54791b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t44) {
            t44 t44Var = (t44) obj;
            String str = this.f54790a;
            if (str != null ? str.equals(t44Var.mo54557a()) : t44Var.mo54557a() == null) {
                String str2 = this.f54791b;
                if (str2 != null ? str2.equals(t44Var.mo54558b()) : t44Var.mo54558b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f54790a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f54791b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f54790a;
        int length = String.valueOf(str).length();
        String str2 = this.f54791b;
        StringBuilder sb2 = new StringBuilder(length + 49 + String.valueOf(str2).length() + 1);
        sb2.append("OverlayDisplayUpdateRequest{sessionToken=");
        sb2.append(str);
        sb2.append(", appId=");
        sb2.append(str2);
        sb2.append("}");
        return sb2.toString();
    }
}
