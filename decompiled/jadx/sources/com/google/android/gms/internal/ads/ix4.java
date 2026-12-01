package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ix4 extends l95 implements sa5 {
    private static final ix4 zzf;
    private int zza;
    private ax4 zzb;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        ix4 ix4Var = new ix4();
        zzf = ix4Var;
        l95.m52178V(ix4.class, ix4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static hx4 m50938h0() {
        return (hx4) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new ix4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new hx4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final ax4 m50940f0() {
        ax4 ax4Var = this.zzb;
        return ax4Var == null ? ax4.m46681i0() : ax4Var;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m50941g0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m50942i0(ax4 ax4Var) {
        Objects.requireNonNull(ax4Var);
        this.zzb = ax4Var;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m50943j0(int i10) {
        this.zzd = i10;
    }

    /* JADX INFO: renamed from: l0 */
    public final int m50944l0() {
        int i10 = this.zzc;
        int i11 = 2;
        if (i10 != 0) {
            if (i10 == 1) {
                i11 = 3;
            } else if (i10 != 2) {
                i11 = i10 != 3 ? 0 : 5;
            } else {
                i11 = 4;
            }
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: m0 */
    public final int m50945m0() {
        int iM58017a = xx4.m58017a(this.zze);
        if (iM58017a == 0) {
            return 1;
        }
        return iM58017a;
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m50946n0(int i10) {
        this.zzc = bx4.m47389a(i10);
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m50947o0(int i10) {
        this.zze = i10 - 2;
    }
}
