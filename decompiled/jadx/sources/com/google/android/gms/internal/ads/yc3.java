package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class yc3 extends l95 implements sa5 {
    private static final yc3 zze;
    private int zza;
    private int zzb;
    private int zzc;
    private boolean zzd;

    static {
        yc3 yc3Var = new yc3();
        zze = yc3Var;
        l95.m52178V(yc3.class, yc3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\f\u0004\u0007", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new yc3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new xc3(bArr);
    }
}
