package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class j20 extends l95<j20, i20> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final j20 zzf;
    private int zzc;
    private int zzd;
    private t00 zze;

    static {
        j20 j20Var = new j20();
        zzf = j20Var;
        l95.m52178V(j20.class, j20Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzc", "zzd", g20.m49553b(), "zze"});
        }
        if (iOrdinal == 3) {
            return new j20();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new i20(bArr);
    }
}
