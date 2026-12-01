package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public enum n10 implements p95 {
    UNSPECIFIED(0),
    IN_MEMORY(1);


    /* JADX INFO: renamed from: d */
    public static final q95<n10> f53074d = new q95<n10>() { // from class: com.google.android.gms.internal.ads.n10.a
    };

    /* JADX INFO: renamed from: a */
    public final int f53076a;

    n10(int i10) {
        this.f53076a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static n10 m53232a(int i10) {
        if (i10 == 0) {
            return UNSPECIFIED;
        }
        if (i10 != 1) {
            return null;
        }
        return IN_MEMORY;
    }

    /* JADX INFO: renamed from: b */
    public static r95 m53233b() {
        return o10.f53609a;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f53076a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f53076a);
    }
}
