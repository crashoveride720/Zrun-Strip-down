package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.d9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8886d9 implements InterfaceC8848c9 {

    /* JADX INFO: renamed from: a */
    public final long f45776a;

    /* JADX INFO: renamed from: b */
    public final long f45777b;

    /* JADX INFO: renamed from: c */
    public final boolean f45778c;

    /* JADX INFO: renamed from: d */
    public final ox5 f45779d;

    public C8886d9(long j10, long j11, boolean z10, ox5 ox5Var) {
        boolean z11 = true;
        if (j10 != -9223372036854775807L && j11 != -9223372036854775807L && j10 > j11) {
            z11 = false;
        }
        g64.m49630a(z11);
        this.f45776a = j10;
        this.f45777b = j11;
        this.f45778c = z10;
        this.f45779d = ox5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8886d9.class == obj.getClass()) {
            C8886d9 c8886d9 = (C8886d9) obj;
            if (this.f45776a == c8886d9.f45776a && this.f45777b == c8886d9.f45777b && this.f45778c == c8886d9.f45778c && Objects.equals(this.f45779d, c8886d9.f45779d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((Long.hashCode(this.f45776a) + 527) * 31) + Long.hashCode(this.f45777b);
        ox5 ox5Var = this.f45779d;
        return (((iHashCode * 31) + (this.f45778c ? 1 : 0)) * 31) + (ox5Var != null ? ox5Var.hashCode() : 0);
    }

    public final String toString() {
        String string;
        long j10 = this.f45776a;
        Object objValueOf = j10 == -9223372036854775807L ? "UNSET" : Long.valueOf(j10);
        long j11 = this.f45777b;
        String string2 = objValueOf.toString();
        if (j11 == -9223372036854775807L) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j11).length() + 12);
            sb2.append(", endTimeMs=");
            sb2.append(j11);
            string = sb2.toString();
        }
        boolean z10 = this.f45778c;
        ox5 ox5Var = this.f45779d;
        String strConcat = ox5Var == null ? "" : ", title=".concat(ox5Var.toString());
        String str = true == z10 ? ", hidden" : "";
        StringBuilder sb3 = new StringBuilder(string2.length() + 21 + string.length() + str.length() + strConcat.length());
        sb3.append("Chapter: startTimeMs=");
        sb3.append(string2);
        sb3.append(string);
        sb3.append(str);
        sb3.append(strConcat);
        return sb3.toString();
    }
}
