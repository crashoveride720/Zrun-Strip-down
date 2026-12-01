package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.k9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9145k9 implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final int f51234a;

    /* JADX INFO: renamed from: b */
    public final String f51235b;

    /* JADX INFO: renamed from: c */
    public final String f51236c;

    /* JADX INFO: renamed from: d */
    public final String f51237d;

    /* JADX INFO: renamed from: e */
    public final boolean f51238e;

    /* JADX INFO: renamed from: f */
    public final int f51239f;

    public C9145k9(int i10, String str, String str2, String str3, boolean z10, int i11) {
        boolean z11 = true;
        if (i11 != -1 && i11 <= 0) {
            z11 = false;
        }
        g64.m49630a(z11);
        this.f51234a = i10;
        this.f51235b = str;
        this.f51236c = str2;
        this.f51237d = str3;
        this.f51238e = z10;
        this.f51239f = i11;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9486td
    /* JADX INFO: renamed from: a */
    public final void mo46891a(C9409rb c9409rb) {
        String str = this.f51236c;
        if (str != null) {
            c9409rb.m55051U(str);
        }
        String str2 = this.f51235b;
        if (str2 != null) {
            c9409rb.m55050T(str2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9145k9.class == obj.getClass()) {
            C9145k9 c9145k9 = (C9145k9) obj;
            if (this.f51234a == c9145k9.f51234a && Objects.equals(this.f51235b, c9145k9.f51235b) && Objects.equals(this.f51236c, c9145k9.f51236c) && Objects.equals(this.f51237d, c9145k9.f51237d) && this.f51238e == c9145k9.f51238e && this.f51239f == c9145k9.f51239f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f51235b;
        int iHashCode = str != null ? str.hashCode() : 0;
        int i10 = this.f51234a;
        String str2 = this.f51236c;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        int i11 = ((i10 + 527) * 31) + iHashCode;
        String str3 = this.f51237d;
        return (((((((i11 * 31) + iHashCode2) * 31) + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f51238e ? 1 : 0)) * 31) + this.f51239f;
    }

    public final String toString() {
        String str = this.f51236c;
        int length = String.valueOf(str).length();
        String str2 = this.f51235b;
        int length2 = String.valueOf(str2).length();
        int i10 = this.f51234a;
        int length3 = String.valueOf(i10).length();
        int i11 = this.f51239f;
        StringBuilder sb2 = new StringBuilder(length + 28 + length2 + 11 + length3 + 19 + String.valueOf(i11).length());
        sb2.append("IcyHeaders: name=\"");
        sb2.append(str);
        sb2.append("\", genre=\"");
        sb2.append(str2);
        sb2.append("\", bitrate=");
        sb2.append(i10);
        sb2.append(", metadataInterval=");
        sb2.append(i11);
        return sb2.toString();
    }
}
