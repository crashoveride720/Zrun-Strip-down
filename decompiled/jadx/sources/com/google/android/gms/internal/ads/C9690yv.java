package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yv */
/* JADX INFO: loaded from: classes4.dex */
public final class C9690yv extends l95 implements sa5 {
    private static final C9690yv zzf;
    private int zza;
    private C8871cw zzb;
    private c85 zzc = c85.f45180b;
    private long zzd;
    private long zze;

    static {
        C9690yv c9690yv = new C9690yv();
        zzf = c9690yv;
        l95.m52178V(C9690yv.class, c9690yv);
    }

    /* JADX INFO: renamed from: i0 */
    public static C9690yv m58371i0() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new C9690yv();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9616wv(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final C8871cw m58373f0() {
        C8871cw c8871cw = this.zzb;
        return c8871cw == null ? C8871cw.m47964h0() : c8871cw;
    }

    /* JADX INFO: renamed from: g0 */
    public final c85 m58374g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: h0 */
    public final long m58375h0() {
        return this.zze;
    }
}
