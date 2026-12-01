package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ed */
/* JADX INFO: loaded from: classes4.dex */
public final class C9830ed extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9830ed zzb;
    private int zzd;
    private String zze = "";

    static {
        C9830ed c9830ed = new C9830ed();
        zzb = c9830ed;
        AbstractC10233yf.m59479u(C9830ed.class, c9830ed);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C9830ed();
        }
        C10031od c10031od = null;
        if (i11 == 4) {
            return new C9809dd(c10031od);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
