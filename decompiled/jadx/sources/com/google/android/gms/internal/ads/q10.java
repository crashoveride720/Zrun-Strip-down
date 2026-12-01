package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class q10 extends l95<q10, p10> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final q10 zzf;
    private int zzc;
    private boolean zzd;
    private int zze;

    static {
        q10 q10Var = new q10();
        zzf = q10Var;
        l95.m52178V(q10.class, q10Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void m54512j0(int i10) {
        this.zzc |= 2;
        this.zze = i10;
    }

    /* JADX INFO: renamed from: g0 */
    public static p10 m54508g0() {
        return (p10) zzf.m52201O();
    }

    /* JADX INFO: renamed from: h0 */
    public static q10 m54509h0() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဋ\u0001", new Object[]{"zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new q10();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new p10(bArr);
    }

    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public final void m54511i0(boolean z10) {
        this.zzc |= 1;
        this.zzd = z10;
    }
}
