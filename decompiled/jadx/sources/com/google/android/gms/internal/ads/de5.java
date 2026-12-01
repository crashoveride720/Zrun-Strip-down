package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class de5 extends l95 implements sa5 {
    private static final de5 zzi;
    private int zza;
    private ce5 zzb;
    private c85 zzd;
    private c85 zze;
    private int zzf;
    private c85 zzg;
    private byte zzh = 2;
    private w95 zzc = l95.m52190x();

    static {
        de5 de5Var = new de5();
        zzi = de5Var;
        l95.m52178V(de5.class, de5Var);
    }

    public de5() {
        c85 c85Var = c85.f45180b;
        this.zzd = c85Var;
        this.zze = c85Var;
        this.zzg = c85Var;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 0) {
            return Byte.valueOf(this.zzh);
        }
        byte[] bArr = null;
        if (iOrdinal == 1) {
            this.zzh = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iOrdinal == 2) {
            return l95.m52179X(zzi, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"zza", "zzb", "zzc", vd5.class, "zzd", "zze", "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new de5();
        }
        if (iOrdinal != 4) {
            return null;
        }
        return new ae5(bArr);
    }
}
