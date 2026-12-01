package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public enum l00 implements p95 {
    UNSPECIFIED(0),
    CONNECTING(1),
    CONNECTED(2),
    DISCONNECTING(3),
    DISCONNECTED(4),
    SUSPENDED(5);


    /* JADX INFO: renamed from: h */
    public static final q95<l00> f51756h = new q95<l00>() { // from class: com.google.android.gms.internal.ads.l00.a
    };

    /* JADX INFO: renamed from: a */
    public final int f51758a;

    l00(int i10) {
        this.f51758a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static l00 m52107a(int i10) {
        if (i10 == 0) {
            return UNSPECIFIED;
        }
        if (i10 == 1) {
            return CONNECTING;
        }
        if (i10 == 2) {
            return CONNECTED;
        }
        if (i10 == 3) {
            return DISCONNECTING;
        }
        if (i10 == 4) {
            return DISCONNECTED;
        }
        if (i10 != 5) {
            return null;
        }
        return SUSPENDED;
    }

    /* JADX INFO: renamed from: b */
    public static r95 m52108b() {
        return m00.f52348a;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f51758a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f51758a);
    }
}
