package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.mo */
/* JADX INFO: loaded from: classes4.dex */
public final class C9235mo extends l95 implements sa5 {
    private static final C9235mo zzg;
    private int zza;
    private boolean zzb;
    private int zzc = 5000;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;

    static {
        C9235mo c9235mo = new C9235mo();
        zzg = c9235mo;
        l95.m52178V(C9235mo.class, c9235mo);
    }

    /* JADX INFO: renamed from: i0 */
    public static C9235mo m53035i0() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzg, "\u0004\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001ဇ\u0000\u0003င\u0001\u0004ဇ\u0002\u0005ဇ\u0003\u0006ဇ\u0004", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new C9235mo();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9198lo(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m53037f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m53038g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m53039h0() {
        return this.zze;
    }
}
