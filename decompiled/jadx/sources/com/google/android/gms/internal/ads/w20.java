package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public enum w20 implements p95 {
    ENUM_FALSE(0),
    ENUM_TRUE(1),
    ENUM_UNKNOWN(1000);


    /* JADX INFO: renamed from: e */
    public static final q95<w20> f58878e = new q95<w20>() { // from class: com.google.android.gms.internal.ads.w20.a
    };

    /* JADX INFO: renamed from: a */
    public final int f58880a;

    w20(int i10) {
        this.f58880a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static w20 m57232a(int i10) {
        if (i10 == 0) {
            return ENUM_FALSE;
        }
        if (i10 == 1) {
            return ENUM_TRUE;
        }
        if (i10 != 1000) {
            return null;
        }
        return ENUM_UNKNOWN;
    }

    /* JADX INFO: renamed from: b */
    public static r95 m57233b() {
        return x20.f59497a;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f58880a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f58880a);
    }
}
