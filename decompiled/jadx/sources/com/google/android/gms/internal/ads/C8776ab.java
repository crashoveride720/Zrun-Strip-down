package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ab */
/* JADX INFO: loaded from: classes4.dex */
public final class C8776ab {

    /* JADX INFO: renamed from: a */
    public final int f42657a;

    /* JADX INFO: renamed from: b */
    public final int f42658b;

    /* JADX INFO: renamed from: c */
    public final float f42659c;

    public C8776ab(int i10, int i11, float f10) {
        this.f42657a = i10;
        this.f42658b = i11;
        this.f42659c = f10;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C8776ab m46141a(int i10) {
        int i11 = i10 >> 13;
        if (i11 == 0) {
            return null;
        }
        return new C8776ab(i11, (i10 >> 10) & 7, ((i10 & 511) * ((i10 & 512) != 0 ? -1 : 1)) / 10.0f);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8776ab)) {
            return false;
        }
        C8776ab c8776ab = (C8776ab) obj;
        return this.f42657a == c8776ab.f42657a && this.f42658b == c8776ab.f42658b && Float.compare(this.f42659c, c8776ab.f42659c) == 0;
    }

    public final int hashCode() {
        return (((this.f42657a * 31) + this.f42658b) * 31) + Float.hashCode(this.f42659c);
    }

    public final String toString() {
        int i10 = this.f42657a;
        int length = String.valueOf(i10).length();
        int i11 = this.f42658b;
        int length2 = String.valueOf(i11).length();
        float f10 = this.f42659c;
        StringBuilder sb2 = new StringBuilder(length + 28 + length2 + 7 + String.valueOf(f10).length() + 1);
        sb2.append("GainField{name=");
        sb2.append(i10);
        sb2.append(", originator=");
        sb2.append(i11);
        sb2.append(", gain=");
        sb2.append(f10);
        sb2.append("}");
        return sb2.toString();
    }
}
