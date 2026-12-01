package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class kw4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final kw4 zzg;
    private int zzb;
    private int zzc;
    private gw4 zzd;
    private c85 zze;
    private c85 zzf;

    static {
        kw4 kw4Var = new kw4();
        zzg = kw4Var;
        l95.m52178V(kw4.class, kw4Var);
    }

    public kw4() {
        c85 c85Var = c85.f45180b;
        this.zze = c85Var;
        this.zzf = c85Var;
    }

    /* JADX INFO: renamed from: j0 */
    public static kw4 m52056j0(c85 c85Var, t85 t85Var) throws ca5 {
        return (kw4) l95.m52171B(zzg, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: k0 */
    public static jw4 m52057k0() {
        return (jw4) zzg.m52201O();
    }

    /* JADX INFO: renamed from: l0 */
    public static kw4 m52058l0() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzg, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new kw4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new jw4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m52060f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final gw4 m52061g0() {
        gw4 gw4Var = this.zzd;
        return gw4Var == null ? gw4.m50056h0() : gw4Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m52062h0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: i0 */
    public final c85 m52063i0() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m52064m0(gw4 gw4Var) {
        Objects.requireNonNull(gw4Var);
        this.zzd = gw4Var;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m52065n0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zze = c85Var;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m52066o0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzf = c85Var;
    }
}
