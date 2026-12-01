package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class pk3 extends l95 implements sa5 {
    private static final pk3 zzf;
    private int zza;
    private t95 zzb = l95.m52186t();
    private String zzc = "";
    private String zzd = "";
    private String zze = "";

    static {
        pk3 pk3Var = new pk3();
        zzf = pk3Var;
        l95.m52178V(pk3.class, pk3Var);
    }

    /* JADX INFO: renamed from: f0 */
    public static ok3 m54294f0() {
        return (ok3) zzf.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ࠞ\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zza", "zzb", mk3.f52666a, "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new pk3();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new ok3(bArr);
    }

    /* JADX INFO: renamed from: g0 */
    public final /* synthetic */ void m54296g0(nk3 nk3Var) {
        Objects.requireNonNull(nk3Var);
        t95 t95Var = this.zzb;
        if (!t95Var.mo53306k()) {
            this.zzb = l95.m52187u(t95Var);
        }
        this.zzb.mo52746B(nk3Var.mo46754k());
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m54297h0(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzc = str;
    }
}
