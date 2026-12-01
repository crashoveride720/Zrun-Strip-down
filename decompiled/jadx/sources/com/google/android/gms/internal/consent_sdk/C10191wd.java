package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.wd */
/* JADX INFO: loaded from: classes4.dex */
public final class C10191wd extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C10191wd zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private InterfaceC9791cg zzg = AbstractC10233yf.m59475o();

    static {
        C10191wd c10191wd = new C10191wd();
        zzb = c10191wd;
        AbstractC10233yf.m59479u(C10191wd.class, c10191wd);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            InterfaceC9770bg interfaceC9770bg = C10151ud.f62135a;
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002ࠬ\u0003᠌\u0001", new Object[]{"zzd", "zze", "zzg", interfaceC9770bg, "zzf", interfaceC9770bg});
        }
        if (i11 == 3) {
            return new C10191wd();
        }
        C10171vd c10171vd = null;
        if (i11 == 4) {
            return new C10131td(c10171vd);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
