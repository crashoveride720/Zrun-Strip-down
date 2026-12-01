package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class sc5 extends l95 implements sa5 {
    private static final sc5 zzc;
    private t95 zza = l95.m52186t();
    private t95 zzb = l95.m52186t();

    static {
        sc5 sc5Var = new sc5();
        zzc = sc5Var;
        l95.m52178V(sc5.class, sc5Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static sc5 m55618f0(byte[] bArr, t85 t85Var) throws ca5 {
        return (sc5) l95.m52173D(zzc, bArr, t85Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0004\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0002\u0000\u0001\u0016\u0003\u0016", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new sc5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new rc5(bArr);
    }
}
