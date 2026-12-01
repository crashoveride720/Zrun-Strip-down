package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class jy4 extends l95 implements sa5 {
    private static final jy4 zze;
    private int zza;
    private ly4 zzb;
    private int zzc;
    private c85 zzd = c85.f45180b;

    static {
        jy4 jy4Var = new jy4();
        zze = jy4Var;
        l95.m52178V(jy4.class, jy4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static jy4 m51537i0(c85 c85Var, t85 t85Var) throws ca5 {
        return (jy4) l95.m52171B(zze, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static iy4 m51538j0() {
        return (iy4) zze.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\n", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new jy4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new iy4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final ly4 m51540f0() {
        ly4 ly4Var = this.zzb;
        return ly4Var == null ? ly4.m52544j0() : ly4Var;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m51541g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m51542h0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m51543k0(ly4 ly4Var) {
        Objects.requireNonNull(ly4Var);
        this.zzb = ly4Var;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m51544l0(int i10) {
        this.zzc = i10;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m51545m0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzd = c85Var;
    }
}
