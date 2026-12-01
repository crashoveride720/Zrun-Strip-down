package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class d20 extends l95<d20, c20> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final d20 zzf;
    private int zzc;
    private int zzd = 1000;
    private h10 zze;

    static {
        d20 d20Var = new d20();
        zzf = d20Var;
        l95.m52178V(d20.class, d20Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzc", "zzd", w20.m57233b(), "zze"});
        }
        if (iOrdinal == 3) {
            return new d20();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new c20(bArr);
    }
}
