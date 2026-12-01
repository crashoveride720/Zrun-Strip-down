package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class uw4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final uw4 zzf;
    private int zzb;
    private int zzc;
    private yw4 zzd;
    private c85 zze = c85.f45180b;

    static {
        uw4 uw4Var = new uw4();
        zzf = uw4Var;
        l95.m52178V(uw4.class, uw4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static uw4 m56741i0(c85 c85Var, t85 t85Var) throws ca5 {
        return (uw4) l95.m52171B(zzf, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static sw4 m56742j0() {
        return (sw4) zzf.m52201O();
    }

    /* JADX INFO: renamed from: k0 */
    public static uw4 m56743k0() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new uw4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new sw4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m56745f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final yw4 m56746g0() {
        yw4 yw4Var = this.zzd;
        return yw4Var == null ? yw4.m58419i0() : yw4Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m56747h0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m56748l0(yw4 yw4Var) {
        Objects.requireNonNull(yw4Var);
        this.zzd = yw4Var;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m56749m0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zze = c85Var;
    }
}
