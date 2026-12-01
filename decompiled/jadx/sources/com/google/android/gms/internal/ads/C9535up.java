package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.up */
/* JADX INFO: loaded from: classes4.dex */
public final class C9535up extends l95 implements sa5 {
    private static final C9535up zzj;
    private int zza;
    private long zzb = -1;
    private long zzc = -1;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;

    static {
        C9535up c9535up = new C9535up();
        zzj = c9535up;
        l95.m52178V(C9535up.class, c9535up);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9498tp m56662f0() {
        return (C9498tp) zzj.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzj, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new C9535up();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9498tp(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m56664g0(long j10) {
        this.zza |= 1;
        this.zzb = j10;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m56665h0(long j10) {
        this.zza |= 4;
        this.zzd = j10;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m56666i0(long j10) {
        this.zza |= 8;
        this.zze = j10;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m56667j0(long j10) {
        this.zza |= 16;
        this.zzf = j10;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m56668k0(long j10) {
        this.zza |= 32;
        this.zzg = j10;
    }
}
