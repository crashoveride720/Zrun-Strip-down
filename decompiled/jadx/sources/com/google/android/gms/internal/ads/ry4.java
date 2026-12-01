package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ry4 extends l95 implements sa5 {
    private static final ry4 zze;
    private int zza;
    private int zzb;
    private wy4 zzc;
    private c85 zzd = c85.f45180b;

    static {
        ry4 ry4Var = new ry4();
        zze = ry4Var;
        l95.m52178V(ry4.class, ry4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static ry4 m55343i0(c85 c85Var, t85 t85Var) throws ca5 {
        return (ry4) l95.m52171B(zze, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static qy4 m55344j0() {
        return (qy4) zze.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new ry4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new qy4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m55346f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final wy4 m55347g0() {
        wy4 wy4Var = this.zzc;
        return wy4Var == null ? wy4.m57643h0() : wy4Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m55348h0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m55349k0(wy4 wy4Var) {
        Objects.requireNonNull(wy4Var);
        this.zzc = wy4Var;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m55350l0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzd = c85Var;
    }
}
