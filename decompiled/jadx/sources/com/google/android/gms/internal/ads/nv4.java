package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class nv4 extends l95 implements sa5 {
    private static final nv4 zzd;
    private int zza;
    private pv4 zzb;
    private int zzc;

    static {
        nv4 nv4Var = new nv4();
        zzd = nv4Var;
        l95.m52178V(nv4.class, nv4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static nv4 m53626h0(c85 c85Var, t85 t85Var) throws ca5 {
        return (nv4) l95.m52171B(zzd, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static mv4 m53627i0() {
        return (mv4) zzd.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new nv4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new mv4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final pv4 m53629f0() {
        pv4 pv4Var = this.zzb;
        return pv4Var == null ? pv4.m54395h0() : pv4Var;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m53630g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m53631j0(pv4 pv4Var) {
        Objects.requireNonNull(pv4Var);
        this.zzb = pv4Var;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m53632k0(int i10) {
        this.zzc = i10;
    }
}
