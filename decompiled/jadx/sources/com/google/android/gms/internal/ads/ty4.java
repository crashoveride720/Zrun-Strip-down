package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ty4 extends l95 implements sa5 {
    private static final ty4 zzd;
    private int zza;
    private int zzb;
    private wy4 zzc;

    static {
        ty4 ty4Var = new ty4();
        zzd = ty4Var;
        l95.m52178V(ty4.class, ty4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static ty4 m56359h0(c85 c85Var, t85 t85Var) throws ca5 {
        return (ty4) l95.m52171B(zzd, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static sy4 m56360i0() {
        return (sy4) zzd.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003ဉ\u0000", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new ty4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new sy4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m56362f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final wy4 m56363g0() {
        wy4 wy4Var = this.zzc;
        return wy4Var == null ? wy4.m57643h0() : wy4Var;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m56364j0(wy4 wy4Var) {
        Objects.requireNonNull(wy4Var);
        this.zzc = wy4Var;
        this.zza |= 1;
    }
}
