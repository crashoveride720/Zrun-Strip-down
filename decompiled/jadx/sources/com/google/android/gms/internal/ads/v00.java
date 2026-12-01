package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class v00 extends l95<v00, u00> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final v00 zzh;
    private int zzd;
    private String zze = "";
    private int zzf;
    private x00 zzg;

    static {
        v00 v00Var = new v00();
        zzh = v00Var;
        l95.m52178V(v00.class, v00Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", w20.m57233b(), "zzg"});
        }
        if (iOrdinal == 3) {
            return new v00();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new u00(bArr);
    }
}
