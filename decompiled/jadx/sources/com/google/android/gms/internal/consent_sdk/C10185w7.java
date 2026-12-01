package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.w7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10185w7 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10185w7 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C10185w7 c10185w7 = new C10185w7();
        zzb = c10185w7;
        AbstractC10233yf.m59479u(C10185w7.class, c10185w7);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", C10165v7.f62149a, "zzf", C10145u7.f62134a});
        }
        if (i11 == 3) {
            return new C10185w7();
        }
        C10205x7 c10205x7 = null;
        if (i11 == 4) {
            return new C10125t7(c10205x7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
