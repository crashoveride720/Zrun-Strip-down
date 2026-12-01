package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ef5 extends l95 implements sa5 {
    private static final ef5 zzd;
    private int zza;
    private String zzb = "";
    private c85 zzc = c85.f45180b;

    static {
        ef5 ef5Var = new ef5();
        zzd = ef5Var;
        l95.m52178V(ef5.class, ef5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new ef5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new df5(bArr);
    }
}
