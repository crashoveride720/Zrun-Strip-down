package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.bc */
/* JADX INFO: loaded from: classes4.dex */
public final class C9766bc extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9766bc zzb;
    private int zzd;
    private int zze;

    static {
        C9766bc c9766bc = new C9766bc();
        zzb = c9766bc;
        AbstractC10233yf.m59479u(C9766bc.class, c9766bc);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C9745ac.f61635a});
        }
        if (i11 == 3) {
            return new C9766bc();
        }
        C9787cc c9787cc = null;
        if (i11 == 4) {
            return new C10249zb(c9787cc);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
