package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class em4 {

    /* JADX INFO: renamed from: a */
    public static final wp4 f47025a = new wp4() { // from class: com.google.android.gms.internal.ads.dm4
        @Override // com.google.android.gms.internal.ads.wp4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ gh4 mo47011a(yh4 yh4Var, Integer num) {
            return bm4.m47069d((gm4) yh4Var, c65.m47659b(32), num);
        }
    };

    /* JADX INFO: renamed from: b */
    public static final qr4 f47026b = qr4.m54806d(new pr4() { // from class: com.google.android.gms.internal.ads.cm4
        @Override // com.google.android.gms.internal.ads.pr4
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo47861a(gh4 gh4Var) {
            return go4.m49814b((bm4) gh4Var);
        }
    }, bm4.class, zg4.class);

    /* JADX INFO: renamed from: a */
    public static void m48774a(boolean z10) throws GeneralSecurityException {
        mo4.m53055e(br4.m47229a());
        wq4 wq4VarM57531a = wq4.m57531a();
        HashMap map = new HashMap();
        map.put("XAES_256_GCM_192_BIT_NONCE", am4.f42854g);
        map.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", am4.f42855h);
        map.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", am4.f42856i);
        map.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", am4.f42857j);
        wq4VarM57531a.m57534d(Collections.unmodifiableMap(map));
        xq4.m57946a().m57947b(f47026b);
        rq4.m55280a().m55282b(f47025a, gm4.class);
    }
}
