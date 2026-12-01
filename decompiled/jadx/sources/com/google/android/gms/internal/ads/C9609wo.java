package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.wo */
/* JADX INFO: loaded from: classes4.dex */
public final class C9609wo extends l95 implements sa5 {
    private static final C9609wo zzc;
    private int zza;
    private int zzb;

    static {
        C9609wo c9609wo = new C9609wo();
        zzc = c9609wo;
        l95.m52178V(C9609wo.class, c9609wo);
    }

    @Override // com.google.android.gms.internal.ads.l95
    /* JADX INFO: renamed from: a0 */
    public final Object mo46167a0(k95 k95Var, Object obj, Object obj2) {
        int iOrdinal = k95Var.ordinal();
        if (iOrdinal == 2) {
            return l95.m52179X(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zza", "zzb", C9720zo.f61187a});
        }
        if (iOrdinal == 3) {
            return new C9609wo();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new C9571vo(bArr);
    }
}
