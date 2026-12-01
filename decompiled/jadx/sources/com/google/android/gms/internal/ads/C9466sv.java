package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.sv */
/* JADX INFO: loaded from: classes4.dex */
public final class C9466sv extends l95 implements sa5 {
    private static final C9466sv zze;
    private int zza;
    private C8797aw zzb;
    private c85 zzc;
    private c85 zzd;

    static {
        C9466sv c9466sv = new C9466sv();
        zze = c9466sv;
        l95.m52178V(C9466sv.class, c9466sv);
    }

    public C9466sv() {
        c85 c85Var = c85.f45180b;
        this.zzc = c85Var;
        this.zzd = c85Var;
    }

    /* JADX INFO: renamed from: i0 */
    public static C9466sv m55861i0(c85 c85Var, t85 t85Var) throws ca5 {
        return (C9466sv) l95.m52171B(zze, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static C9466sv m55862j0(byte[] bArr, t85 t85Var) throws ca5 {
        return (C9466sv) l95.m52173D(zze, bArr, t85Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new C9466sv();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9429rv(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final C8797aw m55864f0() {
        C8797aw c8797aw = this.zzb;
        return c8797aw == null ? C8797aw.m46644n0() : c8797aw;
    }

    /* JADX INFO: renamed from: g0 */
    public final c85 m55865g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m55866h0() {
        return this.zzd;
    }
}
