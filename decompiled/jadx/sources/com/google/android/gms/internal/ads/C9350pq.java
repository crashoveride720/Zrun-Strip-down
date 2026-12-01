package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.pq */
/* JADX INFO: loaded from: classes4.dex */
public final class C9350pq extends l95 implements sa5 {
    private static final C9350pq zzc;
    private int zza;
    private String zzb = "";

    static {
        C9350pq c9350pq = new C9350pq();
        zzc = c9350pq;
        l95.m52178V(C9350pq.class, c9350pq);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new C9350pq();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9312oq(bArr);
    }
}
