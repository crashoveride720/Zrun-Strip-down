package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class cd5 extends l95 implements sa5 {
    private static final cd5 zze;
    private int zza;
    private int zzb;
    private long zzc;
    private c85 zzd = c85.f45180b;

    static {
        cd5 cd5Var = new cd5();
        zze = cd5Var;
        l95.m52178V(cd5.class, cd5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", bd5.f44410a, "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new cd5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ad5(bArr);
    }
}
