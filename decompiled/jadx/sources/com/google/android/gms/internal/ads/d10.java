package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class d10 extends l95<d10, c10> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final d10 zzh;
    private int zzd;
    private int zze = 1000;
    private h10 zzf;
    private x00 zzg;

    static {
        d10 d10Var = new d10();
        zzh = d10Var;
        l95.m52178V(d10.class, d10Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", w20.m57233b(), "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new d10();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new c10(bArr);
    }
}
