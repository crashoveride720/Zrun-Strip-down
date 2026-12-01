package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class qc3 extends l95 implements sa5 {
    private static final qc3 zze;
    private int zza;
    private int zzc;
    private String zzb = "";
    private String zzd = "";

    static {
        qc3 qc3Var = new qc3();
        zze = qc3Var;
        l95.m52178V(qc3.class, qc3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\f\u0004Ȉ", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new qc3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new oc3(bArr);
    }
}
