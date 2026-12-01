package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.dp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8901dp extends l95 implements sa5 {
    private static final C8901dp zze;
    private int zza;
    private long zzb = -1;
    private int zzc = 1000;
    private int zzd = 1000;

    static {
        C8901dp c8901dp = new C8901dp();
        zze = c8901dp;
        l95.m52178V(C8901dp.class, c8901dp);
    }

    /* JADX INFO: renamed from: f0 */
    public static C8864cp m48303f0() {
        return (C8864cp) zze.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            r95 r95Var = C8977fq.f47682a;
            return l95.m52179X(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zza", "zzb", "zzc", r95Var, "zzd", r95Var});
        }
        if (iOrdinal == 3) {
            return new C8901dp();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C8864cp(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m48305g0(long j10) {
        this.zza |= 1;
        this.zzb = j10;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m48306h0(EnumC9015gq enumC9015gq) {
        this.zzc = enumC9015gq.mo46754k();
        this.zza |= 2;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m48307i0(EnumC9015gq enumC9015gq) {
        this.zzd = enumC9015gq.mo46754k();
        this.zza |= 4;
    }
}
