package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.f7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8958f7 {

    /* JADX INFO: renamed from: c */
    public static final C8958f7 f47379c = new C8958f7(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f47380a;

    /* JADX INFO: renamed from: b */
    public final long f47381b;

    public C8958f7(long j10, long j11) {
        this.f47380a = j10;
        this.f47381b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8958f7.class == obj.getClass()) {
            C8958f7 c8958f7 = (C8958f7) obj;
            if (this.f47380a == c8958f7.f47380a && this.f47381b == c8958f7.f47381b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f47380a) * 31) + ((int) this.f47381b);
    }

    public final String toString() {
        long j10 = this.f47380a;
        int length = String.valueOf(j10).length();
        long j11 = this.f47381b;
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(j11).length() + 1);
        sb2.append("[timeUs=");
        sb2.append(j10);
        sb2.append(", position=");
        sb2.append(j11);
        sb2.append("]");
        return sb2.toString();
    }
}
