package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class wa3 extends l95 implements sa5 {
    private static final wa3 zzi;
    private int zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        wa3 wa3Var = new wa3();
        zzi = wa3Var;
        l95.m52178V(wa3.class, wa3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzi, "\u0004\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\f\u0005Ȉ\u0006\u0004\u0007\u0004\b\u0007", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (iOrdinal == 3) {
            return new wa3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new va3(bArr);
    }
}
