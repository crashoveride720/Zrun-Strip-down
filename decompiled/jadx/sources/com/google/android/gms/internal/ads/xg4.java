package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class xg4 extends l95 implements sa5 {
    private static final xg4 zzf;
    private int zza;
    private ug4 zzb;
    private rb5 zzc;
    private w95 zzd = l95.m52190x();
    private v95 zze = l95.m52188v();

    static {
        xg4 xg4Var = new xg4();
        zzf = xg4Var;
        l95.m52178V(xg4.class, xg4Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static wg4 m57846f0() {
        return (wg4) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004%", new Object[]{"zza", "zzb", "zzc", "zzd", rb5.class, "zze"});
        }
        if (iOrdinal == 3) {
            return new xg4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new wg4(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m57848g0(ug4 ug4Var) {
        Objects.requireNonNull(ug4Var);
        this.zzb = ug4Var;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m57849h0(Iterable iterable) {
        v95 v95Var = this.zze;
        if (!v95Var.mo53306k()) {
            this.zze = l95.m52189w(v95Var);
        }
        k75.m51684n(iterable, this.zze);
    }
}
