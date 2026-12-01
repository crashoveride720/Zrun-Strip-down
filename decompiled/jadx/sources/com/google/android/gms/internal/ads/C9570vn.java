package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vn */
/* JADX INFO: loaded from: classes4.dex */
public final class C9570vn extends l95 implements sa5 {
    private static final C9570vn zzu;
    private int zza;
    private long zzc;
    private int zzg;
    private long zzi;
    private long zzl;
    private long zzm;
    private int zzo;
    private int zzp;
    private w95 zzb = l95.m52190x();
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";
    private String zzj = "";
    private String zzk = "";
    private t95 zzn = l95.m52186t();

    static {
        C9570vn c9570vn = new C9570vn();
        zzu = c9570vn;
        l95.m52178V(C9570vn.class, c9570vn);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9533un m57025f0() {
        return (C9533un) zzu.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzu, "\u0004\u000f\u0000\u0001\bB\u000f\u0000\u0002\u0000\b\u001b\u0015ဂ\u0000\u0016ဈ\u0001\u0017ဈ\u0002\u0018ဈ\u0003\u0019᠌\u0004(ဈ\u0005)ဂ\u0006<ဈ\u0007=ဈ\b>ဂ\t?ဂ\n@'Aဌ\u000bBဌ\f", new Object[]{"zza", "zzb", C9348po.class, "zzc", "zzd", "zze", "zzf", "zzg", C9273no.f53440a, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (iOrdinal == 3) {
            return new C9570vn();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9533un(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m57027g0(C9348po c9348po) {
        Objects.requireNonNull(c9348po);
        w95 w95Var = this.zzb;
        if (!w95Var.mo53306k()) {
            this.zzb = l95.m52191y(w95Var);
        }
        this.zzb.add(c9348po);
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m57028h0() {
        this.zzb = l95.m52190x();
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m57029i0(long j10) {
        this.zza |= 1;
        this.zzc = j10;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m57030j0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m57031k0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zze = str;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m57032l0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m57033m0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 32;
        this.zzh = str;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m57034n0(long j10) {
        this.zza |= 64;
        this.zzi = j10;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m57035o0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 128;
        this.zzj = str;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m57036p0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 256;
        this.zzk = str;
    }

    /* JADX INFO: renamed from: q0 */
    public final /* synthetic */ void m57037q0(long j10) {
        this.zza |= 512;
        this.zzl = j10;
    }

    /* JADX INFO: renamed from: r0 */
    public final /* synthetic */ void m57038r0(long j10) {
        this.zza |= 1024;
        this.zzm = j10;
    }

    /* JADX INFO: renamed from: s0 */
    public final /* synthetic */ void m57039s0(Iterable iterable) {
        t95 t95Var = this.zzn;
        if (!t95Var.mo53306k()) {
            this.zzn = l95.m52187u(t95Var);
        }
        k75.m51684n(iterable, this.zzn);
    }

    /* JADX INFO: renamed from: u0 */
    public final /* synthetic */ void m57040u0(int i10) {
        this.zzg = i10 - 1;
        this.zza |= 16;
    }

    /* JADX INFO: renamed from: v0 */
    public final /* synthetic */ void m57041v0(int i10) {
        this.zzo = C9504tv.m56339a(i10);
        this.zza |= 2048;
    }

    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ void m57042w0(int i10) {
        this.zzp = 1;
        this.zza |= 4096;
    }
}
