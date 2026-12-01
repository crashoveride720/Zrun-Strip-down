package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.g9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8998g9 implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final long f48229a;

    public C8998g9(long j10) {
        this.f48229a = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C8998g9.class == obj.getClass() && this.f48229a == ((C8998g9) obj).f48229a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f48229a) + 527;
    }

    public final String toString() {
        long j10 = this.f48229a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 38);
        sb2.append("ThumbnailMetadata: presentationTimeUs=");
        sb2.append(j10);
        return sb2.toString();
    }
}
