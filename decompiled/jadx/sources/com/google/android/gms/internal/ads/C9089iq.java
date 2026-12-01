package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.iq */
/* JADX INFO: loaded from: classes4.dex */
public final class C9089iq extends l95 implements sa5 {
    private static final C9089iq zzi;
    private int zza;
    private long zzd;
    private long zzf;
    private long zzg;
    private String zzb = "";
    private String zzc = "";
    private String zze = "D";
    private String zzh = "";

    static {
        C9089iq c9089iq = new C9089iq();
        zzi = c9089iq;
        l95.m52178V(C9089iq.class, c9089iq);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9052hq m50813f0() {
        return (C9052hq) zzi.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzi, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဈ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (iOrdinal == 3) {
            return new C9089iq();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9052hq(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m50815g0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzb = str;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m50816h0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzc = str;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m50817i0(long j10) {
        this.zza |= 4;
        this.zzd = j10;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m50818j0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zze = str;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m50819k0(long j10) {
        this.zza |= 16;
        this.zzf = j10;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m50820l0(long j10) {
        this.zza |= 32;
        this.zzg = j10;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m50821m0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 64;
        this.zzh = str;
    }
}
