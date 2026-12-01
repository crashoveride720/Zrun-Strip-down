package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class yc5 extends l95 implements sa5 {
    private static final yc5 zzb;
    private w95 zza = l95.m52190x();

    static {
        yc5 yc5Var = new yc5();
        zzb = yc5Var;
        l95.m52178V(yc5.class, yc5Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static xc5 m58202f0() {
        return (xc5) zzb.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", wc5.class});
        }
        if (iOrdinal == 3) {
            return new yc5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new xc5(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m58204g0(wc5 wc5Var) {
        Objects.requireNonNull(wc5Var);
        w95 w95Var = this.zza;
        if (!w95Var.mo53306k()) {
            this.zza = l95.m52191y(w95Var);
        }
        this.zza.add(wc5Var);
    }
}
