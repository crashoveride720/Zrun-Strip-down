package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class v20 extends l95<v20, s20> implements sa5 {
    public static final int zza = 5;
    public static final int zzb = 6;
    public static final int zzc = 7;
    public static final int zzd = 8;
    private static final v20 zzj;
    private int zze;
    private int zzf;
    private z00 zzg;
    private String zzh = "";
    private String zzi = "";

    static {
        v20 v20Var = new v20();
        zzj = v20Var;
        l95.m52178V(v20.class, v20Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzj, "\u0004\u0004\u0000\u0001\u0005\b\u0004\u0000\u0000\u0000\u0005᠌\u0000\u0006ဉ\u0001\u0007ဈ\u0002\bဈ\u0003", new Object[]{"zze", "zzf", t20.m55946b(), "zzg", "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new v20();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new s20(bArr);
    }
}
