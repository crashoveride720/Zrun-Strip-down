package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ny4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final ny4 zzk;
    private int zzb;
    private int zzc;
    private py4 zzd;
    private c85 zze;
    private c85 zzf;
    private c85 zzg;
    private c85 zzh;
    private c85 zzi;
    private c85 zzj;

    static {
        ny4 ny4Var = new ny4();
        zzk = ny4Var;
        l95.m52178V(ny4.class, ny4Var);
    }

    public ny4() {
        c85 c85Var = c85.f45180b;
        this.zze = c85Var;
        this.zzf = c85Var;
        this.zzg = c85Var;
        this.zzh = c85Var;
        this.zzi = c85Var;
        this.zzj = c85Var;
    }

    /* JADX INFO: renamed from: n0 */
    public static ny4 m53669n0(c85 c85Var, t85 t85Var) throws ca5 {
        return (ny4) l95.m52171B(zzk, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: o0 */
    public static my4 m53670o0() {
        return (my4) zzk.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzk, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n\b\n", new Object[]{"zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (iOrdinal == 3) {
            return new ny4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new my4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m53672f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final py4 m53673g0() {
        py4 py4Var = this.zzd;
        return py4Var == null ? py4.m54485l0() : py4Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m53674h0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: i0 */
    public final c85 m53675i0() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: j0 */
    public final c85 m53676j0() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: k0 */
    public final c85 m53677k0() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: l0 */
    public final c85 m53678l0() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: m0 */
    public final c85 m53679m0() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m53680p0(int i10) {
        this.zzc = 0;
    }

    /* JADX INFO: renamed from: q0 */
    public final /* synthetic */ void m53681q0(py4 py4Var) {
        Objects.requireNonNull(py4Var);
        this.zzd = py4Var;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: r0 */
    public final /* synthetic */ void m53682r0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zze = c85Var;
    }

    /* JADX INFO: renamed from: s0 */
    public final /* synthetic */ void m53683s0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzf = c85Var;
    }

    /* JADX INFO: renamed from: t0 */
    public final /* synthetic */ void m53684t0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzg = c85Var;
    }

    /* JADX INFO: renamed from: u0 */
    public final /* synthetic */ void m53685u0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzh = c85Var;
    }

    /* JADX INFO: renamed from: v0 */
    public final /* synthetic */ void m53686v0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzi = c85Var;
    }

    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ void m53687w0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzj = c85Var;
    }
}
