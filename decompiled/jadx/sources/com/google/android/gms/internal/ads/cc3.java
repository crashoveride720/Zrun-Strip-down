package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class cc3 extends l95 implements sa5 {
    private static final cc3 zzb;
    private String zza = "";

    static {
        cc3 cc3Var = new cc3();
        zzb = cc3Var;
        l95.m52178V(cc3.class, cc3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new cc3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new bc3(bArr);
    }
}
