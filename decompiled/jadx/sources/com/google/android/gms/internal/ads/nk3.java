package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public enum nk3 implements p95 {
    BLOCKED_REASON_UNKNOWN(1),
    BLOCKED_REASON_BACKGROUND(2);


    /* JADX INFO: renamed from: a */
    public final int f53383a;

    nk3(int i10) {
        this.f53383a = i10;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f53383a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f53383a);
    }
}
