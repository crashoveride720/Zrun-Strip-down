package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.po */
/* JADX INFO: loaded from: classes4.dex */
public final class C9348po extends l95 implements sa5 {
    private static final C9348po zzi;
    private int zza;
    private long zzb;
    private long zzc;
    private int zzd;
    private long zzg;
    private String zze = "";
    private String zzf = "";
    private String zzh = "";

    static {
        C9348po c9348po = new C9348po();
        zzi = c9348po;
        l95.m52178V(C9348po.class, c9348po);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9310oo m54332f0() {
        return (C9310oo) zzi.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzi, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဈ\u0006", new Object[]{"zza", "zzb", "zzc", "zzd", C9385qo.f55078a, "zze", "zzf", "zzg", "zzh"});
        }
        if (iOrdinal == 3) {
            return new C9348po();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9310oo(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m54334g0(long j10) {
        this.zza |= 1;
        this.zzb = j10;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m54335h0(long j10) {
        this.zza |= 2;
        this.zzc = j10;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m54336i0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zze = str;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m54337j0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 16;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m54338k0(long j10) {
        this.zza |= 32;
        this.zzg = j10;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m54339l0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 64;
        this.zzh = str;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m54340n0(int i10) {
        this.zzd = i10 - 1;
        this.zza |= 4;
    }
}
