package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class oe5 extends l95 implements sa5 {
    private static final oe5 zzf;
    private int zza;
    private int zzb;
    private String zzc = "";
    private c85 zzd;
    private c85 zze;

    static {
        oe5 oe5Var = new oe5();
        zzf = oe5Var;
        l95.m52178V(oe5.class, oe5Var);
    }

    public oe5() {
        c85 c85Var = c85.f45180b;
        this.zzd = c85Var;
        this.zze = c85Var;
    }

    /* JADX INFO: renamed from: f0 */
    public static me5 m53827f0() {
        return (me5) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zza", "zzb", ne5.f53294a, "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new oe5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new me5(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m53829g0(String str) {
        this.zza |= 2;
        this.zzc = "image/png";
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m53830h0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zza |= 4;
        this.zzd = c85Var;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m53831j0(int i10) {
        this.zzb = 1;
        this.zza = 1 | this.zza;
    }
}
