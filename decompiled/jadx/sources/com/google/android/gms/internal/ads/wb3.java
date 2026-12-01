package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class wb3 extends l95 implements sa5 {
    private static final wb3 zzc;
    private int zza;
    private String zzb = "";

    static {
        wb3 wb3Var = new wb3();
        zzc = wb3Var;
        l95.m52178V(wb3.class, wb3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new wb3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new vb3(bArr);
    }
}
