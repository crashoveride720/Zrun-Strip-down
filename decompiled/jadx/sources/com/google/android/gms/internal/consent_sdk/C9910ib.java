package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ib */
/* JADX INFO: loaded from: classes4.dex */
public final class C9910ib extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9910ib zzb;
    private int zzd;
    private boolean zze;

    static {
        C9910ib c9910ib = new C9910ib();
        zzb = c9910ib;
        AbstractC10233yf.m59479u(C9910ib.class, c9910ib);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C9910ib();
        }
        C9929jb c9929jb = null;
        if (i11 == 4) {
            return new C9890hb(c9929jb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
