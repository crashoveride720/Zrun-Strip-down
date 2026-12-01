package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class uv4 extends l95 implements sa5 {
    private static final uv4 zzc;
    private int zza;
    private int zzb;

    static {
        uv4 uv4Var = new uv4();
        zzc = uv4Var;
        l95.m52178V(uv4.class, uv4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static uv4 m56731h0(c85 c85Var, t85 t85Var) throws ca5 {
        return (uv4) l95.m52171B(zzc, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static tv4 m56732i0() {
        return (tv4) zzc.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new uv4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new tv4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m56734f0() {
        return this.zza;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m56735g0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m56736j0(int i10) {
        this.zza = i10;
    }
}
