package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.c9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9784c9 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9784c9 zzb;
    private int zzd;
    private int zze;
    private C9742a9 zzf;

    static {
        C9784c9 c9784c9 = new C9784c9();
        zzb = c9784c9;
        AbstractC10233yf.m59479u(C9784c9.class, c9784c9);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", C9763b9.f61659a, "zzf"});
        }
        if (i11 == 3) {
            return new C9784c9();
        }
        C9847f9 c9847f9 = null;
        if (i11 == 4) {
            return new C10186w8(c9847f9);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
