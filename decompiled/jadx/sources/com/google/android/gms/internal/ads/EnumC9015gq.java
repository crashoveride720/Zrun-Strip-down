package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gq */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC9015gq implements p95 {
    ENUM_FALSE(0),
    ENUM_TRUE(1),
    ENUM_FAILURE(2),
    ENUM_UNKNOWN(1000);


    /* JADX INFO: renamed from: a */
    public final int f48464a;

    EnumC9015gq(int i10) {
        this.f48464a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC9015gq m49834a(int i10) {
        if (i10 == 0) {
            return ENUM_FALSE;
        }
        if (i10 == 1) {
            return ENUM_TRUE;
        }
        if (i10 == 2) {
            return ENUM_FAILURE;
        }
        if (i10 != 1000) {
            return null;
        }
        return ENUM_UNKNOWN;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f48464a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f48464a);
    }
}
