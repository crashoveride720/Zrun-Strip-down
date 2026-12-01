package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class wc5 extends l95 implements sa5 {
    private static final wc5 zzd;
    private int zza;
    private long zzb;
    private long zzc;

    static {
        wc5 wc5Var = new wc5();
        zzd = wc5Var;
        l95.m52178V(wc5.class, wc5Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static vc5 m57357f0() {
        return (vc5) zzd.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0002\u0003\u0002", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new wc5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new vc5(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m57359g0(int i10) {
        this.zza = i10;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m57360h0(long j10) {
        this.zzb = j10;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m57361i0(long j10) {
        this.zzc = j10;
    }
}
