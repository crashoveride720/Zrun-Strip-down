package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ly4 extends l95 implements sa5 {
    private static final ly4 zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        ly4 ly4Var = new ly4();
        zzd = ly4Var;
        l95.m52178V(ly4.class, ly4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static ky4 m52543i0() {
        return (ky4) zzd.m52201O();
    }

    /* JADX INFO: renamed from: j0 */
    public static ly4 m52544j0() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\u0004", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new ly4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ky4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final rw4 m52546f0() {
        rw4 rw4VarM55327a = rw4.m55327a(this.zza);
        return rw4VarM55327a == null ? rw4.UNRECOGNIZED : rw4VarM55327a;
    }

    /* JADX INFO: renamed from: g0 */
    public final rw4 m52547g0() {
        rw4 rw4VarM55327a = rw4.m55327a(this.zzb);
        return rw4VarM55327a == null ? rw4.UNRECOGNIZED : rw4VarM55327a;
    }

    /* JADX INFO: renamed from: h0 */
    public final int m52548h0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m52549k0(rw4 rw4Var) {
        this.zza = rw4Var.mo46754k();
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m52550l0(rw4 rw4Var) {
        this.zzb = rw4Var.mo46754k();
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m52551m0(int i10) {
        this.zzc = i10;
    }
}
