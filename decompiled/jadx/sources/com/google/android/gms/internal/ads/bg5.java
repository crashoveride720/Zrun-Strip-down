package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class bg5 extends l95 implements sa5 {
    private static final bg5 zzn;
    private int zza;
    private int zzd;
    private boolean zzf;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private gg5 zzk;
    private ag5 zzm;
    private String zzb = "";
    private String zzc = "";
    private int zze = 1;
    private String zzg = "";
    private String zzl = "";

    static {
        bg5 bg5Var = new bg5();
        zzn = bg5Var;
        l95.m52178V(bg5.class, bg5Var);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzn, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005ဇ\u0004\u0006ဈ\u0005\u0007ဇ\u0006\bင\u0007\t᠌\b\nဉ\t\u000bဈ\n\fဉ\u000b", new Object[]{"zza", "zzb", "zzc", "zzd", kg5.f51403a, "zze", jg5.f50802a, "zzf", "zzg", "zzh", "zzi", "zzj", cg5.f45311a, "zzk", "zzl", "zzm"});
        }
        if (iOrdinal == 3) {
            return new bg5();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new yf5(bArr);
    }
}
