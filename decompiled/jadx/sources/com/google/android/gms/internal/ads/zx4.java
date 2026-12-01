package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class zx4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final zx4 zzd;
    private String zzb = "";
    private w95 zzc = l95.m52190x();

    static {
        zx4 zx4Var = new zx4();
        zzd = zx4Var;
        l95.m52178V(zx4.class, zx4Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzb", "zzc", fx4.class});
        }
        if (iOrdinal == 3) {
            return new zx4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new yx4(bArr);
    }
}
