package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.nd */
/* JADX INFO: loaded from: classes4.dex */
public final class C10011nd extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10011nd zzb;
    private int zzd;
    private long zze;

    static {
        C10011nd c10011nd = new C10011nd();
        zzb = c10011nd;
        AbstractC10233yf.m59479u(C10011nd.class, c10011nd);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဂ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C10011nd();
        }
        C10031od c10031od = null;
        if (i11 == 4) {
            return new C9991md(c10031od);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
