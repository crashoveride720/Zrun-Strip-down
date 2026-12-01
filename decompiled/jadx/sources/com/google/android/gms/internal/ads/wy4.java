package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class wy4 extends l95 implements sa5 {
    private static final wy4 zzb;
    private int zza;

    static {
        wy4 wy4Var = new wy4();
        zzb = wy4Var;
        l95.m52178V(wy4.class, wy4Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static uy4 m57642g0() {
        return (uy4) zzb.m52201O();
    }

    /* JADX INFO: renamed from: h0 */
    public static wy4 m57643h0() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new wy4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new uy4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m57645f0() {
        return this.zza;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m57646i0(int i10) {
        this.zza = i10;
    }
}
