package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ld5 extends l95 implements sa5 {
    private static final ld5 zzc;
    private int zza;
    private String zzb = "";

    static {
        ld5 ld5Var = new ld5();
        zzc = ld5Var;
        l95.m52178V(ld5.class, ld5Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static kd5 m52272f0() {
        return (kd5) zzc.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new ld5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new kd5(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m52274g0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzb = str;
    }
}
