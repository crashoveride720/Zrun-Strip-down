package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class j10 extends l95<j10, i10> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final j10 zzj;
    private int zze;
    private z00 zzf;
    private int zzg = 1000;
    private h10 zzh;
    private x00 zzi;

    static {
        j10 j10Var = new j10();
        zzj = j10Var;
        l95.m52178V(j10.class, j10Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzj, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zze", "zzf", "zzg", w20.m57233b(), "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new j10();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new i10(bArr);
    }
}
