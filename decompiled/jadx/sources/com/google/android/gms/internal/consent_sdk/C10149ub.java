package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ub */
/* JADX INFO: loaded from: classes4.dex */
public final class C10149ub extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10149ub zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private C10116si zzg;
    private C10116si zzh;
    private int zzi;

    static {
        C10149ub c10149ub = new C10149ub();
        zzb = c10149ub;
        AbstractC10233yf.m59479u(C10149ub.class, c10149ub);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002\u00047\u0000\u0005<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", "zzh", "zzi", C10129tb.f62124a, C9993mf.class});
        }
        if (i11 == 3) {
            return new C10149ub();
        }
        C9787cc c9787cc = null;
        if (i11 == 4) {
            return new C10109sb(c9787cc);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
