package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class lv4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final lv4 zzf;
    private int zzb;
    private int zzc;
    private pv4 zzd;
    private c85 zze = c85.f45180b;

    static {
        lv4 lv4Var = new lv4();
        zzf = lv4Var;
        l95.m52178V(lv4.class, lv4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static lv4 m52476i0(c85 c85Var, t85 t85Var) throws ca5 {
        return (lv4) l95.m52171B(zzf, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static kv4 m52477j0() {
        return (kv4) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new lv4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new kv4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m52479f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final pv4 m52480g0() {
        pv4 pv4Var = this.zzd;
        return pv4Var == null ? pv4.m54395h0() : pv4Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m52481h0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m52482k0(pv4 pv4Var) {
        Objects.requireNonNull(pv4Var);
        this.zzd = pv4Var;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m52483l0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zze = c85Var;
    }
}
