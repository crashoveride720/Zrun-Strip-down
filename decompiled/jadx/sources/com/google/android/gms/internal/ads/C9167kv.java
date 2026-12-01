package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.kv */
/* JADX INFO: loaded from: classes4.dex */
public final class C9167kv extends l95 implements sa5 {
    private static final C9167kv zzd;
    private int zza;
    private C9578vv zzb;
    private t95 zzc = l95.m52186t();

    static {
        C9167kv c9167kv = new C9167kv();
        zzd = c9167kv;
        l95.m52178V(C9167kv.class, c9167kv);
    }

    /* JADX INFO: renamed from: h0 */
    public static C9167kv m52047h0(byte[] bArr, t85 t85Var) throws ca5 {
        return (C9167kv) l95.m52173D(zzd, bArr, t85Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002'", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new C9167kv();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9130jv(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final C9578vv m52049f0() {
        C9578vv c9578vv = this.zzb;
        return c9578vv == null ? C9578vv.m57166j0() : c9578vv;
    }

    /* JADX INFO: renamed from: g0 */
    public final List m52050g0() {
        return this.zzc;
    }
}
