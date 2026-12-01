package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class dx4 extends l95 implements sa5 {
    private static final dx4 zzd;
    private String zza = "";
    private c85 zzb = c85.f45180b;
    private int zzc;

    static {
        dx4 dx4Var = new dx4();
        zzd = dx4Var;
        l95.m52178V(dx4.class, dx4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static dx4 m48419h0(byte[] bArr, t85 t85Var) throws ca5 {
        return (dx4) l95.m52173D(zzd, bArr, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static cx4 m48420i0() {
        return (cx4) zzd.m52201O();
    }

    /* JADX INFO: renamed from: j0 */
    public static cx4 m48421j0(dx4 dx4Var) {
        return (cx4) zzd.m52202P(dx4Var);
    }

    /* JADX INFO: renamed from: k0 */
    public static dx4 m48422k0() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new dx4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new cx4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final String m48424f0() {
        return this.zza;
    }

    /* JADX INFO: renamed from: g0 */
    public final c85 m48425g0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m48426l0(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m48427m0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzb = c85Var;
    }

    /* JADX INFO: renamed from: o0 */
    public final int m48428o0() {
        int iM58017a = xx4.m58017a(this.zzc);
        if (iM58017a == 0) {
            return 1;
        }
        return iM58017a;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m48429p0(int i10) {
        this.zzc = i10 - 2;
    }
}
