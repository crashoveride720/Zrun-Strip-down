package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bo */
/* JADX INFO: loaded from: classes4.dex */
public final class C8827bo extends l95 implements sa5 {
    private static final C8827bo zzo;
    private int zza;
    private long zzc;
    private long zzg;
    private long zzh;
    private long zzj;
    private int zzn;
    private String zzb = "";
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzi = "";
    private String zzk = "";
    private String zzl = "";
    private w95 zzm = l95.m52190x();

    static {
        C8827bo c8827bo = new C8827bo();
        zzo = c8827bo;
        l95.m52178V(C8827bo.class, c8827bo);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9645xn m47171f0() {
        return (C9645xn) zzo.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzo, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\r᠌\u000b", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", C9719zn.class, "zzn", C8789ao.f42892a});
        }
        if (iOrdinal == 3) {
            return new C8827bo();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9645xn(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m47173g0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzb = str;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m47174h0(long j10) {
        this.zza |= 2;
        this.zzc = j10;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m47175i0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m47176j0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zze = str;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m47177k0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 16;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m47178l0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1024;
        this.zzl = str;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m47179n0(int i10) {
        this.zzn = i10 - 1;
        this.zza |= 2048;
    }
}
