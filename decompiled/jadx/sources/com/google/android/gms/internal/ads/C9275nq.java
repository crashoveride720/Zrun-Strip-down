package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.nq */
/* JADX INFO: loaded from: classes4.dex */
public final class C9275nq extends l95 implements sa5 {
    private static final C9275nq zze;
    private int zza;
    private long zzb;
    private String zzc = "";
    private c85 zzd = c85.f45180b;

    static {
        C9275nq c9275nq = new C9275nq();
        zze = c9275nq;
        l95.m52178V(C9275nq.class, c9275nq);
    }

    /* JADX INFO: renamed from: l0 */
    public static C9275nq m53588l0() {
        return zze;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new C9275nq();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9162kq(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m53590f0() {
        return (this.zza & 1) != 0;
    }

    /* JADX INFO: renamed from: g0 */
    public final long m53591g0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m53592h0() {
        return (this.zza & 2) != 0;
    }

    /* JADX INFO: renamed from: i0 */
    public final String m53593i0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m53594j0() {
        return (this.zza & 4) != 0;
    }

    /* JADX INFO: renamed from: k0 */
    public final c85 m53595k0() {
        return this.zzd;
    }
}
