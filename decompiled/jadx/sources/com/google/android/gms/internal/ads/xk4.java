package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class xk4 {

    /* JADX INFO: renamed from: a */
    public static final hh4 f59789a;

    /* JADX INFO: renamed from: b */
    public static final wp4 f59790b;

    /* JADX INFO: renamed from: c */
    public static final qr4 f59791c;

    static {
        int i10 = tx4.zza;
        f59789a = fq4.m49421d("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zg4.class, 3, l95.m52176T(tx4.class));
        f59790b = new wp4() { // from class: com.google.android.gms.internal.ads.wk4
            @Override // com.google.android.gms.internal.ads.wp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) {
                hh4 hh4Var = xk4.f59789a;
                return gl4.m49774d((ll4) yh4Var, num);
            }
        };
        f59791c = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.vk4
            @Override // com.google.android.gms.internal.ads.pr4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo47861a(gh4 gh4Var) throws GeneralSecurityException {
                gl4 gl4Var = (gl4) gh4Var;
                hh4 hh4Var = xk4.f59789a;
                String strM52351b = gl4Var.m49775e().m52351b();
                wi4 wi4VarM52353d = gl4Var.m49775e().m52353d();
                zg4 zg4VarM56979p = wh4.m57411a(strM52351b).m56979p();
                byte[] bArr = uk4.f57986c;
                try {
                    return bo4.m47181c(new uk4(dx4.m48419h0(pi4.m54287a(wi4VarM52353d, li4.m52300a()), t85.m56047b()), zg4VarM56979p), gl4Var.mo46288c());
                } catch (ca5 e10) {
                    throw new GeneralSecurityException(e10);
                }
            }
        }, gl4.class, zg4.class);
    }

    /* JADX INFO: renamed from: a */
    public static void m57893a(boolean z10) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Registering KMS Envelope AEAD is not supported in FIPS mode");
            return;
        }
        ql4.m54735a(br4.m47229a());
        rq4.m55280a().m55282b(f59790b, ll4.class);
        xq4.m57946a().m57947b(f59791c);
        xp4.m57925a().m57926b(f59789a, true);
    }
}
