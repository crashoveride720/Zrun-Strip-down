package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ub3 extends l95 implements sa5 {
    private static final ub3 zzb;
    private String zza = "";

    static {
        ub3 ub3Var = new ub3();
        zzb = ub3Var;
        l95.m52178V(ub3.class, ub3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new ub3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new tb3(bArr);
    }
}
