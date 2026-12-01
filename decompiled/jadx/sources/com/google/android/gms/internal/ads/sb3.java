package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class sb3 extends l95 implements sa5 {
    private static final sb3 zzd;
    private int zza;
    private w95 zzb = l95.m52190x();
    private qc5 zzc;

    static {
        sb3 sb3Var = new sb3();
        zzd = sb3Var;
        l95.m52178V(sb3.class, sb3Var);
    }

    /* JADX INFO: renamed from: g0 */
    public static pb3 m55609g0() {
        return (pb3) zzd.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zza", "zzb", rb3.class, "zzc"});
        }
        if (iOrdinal == 3) {
            return new sb3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new pb3(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m55611f0() {
        return this.zzb.size();
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m55612h0(rb3 rb3Var) {
        Objects.requireNonNull(rb3Var);
        w95 w95Var = this.zzb;
        if (!w95Var.mo53306k()) {
            this.zzb = l95.m52191y(w95Var);
        }
        this.zzb.add(rb3Var);
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m55613i0() {
        this.zzb = l95.m52190x();
    }
}
