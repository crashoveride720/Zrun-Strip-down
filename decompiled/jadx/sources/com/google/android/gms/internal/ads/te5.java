package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class te5 extends l95 implements sa5 {
    private static final te5 zzl;
    private int zza;
    private int zzb;
    private zd5 zzd;
    private de5 zze;
    private int zzf;
    private int zzi;
    private byte zzk = 2;
    private String zzc = "";
    private t95 zzg = l95.m52186t();
    private String zzh = "";
    private w95 zzj = l95.m52190x();

    static {
        te5 te5Var = new te5();
        zzl = te5Var;
        l95.m52178V(te5.class, te5Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static se5 m56114h0() {
        return (se5) zzl.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 0) {
            return Byte.valueOf(this.zzk);
        }
        byte[] bArr = null;
        if (iOrdinal == 1) {
            this.zzk = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iOrdinal == 2) {
            return l95.m52179X(zzl, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\b᠌\u0006\t\u001a", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", qe5.f54939a, "zzj"});
        }
        if (iOrdinal == 3) {
            return new te5();
        }
        if (iOrdinal != 4) {
            return null;
        }
        return new se5(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final String m56116f0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m56117g0() {
        return this.zzj.size();
    }

    /* JADX INFO: renamed from: i0 */
    public final /* synthetic */ void m56118i0(int i10) {
        this.zza |= 1;
        this.zzb = i10;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m56119j0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzc = str;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m56120k0(zd5 zd5Var) {
        Objects.requireNonNull(zd5Var);
        this.zzd = zd5Var;
        this.zza |= 4;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m56121l0(String str) {
        Objects.requireNonNull(str);
        w95 w95Var = this.zzj;
        if (!w95Var.mo53306k()) {
            this.zzj = l95.m52191y(w95Var);
        }
        this.zzj.add(str);
    }

    /* JADX INFO: renamed from: n0 */
    public final /* synthetic */ void m56122n0(int i10) {
        this.zzi = i10 - 1;
        this.zza |= 64;
    }
}
