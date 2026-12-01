package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class h00 extends l95<h00, g00> implements sa5 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final h00 zzf;
    private int zzc;
    private int zzd;
    private x00 zze;

    static {
        h00 h00Var = new h00();
        zzf = h00Var;
        l95.m52178V(h00.class, h00Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzc", "zzd", w20.m57233b(), "zze"});
        }
        if (iOrdinal == 3) {
            return new h00();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new g00(bArr);
    }
}
