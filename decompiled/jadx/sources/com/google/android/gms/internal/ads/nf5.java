package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class nf5 extends l95 implements sa5 {
    private static final nf5 zzh;
    private int zza;
    private int zzb;
    private int zze;
    private String zzc = "";
    private t95 zzd = l95.m52186t();
    private w95 zzf = l95.m52190x();
    private c85 zzg = c85.f45180b;

    static {
        nf5 nf5Var = new nf5();
        zzh = nf5Var;
        l95.m52178V(nf5.class, nf5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzh, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0002\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u0016\u0005င\u0002\u0006\u001b\u0007ည\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", lf5.class, "zzg"});
        }
        if (iOrdinal == 3) {
            return new nf5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new mf5(bArr);
    }
}
