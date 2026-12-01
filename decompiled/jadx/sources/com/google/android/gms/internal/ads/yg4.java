package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class yg4 extends l95 implements sa5 {
    private static final yg4 zzb;
    private w95 zza = l95.m52190x();

    static {
        yg4 yg4Var = new yg4();
        zzb = yg4Var;
        l95.m52178V(yg4.class, yg4Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static vg4 m58217g0() {
        return (vg4) zzb.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", xg4.class});
        }
        if (iOrdinal == 3) {
            return new yg4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new vg4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m58219f0() {
        return this.zza.size();
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m58220h0(xg4 xg4Var) {
        Objects.requireNonNull(xg4Var);
        w95 w95Var = this.zza;
        if (!w95Var.mo53306k()) {
            this.zza = l95.m52191y(w95Var);
        }
        this.zza.add(xg4Var);
    }
}
