package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ye5 extends l95 implements sa5 {
    private static final ye5 zzf;
    private int zza;
    private String zzb = "";
    private w95 zzc = l95.m52190x();
    private w95 zzd = l95.m52190x();
    private String zze = "";

    static {
        ye5 ye5Var = new ye5();
        zzf = ye5Var;
        l95.m52178V(ye5.class, ye5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001a\u0003\u001a\u0004ဈ\u0001", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new ye5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new xe5(bArr);
    }
}
