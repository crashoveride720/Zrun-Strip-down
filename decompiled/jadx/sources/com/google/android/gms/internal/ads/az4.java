package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class az4 extends l95 implements sa5 {
    private static final az4 zzb;
    private int zza;

    static {
        az4 az4Var = new az4();
        zzb = az4Var;
        l95.m52178V(az4.class, az4Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static az4 m46737g0(c85 c85Var, t85 t85Var) throws ca5 {
        return (az4) l95.m52171B(zzb, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static az4 m46738h0() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new az4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zy4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m46740f0() {
        return this.zza;
    }
}
