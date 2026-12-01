package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class v10 extends l95<v10, u10> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final v10 zzl;
    private int zzf;
    private int zzg = 1000;
    private h10 zzh;
    private int zzi;
    private int zzj;
    private int zzk;

    static {
        v10 v10Var = new v10();
        zzl = v10Var;
        l95.m52178V(v10.class, v10Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzl, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzf", "zzg", w20.m57233b(), "zzh", "zzi", "zzj", "zzk"});
        }
        if (iOrdinal == 3) {
            return new v10();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new u10(bArr);
    }
}
