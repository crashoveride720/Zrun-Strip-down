package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class xu4 extends l95 implements sa5 {
    private static final xu4 zzd;
    private int zza;
    private int zzb;
    private zu4 zzc;

    static {
        xu4 xu4Var = new xu4();
        zzd = xu4Var;
        l95.m52178V(xu4.class, xu4Var);
    }

    /* JADX INFO: renamed from: h0 */
    public static xu4 m57983h0(c85 c85Var, t85 t85Var) throws ca5 {
        return (xu4) l95.m52171B(zzd, c85Var, t85Var);
    }

    /* JADX INFO: renamed from: i0 */
    public static wu4 m57984i0() {
        return (wu4) zzd.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new xu4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new wu4(bArr);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m57986f0() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: g0 */
    public final zu4 m57987g0() {
        zu4 zu4Var = this.zzc;
        return zu4Var == null ? zu4.m58802h0() : zu4Var;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m57988j0(int i10) {
        this.zzb = i10;
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m57989k0(zu4 zu4Var) {
        Objects.requireNonNull(zu4Var);
        this.zzc = zu4Var;
        this.zza |= 1;
    }
}
