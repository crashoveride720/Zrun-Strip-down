package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ce5 extends l95 implements sa5 {
    private static final ce5 zze;
    private int zza;
    private int zzb;
    private c85 zzc;
    private c85 zzd;

    static {
        ce5 ce5Var = new ce5();
        zze = ce5Var;
        l95.m52178V(ce5.class, ce5Var);
    }

    public ce5() {
        c85 c85Var = c85.f45180b;
        this.zzc = c85Var;
        this.zzd = c85Var;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new ce5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new be5(bArr);
    }
}
