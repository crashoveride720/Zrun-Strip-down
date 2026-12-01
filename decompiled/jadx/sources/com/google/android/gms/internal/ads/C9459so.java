package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.so */
/* JADX INFO: loaded from: classes4.dex */
public final class C9459so extends l95 implements sa5 {
    private static final C9459so zzg;
    private int zza;
    private boolean zzc;
    private boolean zzd;
    private long zzb = 100;
    private long zze = 300;
    private long zzf = 1000;

    static {
        C9459so c9459so = new C9459so();
        zzg = c9459so;
        l95.m52178V(C9459so.class, c9459so);
    }

    /* JADX INFO: renamed from: f0 */
    public static C9459so m55752f0() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzg, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဂ\u0003\u0005ဂ\u0004", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new C9459so();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9422ro(bArr);
    }
}
