package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public enum f10 implements p95 {
    VIDEO_ERROR_CODE_UNSPECIFIED(0),
    OPENGL_RENDERING_FAILED(1),
    CACHE_LOAD_FAILED(2),
    ANDROID_TARGET_API_TOO_LOW(3);


    /* JADX INFO: renamed from: f */
    public static final q95<f10> f47273f = new q95<f10>() { // from class: com.google.android.gms.internal.ads.f10.a
    };

    /* JADX INFO: renamed from: a */
    public final int f47275a;

    f10(int i10) {
        this.f47275a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static f10 m49017a(int i10) {
        if (i10 == 0) {
            return VIDEO_ERROR_CODE_UNSPECIFIED;
        }
        if (i10 == 1) {
            return OPENGL_RENDERING_FAILED;
        }
        if (i10 == 2) {
            return CACHE_LOAD_FAILED;
        }
        if (i10 != 3) {
            return null;
        }
        return ANDROID_TARGET_API_TOO_LOW;
    }

    /* JADX INFO: renamed from: b */
    public static r95 m49018b() {
        return g10.f47827a;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f47275a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f47275a);
    }
}
