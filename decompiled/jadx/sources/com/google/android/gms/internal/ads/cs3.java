package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class cs3 extends l95 implements sa5 {
    private static final cs3 zzf;
    private int zza;
    private es3 zzb;
    private c85 zzc;
    private c85 zzd;
    private int zze;

    static {
        cs3 cs3Var = new cs3();
        zzf = cs3Var;
        l95.m52178V(cs3.class, cs3Var);
    }

    public cs3() {
        c85 c85Var = c85.f45180b;
        this.zzc = c85Var;
        this.zzd = c85Var;
    }

    /* JADX INFO: renamed from: i0 */
    public static bs3 m47917i0() {
        return (bs3) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002\u0004᠌\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", ss3.f56570a});
        }
        if (iOrdinal == 3) {
            return new cs3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new bs3(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final es3 m47919f0() {
        es3 es3Var = this.zzb;
        return es3Var == null ? es3.m48838m0() : es3Var;
    }

    /* JADX INFO: renamed from: g0 */
    public final c85 m47920g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m47921h0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m47922j0(es3 es3Var) {
        Objects.requireNonNull(es3Var);
        this.zzb = es3Var;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m47923k0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zza |= 2;
        this.zzc = c85Var;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m47924l0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zza |= 4;
        this.zzd = c85Var;
    }

    /* JADX INFO: renamed from: n0 */
    public final int m47925n0() {
        int iM56684a = us3.m56684a(this.zze);
        if (iM56684a == 0) {
            return 1;
        }
        return iM56684a;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m47926o0(int i10) {
        this.zze = i10 - 1;
        this.zza |= 8;
    }
}
