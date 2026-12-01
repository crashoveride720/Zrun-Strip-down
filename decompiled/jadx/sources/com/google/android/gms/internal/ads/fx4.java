package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class fx4 extends l95 implements sa5 {
    private static final fx4 zzf;
    private int zzc;
    private boolean zzd;
    private String zza = "";
    private String zzb = "";
    private String zze = "";

    static {
        fx4 fx4Var = new fx4();
        zzf = fx4Var;
        l95.m52178V(fx4.class, fx4Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new fx4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ex4(bArr);
    }
}
