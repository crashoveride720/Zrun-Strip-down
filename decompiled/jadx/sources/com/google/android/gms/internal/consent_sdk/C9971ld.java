package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ld */
/* JADX INFO: loaded from: classes4.dex */
public final class C9971ld extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9971ld zzb;
    private int zzd;
    private InterfaceC9812dg zze = AbstractC10233yf.m59476p();
    private C9751ai zzf;

    static {
        C9971ld c9971ld = new C9971ld();
        zzb = c9971ld;
        AbstractC10233yf.m59479u(C9971ld.class, c9971ld);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzd", "zze", C9912id.class, "zzf"});
        }
        if (i11 == 3) {
            return new C9971ld();
        }
        C10031od c10031od = null;
        if (i11 == 4) {
            return new C9851fd(c10031od);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
