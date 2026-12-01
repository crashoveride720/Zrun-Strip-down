package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.dq */
/* JADX INFO: loaded from: classes4.dex */
public final class C8902dq extends l95 implements sa5 {
    private static final C8902dq zze;
    private int zza;
    private long zzb;
    private long zzc;
    private long zzd;

    static {
        C8902dq c8902dq = new C8902dq();
        zze = c8902dq;
        l95.m52178V(C8902dq.class, c8902dq);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new C8902dq();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C8865cq(bArr);
    }
}
