package com.p259uc.crashsdk.p260a;

import android.os.Process;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p057b.p058a.C3531m;
import com.baidu.tts.client.SpeechSynthesizer;
import com.p259uc.crashsdk.C11729a;
import com.p259uc.crashsdk.C11739b;
import com.p259uc.crashsdk.C11742e;
import com.p259uc.crashsdk.C11744g;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.Locale;

/* JADX INFO: renamed from: com.uc.crashsdk.a.d */
/* JADX INFO: loaded from: classes3.dex */
public class C11733d {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f66483a = true;

    /* JADX INFO: renamed from: b */
    private static boolean f66484b = true;

    /* JADX INFO: renamed from: d */
    private static boolean f66486d = false;

    /* JADX INFO: renamed from: e */
    private static String f66487e = "hsdk";

    /* JADX INFO: renamed from: f */
    private static String f66488f = "alid ";

    /* JADX INFO: renamed from: g */
    private static String f66489g;

    /* JADX INFO: renamed from: i */
    private static String f66491i;

    /* JADX INFO: renamed from: c */
    private static final Object f66485c = new Object();

    /* JADX INFO: renamed from: h */
    private static final Object f66490h = new Object();

    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:83:0x0175  */
    /* JADX WARN: Code duplicated, block: B:84:0x017a  */
    /* JADX INFO: renamed from: a */
    private static boolean m63992a(boolean z10) throws Throwable {
        String str;
        long jM64029c;
        int iM64029c;
        String strM63998g;
        String str2;
        if (f66486d) {
            return false;
        }
        f66486d = !z10;
        if ((C11729a.f66453b.equals("2.0") && C11739b.m64141c(536870912)) || !C11739b.m64095A()) {
            return false;
        }
        String strM64155n = C11739b.m64155n();
        String strM63972a = C11731b.m63972a(strM64155n);
        if (C11736g.m64028b(strM63972a)) {
            String[] strArrSplit = strM63972a.split(" ", 4);
            if (strArrSplit.length == 3) {
                str = strArrSplit[0];
                jM64029c = C11736g.m64029c(strArrSplit[1]);
                iM64029c = (int) C11736g.m64029c(strArrSplit[2]);
            } else {
                str = null;
                jM64029c = 0;
                iM64029c = 0;
            }
        } else {
            str = null;
            jM64029c = 0;
            iM64029c = 0;
        }
        f66484b = true;
        if (System.currentTimeMillis() - jM64029c >= 259200000) {
            if (!z10) {
                if (iM64029c == Process.myPid()) {
                    return false;
                }
                f66489g = "per";
                strM63998g = m63998g();
                if (strM63998g != null || !strM63998g.contains("retcode=")) {
                    if (strM63998g == null) {
                        f66489g = "ner";
                    } else {
                        f66489g = "ser";
                    }
                    return false;
                }
                if (strM63998g.contains("retcode=0")) {
                    f66484b = true;
                    str2 = "o";
                    f66489g = "aus";
                } else {
                    f66484b = false;
                    if ("1".equals(str)) {
                        str2 = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
                        f66489g = "auf2";
                    } else {
                        str2 = "1";
                        f66489g = "auf1";
                    }
                }
                C11731b.m63974a(strM64155n, String.format(Locale.US, "%s %d %d", str2, Long.valueOf(System.currentTimeMillis()), Integer.valueOf(Process.myPid())));
                if (C11736g.m64028b(strM63998g)) {
                    for (String str3 : strM63998g.split("`", 30)) {
                        String[] strArrSplit2 = str3.split("=", 2);
                        if (strArrSplit2.length == 2) {
                            String strTrim = strArrSplit2[0].trim();
                            String strTrim2 = strArrSplit2[1].trim();
                            boolean z11 = C11736g.m64028b(strTrim2) && strTrim2.startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP);
                            if ("logurl".equals(strTrim)) {
                                if (z11) {
                                    C11742e.m64246b(strTrim2);
                                }
                            } else if ("staturl".equals(strTrim)) {
                                if (z11) {
                                    C11737h.m64064b(strTrim2);
                                }
                            } else if ("policyurl".equals(strTrim)) {
                                if (z11) {
                                    synchronized (f66490h) {
                                        f66491i = strTrim2;
                                        C11731b.m63974a(C11739b.m64151j(), strTrim2 + "\n");
                                    }
                                } else {
                                    continue;
                                }
                            } else if ("logpolicy".equals(strTrim)) {
                                C11742e.m64255c(strTrim2);
                            }
                        }
                    }
                }
                return true;
            }
        } else if (!"o".equals(str)) {
            if (SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(str)) {
                f66484b = false;
            } else {
                if ("1".equals(str)) {
                    f66484b = false;
                }
                if (!z10) {
                    if (iM64029c == Process.myPid()) {
                        return false;
                    }
                    f66489g = "per";
                    strM63998g = m63998g();
                    if (strM63998g != null) {
                    }
                    if (strM63998g == null) {
                        f66489g = "ner";
                    } else {
                        f66489g = "ser";
                    }
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static String m63993b() {
        try {
            return "inv" + f66488f + "cras" + f66487e;
        } catch (Throwable th2) {
            C11736g.m64027b(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m63994c() {
        synchronized (f66490h) {
            f66491i = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m63995d() {
        return new byte[]{6, 0, BTConstants.NOTIFY_TYPE_XMLY, 8};
    }

    /* JADX INFO: renamed from: e */
    public static boolean m63996e() {
        try {
            if (!C11742e.m64185F() && !C11739b.m64106L()) {
                m63992a(true);
                return f66484b;
            }
            return true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    private static String m63997f() {
        String strM64011a;
        String str = f66491i;
        if (!C11736g.m64023a(str)) {
            return str;
        }
        synchronized (f66490h) {
            try {
                strM64011a = C11736g.m64011a(C11739b.m64151j(), (C11744g.m64372S() ? "https://errlogos.umeng.com" : "https://errlog.umeng.com").concat("/api/crashsdk/validate"), true);
                f66491i = strM64011a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM64011a;
    }

    /* JADX INFO: renamed from: g */
    private static String m63998g() {
        byte[] bArrM63985a;
        String strM63997f;
        byte[] bArrM63982a;
        byte[] bArrM63985a2;
        StringBuilder sb2 = new StringBuilder();
        m63989a(sb2, "platform", C11744g.m64399e());
        m63989a(sb2, "pkgname", C11729a.f66452a);
        m63989a(sb2, UMModuleRegister.PROCESS, C11742e.m64280h());
        m63989a(sb2, "version", C11729a.m63933a());
        m63989a(sb2, "cver", "3.3.2.2");
        m63989a(sb2, "ctag", "umeng");
        m63989a(sb2, "inter", C11744g.m64372S() ? SpeechSynthesizer.PARAM_OPEN_UPLOG : SpeechSynthesizer.PARAM_CLOSE_UPLOG);
        m63989a(sb2, C11807bt.f67116x, HttpConstants.OS_TYPE_VALUE);
        String string = sb2.toString();
        byte[] bArr = new byte[16];
        C11732c.m63977a(bArr, 0, C11737h.m64080j());
        C11732c.m63977a(bArr, 4, C11732c.m63980a());
        C11732c.m63977a(bArr, 8, m63995d());
        C11732c.m63977a(bArr, 12, C11729a.m63954f());
        try {
            bArrM63985a = C11732c.m63985a(string.getBytes(), bArr, true);
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            bArrM63985a = null;
        }
        if (bArrM63985a == null || (strM63997f = m63997f()) == null || (bArrM63982a = C11732c.m63982a(strM63997f, bArrM63985a)) == null) {
            return null;
        }
        try {
            bArrM63985a2 = C11732c.m63985a(bArrM63982a, bArr, false);
        } catch (Throwable th3) {
            C11736g.m64018a(th3);
            bArrM63985a2 = null;
        }
        if (bArrM63985a2 != null) {
            return new String(bArrM63985a2);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m63991a(int i10) {
        if (i10 != 500) {
            if (f66483a) {
                return;
            }
            C3531m.m15300a();
            return;
        }
        synchronized (f66485c) {
            try {
                f66489g = null;
                m63992a(!C11739b.m64100F());
                if (C11736g.m64028b(f66489g)) {
                    C11737h.m64053a(f66489g);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m63990a() {
        C11735f.m64005a(0, new RunnableC11734e(500), C11739b.m64102H() ? 900000L : 90000L);
    }

    /* JADX INFO: renamed from: a */
    private static StringBuilder m63989a(StringBuilder sb2, String str, String str2) {
        if (sb2.length() > 0) {
            sb2.append("`");
        }
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        return sb2;
    }
}
