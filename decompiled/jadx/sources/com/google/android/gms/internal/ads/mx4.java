package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class mx4 extends l95 implements sa5 {
    private static final mx4 zze;
    private String zza = "";
    private int zzb;
    private int zzc;
    private int zzd;

    static {
        mx4 mx4Var = new mx4();
        zze = mx4Var;
        l95.m52178V(mx4.class, mx4Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static lx4 m53174f0() {
        return (lx4) zze.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new mx4();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new lx4(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m53176g0(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m53177h0(int i10) {
        this.zzc = i10;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m53178j0(int i10) {
        this.zzb = bx4.m47389a(i10);
    }

    /* JADX INFO: renamed from: k0 */
    public final /* synthetic */ void m53179k0(int i10) {
        this.zzd = i10 == 1 ? x95.m57777a() : i10 - 2;
    }
}
