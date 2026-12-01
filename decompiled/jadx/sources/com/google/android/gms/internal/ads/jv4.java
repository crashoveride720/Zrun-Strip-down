package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class jv4 extends l95 implements sa5 {
    private static final jv4 zzb;
    private int zza;

    static {
        jv4 jv4Var = new jv4();
        zzb = jv4Var;
        l95.m52178V(jv4.class, jv4Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static iv4 m51492g0() {
        return (iv4) zzb.m52201O();
    }

    /* JADX INFO: renamed from: h0 */
    public static jv4 m51493h0() {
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
            return new jv4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new iv4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m51495f0() {
        return this.zza;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m51496i0(int i10) {
        this.zza = i10;
    }
}
