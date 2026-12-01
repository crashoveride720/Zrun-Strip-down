package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class cw4 extends l95 implements sa5 {
    private static final cw4 zza;

    static {
        cw4 cw4Var = new cw4();
        zza = cw4Var;
        l95.m52178V(cw4.class, cw4Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static cw4 m47969f0(c85 c85Var, t85 t85Var) throws ca5 {
        return (cw4) l95.m52171B(zza, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static cw4 m47970g0() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        byte[] bArr = null;
        if (iOrdinal == 2) {
            return l95.m52179X(zza, "\u0000\u0000", null);
        }
        if (iOrdinal == 3) {
            return new cw4();
        }
        if (iOrdinal != 4) {
            return null;
        }
        return new bw4(bArr);
    }
}
