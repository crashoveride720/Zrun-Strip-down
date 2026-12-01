package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ac3 extends l95 implements sa5 {
    private static final ac3 zzc;
    private String zza = "";
    private int zzb;

    static {
        ac3 ac3Var = new ac3();
        zzc = ac3Var;
        l95.m52178V(ac3.class, ac3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new ac3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zb3(bArr);
    }
}
