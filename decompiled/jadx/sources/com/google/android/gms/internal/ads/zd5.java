package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zd5 extends l95 implements sa5 {
    private static final zd5 zzh;
    private int zza;
    private yd5 zzb;
    private c85 zzd;
    private c85 zze;
    private int zzf;
    private byte zzg = 2;
    private w95 zzc = l95.m52190x();

    static {
        zd5 zd5Var = new zd5();
        zzh = zd5Var;
        l95.m52178V(zd5.class, zd5Var);
    }

    public zd5() {
        c85 c85Var = c85.f45180b;
        this.zzd = c85Var;
        this.zze = c85Var;
    }

    /* JADX INFO: renamed from: f0 */
    public static wd5 m58662f0() {
        return (wd5) zzh.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 0) {
            return Byte.valueOf(this.zzg);
        }
        byte[] bArr = null;
        if (iOrdinal == 1) {
            this.zzg = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iOrdinal == 2) {
            return l95.m52179X(zzh, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"zza", "zzb", "zzc", vd5.class, "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new zd5();
        }
        if (iOrdinal != 4) {
            return null;
        }
        return new wd5(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m58664g0(vd5 vd5Var) {
        Objects.requireNonNull(vd5Var);
        w95 w95Var = this.zzc;
        if (!w95Var.mo53306k()) {
            this.zzc = l95.m52191y(w95Var);
        }
        this.zzc.add(vd5Var);
    }
}
