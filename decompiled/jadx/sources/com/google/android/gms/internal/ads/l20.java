package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class l20 extends l95<l20, k20> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final l20 zzh;
    private int zzd;
    private String zze = "";
    private w95<j20> zzf = l95.m52190x();
    private int zzg;

    static {
        l20 l20Var = new l20();
        zzh = l20Var;
        l95.m52178V(l20.class, l20Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001", new Object[]{"zzd", "zze", "zzf", j20.class, "zzg", w20.m57233b()});
        }
        if (iOrdinal == 3) {
            return new l20();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new k20(bArr);
    }
}
