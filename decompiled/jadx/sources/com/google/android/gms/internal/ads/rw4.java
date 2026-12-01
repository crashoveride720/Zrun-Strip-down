package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public enum rw4 implements p95 {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a */
    public final int f55869a;

    rw4(int i10) {
        this.f55869a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static rw4 m55327a(int i10) {
        if (i10 == 0) {
            return UNKNOWN_HASH;
        }
        if (i10 == 1) {
            return SHA1;
        }
        if (i10 == 2) {
            return SHA384;
        }
        if (i10 == 3) {
            return SHA256;
        }
        if (i10 == 4) {
            return SHA512;
        }
        if (i10 != 5) {
            return null;
        }
        return SHA224;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this == UNRECOGNIZED ? x95.m57777a() : this.f55869a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f55869a);
    }
}
