package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class vd5 extends l95 implements sa5 {
    private static final vd5 zze;
    private int zza;
    private c85 zzb;
    private c85 zzc;
    private byte zzd = 2;

    static {
        vd5 vd5Var = new vd5();
        zze = vd5Var;
        l95.m52178V(vd5.class, vd5Var);
    }

    public vd5() {
        c85 c85Var = c85.f45180b;
        this.zzb = c85Var;
        this.zzc = c85Var;
    }

    /* JADX INFO: renamed from: f0 */
    public static ud5 m56942f0() {
        return (ud5) zze.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 0) {
            return Byte.valueOf(this.zzd);
        }
        byte[] bArr = null;
        if (iOrdinal == 1) {
            this.zzd = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new vd5();
        }
        if (iOrdinal != 4) {
            return null;
        }
        return new ud5(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m56944g0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zza |= 1;
        this.zzb = c85Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m56945h0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zza |= 2;
        this.zzc = c85Var;
    }
}
