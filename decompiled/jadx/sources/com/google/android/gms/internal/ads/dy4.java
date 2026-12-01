package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class dy4 extends l95 implements sa5 {
    private static final dy4 zzb;
    private int zza;

    static {
        dy4 dy4Var = new dy4();
        zzb = dy4Var;
        l95.m52178V(dy4.class, dy4Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static cy4 m48433g0() {
        return (cy4) zzb.m52201O();
    }

    /* JADX INFO: renamed from: h0 */
    public static dy4 m48434h0() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new dy4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new cy4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final rw4 m48436f0() {
        rw4 rw4VarM55327a = rw4.m55327a(this.zza);
        return rw4VarM55327a == null ? rw4.UNRECOGNIZED : rw4VarM55327a;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m48437i0(rw4 rw4Var) {
        this.zza = rw4Var.mo46754k();
    }
}
