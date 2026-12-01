package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class wv4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final wv4 zzd;
    private int zzb;
    private c85 zzc = c85.f45180b;

    static {
        wv4 wv4Var = new wv4();
        zzd = wv4Var;
        l95.m52178V(wv4.class, wv4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static wv4 m57611h0(c85 c85Var, t85 t85Var) throws ca5 {
        return (wv4) l95.m52171B(zzd, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static vv4 m57612i0() {
        return (vv4) zzd.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new wv4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new vv4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m57614f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final c85 m57615g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m57616j0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzc = c85Var;
    }
}
