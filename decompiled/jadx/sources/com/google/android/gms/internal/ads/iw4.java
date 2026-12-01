package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class iw4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final iw4 zzf;
    private int zzb;
    private int zzc;
    private kw4 zzd;
    private c85 zze = c85.f45180b;

    static {
        iw4 iw4Var = new iw4();
        zzf = iw4Var;
        l95.m52178V(iw4.class, iw4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static iw4 m50927i0(c85 c85Var, t85 t85Var) throws ca5 {
        return (iw4) l95.m52171B(zzf, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static hw4 m50928j0() {
        return (hw4) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new iw4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new hw4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m50930f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final kw4 m50931g0() {
        kw4 kw4Var = this.zzd;
        return kw4Var == null ? kw4.m52058l0() : kw4Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m50932h0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m50933k0(kw4 kw4Var) {
        Objects.requireNonNull(kw4Var);
        this.zzd = kw4Var;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m50934l0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zze = c85Var;
    }
}
