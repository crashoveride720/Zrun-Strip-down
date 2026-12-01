package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ve5 extends l95 implements sa5 {
    private static final ve5 zzj;
    private int zza;
    private long zzc;
    private boolean zzd;
    private int zze;
    private boolean zzh;
    private boolean zzi;
    private String zzb = "";
    private String zzf = "";
    private String zzg = "";

    static {
        ve5 ve5Var = new ve5();
        zzj = ve5Var;
        l95.m52178V(ve5.class, ve5Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static ue5 m56955f0() {
        return (ue5) zzj.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzj, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဇ\u0006\bဇ\u0007", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", we5.f59065a, "zzf", "zzg", "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new ve5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ue5(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m56957g0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzb = str;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m56958h0(long j10) {
        this.zza |= 2;
        this.zzc = j10;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m56959i0(boolean z10) {
        this.zza |= 4;
        this.zzd = z10;
    }
}
