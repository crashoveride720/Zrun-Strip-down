package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class f30 extends l95<f30, e30> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final f30 zzj;
    private int zze;
    private b30 zzf;
    private w95<v00> zzg = l95.m52190x();
    private int zzh;
    private x00 zzi;

    static {
        f30 f30Var = new f30();
        zzj = f30Var;
        l95.m52178V(f30.class, f30Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzj, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003᠌\u0001\u0004ဉ\u0002", new Object[]{"zze", "zzf", "zzg", v00.class, "zzh", w20.m57233b(), "zzi"});
        }
        if (iOrdinal == 3) {
            return new f30();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new e30(bArr);
    }
}
