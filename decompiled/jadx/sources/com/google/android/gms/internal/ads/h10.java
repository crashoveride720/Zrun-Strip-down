package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class h10 extends l95<h10, e10> implements sa5 {
    public static final int zza = 1;
    private static final h10 zzd;
    private int zzb;
    private int zzc;

    static {
        h10 h10Var = new h10();
        zzd = h10Var;
        l95.m52178V(h10.class, h10Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zzc", f10.m49018b()});
        }
        if (iOrdinal == 3) {
            return new h10();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new e10(bArr);
    }
}
