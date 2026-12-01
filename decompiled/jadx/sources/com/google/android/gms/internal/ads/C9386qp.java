package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9386qp extends l95 implements sa5 {
    private static final C9386qp zzd;
    private int zza;
    private long zzb = -1;
    private int zzc = 1000;

    static {
        C9386qp c9386qp = new C9386qp();
        zzd = c9386qp;
        l95.m52178V(C9386qp.class, c9386qp);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", "zzc", C8977fq.f47682a});
        }
        if (iOrdinal == 3) {
            return new C9386qp();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9349pp(bArr);
    }
}
