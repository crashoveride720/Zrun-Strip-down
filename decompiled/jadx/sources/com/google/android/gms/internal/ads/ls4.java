package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ls4 {

    /* JADX INFO: renamed from: a */
    public static final wp4 f52166a = new wp4() { // from class: com.google.android.gms.internal.ads.ks4
        @Override // com.google.android.gms.internal.ads.wp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) {
            return ls4.m52436b((os4) yh4Var, num);
        }
    };

    /* JADX INFO: renamed from: b */
    public static final qr4 f52167b = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.is4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return ls4.m52437c((hs4) gh4Var);
        }
    }, hs4.class, qs4.class);

    /* JADX INFO: renamed from: c */
    public static final qr4 f52168c = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.js4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return ls4.m52438d((hs4) gh4Var);
        }
    }, hs4.class, xh4.class);

    /* JADX INFO: renamed from: d */
    public static final hh4 f52169d;

    static {
        int i10 = vu4.zza;
        f52169d = fq4.m49421d("type.googleapis.com/google.crypto.tink.AesCmacKey", xh4.class, 3, l95.m52176T(vu4.class));
    }

    /* JADX INFO: renamed from: a */
    public static void m52435a(boolean z10) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Registering AES CMAC is not supported in FIPS mode");
            return;
        }
        vt4.m57153e(br4.m47229a());
        rq4.m55280a().m55282b(f52166a, os4.class);
        xq4.m57946a().m57947b(f52167b);
        xq4.m57946a().m57947b(f52168c);
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        os4 os4Var = pt4.f54652c;
        map.put("AES_CMAC", os4Var);
        map.put("AES256_CMAC", os4Var);
        ms4 ms4Var = new ms4(null);
        ms4Var.m53114a(32);
        ms4Var.m53115b(16);
        ms4Var.m53116c(ns4.f53498e);
        map.put("AES256_CMAC_RAW", ms4Var.m53117d());
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        xp4.m57925a().m57926b(f52169d, true);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ hs4 m52436b(os4 os4Var, Integer num) throws GeneralSecurityException {
        m52439e(os4Var);
        gs4 gs4Var = new gs4(null);
        gs4Var.m49934a(os4Var);
        gs4Var.m49935b(c65.m47659b(os4Var.m53991c()));
        gs4Var.m49936c(num);
        return gs4Var.m49937d();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ qs4 m52437c(hs4 hs4Var) throws GeneralSecurityException {
        m52439e(hs4Var.m50434f());
        return yt4.m58365a(hs4Var);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ xh4 m52438d(hs4 hs4Var) throws GeneralSecurityException {
        m52439e(hs4Var.m50434f());
        return q55.m54595a(hs4Var);
    }

    /* JADX INFO: renamed from: e */
    public static void m52439e(os4 os4Var) throws GeneralSecurityException {
        if (os4Var.m53991c() == 32) {
            return;
        }
        C3558d.m15416a("AesCmacKey size wrong, must be 32 bytes");
    }
}
