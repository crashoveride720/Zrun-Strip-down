package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ta */
/* JADX INFO: loaded from: classes4.dex */
public final class C10128ta extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10128ta zzb;
    private int zzd;
    private C10088ra zze;

    static {
        C10128ta c10128ta = new C10128ta();
        zzb = c10128ta;
        AbstractC10233yf.m59479u(C10128ta.class, c10128ta);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C10128ta();
        }
        C10108sa c10108sa = null;
        if (i11 == 4) {
            return new C10048pa(c10108sa);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
