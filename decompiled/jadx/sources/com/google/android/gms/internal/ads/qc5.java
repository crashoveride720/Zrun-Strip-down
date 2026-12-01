package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class qc5 extends l95 implements sa5 {
    private static final qc5 zzd;
    private int zza;
    private String zzb = "";
    private t95 zzc = l95.m52186t();

    static {
        qc5 qc5Var = new qc5();
        zzd = qc5Var;
        l95.m52178V(qc5.class, qc5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\f\u0002Ȉ\u0003'", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new qc5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new pc5(bArr);
    }
}
