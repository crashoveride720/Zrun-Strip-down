package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class dv4 extends l95 implements sa5 {
    private static final dv4 zzd;
    private int zza;
    private hv4 zzb;
    private ww4 zzc;

    static {
        dv4 dv4Var = new dv4();
        zzd = dv4Var;
        l95.m52178V(dv4.class, dv4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static dv4 m48389h0(c85 c85Var, t85 t85Var) throws ca5 {
        return (dv4) l95.m52171B(zzd, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static cv4 m48390i0() {
        return (cv4) zzd.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new dv4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new cv4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final hv4 m48392f0() {
        hv4 hv4Var = this.zzb;
        return hv4Var == null ? hv4.m50457i0() : hv4Var;
    }

    /* JADX INFO: renamed from: g0 */
    public final ww4 m48393g0() {
        ww4 ww4Var = this.zzc;
        return ww4Var == null ? ww4.m57619k0() : ww4Var;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m48394j0(hv4 hv4Var) {
        Objects.requireNonNull(hv4Var);
        this.zzb = hv4Var;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m48395k0(ww4 ww4Var) {
        Objects.requireNonNull(ww4Var);
        this.zzc = ww4Var;
        this.zza |= 2;
    }
}
