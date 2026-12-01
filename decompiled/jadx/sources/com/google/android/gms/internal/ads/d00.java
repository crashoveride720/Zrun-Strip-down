package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public enum d00 implements p95 {
    NETWORKTYPE_UNSPECIFIED(0),
    CELL(1),
    WIFI(2);


    /* JADX INFO: renamed from: e */
    public static final q95<d00> f45640e = new q95<d00>() { // from class: com.google.android.gms.internal.ads.d00.a
    };

    /* JADX INFO: renamed from: a */
    public final int f45642a;

    d00(int i10) {
        this.f45642a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static d00 m47996a(int i10) {
        if (i10 == 0) {
            return NETWORKTYPE_UNSPECIFIED;
        }
        if (i10 == 1) {
            return CELL;
        }
        if (i10 != 2) {
            return null;
        }
        return WIFI;
    }

    /* JADX INFO: renamed from: b */
    public static r95 m47997b() {
        return e00.f46297a;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f45642a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f45642a);
    }
}
