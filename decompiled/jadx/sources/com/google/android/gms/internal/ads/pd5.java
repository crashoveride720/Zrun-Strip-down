package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class pd5 extends l95 implements sa5 {
    private static final pd5 zzf;
    private int zza;
    private od5 zzc;
    private long zzd;
    private String zzb = "";
    private String zze = "";

    static {
        pd5 pd5Var = new pd5();
        zzf = pd5Var;
        l95.m52178V(pd5.class, pd5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဂ\u0002\u0004ဈ\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new pd5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new md5(bArr);
    }
}
