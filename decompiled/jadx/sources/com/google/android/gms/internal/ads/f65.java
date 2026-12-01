package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class f65 extends l95 implements sa5 {
    private static final f65 zzf;
    private int zza;
    private c85 zzb = c85.f45180b;
    private String zzc = "";
    private w95 zzd = l95.m52190x();
    private boolean zze;

    static {
        f65 f65Var = new f65();
        zzf = f65Var;
        l95.m52178V(f65.class, f65Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ည\u0000\u0002\u001c\u0003ဇ\u0002\u0004ဈ\u0001", new Object[]{"zza", "zzb", "zzd", "zze", "zzc"});
        }
        if (iOrdinal == 3) {
            return new f65();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new e65(bArr);
    }
}
