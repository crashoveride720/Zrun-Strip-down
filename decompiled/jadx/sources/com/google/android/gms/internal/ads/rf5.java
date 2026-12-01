package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class rf5 extends l95 implements sa5 {
    private static final rf5 zzc;
    private int zza;
    private String zzb = "";

    static {
        rf5 rf5Var = new rf5();
        zzc = rf5Var;
        l95.m52178V(rf5.class, rf5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new rf5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new qf5(bArr);
    }
}
