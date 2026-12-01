package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class wg5 extends l95 implements sa5 {
    private static final wg5 zzd;
    private int zza;
    private String zzb = "";
    private w95 zzc = l95.m52190x();

    static {
        wg5 wg5Var = new wg5();
        zzd = wg5Var;
        l95.m52178V(wg5.class, wg5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zza", "zzb", "zzc", ug5.class});
        }
        if (iOrdinal == 3) {
            return new wg5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new vg5(bArr);
    }
}
