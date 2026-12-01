package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class wc3 extends l95 implements sa5 {
    private static final wc3 zzc;
    private boolean zza;
    private boolean zzb;

    static {
        wc3 wc3Var = new wc3();
        zzc = wc3Var;
        l95.m52178V(wc3.class, wc3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0007", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new wc3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new vc3(bArr);
    }
}
