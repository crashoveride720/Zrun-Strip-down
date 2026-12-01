package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.mf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9993mf extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9993mf zzb;
    private long zzd;
    private int zze;

    static {
        C9993mf c9993mf = new C9993mf();
        zzb = c9993mf;
        AbstractC10233yf.m59479u(C9993mf.class, c9993mf);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C9975lh(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C9993mf();
        }
        C9953kf c9953kf = null;
        if (i11 == 4) {
            return new C9933jf(c9953kf);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
