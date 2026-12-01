package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ox5 {

    /* JADX INFO: renamed from: a */
    public final String f54109a;

    /* JADX INFO: renamed from: b */
    public final String f54110b;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public ox5(String str, String str2) {
        this.f54109a = m93.m52688I(str);
        this.f54110b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ox5.class == obj.getClass()) {
            ox5 ox5Var = (ox5) obj;
            if (Objects.equals(this.f54109a, ox5Var.f54109a) && Objects.equals(this.f54110b, ox5Var.f54110b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f54110b.hashCode() * 31;
        String str = this.f54109a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f54109a;
        int length = String.valueOf(str).length();
        String str2 = this.f54110b;
        StringBuilder sb2 = new StringBuilder(length + 10 + String.valueOf(str2).length() + 3);
        sb2.append("{ lang=");
        sb2.append(str);
        sb2.append(", '");
        sb2.append(str2);
        sb2.append("' }");
        return sb2.toString();
    }
}
