package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class aw4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final aw4 zzd;
    private int zzb;
    private c85 zzc = c85.f45180b;

    static {
        aw4 aw4Var = new aw4();
        zzd = aw4Var;
        l95.m52178V(aw4.class, aw4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static aw4 m46658h0(c85 c85Var, t85 t85Var) throws ca5 {
        return (aw4) l95.m52171B(zzd, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static zv4 m46659i0() {
        return (zv4) zzd.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new aw4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zv4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m46661f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final c85 m46662g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m46663j0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzc = c85Var;
    }
}
