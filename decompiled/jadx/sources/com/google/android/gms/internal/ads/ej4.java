package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ej4 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f46975a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.dj4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return u45.m56417b((aj4) gh4Var);
        }
    }, aj4.class, zg4.class);

    /* JADX INFO: renamed from: b */
    public static final hh4 f46976b;

    /* JADX INFO: renamed from: c */
    public static final sq4 f46977c;

    /* JADX INFO: renamed from: d */
    public static final wp4 f46978d;

    /* JADX INFO: renamed from: e */
    public static final int f46979e;

    static {
        int i10 = bv4.zza;
        f46976b = fq4.m49421d("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", zg4.class, 3, l95.m52176T(bv4.class));
        f46977c = new sq4() { // from class: com.google.android.gms.internal.ads.cj4
        };
        f46978d = new wp4() { // from class: com.google.android.gms.internal.ads.bj4
            @Override // com.google.android.gms.internal.ads.wp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) throws GeneralSecurityException {
                jj4 jj4Var = (jj4) yh4Var;
                qr4 qr4Var = ej4.f46975a;
                if (jj4Var.m51373c() != 16 && jj4Var.m51373c() != 32) {
                    C3558d.m15416a("AES key size must be 16 or 32 bytes");
                    return null;
                }
                zi4 zi4Var = new zi4(null);
                zi4Var.m58705a(jj4Var);
                zi4Var.m58708d(num);
                zi4Var.m58706b(c65.m47659b(jj4Var.m51373c()));
                zi4Var.m58707c(c65.m47659b(jj4Var.m51374d()));
                return zi4Var.m58709e();
            }
        };
        f46979e = 2;
    }

    /* JADX INFO: renamed from: a */
    public static void m48744a(boolean z10) throws GeneralSecurityException {
        int i10 = f46979e;
        if (!zo4.m58761a(i10)) {
            C3558d.m15416a("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        tm4.m56187e(br4.m47229a());
        xq4.m57946a().m57947b(f46975a);
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", am4.f42852e);
        fj4 fj4Var = new fj4(null);
        fj4Var.m49292a(16);
        fj4Var.m49293b(32);
        fj4Var.m49295d(16);
        fj4Var.m49294c(16);
        hj4 hj4Var = hj4.f49312d;
        fj4Var.m49297f(hj4Var);
        ij4 ij4Var = ij4.f49939d;
        fj4Var.m49296e(ij4Var);
        map.put("AES128_CTR_HMAC_SHA256_RAW", fj4Var.m49298g());
        map.put("AES256_CTR_HMAC_SHA256", am4.f42853f);
        fj4 fj4Var2 = new fj4(null);
        fj4Var2.m49292a(32);
        fj4Var2.m49293b(32);
        fj4Var2.m49295d(32);
        fj4Var2.m49294c(16);
        fj4Var2.m49297f(hj4Var);
        fj4Var2.m49296e(ij4Var);
        map.put("AES256_CTR_HMAC_SHA256_RAW", fj4Var2.m49298g());
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        tq4.m56322a().m56323b(f46977c, jj4.class);
        rq4.m55280a().m55282b(f46978d, jj4.class);
        xp4.m57925a().m57930f(f46976b, i10, true);
    }
}
