package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.b4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9758b4 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9758b4 zzb;
    private int zzd;
    private C10181w3 zze;
    private C10221y3 zzf;
    private String zzg = "";
    private String zzh = "";

    static {
        C9758b4 c9758b4 = new C9758b4();
        zzb = c9758b4;
        AbstractC10233yf.m59479u(C9758b4.class, c9758b4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C9758b4();
        }
        C10241z3 c10241z3 = null;
        if (i11 == 4) {
            return new C9941k3(c10241z3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
