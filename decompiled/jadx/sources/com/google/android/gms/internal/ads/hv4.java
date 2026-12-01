package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class hv4 extends l95 implements sa5 {
    private static final hv4 zzd;
    private int zza;
    private jv4 zzb;
    private int zzc;

    static {
        hv4 hv4Var = new hv4();
        zzd = hv4Var;
        l95.m52178V(hv4.class, hv4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static gv4 m50456h0() {
        return (gv4) zzd.m52201O();
    }

    /* JADX INFO: renamed from: i0 */
    public static hv4 m50457i0() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new hv4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new gv4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final jv4 m50459f0() {
        jv4 jv4Var = this.zzb;
        return jv4Var == null ? jv4.m51493h0() : jv4Var;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m50460g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m50461j0(jv4 jv4Var) {
        Objects.requireNonNull(jv4Var);
        this.zzb = jv4Var;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m50462k0(int i10) {
        this.zzc = i10;
    }
}
