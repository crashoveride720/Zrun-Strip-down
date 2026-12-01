package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ic */
/* JADX INFO: loaded from: classes4.dex */
public final class C9911ic extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9911ic zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C9911ic c9911ic = new C9911ic();
        zzb = c9911ic;
        AbstractC10233yf.m59479u(C9911ic.class, c9911ic);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", C9747ae.m58872a(), "zzf", C9850fc.f61761a});
        }
        if (i11 == 3) {
            return new C9911ic();
        }
        C9891hc c9891hc = null;
        if (i11 == 4) {
            return new C9829ec(c9891hc);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
