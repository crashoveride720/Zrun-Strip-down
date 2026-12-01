package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.f4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9842f4 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9842f4 zzb;

    static {
        C9842f4 c9842f4 = new C9842f4();
        zzb = c9842f4;
        AbstractC10233yf.m59479u(C9842f4.class, c9842f4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        C9883h4 c9883h4 = null;
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new C9842f4();
        }
        if (i11 == 4) {
            return new C9821e4(c9883h4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
