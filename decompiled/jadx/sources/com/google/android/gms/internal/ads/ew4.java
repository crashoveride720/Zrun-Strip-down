package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ew4 extends l95 implements sa5 {
    private static final ew4 zzd;
    private int zza;
    private gw4 zzb;
    private int zzc;

    static {
        ew4 ew4Var = new ew4();
        zzd = ew4Var;
        l95.m52178V(ew4.class, ew4Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static ew4 m48942g0(c85 c85Var, t85 t85Var) throws ca5 {
        return (ew4) l95.m52171B(zzd, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static dw4 m48943h0() {
        return (dw4) zzd.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002ဉ\u0000\u0003\u000b", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new ew4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new dw4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final gw4 m48945f0() {
        gw4 gw4Var = this.zzb;
        return gw4Var == null ? gw4.m50056h0() : gw4Var;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m48946i0(gw4 gw4Var) {
        Objects.requireNonNull(gw4Var);
        this.zzb = gw4Var;
        this.zza |= 1;
    }
}
