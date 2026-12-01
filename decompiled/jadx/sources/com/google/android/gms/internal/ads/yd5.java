package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class yd5 extends l95 implements sa5 {
    private static final yd5 zze;
    private int zza;
    private c85 zzb;
    private c85 zzc;
    private c85 zzd;

    static {
        yd5 yd5Var = new yd5();
        zze = yd5Var;
        l95.m52178V(yd5.class, yd5Var);
    }

    public yd5() {
        c85 c85Var = c85.f45180b;
        this.zzb = c85Var;
        this.zzc = c85Var;
        this.zzd = c85Var;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new yd5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new xd5(bArr);
    }
}
