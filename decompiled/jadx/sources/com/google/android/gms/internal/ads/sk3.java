package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class sk3 extends l95 implements sa5 {
    private static final sk3 zzf;
    private int zza;
    private int zzb;
    private String zzc = "";
    private String zzd = "";
    private pk3 zze;

    static {
        sk3 sk3Var = new sk3();
        zzf = sk3Var;
        l95.m52178V(sk3.class, sk3Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static qk3 m55735f0() {
        return (qk3) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zza", "zzb", rk3.f55669a, "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new sk3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new qk3(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m55737g0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzc = str;
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m55738h0(pk3 pk3Var) {
        Objects.requireNonNull(pk3Var);
        this.zze = pk3Var;
        this.zza |= 8;
    }

    /* JADX INFO: renamed from: j0 */
    public final /* synthetic */ void m55739j0(int i10) {
        this.zzb = 1;
        this.zza = 1 | this.zza;
    }
}
