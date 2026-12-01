package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.eo */
/* JADX INFO: loaded from: classes4.dex */
public final class C8937eo extends l95 implements sa5 {
    private static final C8937eo zzd;
    private int zza;
    private C9013go zzb;
    private C9160ko zzc;

    static {
        C8937eo c8937eo = new C8937eo();
        zzd = c8937eo;
        l95.m52178V(C8937eo.class, c8937eo);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new C8937eo();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C8863co(bArr);
    }
}
