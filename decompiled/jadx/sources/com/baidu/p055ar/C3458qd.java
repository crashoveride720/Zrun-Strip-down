package com.baidu.p055ar;

import com.baidu.tts.client.SpeechSynthesizer;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.baidu.ar.qd */
/* JADX INFO: loaded from: classes.dex */
public final class C3458qd {

    /* JADX INFO: renamed from: KA */
    private static a f16005KA = null;

    /* JADX INFO: renamed from: KB */
    private static boolean f16006KB = false;

    /* JADX INFO: renamed from: com.baidu.ar.qd$a */
    public static final class a extends SecurityManager {
        private a() {
        }

        @Override // java.lang.SecurityManager
        public Class<?>[] getClassContext() {
            return super.getClassContext();
        }
    }

    private C3458qd() {
    }

    /* JADX INFO: renamed from: c */
    public static final void m15071c(String str, Throwable th2) {
        System.err.println(str);
        System.err.println("Reported exception:");
        th2.printStackTrace();
    }

    /* JADX INFO: renamed from: cT */
    public static String m15072cT(String str) {
        if (str != null) {
            try {
                return System.getProperty(str);
            } catch (SecurityException unused) {
                return null;
            }
        }
        C16412h0.m82600a("null input");
        return null;
    }

    /* JADX INFO: renamed from: cU */
    public static boolean m15073cU(String str) {
        String strM15072cT = m15072cT(str);
        if (strM15072cT == null) {
            return false;
        }
        return strM15072cT.equalsIgnoreCase(SpeechSynthesizer.PARAM_OPEN_UPLOG);
    }

    /* JADX INFO: renamed from: cV */
    public static final void m15074cV(String str) {
        System.err.println("SLF4J: " + str);
    }

    /* JADX INFO: renamed from: kk */
    private static a m15075kk() {
        a aVar = f16005KA;
        if (aVar != null) {
            return aVar;
        }
        if (f16006KB) {
            return null;
        }
        a aVarM15076kl = m15076kl();
        f16005KA = aVarM15076kl;
        f16006KB = true;
        return aVarM15076kl;
    }

    /* JADX INFO: renamed from: kl */
    private static a m15076kl() {
        try {
            return new a();
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: km */
    public static Class<?> m15077km() {
        int i10;
        a aVarM15075kk = m15075kk();
        if (aVarM15075kk == null) {
            return null;
        }
        Class<?>[] classContext = aVarM15075kk.getClassContext();
        String name = C3458qd.class.getName();
        int i11 = 0;
        while (i11 < classContext.length && !name.equals(classContext[i11].getName())) {
            i11++;
        }
        if (i11 < classContext.length && (i10 = i11 + 2) < classContext.length) {
            return classContext[i10];
        }
        C18248r0.m88772a("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
        return null;
    }
}
