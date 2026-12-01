package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class py4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final py4 zzg;
    private int zzb;
    private int zzc;
    private ly4 zzd;
    private c85 zze;
    private c85 zzf;

    static {
        py4 py4Var = new py4();
        zzg = py4Var;
        l95.m52178V(py4.class, py4Var);
    }

    public py4() {
        c85 c85Var = c85.f45180b;
        this.zze = c85Var;
        this.zzf = c85Var;
    }

    /* JADX INFO: renamed from: j0 */
    public static py4 m54483j0(c85 c85Var, t85 t85Var) throws ca5 {
        return (py4) l95.m52171B(zzg, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: k0 */
    public static oy4 m54484k0() {
        return (oy4) zzg.m52201O();
    }

    /* JADX INFO: renamed from: l0 */
    public static py4 m54485l0() {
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
            return new py4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new oy4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m54487f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final ly4 m54488g0() {
        ly4 ly4Var = this.zzd;
        return ly4Var == null ? ly4.m52544j0() : ly4Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m54489h0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: i0 */
    public final c85 m54490i0() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m54491m0(int i10) {
        this.zzc = 0;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m54492n0(ly4 ly4Var) {
        Objects.requireNonNull(ly4Var);
        this.zzd = ly4Var;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m54493o0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zze = c85Var;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m54494p0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzf = c85Var;
    }
}
