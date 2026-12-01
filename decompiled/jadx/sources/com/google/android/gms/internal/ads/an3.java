package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class an3 extends l95 implements sa5 {
    private static final an3 zzn;
    private int zza;
    private long zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private String zzb = "";
    private v95 zzk = l95.m52188v();
    private v95 zzl = l95.m52188v();
    private v95 zzm = l95.m52188v();

    static {
        an3 an3Var = new an3();
        zzn = an3Var;
        l95.m52178V(an3.class, an3Var);
    }

    /* JADX INFO: renamed from: x0 */
    public static an3 m46351x0() {
        return zzn;
    }

    /* JADX INFO: renamed from: A0 */
    public final /* synthetic */ void m46352A0(int i10) {
        this.zza |= 2;
        this.zzd = i10;
    }

    /* JADX INFO: renamed from: B0 */
    public final /* synthetic */ void m46353B0(boolean z10) {
        this.zza |= 4;
        this.zze = true;
    }

    /* JADX INFO: renamed from: C0 */
    public final /* synthetic */ void m46354C0(boolean z10) {
        this.zza |= 8;
        this.zzf = true;
    }

    /* JADX INFO: renamed from: D0 */
    public final /* synthetic */ void m46355D0(long j10) {
        this.zza |= 16;
        this.zzg = j10;
    }

    /* JADX INFO: renamed from: E0 */
    public final /* synthetic */ void m46356E0(long j10) {
        this.zzh = j10;
    }

    /* JADX INFO: renamed from: F0 */
    public final /* synthetic */ void m46357F0(long j10) {
        this.zza |= 32;
        this.zzi = j10;
    }

    /* JADX INFO: renamed from: G0 */
    public final /* synthetic */ void m46358G0(long j10) {
        this.zza |= 64;
        this.zzj = j10;
    }

    /* JADX INFO: renamed from: H0 */
    public final /* synthetic */ void m46359H0(long j10) {
        v95 v95Var = this.zzk;
        if (!v95Var.mo53306k()) {
            this.zzk = l95.m52189w(v95Var);
        }
        this.zzk.mo51211f(j10);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzn, "\u0004\f\u0000\u0001\u0001\f\f\u0000\u0003\u0000\u0001Ȉ\u0002ဂ\u0000\u0003င\u0001\u0004ဇ\u0002\u0005ဇ\u0003\u0006ဂ\u0004\u0007\u0002\bဂ\u0005\tဂ\u0006\n%\u000b%\f%", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (iOrdinal == 3) {
            return new an3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zm3(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ void m46360f0(long j10) {
        v95 v95Var = this.zzl;
        if (!v95Var.mo53306k()) {
            this.zzl = l95.m52189w(v95Var);
        }
        this.zzl.mo51211f(j10);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m46361g0(long j10) {
        v95 v95Var = this.zzm;
        if (!v95Var.mo53306k()) {
            this.zzm = l95.m52189w(v95Var);
        }
        this.zzm.mo51211f(j10);
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m46362h0() {
        this.zzm = l95.m52188v();
    }

    /* JADX INFO: renamed from: j0 */
    public final String m46363j0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: k0 */
    public final long m46364k0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: l0 */
    public final int m46365l0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m46366m0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m46367n0() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: o0 */
    public final long m46368o0() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: p0 */
    public final long m46369p0() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: q0 */
    public final long m46370q0() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m46371r0() {
        return (this.zza & 64) != 0;
    }

    /* JADX INFO: renamed from: s0 */
    public final List m46372s0() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: t0 */
    public final int m46373t0() {
        return this.zzk.size();
    }

    /* JADX INFO: renamed from: u0 */
    public final int m46374u0() {
        return this.zzl.size();
    }

    /* JADX INFO: renamed from: v0 */
    public final List m46375v0() {
        return this.zzm;
    }

    /* JADX INFO: renamed from: w0 */
    public final int m46376w0() {
        return this.zzm.size();
    }

    /* JADX INFO: renamed from: y0 */
    public final /* synthetic */ void m46377y0(String str) {
        Objects.requireNonNull(str);
        this.zzb = str;
    }

    /* JADX INFO: renamed from: z0 */
    public final /* synthetic */ void m46378z0(long j10) {
        this.zza |= 1;
        this.zzc = j10;
    }
}
