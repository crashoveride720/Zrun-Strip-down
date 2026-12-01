package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ok4 {

    /* JADX INFO: renamed from: a */
    public static final qr4 f53930a = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.nk4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            lk4 lk4Var = (lk4) gh4Var;
            qr4 qr4Var = ok4.f53930a;
            return on4.m53948d() ? on4.m53946b(lk4Var) : m45.m52650b(lk4Var);
        }
    }, lk4.class, zg4.class);

    /* JADX INFO: renamed from: b */
    public static final wp4 f53931b = new wp4() { // from class: com.google.android.gms.internal.ads.mk4
        @Override // com.google.android.gms.internal.ads.wp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) {
            qr4 qr4Var = ok4.f53930a;
            return lk4.m52342d(((qk4) yh4Var).m54727c(), c65.m47659b(32), num);
        }
    };

    /* JADX INFO: renamed from: c */
    public static final hh4 f53932c;

    static {
        int i10 = aw4.zza;
        f53932c = fq4.m49421d("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", zg4.class, 3, l95.m52176T(aw4.class));
    }

    /* JADX INFO: renamed from: a */
    public static void m53912a(boolean z10) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Registering ChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        tn4.m56210e(br4.m47229a());
        xq4.m57946a().m57947b(f53930a);
        rq4.m55280a().m55282b(f53931b, qk4.class);
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        map.put("CHACHA20_POLY1305", qk4.m54726b(pk4.f54546b));
        map.put("CHACHA20_POLY1305_RAW", qk4.m54726b(pk4.f54548d));
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        xp4.m57925a().m57926b(f53932c, true);
    }
}
