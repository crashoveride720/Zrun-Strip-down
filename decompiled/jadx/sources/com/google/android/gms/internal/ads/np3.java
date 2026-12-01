package com.google.android.gms.internal.ads;

import com.jieli.component.utils.SystemUtil;
import java.util.Objects;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes4.dex */
public final class np3 extends l95 implements sa5 {
    private static final np3 zzH;
    private boolean zzC;
    private boolean zzF;
    private boolean zzG;
    private int zza;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private int zzh;
    private jq3 zzj;
    private boolean zzk;
    private lq3 zzn;
    private int zzc = 1;
    private boolean zzd = true;
    private String zzg = "unknown_host";
    private boolean zzi = true;
    private long zzl = 100;
    private long zzm = 2000;
    private long zzo = 10;
    private long zzp = 100;
    private long zzu = 20000;
    private String zzv = "";
    private String zzw = "";
    private long zzx = 500;
    private long zzy = 3000;
    private boolean zzz = true;
    private boolean zzA = true;
    private boolean zzB = true;
    private boolean zzD = true;
    private boolean zzE = true;

    static {
        np3 np3Var = new np3();
        zzH = np3Var;
        l95.m52178V(np3.class, np3Var);
    }

    /* JADX INFO: renamed from: W0 */
    public static lp3 m53541W0() {
        return (lp3) zzH.m52201O();
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m53543A0() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: B0 */
    public final String m53544B0() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: C0 */
    public final boolean m53545C0() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: D0 */
    public final jq3 m53546D0() {
        jq3 jq3Var = this.zzj;
        return jq3Var == null ? jq3.m51456k0() : jq3Var;
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m53547E0() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: F0 */
    public final long m53548F0() {
        return this.zzl;
    }

    /* JADX INFO: renamed from: G0 */
    public final long m53549G0() {
        return this.zzm;
    }

    /* JADX INFO: renamed from: H0 */
    public final lq3 m53550H0() {
        lq3 lq3Var = this.zzn;
        return lq3Var == null ? lq3.m52411n0() : lq3Var;
    }

    /* JADX INFO: renamed from: I0 */
    public final long m53551I0() {
        return this.zzo;
    }

    /* JADX INFO: renamed from: J0 */
    public final long m53552J0() {
        return this.zzp;
    }

    /* JADX INFO: renamed from: K0 */
    public final long m53553K0() {
        return this.zzu;
    }

    /* JADX INFO: renamed from: L0 */
    public final String m53554L0() {
        return this.zzv;
    }

    /* JADX INFO: renamed from: M0 */
    public final String m53555M0() {
        return this.zzw;
    }

    /* JADX INFO: renamed from: N0 */
    public final long m53556N0() {
        return this.zzx;
    }

    /* JADX INFO: renamed from: O0 */
    public final long m53557O0() {
        return this.zzy;
    }

    /* JADX INFO: renamed from: P0 */
    public final boolean m53558P0() {
        return this.zzz;
    }

    /* JADX INFO: renamed from: Q0 */
    public final boolean m53559Q0() {
        return this.zzA;
    }

    /* JADX INFO: renamed from: R0 */
    public final boolean m53560R0() {
        return this.zzC;
    }

    /* JADX INFO: renamed from: S0 */
    public final boolean m53561S0() {
        return this.zzD;
    }

    /* JADX INFO: renamed from: T0 */
    public final boolean m53562T0() {
        return this.zzE;
    }

    /* JADX INFO: renamed from: U0 */
    public final boolean m53563U0() {
        return this.zzF;
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m53564V0() {
        return this.zzG;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            r95 r95Var = op3.f54007a;
            return l95.m52179X(zzH, "\u0004\u001c\u0000\u0001\u0001\u001d\u001c\u0000\u0000\u0000\u0001᠌\u0000\u0003ဈ\u0005\u0004ဇ\u0007\u0005ဉ\b\u0006ဇ\t\u0007ဂ\u000b\bဉ\f\tဇ\u0002\nဂ\r\u000bဂ\u000e\fဂ\u000f\rဈ\u0010\u000eဈ\u0011\u000fဂ\u0012\u0010ဂ\u0013\u0011ဇ\u0014\u0012ဂ\n\u0013ဇ\u0015\u0014ဇ\u0016\u0015ဇ\u0017\u0016᠌\u0001\u0017ဇ\u0003\u0018ဇ\u0004\u0019ဌ\u0006\u001aဇ\u0018\u001bဇ\u0019\u001cဇ\u001a\u001dဇ\u001b", new Object[]{"zza", "zzb", r95Var, "zzg", "zzi", "zzj", "zzk", "zzm", "zzn", "zzd", "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzl", "zzA", "zzB", "zzC", "zzc", r95Var, "zze", "zzf", "zzh", "zzD", "zzE", "zzF", "zzG"});
        }
        if (iOrdinal == 3) {
            return new np3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new lp3(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ void m53565f0(boolean z10) {
        this.zza |= 4;
        this.zzd = z10;
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m53566g0(boolean z10) {
        this.zza |= 8;
        this.zze = z10;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m53567h0(boolean z10) {
        this.zza |= 16;
        this.zzf = z10;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m53568i0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 32;
        this.zzg = str;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m53569j0(jq3 jq3Var) {
        Objects.requireNonNull(jq3Var);
        this.zzj = jq3Var;
        this.zza |= 256;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m53570k0(long j10) {
        this.zza |= 1024;
        this.zzl = j10;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m53571l0(long j10) {
        this.zza |= 2048;
        this.zzm = j10;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m53572m0(lq3 lq3Var) {
        Objects.requireNonNull(lq3Var);
        this.zzn = lq3Var;
        this.zza |= 4096;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m53573n0(long j10) {
        this.zza |= 524288;
        this.zzy = j10;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m53574o0(boolean z10) {
        this.zza |= 1048576;
        this.zzz = z10;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m53575p0(boolean z10) {
        this.zza |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        this.zzD = z10;
    }

    /* JADX INFO: renamed from: q0 */
    public final /* synthetic */ void m53576q0(boolean z10) {
        this.zza |= SystemUtil.FLAG_MUTABLE;
        this.zzE = z10;
    }

    /* JADX INFO: renamed from: s0 */
    public final int m53577s0() {
        int iM54352a = pp3.m54352a(this.zzb);
        if (iM54352a == 0) {
            return 1;
        }
        return iM54352a;
    }

    /* JADX INFO: renamed from: t0 */
    public final int m53578t0() {
        int iM54352a = pp3.m54352a(this.zzc);
        if (iM54352a == 0) {
            return 2;
        }
        return iM54352a;
    }

    /* JADX INFO: renamed from: u0 */
    public final int m53579u0() {
        int i10;
        switch (this.zzh) {
            case 0:
                i10 = 2;
                break;
            case 1:
                i10 = 3;
                break;
            case 2:
                i10 = 4;
                break;
            case 3:
                i10 = 5;
                break;
            case 4:
                i10 = 6;
                break;
            case 5:
                i10 = 7;
                break;
            case 6:
                i10 = 8;
                break;
            default:
                i10 = 0;
                break;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    /* JADX INFO: renamed from: v0 */
    public final /* synthetic */ void m53580v0(int i10) {
        this.zzb = i10 - 1;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ void m53581w0(int i10) {
        this.zzc = i10 - 1;
        this.zza |= 2;
    }

    /* JADX INFO: renamed from: x0 */
    public final /* synthetic */ void m53582x0(int i10) {
        this.zzh = 1;
        this.zza |= 64;
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m53583y0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m53584z0() {
        return this.zze;
    }
}
