package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ag5 extends l95 implements sa5 {
    private static final ag5 zze;
    private int zza;
    private String zzb = "";
    private boolean zzc;
    private boolean zzd;

    static {
        ag5 ag5Var = new ag5();
        zze = ag5Var;
        l95.m52178V(ag5.class, ag5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new ag5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zf5(bArr);
    }
}
