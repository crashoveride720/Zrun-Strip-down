package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8828bp extends l95 implements sa5 {
    private static final C8828bp zzf;
    private int zza;
    private int zzb = 1000;
    private int zzc = 1000;
    private int zzd = 1000;
    private int zze = 1000;

    static {
        C8828bp c8828bp = new C8828bp();
        zzf = c8828bp;
        l95.m52178V(C8828bp.class, c8828bp);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            r95 r95Var = C8977fq.f47682a;
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003", new Object[]{"zza", "zzb", r95Var, "zzc", r95Var, "zzd", r95Var, "zze", r95Var});
        }
        if (iOrdinal == 3) {
            return new C8828bp();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C8790ap(bArr);
    }
}
