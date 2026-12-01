package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ow4 extends l95 implements sa5 {
    public static final /* synthetic */ int zza = 0;
    private static final ow4 zzf;
    private int zzb;
    private int zzc;
    private c85 zzd = c85.f45180b;
    private qw4 zze;

    static {
        ow4 ow4Var = new ow4();
        zzf = ow4Var;
        l95.m52178V(ow4.class, ow4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static ow4 m54028i0(c85 c85Var, t85 t85Var) throws ca5 {
        return (ow4) l95.m52171B(zzf, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static nw4 m54029j0() {
        return (nw4) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new ow4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new nw4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m54031f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final c85 m54032g0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: h0 */
    public final qw4 m54033h0() {
        qw4 qw4Var = this.zze;
        return qw4Var == null ? qw4.m54873j0() : qw4Var;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m54034k0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzd = c85Var;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m54035l0(qw4 qw4Var) {
        Objects.requireNonNull(qw4Var);
        this.zze = qw4Var;
        this.zzb |= 1;
    }
}
