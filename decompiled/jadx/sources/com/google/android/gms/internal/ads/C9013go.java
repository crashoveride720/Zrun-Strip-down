package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.go */
/* JADX INFO: loaded from: classes4.dex */
public final class C9013go extends l95 implements sa5 {
    private static final C9013go zzc;
    private int zza;
    private int zzb = 2;

    static {
        C9013go c9013go = new C9013go();
        zzc = c9013go;
        l95.m52178V(C9013go.class, c9013go);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0004\u0001\u0000\u0001\u001b\u001b\u0001\u0000\u0000\u0000\u001b᠌\u0000", new Object[]{"zza", "zzb", C9050ho.f49369a});
        }
        if (iOrdinal == 3) {
            return new C9013go();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C8975fo(bArr);
    }
}
