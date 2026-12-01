package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class bv4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final bv4 zzf;
    private int zzb;
    private int zzc;
    private fv4 zzd;
    private uw4 zze;

    static {
        bv4 bv4Var = new bv4();
        zzf = bv4Var;
        l95.m52178V(bv4.class, bv4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static bv4 m47368i0(c85 c85Var, t85 t85Var) throws ca5 {
        return (bv4) l95.m52171B(zzf, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static av4 m47369j0() {
        return (av4) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new bv4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new av4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m47371f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final fv4 m47372g0() {
        fv4 fv4Var = this.zzd;
        return fv4Var == null ? fv4.m49454j0() : fv4Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final uw4 m47373h0() {
        uw4 uw4Var = this.zze;
        return uw4Var == null ? uw4.m56743k0() : uw4Var;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m47374k0(fv4 fv4Var) {
        Objects.requireNonNull(fv4Var);
        this.zzd = fv4Var;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m47375l0(uw4 uw4Var) {
        Objects.requireNonNull(uw4Var);
        this.zze = uw4Var;
        this.zzb |= 2;
    }
}
