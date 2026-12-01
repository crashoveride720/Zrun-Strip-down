package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.s7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10105s7 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10105s7 zzb;
    private int zzd;
    private int zze;
    private C9985m7 zzf;
    private C10085r7 zzg;

    static {
        C10105s7 c10105s7 = new C10105s7();
        zzb = c10105s7;
        AbstractC10233yf.m59479u(C10105s7.class, c10105s7);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", C10005n7.f61974a, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C10105s7();
        }
        C10205x7 c10205x7 = null;
        if (i11 == 4) {
            return new C9945k7(c10205x7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
