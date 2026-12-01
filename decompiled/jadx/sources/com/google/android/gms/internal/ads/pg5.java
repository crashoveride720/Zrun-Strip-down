package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class pg5 extends l95 implements sa5 {
    private static final pg5 zzj;
    private int zza;
    private xf5 zzh;
    private String zzb = "";
    private String zzc = "";
    private w95 zzd = l95.m52190x();
    private w95 zze = l95.m52190x();
    private w95 zzf = l95.m52190x();
    private int zzg = -1;
    private String zzi = "";

    static {
        pg5 pg5Var = new pg5();
        zzj = pg5Var;
        l95.m52178V(pg5.class, pg5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzj, "\u0001\b\u0000\u0001\u0001\n\b\u0000\u0003\u0000\u0001ဈ\u0001\u0002\u001b\u0003\u001b\u0004င\u0002\u0005ဈ\u0000\b\u001b\tဈ\u0004\nဉ\u0003", new Object[]{"zza", "zzc", "zzd", bg5.class, "zze", ig5.class, "zzg", "zzb", "zzf", wg5.class, "zzi", "zzh"});
        }
        if (iOrdinal == 3) {
            return new pg5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new og5(bArr);
    }
}
