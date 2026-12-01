package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class fv4 extends l95 implements sa5 {
    private static final fv4 zze;
    private int zza;
    private int zzb;
    private jv4 zzc;
    private c85 zzd = c85.f45180b;

    static {
        fv4 fv4Var = new fv4();
        zze = fv4Var;
        l95.m52178V(fv4.class, fv4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static ev4 m49453i0() {
        return (ev4) zze.m52201O();
    }

    /* JADX INFO: renamed from: j0 */
    public static fv4 m49454j0() {
        return zze;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new fv4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ev4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m49456f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final jv4 m49457g0() {
        jv4 jv4Var = this.zzc;
        return jv4Var == null ? jv4.m51493h0() : jv4Var;
    }

    /* JADX INFO: renamed from: h0 */
    public final c85 m49458h0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m49459k0(jv4 jv4Var) {
        Objects.requireNonNull(jv4Var);
        this.zzc = jv4Var;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m49460l0(c85 c85Var) {
        Objects.requireNonNull(c85Var);
        this.zzd = c85Var;
    }
}
