package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class r00 extends l95<r00, q00> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final r00 zzf;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        r00 r00Var = new r00();
        zzf = r00Var;
        l95.m52178V(r00.class, r00Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new r00();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new q00(bArr);
    }
}
