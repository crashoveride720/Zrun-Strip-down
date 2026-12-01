package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.fa */
/* JADX INFO: loaded from: classes4.dex */
public final class C8961fa implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final float f47441a;

    /* JADX INFO: renamed from: b */
    public final int f47442b;

    public C8961fa(float f10, int i10) {
        this.f47441a = f10;
        this.f47442b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8961fa.class == obj.getClass()) {
            C8961fa c8961fa = (C8961fa) obj;
            if (this.f47441a == c8961fa.f47441a && this.f47442b == c8961fa.f47442b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.hashCode(this.f47441a) + 527) * 31) + this.f47442b;
    }

    public final String toString() {
        float f10 = this.f47441a;
        int length = String.valueOf(f10).length();
        int i10 = this.f47442b;
        StringBuilder sb2 = new StringBuilder(length + 47 + String.valueOf(i10).length());
        sb2.append("smta: captureFrameRate=");
        sb2.append(f10);
        sb2.append(", svcTemporalLayerCount=");
        sb2.append(i10);
        return sb2.toString();
    }
}
