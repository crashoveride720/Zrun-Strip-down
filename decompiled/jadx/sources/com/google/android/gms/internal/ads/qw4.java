package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class qw4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final qw4 zzd;
    private int zzb;
    private c85 zzc = c85.f45180b;

    static {
        qw4 qw4Var = new qw4();
        zzd = qw4Var;
        l95.m52178V(qw4.class, qw4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static qw4 m54871h0(c85 c85Var, t85 t85Var) throws ca5 {
        return (qw4) l95.m52171B(zzd, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static pw4 m54872i0() {
        return (pw4) zzd.m52201O();
    }

    /* JADX INFO: renamed from: j0 */
    public static qw4 m54873j0() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new qw4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new pw4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m54875f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final c85 m54876g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m54877k0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzc = c85Var;
    }
}
