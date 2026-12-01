package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class yv4 extends l95 implements sa5 {
    private static final yv4 zzc;
    private int zza;
    private int zzb;

    static {
        yv4 yv4Var = new yv4();
        zzc = yv4Var;
        l95.m52178V(yv4.class, yv4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static yv4 m58378h0(c85 c85Var, t85 t85Var) throws ca5 {
        return (yv4) l95.m52171B(zzc, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static xv4 m58379i0() {
        return (xv4) zzc.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzb", "zza"});
        }
        if (iOrdinal == 3) {
            return new yv4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new xv4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m58381f0() {
        return this.zza;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m58382g0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m58383j0(int i10) {
        this.zza = i10;
    }
}
