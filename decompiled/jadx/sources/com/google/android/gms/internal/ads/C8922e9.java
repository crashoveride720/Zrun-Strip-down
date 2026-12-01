package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.e9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8922e9 implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final long f46823a;

    /* JADX INFO: renamed from: b */
    public final long f46824b;

    /* JADX INFO: renamed from: c */
    public final long f46825c;

    /* JADX INFO: renamed from: d */
    public final long f46826d;

    /* JADX INFO: renamed from: e */
    public final long f46827e;

    public C8922e9(long j10, long j11, long j12, long j13, long j14) {
        this.f46823a = j10;
        this.f46824b = j11;
        this.f46825c = j12;
        this.f46826d = j13;
        this.f46827e = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8922e9.class == obj.getClass()) {
            C8922e9 c8922e9 = (C8922e9) obj;
            if (this.f46823a == c8922e9.f46823a && this.f46824b == c8922e9.f46824b && this.f46825c == c8922e9.f46825c && this.f46826d == c8922e9.f46826d && this.f46827e == c8922e9.f46827e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((Long.hashCode(this.f46823a) + 527) * 31) + Long.hashCode(this.f46824b)) * 31) + Long.hashCode(this.f46825c)) * 31) + Long.hashCode(this.f46826d)) * 31) + Long.hashCode(this.f46827e);
    }

    public final String toString() {
        long j10 = this.f46823a;
        int length = String.valueOf(j10).length();
        long j11 = this.f46824b;
        int length2 = String.valueOf(j11).length();
        long j12 = this.f46825c;
        int length3 = String.valueOf(j12).length();
        long j13 = this.f46826d;
        int length4 = String.valueOf(j13).length();
        long j14 = this.f46827e;
        StringBuilder sb2 = new StringBuilder(length + 54 + length2 + 31 + length3 + 21 + length4 + 12 + String.valueOf(j14).length());
        sb2.append("Motion photo metadata: photoStartPosition=");
        sb2.append(j10);
        sb2.append(", photoSize=");
        sb2.append(j11);
        sb2.append(", photoPresentationTimestampUs=");
        sb2.append(j12);
        sb2.append(", videoStartPosition=");
        sb2.append(j13);
        sb2.append(", videoSize=");
        sb2.append(j14);
        return sb2.toString();
    }
}
