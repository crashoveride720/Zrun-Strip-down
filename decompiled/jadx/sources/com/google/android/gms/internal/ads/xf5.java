package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class xf5 extends l95 implements sa5 {
    private static final xf5 zzb;
    private w95 zza = l95.m52190x();

    static {
        xf5 xf5Var = new xf5();
        zzb = xf5Var;
        l95.m52178V(xf5.class, xf5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", vf5.class});
        }
        if (iOrdinal == 3) {
            return new xf5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new wf5(bArr);
    }
}
