package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.da */
/* JADX INFO: loaded from: classes4.dex */
public final class C8887da {

    /* JADX INFO: renamed from: a */
    public final long f45782a;

    /* JADX INFO: renamed from: b */
    public final long f45783b;

    /* JADX INFO: renamed from: c */
    public final int f45784c;

    public C8887da(long j10, long j11, int i10) {
        g64.m49630a(j10 < j11);
        this.f45782a = j10;
        this.f45783b = j11;
        this.f45784c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8887da.class == obj.getClass()) {
            C8887da c8887da = (C8887da) obj;
            if (this.f45782a == c8887da.f45782a && this.f45783b == c8887da.f45783b && this.f45784c == c8887da.f45784c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f45782a), Long.valueOf(this.f45783b), Integer.valueOf(this.f45784c));
    }

    public final String toString() {
        Object[] objArr = {Long.valueOf(this.f45782a), Long.valueOf(this.f45783b), Integer.valueOf(this.f45784c)};
        String str = m93.f52494a;
        return String.format(Locale.US, "Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", objArr);
    }
}
