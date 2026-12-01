package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class qp3 implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final float f55101a;

    /* JADX INFO: renamed from: b */
    public final float f55102b;

    public qp3(float f10, float f11) {
        boolean z10 = false;
        if (f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f) {
            z10 = true;
        }
        g64.m49631b(z10, "Invalid latitude or longitude");
        this.f55101a = f10;
        this.f55102b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qp3.class == obj.getClass()) {
            qp3 qp3Var = (qp3) obj;
            if (this.f55101a == qp3Var.f55101a && this.f55102b == qp3Var.f55102b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.hashCode(this.f55101a) + 527) * 31) + Float.hashCode(this.f55102b);
    }

    public final String toString() {
        float f10 = this.f55101a;
        int length = String.valueOf(f10).length();
        float f11 = this.f55102b;
        StringBuilder sb2 = new StringBuilder(length + 26 + String.valueOf(f11).length());
        sb2.append("xyz: latitude=");
        sb2.append(f10);
        sb2.append(", longitude=");
        sb2.append(f11);
        return sb2.toString();
    }
}
