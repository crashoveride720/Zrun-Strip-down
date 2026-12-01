package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class rg5 extends l95 implements sa5 {
    private static final rg5 zzf;
    private int zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private w95 zze = l95.m52190x();

    static {
        rg5 rg5Var = new rg5();
        zzf = rg5Var;
        l95.m52178V(rg5.class, rg5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001a", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new rg5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new qg5(bArr);
    }
}
