package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class rb3 extends l95 implements sa5 {
    private static final rb3 zzc;
    private int zza;
    private nb3 zzb;

    static {
        rb3 rb3Var = new rb3();
        zzc = rb3Var;
        l95.m52178V(rb3.class, rb3Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static qb3 m55085f0() {
        return (qb3) zzc.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0004\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဉ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new rb3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new qb3(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m55087g0(nb3 nb3Var) {
        Objects.requireNonNull(nb3Var);
        this.zzb = nb3Var;
        this.zza |= 1;
    }
}
