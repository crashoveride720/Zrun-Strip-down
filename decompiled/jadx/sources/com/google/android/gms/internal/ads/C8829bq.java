package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bq */
/* JADX INFO: loaded from: classes4.dex */
public final class C8829bq extends l95 implements sa5 {
    private static final C8829bq zzf;
    private int zza;
    private c85 zzb;
    private c85 zzc;
    private c85 zzd;
    private c85 zze;

    static {
        C8829bq c8829bq = new C8829bq();
        zzf = c8829bq;
        l95.m52178V(C8829bq.class, c8829bq);
    }

    public C8829bq() {
        c85 c85Var = c85.f45180b;
        this.zzb = c85Var;
        this.zzc = c85Var;
        this.zzd = c85Var;
        this.zze = c85Var;
    }

    /* JADX INFO: renamed from: j0 */
    public static C8829bq m47189j0(byte[] bArr, t85 t85Var) throws ca5 {
        return (C8829bq) l95.m52173D(zzf, bArr, t85Var);
    }

    /* JADX INFO: renamed from: k0 */
    public static C8791aq m47190k0() {
        return (C8791aq) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new C8829bq();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C8791aq(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final c85 m47192f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final c85 m47193g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m47194h0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: i0 */
    public final c85 m47195i0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m47196l0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zza |= 1;
        this.zzb = c85Var;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m47197m0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zza |= 2;
        this.zzc = c85Var;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m47198n0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zza |= 4;
        this.zzd = c85Var;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m47199o0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zza |= 8;
        this.zze = c85Var;
    }
}
