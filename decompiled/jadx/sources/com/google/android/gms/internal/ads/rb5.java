package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class rb5 extends l95 implements sa5 {
    private static final rb5 zzc;
    private long zza;
    private int zzb;

    static {
        rb5 rb5Var = new rb5();
        zzc = rb5Var;
        l95.m52178V(rb5.class, rb5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new rb5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new qb5(bArr);
    }
}
