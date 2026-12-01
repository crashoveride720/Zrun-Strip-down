package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ai */
/* JADX INFO: loaded from: classes4.dex */
public final class C9751ai extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9751ai zzb;
    private long zzd;
    private int zze;

    static {
        C9751ai c9751ai = new C9751ai();
        zzb = c9751ai;
        AbstractC10233yf.m59479u(C9751ai.class, c9751ai);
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
            return new C9751ai();
        }
        C10255zh c10255zh = null;
        if (i11 == 4) {
            return new C10235yh(c10255zh);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
