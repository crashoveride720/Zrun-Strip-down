package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.na */
/* JADX INFO: loaded from: classes4.dex */
public final class C9259na implements Comparable {

    /* JADX INFO: renamed from: a */
    public final long f53207a;

    /* JADX INFO: renamed from: b */
    public final long f53208b;

    /* JADX INFO: renamed from: c */
    public final long f53209c;

    public /* synthetic */ C9259na(long j10, long j11, long j12, byte[] bArr) {
        this.f53207a = j10;
        this.f53208b = j11;
        this.f53209c = j12;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long m53323a() {
        return this.f53207a;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long m53324b() {
        return this.f53208b;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long m53325c() {
        return this.f53209c;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.f53207a, ((C9259na) obj).f53207a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9259na)) {
            return false;
        }
        C9259na c9259na = (C9259na) obj;
        return this.f53207a == c9259na.f53207a && this.f53208b == c9259na.f53208b && this.f53209c == c9259na.f53209c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f53207a), Long.valueOf(this.f53208b), Long.valueOf(this.f53209c));
    }
}
