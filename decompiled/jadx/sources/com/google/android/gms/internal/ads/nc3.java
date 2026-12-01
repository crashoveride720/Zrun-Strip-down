package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class nc3 extends l95 implements sa5 {
    private static final nc3 zzg;
    private int zzb;
    private int zzc;
    private boolean zzd;
    private boolean zzf;
    private String zza = "";
    private String zze = "";

    static {
        nc3 nc3Var = new nc3();
        zzg = nc3Var;
        l95.m52178V(nc3.class, nc3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzg, "\u0004\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0004\u0004\u0007\u0005Ȉ\u0006\u0007", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new nc3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new mc3(bArr);
    }
}
