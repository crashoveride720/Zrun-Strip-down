package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.fp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8976fp extends l95 implements sa5 {
    private static final C8976fp zzc;
    private int zza;
    private long zzb = -1;

    static {
        C8976fp c8976fp = new C8976fp();
        zzc = c8976fp;
        l95.m52178V(C8976fp.class, c8976fp);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဂ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new C8976fp();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C8938ep(bArr);
    }
}
