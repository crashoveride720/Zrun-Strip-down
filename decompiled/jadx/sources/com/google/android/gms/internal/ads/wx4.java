package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class wx4 extends l95 implements sa5 {
    private static final wx4 zzd;
    private int zza;
    private String zzb = "";
    private dx4 zzc;

    static {
        wx4 wx4Var = new wx4();
        zzd = wx4Var;
        l95.m52178V(wx4.class, wx4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static wx4 m57632h0(c85 c85Var, t85 t85Var) throws ca5 {
        return (wx4) l95.m52171B(zzd, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static vx4 m57633i0() {
        return (vx4) zzd.m52201O();
    }

    /* JADX INFO: renamed from: j0 */
    public static wx4 m57634j0() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new wx4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new vx4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final String m57636f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final dx4 m57637g0() {
        dx4 dx4Var = this.zzc;
        return dx4Var == null ? dx4.m48422k0() : dx4Var;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m57638k0(String str) {
        Objects.requireNonNull(str);
        this.zzb = str;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m57639l0(dx4 dx4Var) {
        Objects.requireNonNull(dx4Var);
        this.zzc = dx4Var;
        this.zza |= 1;
    }
}
