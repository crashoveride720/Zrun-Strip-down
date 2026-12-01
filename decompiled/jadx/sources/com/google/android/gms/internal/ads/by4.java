package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class by4 extends l95 implements sa5 {
    private static final by4 zze;
    private int zza;
    private dy4 zzb;
    private int zzc;
    private c85 zzd = c85.f45180b;

    static {
        by4 by4Var = new by4();
        zze = by4Var;
        l95.m52178V(by4.class, by4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static by4 m47392i0(c85 c85Var, t85 t85Var) throws ca5 {
        return (by4) l95.m52171B(zze, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static ay4 m47393j0() {
        return (ay4) zze.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\n", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new by4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ay4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final dy4 m47395f0() {
        dy4 dy4Var = this.zzb;
        return dy4Var == null ? dy4.m48434h0() : dy4Var;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m47396g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m47397h0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m47398k0(dy4 dy4Var) {
        Objects.requireNonNull(dy4Var);
        this.zzb = dy4Var;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m47399l0(int i10) {
        this.zzc = i10;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m47400m0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzd = c85Var;
    }
}
