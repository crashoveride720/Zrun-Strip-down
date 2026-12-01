package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gv */
/* JADX INFO: loaded from: classes4.dex */
public final class C9020gv extends l95 implements sa5 {
    private static final C9020gv zze;
    private int zza;
    private int zzb;
    private String zzc = "";
    private t95 zzd = l95.m52186t();

    static {
        C9020gv c9020gv = new C9020gv();
        zze = c9020gv;
        l95.m52178V(C9020gv.class, c9020gv);
    }

    /* JADX INFO: renamed from: f0 */
    public static C8982fv m50046f0() {
        return (C8982fv) zze.m52201O();
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zze, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003'", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new C9020gv();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C8982fv(bArr);
    }

    /* JADX INFO: renamed from: h0 */
    public final /* synthetic */ void m50048h0(int i10) {
        this.zzb = 15;
        this.zza |= 1;
    }
}
