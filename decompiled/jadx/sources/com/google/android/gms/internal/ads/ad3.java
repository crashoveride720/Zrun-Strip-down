package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ad3 extends l95 implements sa5 {
    private static final ad3 zzf;
    private long zza;
    private long zzb;
    private w95 zzc = l95.m52190x();
    private w95 zzd = l95.m52190x();
    private w95 zze = l95.m52190x();

    static {
        ad3 ad3Var = new ad3();
        zzf = ad3Var;
        l95.m52178V(ad3.class, ad3Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0003\u0000\u0001\u0002\u0002\u0002\u0003Ț\u0004Ț\u0005Ț", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new ad3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zc3(bArr);
    }
}
