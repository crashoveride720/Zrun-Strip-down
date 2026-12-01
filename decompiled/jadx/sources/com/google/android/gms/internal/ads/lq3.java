package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class lq3 extends l95 implements sa5 {
    private static final lq3 zzl;
    private int zza;
    private boolean zzc;
    private boolean zzd;
    private long zzh;
    private boolean zzi;
    private boolean zzb = true;
    private long zze = 600000;
    private long zzf = 3600000;
    private String zzg = "https://pagead2.googlesyndication.com/mads/asp";
    private long zzj = 5;
    private long zzk = 60000;

    static {
        lq3 lq3Var = new lq3();
        zzl = lq3Var;
        l95.m52178V(lq3.class, lq3Var);
    }

    /* JADX INFO: renamed from: m0 */
    public static kq3 m52410m0() {
        return (kq3) zzl.m52201O();
    }

    /* JADX INFO: renamed from: n0 */
    public static lq3 m52411n0() {
        return zzl;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzl, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဈ\u0005\u0007ဂ\u0006\bဇ\u0007\tဂ\b\nဂ\t", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (iOrdinal == 3) {
            return new lq3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new kq3(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m52413f0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: g0 */
    public final long m52414g0() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: h0 */
    public final String m52415h0() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: i0 */
    public final long m52416i0() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m52417j0() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: k0 */
    public final long m52418k0() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: l0 */
    public final long m52419l0() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m52420o0(boolean z10) {
        this.zza |= 4;
        this.zzd = z10;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m52421p0(long j10) {
        this.zza |= 64;
        this.zzh = j10;
    }
}
