package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class s10 extends l95<s10, r10> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final s10 zzh;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        s10 s10Var = new s10();
        zzh = s10Var;
        l95.m52178V(s10.class, s10Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void m55401f0(int i10) {
        this.zzd |= 4;
        this.zzg = i10;
    }

    /* JADX INFO: renamed from: k0 */
    public static r10 m55400k0() {
        return (r10) zzh.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new s10();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new r10(bArr);
    }

    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final void m55404l0(boolean z10) {
        this.zzd |= 1;
        this.zze = z10;
    }

    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public final void m55405m0(boolean z10) {
        this.zzd |= 2;
        this.zzf = z10;
    }
}
