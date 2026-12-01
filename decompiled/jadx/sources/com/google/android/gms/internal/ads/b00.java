package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public enum b00 implements p95 {
    CELLULAR_NETWORK_TYPE_UNSPECIFIED(0),
    TWO_G(1),
    THREE_G(2),
    LTE(4);


    /* JADX INFO: renamed from: f */
    public static final q95<b00> f43158f = new q95<b00>() { // from class: com.google.android.gms.internal.ads.b00.a
    };

    /* JADX INFO: renamed from: a */
    public final int f43160a;

    b00(int i10) {
        this.f43160a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static b00 m46751a(int i10) {
        if (i10 == 0) {
            return CELLULAR_NETWORK_TYPE_UNSPECIFIED;
        }
        if (i10 == 1) {
            return TWO_G;
        }
        if (i10 == 2) {
            return THREE_G;
        }
        if (i10 != 4) {
            return null;
        }
        return LTE;
    }

    /* JADX INFO: renamed from: b */
    public static r95 m46752b() {
        return c00.f44842a;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f43160a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f43160a);
    }
}
