package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.cb */
/* JADX INFO: loaded from: classes4.dex */
public final class C9786cb extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9786cb zzb;
    private int zzd;
    private C10248za zze;
    private C9765bb zzf;

    static {
        C9786cb c9786cb = new C9786cb();
        zzb = c9786cb;
        AbstractC10233yf.m59479u(C9786cb.class, c9786cb);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C9786cb();
        }
        C9807db c9807db = null;
        if (i11 == 4) {
            return new C10168va(c9807db);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
