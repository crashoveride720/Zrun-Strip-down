package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.iv */
/* JADX INFO: loaded from: classes4.dex */
public final class C9093iv extends l95 implements sa5 {
    private static final C9093iv zzj;
    private int zza;
    private long zzc;
    private long zzf;
    private int zzh;
    private int zzi;
    private c85 zzb = c85.f45180b;
    private String zzd = "";
    private String zze = "";
    private String zzg = "";

    static {
        C9093iv c9093iv = new C9093iv();
        zzj = c9093iv;
        l95.m52178V(C9093iv.class, c9093iv);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9057hv m50909f0() {
        return (C9057hv) zzj.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzj, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ည\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဂ\u0004\u0006ဈ\u0005\u0007ဌ\u0006\bဌ\u0007", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new C9093iv();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9057hv(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m50911g0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zza |= 1;
        this.zzb = c85Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m50912h0(long j10) {
        this.zza |= 2;
        this.zzc = j10;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m50913i0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m50914j0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zze = str;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m50915k0(long j10) {
        this.zza |= 16;
        this.zzf = j10;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m50916l0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 32;
        this.zzg = str;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m50917n0(int i10) {
        this.zzh = 1;
        this.zza |= 64;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m50918o0(int i10) {
        this.zzi = C9504tv.m56339a(i10);
        this.zza |= 128;
    }
}
