package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class sc3 extends l95 implements sa5 {
    private static final sc3 zzb;
    private w95 zza = l95.m52190x();

    static {
        sc3 sc3Var = new sc3();
        zzb = sc3Var;
        l95.m52178V(sc3.class, sc3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", qc3.class});
        }
        if (iOrdinal == 3) {
            return new sc3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new rc3(bArr);
    }
}
