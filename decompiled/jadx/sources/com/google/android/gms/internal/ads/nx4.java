package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class nx4 extends l95 implements sa5 {
    private static final nx4 zzc;
    private int zza;
    private w95 zzb = l95.m52190x();

    static {
        nx4 nx4Var = new nx4();
        zzc = nx4Var;
        l95.m52178V(nx4.class, nx4Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static kx4 m53652f0() {
        return (kx4) zzc.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zza", "zzb", mx4.class});
        }
        if (iOrdinal == 3) {
            return new nx4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new kx4(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m53654g0(int i10) {
        this.zza = i10;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m53655h0(mx4 mx4Var) {
        Objects.requireNonNull(mx4Var);
        w95 w95Var = this.zzb;
        if (!w95Var.mo53306k()) {
            this.zzb = l95.m52191y(w95Var);
        }
        this.zzb.add(mx4Var);
    }
}
