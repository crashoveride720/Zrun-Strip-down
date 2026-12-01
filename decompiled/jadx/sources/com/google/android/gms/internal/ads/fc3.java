package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class fc3 extends l95 implements sa5 {
    private static final fc3 zzb;
    private boolean zza;

    static {
        fc3 fc3Var = new fc3();
        zzb = fc3Var;
        l95.m52178V(fc3.class, fc3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new fc3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ec3(bArr);
    }
}
