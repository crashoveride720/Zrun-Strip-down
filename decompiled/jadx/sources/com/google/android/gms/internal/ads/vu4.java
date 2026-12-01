package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class vu4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final vu4 zzf;
    private int zzb;
    private int zzc;
    private c85 zzd = c85.f45180b;
    private zu4 zze;

    static {
        vu4 vu4Var = new vu4();
        zzf = vu4Var;
        l95.m52178V(vu4.class, vu4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static vu4 m57157i0(c85 c85Var, t85 t85Var) throws ca5 {
        return (vu4) l95.m52171B(zzf, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static uu4 m57158j0() {
        return (uu4) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new vu4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new uu4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m57160f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final c85 m57161g0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: h0 */
    public final zu4 m57162h0() {
        zu4 zu4Var = this.zze;
        return zu4Var == null ? zu4.m58802h0() : zu4Var;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m57163k0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzd = c85Var;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m57164l0(zu4 zu4Var) {
        Objects.requireNonNull(zu4Var);
        this.zze = zu4Var;
        this.zzb |= 1;
    }
}
