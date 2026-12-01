package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class bf5 extends l95 implements sa5 {
    private static final bf5 zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        bf5 bf5Var = new bf5();
        zzd = bf5Var;
        l95.m52178V(bf5.class, bf5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            r95 r95Var = af5.f42733a;
            return l95.m52179X(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", r95Var, "zzc", r95Var});
        }
        if (iOrdinal == 3) {
            return new bf5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ze5(bArr);
    }
}
