package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class hc3 extends l95 implements sa5 {
    private static final hc3 zze;
    private int zza;
    private int zzb;
    private int zzc;
    private int zzd;

    static {
        hc3 hc3Var = new hc3();
        zze = hc3Var;
        l95.m52178V(hc3.class, hc3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002င\u0001\u0003ဌ\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new hc3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new gc3(bArr);
    }
}
