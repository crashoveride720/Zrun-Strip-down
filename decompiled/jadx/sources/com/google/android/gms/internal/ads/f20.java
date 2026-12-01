package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class f20 extends l95<f20, e20> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final f20 zzf;
    private int zzc;
    private boolean zzd;
    private int zze;

    static {
        f20 f20Var = new f20();
        zzf = f20Var;
        l95.m52178V(f20.class, f20Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void m49036j0(int i10) {
        this.zzc |= 2;
        this.zze = i10;
    }

    /* JADX INFO: renamed from: h0 */
    public static e20 m49031h0() {
        return (e20) zzf.m52201O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public void m49035i0(boolean z10) {
        this.zzc |= 1;
        this.zzd = z10;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new f20();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new e20(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m49034g0() {
        return this.zzd;
    }
}
