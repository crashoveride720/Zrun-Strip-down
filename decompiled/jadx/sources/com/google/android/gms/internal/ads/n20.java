package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class n20 extends l95<n20, m20> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final n20 zzl;
    private int zzf;
    private String zzg = "";
    private w95<j20> zzh = l95.m52190x();
    private int zzi = 1000;
    private int zzj = 1000;
    private int zzk = 1000;

    static {
        n20 n20Var = new n20();
        zzl = n20Var;
        l95.m52178V(n20.class, n20Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static n20 m53248f0() {
        return zzl;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzl, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001\u0004᠌\u0002\u0005᠌\u0003", new Object[]{"zzf", "zzg", "zzh", j20.class, "zzi", w20.m57233b(), "zzj", w20.m57233b(), "zzk", w20.m57233b()});
        }
        if (iOrdinal == 3) {
            return new n20();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new m20(bArr);
    }

    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public final void m53250g0(String str) {
        Objects.requireNonNull(str);
        this.zzf |= 1;
        this.zzg = str;
    }
}
