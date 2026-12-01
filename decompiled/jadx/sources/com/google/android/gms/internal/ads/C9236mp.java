package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.mp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9236mp extends l95 implements sa5 {
    private static final C9236mp zzd;
    private int zza;
    private int zzb;
    private long zzc = -1;

    static {
        C9236mp c9236mp = new C9236mp();
        zzd = c9236mp;
        l95.m52178V(C9236mp.class, c9236mp);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zza", "zzb", C9646xo.f59823a, "zzc"});
        }
        if (iOrdinal == 3) {
            return new C9236mp();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9199lp(bArr);
    }
}
