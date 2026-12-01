package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class mw4 extends l95 implements sa5 {
    private static final mw4 zzb;
    private int zza;

    static {
        mw4 mw4Var = new mw4();
        zzb = mw4Var;
        l95.m52178V(mw4.class, mw4Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static mw4 m53164g0(c85 c85Var, t85 t85Var) throws ca5 {
        return (mw4) l95.m52171B(zzb, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static mw4 m53165h0() {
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
            return new mw4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new lw4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m53167f0() {
        return this.zza;
    }
}
