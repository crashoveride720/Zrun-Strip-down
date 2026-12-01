package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9721zp extends l95 implements sa5 {
    private static final C9721zp zzc;
    private v95 zza = l95.m52188v();
    private v95 zzb = l95.m52188v();

    static {
        C9721zp c9721zp = new C9721zp();
        zzc = c9721zp;
        l95.m52178V(C9721zp.class, c9721zp);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001%\u0002%", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new C9721zp();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9684yp(bArr);
    }
}
