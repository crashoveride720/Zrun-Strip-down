package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C8912e {

    /* JADX INFO: renamed from: a */
    public final long f46294a;

    /* JADX INFO: renamed from: b */
    public final long f46295b;

    public C8912e(long j10, long j11) {
        this.f46294a = j10;
        this.f46295b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8912e)) {
            return false;
        }
        C8912e c8912e = (C8912e) obj;
        return this.f46294a == c8912e.f46294a && this.f46295b == c8912e.f46295b;
    }

    public final int hashCode() {
        return (((int) this.f46294a) * 31) + ((int) this.f46295b);
    }
}
