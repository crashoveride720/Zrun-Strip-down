package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class ap4 {

    /* JADX INFO: renamed from: a */
    public static final Logger f42908a = Logger.getLogger(ap4.class.getName());

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f42909b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static boolean m46402a() {
        return f42909b.get();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m46403b() {
        return m46404c().booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public static Boolean m46404c() {
        try {
            return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            f42908a.logp(Level.INFO, "com.google.crypto.tink.config.internal.TinkFipsUtil", "checkConscryptIsAvailableAndUsesFipsBoringSsl", "Conscrypt is not available or does not support checking for FIPS build.");
            return Boolean.FALSE;
        }
    }
}
