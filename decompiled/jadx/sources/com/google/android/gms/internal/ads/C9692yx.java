package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yx */
/* JADX INFO: loaded from: classes4.dex */
public final class C9692yx {

    /* JADX INFO: renamed from: a */
    public final long f60590a;

    /* JADX INFO: renamed from: b */
    public final String f60591b;

    /* JADX INFO: renamed from: c */
    public final int f60592c;

    public C9692yx(long j10, String str, int i10) {
        this.f60590a = j10;
        this.f60591b = str;
        this.f60592c = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9692yx)) {
            return false;
        }
        C9692yx c9692yx = (C9692yx) obj;
        return c9692yx.f60590a == this.f60590a && c9692yx.f60592c == this.f60592c;
    }

    public final int hashCode() {
        return (int) this.f60590a;
    }
}
