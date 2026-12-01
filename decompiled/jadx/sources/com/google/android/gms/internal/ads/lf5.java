package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class lf5 extends l95 implements sa5 {
    private static final lf5 zzd;
    private int zza;
    private String zzb = "";
    private String zzc = "";

    static {
        lf5 lf5Var = new lf5();
        zzd = lf5Var;
        l95.m52178V(lf5.class, lf5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new lf5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new jf5(bArr);
    }
}
