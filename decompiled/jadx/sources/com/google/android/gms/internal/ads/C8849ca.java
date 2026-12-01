package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ca */
/* JADX INFO: loaded from: classes4.dex */
public final class C8849ca extends C9594w9 {

    /* JADX INFO: renamed from: b */
    public final String f45188b;

    /* JADX INFO: renamed from: c */
    public final String f45189c;

    public C8849ca(String str, String str2, String str3) {
        super(str);
        this.f45188b = str2;
        this.f45189c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8849ca.class == obj.getClass()) {
            C8849ca c8849ca = (C8849ca) obj;
            if (this.f58970a.equals(c8849ca.f58970a) && Objects.equals(this.f45188b, c8849ca.f45188b) && Objects.equals(this.f45189c, c8849ca.f45189c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f58970a.hashCode() + 527;
        String str = this.f45188b;
        return (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31) + this.f45189c.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.C9594w9
    public final String toString() {
        String str = this.f58970a;
        int length = String.valueOf(str).length();
        String str2 = this.f45189c;
        StringBuilder sb2 = new StringBuilder(length + 6 + str2.length());
        sb2.append(str);
        sb2.append(": url=");
        sb2.append(str2);
        return sb2.toString();
    }
}
