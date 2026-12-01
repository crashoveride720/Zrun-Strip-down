package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class le5 extends l95 implements sa5 {
    private static final le5 zzf;
    private int zza;
    private int zzb;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        le5 le5Var = new le5();
        zzf = le5Var;
        l95.m52178V(le5.class, le5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zza", "zzb", ke5.f51356a, "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new le5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new je5(bArr);
    }
}
