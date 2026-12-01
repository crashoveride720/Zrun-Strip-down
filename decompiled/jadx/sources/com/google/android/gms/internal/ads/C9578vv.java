package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vv */
/* JADX INFO: loaded from: classes4.dex */
public final class C9578vv extends l95 implements sa5 {
    private static final C9578vv zzd;
    private int zza;
    private C9690yv zzb;
    private c85 zzc = c85.f45180b;

    static {
        C9578vv c9578vv = new C9578vv();
        zzd = c9578vv;
        l95.m52178V(C9578vv.class, c9578vv);
    }

    /* JADX INFO: renamed from: j0 */
    public static C9578vv m57166j0() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new C9578vv();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9541uv(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m57168f0() {
        return (this.zza & 1) != 0;
    }

    /* JADX INFO: renamed from: g0 */
    public final C9690yv m57169g0() {
        C9690yv c9690yv = this.zzb;
        return c9690yv == null ? C9690yv.m58371i0() : c9690yv;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m57170h0() {
        return (this.zza & 2) != 0;
    }

    /* JADX INFO: renamed from: i0 */
    public final c85 m57171i0() {
        return this.zzc;
    }
}
