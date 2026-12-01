package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class lc3 extends l95 implements sa5 {
    private static final lc3 zzc;
    private w95 zza = l95.m52190x();
    private long zzb;

    static {
        lc3 lc3Var = new lc3();
        zzc = lc3Var;
        l95.m52178V(lc3.class, lc3Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static kc3 m52263f0() {
        return (kc3) zzc.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0002", new Object[]{"zza", ua3.class, "zzb"});
        }
        if (iOrdinal == 3) {
            return new lc3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new kc3(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m52265g0(ua3 ua3Var) {
        Objects.requireNonNull(ua3Var);
        w95 w95Var = this.zza;
        if (!w95Var.mo53306k()) {
            this.zza = l95.m52191y(w95Var);
        }
        this.zza.add(ua3Var);
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m52266h0(long j10) {
        this.zzb = j10;
    }
}
