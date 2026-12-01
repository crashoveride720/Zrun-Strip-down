package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.aw */
/* JADX INFO: loaded from: classes4.dex */
public final class C8797aw extends l95 implements sa5 {
    private static final C8797aw zzg;
    private int zza;
    private String zzb = "";
    private String zzc = "";
    private long zzd;
    private long zze;
    private long zzf;

    static {
        C8797aw c8797aw = new C8797aw();
        zzg = c8797aw;
        l95.m52178V(C8797aw.class, c8797aw);
    }

    /* JADX INFO: renamed from: k0 */
    public static C8797aw m46641k0(c85 c85Var) throws ca5 {
        return (C8797aw) l95.m52170A(zzg, c85Var);
    }

    /* JADX INFO: renamed from: l0 */
    public static C8797aw m46642l0(c85 c85Var, t85 t85Var) throws ca5 {
        return (C8797aw) l95.m52171B(zzg, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: m0 */
    public static C9727zv m46643m0() {
        return (C9727zv) zzg.m52201O();
    }

    /* JADX INFO: renamed from: n0 */
    public static C8797aw m46644n0() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzg, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new C8797aw();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9727zv(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final String m46646f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final String m46647g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: h0 */
    public final long m46648h0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: i0 */
    public final long m46649i0() {
        return this.zze;
    }

    /* JADX INFO: renamed from: j0 */
    public final long m46650j0() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m46651o0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzb = str;
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m46652p0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzc = str;
    }

    /* JADX INFO: renamed from: q0 */
    public final /* synthetic */ void m46653q0(long j10) {
        this.zza |= 4;
        this.zzd = j10;
    }

    /* JADX INFO: renamed from: r0 */
    public final /* synthetic */ void m46654r0(long j10) {
        this.zza |= 8;
        this.zze = j10;
    }

    /* JADX INFO: renamed from: s0 */
    public final /* synthetic */ void m46655s0(long j10) {
        this.zza |= 16;
        this.zzf = j10;
    }
}
