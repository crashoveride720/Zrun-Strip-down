package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class sa3 extends l95 implements sa5 {
    private static final sa3 zzg;
    private long zza;
    private t95 zzb = l95.m52186t();
    private w95 zzc = l95.m52190x();
    private w95 zzd = l95.m52190x();
    private w95 zze = l95.m52190x();
    private w95 zzf = l95.m52190x();

    static {
        sa3 sa3Var = new sa3();
        zzg = sa3Var;
        l95.m52178V(sa3.class, sa3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzg, "\u0004\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0005\u0000\u0001\u0002\u0002,\u0003Ț\u0004Ț\u0005Ț\u0006Ț", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new sa3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ra3(bArr);
    }
}
