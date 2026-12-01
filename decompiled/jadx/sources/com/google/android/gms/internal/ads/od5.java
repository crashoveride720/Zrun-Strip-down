package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class od5 extends l95 implements sa5 {
    private static final od5 zzc;
    private int zza;
    private c85 zzb = c85.f45180b;

    static {
        od5 od5Var = new od5();
        zzc = od5Var;
        l95.m52178V(od5.class, od5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ည\u0000", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new od5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new nd5(bArr);
    }
}
