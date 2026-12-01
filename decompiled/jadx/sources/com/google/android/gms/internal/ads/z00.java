package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class z00 extends l95<z00, y00> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final z00 zzh;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        z00 z00Var = new z00();
        zzh = z00Var;
        l95.m52178V(z00.class, z00Var);
    }

    /* JADX INFO: renamed from: k0 */
    public static y00 m58448k0() {
        return (y00) zzh.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new z00();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new y00(bArr);
    }

    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final void m58453l0(int i10) {
        this.zzd |= 1;
        this.zze = i10;
    }

    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public final void m58454m0(int i10) {
        this.zzd |= 2;
        this.zzf = i10;
    }

    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final void m58449f0(int i10) {
        this.zzd |= 4;
        this.zzg = i10;
    }
}
