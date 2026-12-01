package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class l10 extends l95<l10, k10> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final l10 zzh;
    private int zzd;
    private int zze;
    private q10 zzf;
    private s10 zzg;

    static {
        l10 l10Var = new l10();
        zzh = l10Var;
        l95.m52178V(l10.class, l10Var);
    }

    /* JADX INFO: renamed from: k0 */
    public static k10 m52114k0() {
        return (k10) zzh.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", n10.m53233b(), "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new l10();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new k10(bArr);
    }

    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final void m52119l0(n10 n10Var) {
        this.zze = n10Var.mo46754k();
        this.zzd |= 1;
    }

    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public final void m52120m0(q10 q10Var) {
        Objects.requireNonNull(q10Var);
        this.zzf = q10Var;
        this.zzd |= 2;
    }

    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final void m52115f0(s10 s10Var) {
        Objects.requireNonNull(s10Var);
        this.zzg = s10Var;
        this.zzd |= 4;
    }
}
