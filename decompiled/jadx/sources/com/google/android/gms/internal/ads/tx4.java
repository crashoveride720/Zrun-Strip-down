package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class tx4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final tx4 zze;
    private int zzb;
    private int zzc;
    private wx4 zzd;

    static {
        tx4 tx4Var = new tx4();
        zze = tx4Var;
        l95.m52178V(tx4.class, tx4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static tx4 m56349h0(c85 c85Var, t85 t85Var) throws ca5 {
        return (tx4) l95.m52171B(zze, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static sx4 m56350i0() {
        return (sx4) zze.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new tx4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new sx4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m56352f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final wx4 m56353g0() {
        wx4 wx4Var = this.zzd;
        return wx4Var == null ? wx4.m57634j0() : wx4Var;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m56354j0(wx4 wx4Var) {
        Objects.requireNonNull(wx4Var);
        this.zzd = wx4Var;
        this.zzb |= 1;
    }
}
