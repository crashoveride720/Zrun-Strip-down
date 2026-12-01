package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class yb3 extends l95 implements sa5 {
    private static final yb3 zzi;
    private long zzb;
    private long zzc;
    private boolean zzd;
    private long zze;
    private long zzf;
    private int zzh;
    private String zza = "";
    private String zzg = "";

    static {
        yb3 yb3Var = new yb3();
        zzi = yb3Var;
        l95.m52178V(yb3.class, yb3Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static xb3 m58184f0() {
        return (xb3) zzi.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzi, "\u0004\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0002\u0004\u0007\u0005\u0002\u0006\u0002\u0007Ȉ\b\f", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (iOrdinal == 3) {
            return new yb3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new xb3(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m58186g0(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m58187h0(long j10) {
        this.zzb = j10;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m58188i0(long j10) {
        this.zzc = j10;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m58189j0(boolean z10) {
        this.zzd = z10;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m58190k0(long j10) {
        this.zze = j10;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m58191l0(long j10) {
        this.zzf = j10;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m58192m0(String str) {
        Objects.requireNonNull(str);
        this.zzg = str;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m58193o0(int i10) {
        this.zzh = i10 - 2;
    }
}
