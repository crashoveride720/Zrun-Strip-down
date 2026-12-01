package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cw */
/* JADX INFO: loaded from: classes4.dex */
public final class C8871cw extends l95 implements sa5 {
    private static final C8871cw zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        C8871cw c8871cw = new C8871cw();
        zzd = c8871cw;
        l95.m52178V(C8871cw.class, c8871cw);
    }

    /* JADX INFO: renamed from: h0 */
    public static C8871cw m47964h0() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new C8871cw();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C8835bw(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m47966f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m47967g0() {
        return this.zzc;
    }
}
