package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public enum t20 implements p95 {
    PLATFORM_UNSPECIFIED(0),
    IOS(1),
    ANDROID(2);


    /* JADX INFO: renamed from: e */
    public static final q95<t20> f56750e = new q95<t20>() { // from class: com.google.android.gms.internal.ads.t20.a
    };

    /* JADX INFO: renamed from: a */
    public final int f56752a;

    t20(int i10) {
        this.f56752a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static t20 m55945a(int i10) {
        if (i10 == 0) {
            return PLATFORM_UNSPECIFIED;
        }
        if (i10 == 1) {
            return IOS;
        }
        if (i10 != 2) {
            return null;
        }
        return ANDROID;
    }

    /* JADX INFO: renamed from: b */
    public static r95 m55946b() {
        return u20.f57753a;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f56752a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f56752a);
    }
}
