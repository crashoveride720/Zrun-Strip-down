package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qv */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC9392qv implements p95 {
    UNSUPPORTED(0),
    ARM7(2),
    X86(4),
    ARM64(5),
    X86_64(6),
    RISCV64(7),
    UNKNOWN(999);


    /* JADX INFO: renamed from: a */
    public final int f55198a;

    EnumC9392qv(int i10) {
        this.f55198a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC9392qv m54860a(int i10) {
        if (i10 == 0) {
            return UNSUPPORTED;
        }
        if (i10 == 2) {
            return ARM7;
        }
        if (i10 == 999) {
            return UNKNOWN;
        }
        if (i10 == 4) {
            return X86;
        }
        if (i10 == 5) {
            return ARM64;
        }
        if (i10 == 6) {
            return X86_64;
        }
        if (i10 != 7) {
            return null;
        }
        return RISCV64;
    }

    /* JADX INFO: renamed from: b */
    public static r95 m54861b() {
        return C9355pv.f54660a;
    }

    @Override // com.google.android.gms.internal.ads.p95
    /* JADX INFO: renamed from: k */
    public final int mo46754k() {
        return this.f55198a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f55198a);
    }
}
