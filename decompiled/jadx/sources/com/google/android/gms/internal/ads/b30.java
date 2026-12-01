package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class b30 extends l95<b30, a30> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final b30 zzj;
    private int zze;
    private int zzg;
    private x00 zzi;
    private String zzf = "";
    private t95 zzh = l95.m52186t();

    static {
        b30 b30Var = new b30();
        zzj = b30Var;
        l95.m52178V(b30.class, b30Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzj, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003\u0016\u0004ဉ\u0002", new Object[]{"zze", "zzf", "zzg", w20.m57233b(), "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new b30();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new a30(bArr);
    }
}
