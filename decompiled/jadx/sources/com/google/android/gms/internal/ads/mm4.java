package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class mm4 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f52733a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.lm4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            hm4 hm4Var = (hm4) gh4Var;
            qr4 qr4Var = mm4.f52733a;
            return on4.m53948d() ? no4.m53539b(hm4Var) : z55.m58527b(hm4Var);
        }
    }, hm4.class, zg4.class);

    /* JADX INFO: renamed from: b */
    public static final hh4 f52734b;

    /* JADX INFO: renamed from: c */
    public static final sq4 f52735c;

    /* JADX INFO: renamed from: d */
    public static final wp4 f52736d;

    static {
        int i10 = yy4.zza;
        f52734b = fq4.m49421d("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", zg4.class, 3, l95.m52176T(yy4.class));
        f52735c = new sq4() { // from class: com.google.android.gms.internal.ads.im4
        };
        f52736d = new wp4() { // from class: com.google.android.gms.internal.ads.km4
            @Override // com.google.android.gms.internal.ads.wp4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) {
                qr4 qr4Var = mm4.f52733a;
                return hm4.m50392d(((om4) yh4Var).m53945c(), c65.m47659b(32), num);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static void m52934a(boolean z10) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Registering XChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        so4.m55765e(br4.m47229a());
        xq4.m57946a().m57947b(f52733a);
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        map.put("XCHACHA20_POLY1305", om4.m53944b(nm4.f53422b));
        map.put("XCHACHA20_POLY1305_RAW", om4.m53944b(nm4.f53424d));
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        rq4.m55280a().m55282b(f52736d, om4.class);
        tq4.m56322a().m56323b(f52735c, om4.class);
        xp4.m57925a().m57926b(f52734b, true);
    }
}
