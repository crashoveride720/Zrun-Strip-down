package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ng5 extends l95 implements sa5 {
    private static final ng5 zzl;
    private int zza;
    private long zzd;
    private pg5 zzi;
    private rg5 zzj;
    private f65 zzk;
    private c85 zzb = c85.f45180b;
    private t95 zzc = l95.m52186t();
    private t95 zze = l95.m52186t();
    private w95 zzf = l95.m52190x();
    private String zzg = "";
    private w95 zzh = l95.m52190x();

    static {
        ng5 ng5Var = new ng5();
        zzl = ng5Var;
        l95.m52178V(ng5.class, ng5Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static ng5 m53470f0(byte[] bArr, t85 t85Var) throws ca5 {
        return (ng5) l95.m52173D(zzl, bArr, t85Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzl, "\u0001\n\u0000\u0001\u0001\u000f\n\u0000\u0004\u0000\u0001'\u0002ဂ\u0001\u0003'\u0004\u001b\u0005ဉ\u0003\u0007ဈ\u0002\tဉ\u0004\n\u001a\rည\u0000\u000fဉ\u0005", new Object[]{"zza", "zzc", "zzd", "zze", "zzh", bg5.class, "zzi", "zzg", "zzj", "zzf", "zzb", "zzk"});
        }
        if (iOrdinal == 3) {
            return new ng5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new mg5(bArr);
    }
}
