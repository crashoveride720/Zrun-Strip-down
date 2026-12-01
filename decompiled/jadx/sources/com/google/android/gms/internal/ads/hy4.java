package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class hy4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final hy4 zzg;
    private int zzb;
    private int zzc;
    private dy4 zzd;
    private c85 zze;
    private c85 zzf;

    static {
        hy4 hy4Var = new hy4();
        zzg = hy4Var;
        l95.m52178V(hy4.class, hy4Var);
    }

    public hy4() {
        c85 c85Var = c85.f45180b;
        this.zze = c85Var;
        this.zzf = c85Var;
    }

    /* JADX INFO: renamed from: j0 */
    public static hy4 m50483j0(c85 c85Var, t85 t85Var) throws ca5 {
        return (hy4) l95.m52171B(zzg, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: k0 */
    public static gy4 m50484k0() {
        return (gy4) zzg.m52201O();
    }

    /* JADX INFO: renamed from: l0 */
    public static hy4 m50485l0() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzg, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new hy4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new gy4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m50487f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final dy4 m50488g0() {
        dy4 dy4Var = this.zzd;
        return dy4Var == null ? dy4.m48434h0() : dy4Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m50489h0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: i0 */
    public final c85 m50490i0() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m50491m0(dy4 dy4Var) {
        Objects.requireNonNull(dy4Var);
        this.zzd = dy4Var;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m50492n0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zze = c85Var;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m50493o0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzf = c85Var;
    }
}
