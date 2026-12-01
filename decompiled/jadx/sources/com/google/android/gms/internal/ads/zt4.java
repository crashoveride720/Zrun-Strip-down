package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class zt4 implements qs4 {
    public zt4(ts4 ts4Var) throws GeneralSecurityException {
        if (zo4.m58761a(2)) {
            return;
        }
        C3558d.m15416a("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        throw null;
    }
}
