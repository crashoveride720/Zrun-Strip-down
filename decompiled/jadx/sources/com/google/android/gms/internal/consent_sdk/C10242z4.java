package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.z4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10242z4 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10242z4 zzb;

    static {
        C10242z4 c10242z4 = new C10242z4();
        zzb = c10242z4;
        AbstractC10233yf.m59479u(C10242z4.class, c10242z4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        C10222y4 c10222y4 = null;
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new C10242z4();
        }
        if (i11 == 4) {
            return new C10202x4(c10222y4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
