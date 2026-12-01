package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class gw4 extends l95 implements sa5 {
    private static final gw4 zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        gw4 gw4Var = new gw4();
        zzd = gw4Var;
        l95.m52178V(gw4.class, gw4Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static fw4 m50055g0() {
        return (fw4) zzd.m52201O();
    }

    /* JADX INFO: renamed from: h0 */
    public static gw4 m50056h0() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new gw4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new fw4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final rw4 m50058f0() {
        rw4 rw4VarM55327a = rw4.m55327a(this.zza);
        return rw4VarM55327a == null ? rw4.UNRECOGNIZED : rw4VarM55327a;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m50059i0(rw4 rw4Var) {
        this.zza = rw4Var.mo46754k();
    }

    /* JADX INFO: renamed from: k0 */
    public final int m50060k0() {
        int i10 = this.zzb;
        int i11 = 2;
        if (i10 != 0) {
            if (i10 == 2) {
                i11 = 4;
            } else if (i10 == 3) {
                i11 = 5;
            } else if (i10 != 4) {
                i11 = i10 != 5 ? 0 : 7;
            } else {
                i11 = 6;
            }
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: l0 */
    public final int m50061l0() {
        int i10 = this.zzc;
        int i11 = 2;
        if (i10 != 0) {
            if (i10 != 1) {
                i11 = i10 != 2 ? 0 : 4;
            } else {
                i11 = 3;
            }
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m50062m0(int i10) {
        this.zzb = i10 - 2;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m50063n0(int i10) {
        this.zzc = i10 - 2;
    }
}
