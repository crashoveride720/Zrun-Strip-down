package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ww4 extends l95 implements sa5 {
    private static final ww4 zze;
    private int zza;
    private yw4 zzb;
    private int zzc;
    private int zzd;

    static {
        ww4 ww4Var = new ww4();
        zze = ww4Var;
        l95.m52178V(ww4.class, ww4Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static ww4 m57617i0(c85 c85Var, t85 t85Var) throws ca5 {
        return (ww4) l95.m52171B(zze, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: j0 */
    public static vw4 m57618j0() {
        return (vw4) zze.m52201O();
    }

    /* JADX INFO: renamed from: k0 */
    public static ww4 m57619k0() {
        return zze;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new ww4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new vw4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final yw4 m57621f0() {
        yw4 yw4Var = this.zzb;
        return yw4Var == null ? yw4.m58419i0() : yw4Var;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m57622g0() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: h0 */
    public final int m57623h0() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: l0 */
    public final /* synthetic */ void m57624l0(yw4 yw4Var) {
        Objects.requireNonNull(yw4Var);
        this.zzb = yw4Var;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: m0 */
    public final /* synthetic */ void m57625m0(int i10) {
        this.zzc = i10;
    }
}
