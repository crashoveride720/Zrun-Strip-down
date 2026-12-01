package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.sd */
/* JADX INFO: loaded from: classes4.dex */
public final class C10111sd extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10111sd zzb;
    private int zzd;
    private int zze;

    static {
        C10111sd c10111sd = new C10111sd();
        zzb = c10111sd;
        AbstractC10233yf.m59479u(C10111sd.class, c10111sd);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C10111sd();
        }
        C10091rd c10091rd = null;
        if (i11 == 4) {
            return new C10071qd(c10091rd);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
