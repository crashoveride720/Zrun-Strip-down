package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.c6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9781c6 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9781c6 zzb;
    private int zzd;
    private String zze = "";

    static {
        C9781c6 c9781c6 = new C9781c6();
        zzb = c9781c6;
        AbstractC10233yf.m59479u(C9781c6.class, c9781c6);
    }

    /* JADX INFO: renamed from: v */
    public static C9760b6 m58925v() {
        return (C9760b6) zzb.m59484k();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m58927x(C9781c6 c9781c6, String str) {
        c9781c6.zzd |= 1;
        c9781c6.zze = "4.0.0";
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ለ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C9781c6();
        }
        C9802d6 c9802d6 = null;
        if (i11 == 4) {
            return new C9760b6(c9802d6);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
