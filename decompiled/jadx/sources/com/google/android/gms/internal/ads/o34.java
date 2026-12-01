package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class o34 extends q44 {

    /* JADX INFO: renamed from: a */
    public final int f53650a;

    /* JADX INFO: renamed from: b */
    public final String f53651b;

    /* JADX INFO: renamed from: c */
    public final int f53652c;

    /* JADX INFO: renamed from: d */
    public final Boolean f53653d;

    public /* synthetic */ o34(int i10, String str, int i11, Boolean bool, byte[] bArr) {
        this.f53650a = i10;
        this.f53651b = str;
        this.f53652c = i11;
        this.f53653d = bool;
    }

    @Override // com.google.android.gms.internal.ads.q44
    /* JADX INFO: renamed from: a */
    public final int mo53722a() {
        return this.f53650a;
    }

    @Override // com.google.android.gms.internal.ads.q44
    /* JADX INFO: renamed from: b */
    public final String mo53723b() {
        return this.f53651b;
    }

    @Override // com.google.android.gms.internal.ads.q44
    /* JADX INFO: renamed from: c */
    public final int mo53724c() {
        return this.f53652c;
    }

    @Override // com.google.android.gms.internal.ads.q44
    /* JADX INFO: renamed from: d */
    public final Boolean mo53725d() {
        return this.f53653d;
    }

    public final boolean equals(Object obj) {
        String str;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (obj instanceof q44) {
            q44 q44Var = (q44) obj;
            if (this.f53650a == q44Var.mo53722a() && ((str = this.f53651b) != null ? str.equals(q44Var.mo53723b()) : q44Var.mo53723b() == null) && this.f53652c == q44Var.mo53724c() && ((bool = this.f53653d) != null ? bool.equals(q44Var.mo53725d()) : q44Var.mo53725d() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f53651b;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i10 = this.f53650a;
        int i11 = this.f53652c;
        Boolean bool = this.f53653d;
        return ((((iHashCode ^ ((i10 ^ 1000003) * 1000003)) * 1000003) ^ i11) * 1000003) ^ (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        int i10 = this.f53650a;
        int length = String.valueOf(i10).length();
        String str = this.f53651b;
        int length2 = String.valueOf(str).length();
        int i11 = this.f53652c;
        int length3 = String.valueOf(i11).length();
        Boolean bool = this.f53653d;
        StringBuilder sb2 = new StringBuilder(length + 46 + length2 + 9 + length3 + 17 + String.valueOf(bool).length() + 1);
        sb2.append("OverlayDisplayState{statusCode=");
        sb2.append(i10);
        sb2.append(", sessionToken=");
        sb2.append(str);
        sb2.append(", uiMode=");
        sb2.append(i11);
        sb2.append(", userInteracted=");
        sb2.append(bool);
        sb2.append("}");
        return sb2.toString();
    }
}
