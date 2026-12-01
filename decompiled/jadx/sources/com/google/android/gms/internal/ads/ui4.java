package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class ui4 {

    /* JADX INFO: renamed from: a */
    public static final ch4 f57961a = new ti4();

    /* JADX INFO: renamed from: a */
    public static ch4 m56604a() throws GeneralSecurityException {
        if (!ap4.m46402a()) {
            return f57961a;
        }
        C3558d.m15416a("Cannot use non-FIPS-compliant AeadConfigurationV1 in FIPS mode");
        return null;
    }
}
