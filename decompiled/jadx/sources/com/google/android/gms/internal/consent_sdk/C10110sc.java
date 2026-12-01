package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.sc */
/* JADX INFO: loaded from: classes4.dex */
public final class C10110sc extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10110sc zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C10110sc c10110sc = new C10110sc();
        zzb = c10110sc;
        AbstractC10233yf.m59479u(C10110sc.class, c10110sc);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", C10070qc.f62030a, "zzf", C10090rc.f62042a});
        }
        if (i11 == 3) {
            return new C10110sc();
        }
        C10170vc c10170vc = null;
        if (i11 == 4) {
            return new C10050pc(c10170vc);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
