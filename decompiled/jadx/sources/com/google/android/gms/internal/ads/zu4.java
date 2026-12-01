package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class zu4 extends l95 implements sa5 {
    private static final zu4 zzb;
    private int zza;

    static {
        zu4 zu4Var = new zu4();
        zzb = zu4Var;
        l95.m52178V(zu4.class, zu4Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static yu4 m58801g0() {
        return (yu4) zzb.m52201O();
    }

    /* JADX INFO: renamed from: h0 */
    public static zu4 m58802h0() {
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
            return new zu4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new yu4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m58804f0() {
        return this.zza;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m58805i0(int i10) {
        this.zza = i10;
    }
}
