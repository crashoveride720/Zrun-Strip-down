package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class eg5 extends l95 implements sa5 {
    private static final eg5 zzd;
    private int zza;
    private String zzb = "";
    private int zzc;

    static {
        eg5 eg5Var = new eg5();
        zzd = eg5Var;
        l95.m52178V(eg5.class, eg5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", "zzc", sg5.f56437a});
        }
        if (iOrdinal == 3) {
            return new eg5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new dg5(bArr);
    }
}
