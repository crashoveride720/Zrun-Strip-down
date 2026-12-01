package com.google.android.gms.internal.ads;

import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.sp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9460sp extends l95 implements sa5 {
    private static final C9460sp zzA;
    private int zza;
    private long zzu;
    private long zzv;
    private long zzb = -1;
    private long zzc = -1;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private int zzh = 1000;
    private long zzi = -1;
    private long zzj = -1;
    private long zzk = -1;
    private int zzl = 1000;
    private long zzm = -1;
    private long zzn = -1;
    private long zzo = -1;
    private long zzp = -1;
    private long zzw = -1;
    private long zzx = -1;
    private long zzy = -1;
    private long zzz = -1;

    static {
        C9460sp c9460sp = new C9460sp();
        zzA = c9460sp;
        l95.m52178V(C9460sp.class, c9460sp);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9423rp m55769f0() {
        return (C9423rp) zzA.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            r95 r95Var = C8977fq.f47682a;
            return l95.m52179X(zzA, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007᠌\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000b᠌\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", r95Var, "zzi", "zzj", "zzk", "zzl", r95Var, "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz"});
        }
        if (iOrdinal == 3) {
            return new C9460sp();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9423rp(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m55770g0(long j10) {
        this.zza |= 1;
        this.zzb = j10;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m55771h0(long j10) {
        this.zza |= 2;
        this.zzc = j10;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m55772i0(long j10) {
        this.zza |= 4;
        this.zzd = j10;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m55773j0(long j10) {
        this.zza |= 8;
        this.zze = j10;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m55774k0() {
        this.zza &= -9;
        this.zze = -1L;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m55775l0(long j10) {
        this.zza |= 16;
        this.zzf = j10;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m55776m0(long j10) {
        this.zza |= 32;
        this.zzg = j10;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m55777n0(EnumC9015gq enumC9015gq) {
        this.zzh = enumC9015gq.mo46754k();
        this.zza |= 64;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m55778o0(long j10) {
        this.zza |= 128;
        this.zzi = j10;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m55779p0(long j10) {
        this.zza |= 256;
        this.zzj = j10;
    }

    /* JADX INFO: renamed from: q0 */
    public final /* synthetic */ void m55780q0(long j10) {
        this.zza |= 512;
        this.zzk = j10;
    }

    /* JADX INFO: renamed from: r0 */
    public final /* synthetic */ void m55781r0(EnumC9015gq enumC9015gq) {
        this.zzl = enumC9015gq.mo46754k();
        this.zza |= 1024;
    }

    /* JADX INFO: renamed from: s0 */
    public final /* synthetic */ void m55782s0(long j10) {
        this.zza |= 2048;
        this.zzm = j10;
    }

    /* JADX INFO: renamed from: t0 */
    public final /* synthetic */ void m55783t0(long j10) {
        this.zza |= 4096;
        this.zzn = j10;
    }

    /* JADX INFO: renamed from: u0 */
    public final /* synthetic */ void m55784u0(long j10) {
        this.zza |= 8192;
        this.zzo = j10;
    }

    /* JADX INFO: renamed from: v0 */
    public final /* synthetic */ void m55785v0(long j10) {
        this.zza |= 16384;
        this.zzp = j10;
    }

    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ void m55786w0(long j10) {
        this.zza |= 32768;
        this.zzu = j10;
    }

    /* JADX INFO: renamed from: x0 */
    public final /* synthetic */ void m55787x0(long j10) {
        this.zza |= 65536;
        this.zzv = j10;
    }

    /* JADX INFO: renamed from: y0 */
    public final /* synthetic */ void m55788y0(long j10) {
        this.zza |= 131072;
        this.zzw = j10;
    }

    /* JADX INFO: renamed from: z0 */
    public final /* synthetic */ void m55789z0(long j10) {
        this.zza |= RouteGuideParams.EnlargeMapHideType.HIDE_FRONT;
        this.zzx = j10;
    }
}
