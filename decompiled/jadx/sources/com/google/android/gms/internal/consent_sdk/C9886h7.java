package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.h7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9886h7 extends AbstractC10233yf implements InterfaceC9813dh {
    private static final C9886h7 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private long zzg;
    private int zzh;

    static {
        C9886h7 c9886h7 = new C9886h7();
        zzb = c9886h7;
        AbstractC10233yf.m59479u(C9886h7.class, c9886h7);
    }

    /* JADX INFO: renamed from: v */
    public static C9845f7 m59109v() {
        return (C9845f7) zzb.m59484k();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m59111x(C9886h7 c9886h7, C9823e6 c9823e6) {
        c9823e6.getClass();
        c9886h7.zzf = c9823e6;
        c9886h7.zze = 38;
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m59112y(C9886h7 c9886h7, long j10) {
        c9886h7.zzd |= 1;
        c9886h7.zzg = j10;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10233yf
    /* JADX INFO: renamed from: h */
    public final Object mo58869h(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC10233yf.m59478r(zzb, "\u0004\u0019\u0001\u0001\b&\u0019\u0000\u0000\u0000\b<\u0000\tဂ\u0000\u000b<\u0000\f<\u0000\r<\u0000\u000f<\u0000\u0011<\u0000\u0012<\u0000\u0013<\u0000\u0014<\u0000\u0015<\u0000\u0016<\u0000\u0019<\u0000\u001a<\u0000\u001b<\u0000\u001dင\u0001\u001e<\u0000\u001f<\u0000 <\u0000!<\u0000\"<\u0000#<\u0000$<\u0000%<\u0000&<\u0000", new Object[]{"zzf", "zze", "zzd", C9848fa.class, "zzg", C9828eb.class, C10225y7.class, C9758b4.class, C9868g9.class, C10042p4.class, C9824e7.class, C9903i4.class, C9904i5.class, C9907i8.class, C10086r8.class, C10190wc.class, C10128ta.class, C10111sd.class, "zzh", C10051pd.class, C9949kb.class, C10123t5.class, C9911ic.class, C9808dc.class, C10102s4.class, C10191wd.class, C9767bd.class, C9823e6.class});
        }
        if (i11 == 3) {
            return new C9886h7();
        }
        C9866g7 c9866g7 = null;
        if (i11 == 4) {
            return new C9845f7(c9866g7);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
