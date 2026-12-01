package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.yb */
/* JADX INFO: loaded from: classes4.dex */
public final class C10229yb extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10229yb zzb;
    private int zzd;
    private int zze;

    static {
        C10229yb c10229yb = new C10229yb();
        zzb = c10229yb;
        AbstractC10233yf.m59479u(C10229yb.class, c10229yb);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", C10189wb.f62166a});
        }
        if (i11 == 3) {
            return new C10229yb();
        }
        C9787cc c9787cc = null;
        if (i11 == 4) {
            return new C10209xb(c9787cc);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
