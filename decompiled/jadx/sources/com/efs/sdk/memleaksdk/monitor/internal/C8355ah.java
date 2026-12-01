package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.File;
import java.util.Locale;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ah */
/* JADX INFO: loaded from: classes3.dex */
public class C8355ah {

    /* JADX INFO: renamed from: a */
    static Pattern f40364a = Pattern.compile("Threads:\\s*(\\d+)\\s*");

    /* JADX INFO: renamed from: b */
    static Pattern f40365b = Pattern.compile("MemTotal:\\s*(\\d+)\\s*kB");

    /* JADX INFO: renamed from: c */
    static Pattern f40366c = Pattern.compile("MemFree:\\s*(\\d+)\\s*kB");

    /* JADX INFO: renamed from: d */
    static Pattern f40367d = Pattern.compile("MemAvailable:\\s*(\\d+)\\s*kB");

    /* JADX INFO: renamed from: e */
    public static c f40368e = new c();

    /* JADX INFO: renamed from: f */
    public static c f40369f = new c();

    /* JADX INFO: renamed from: g */
    public static b f40370g = new b();

    /* JADX INFO: renamed from: h */
    public static b f40371h = new b();

    /* JADX INFO: renamed from: i */
    public static a f40372i = new a();

    /* JADX INFO: renamed from: j */
    public static a f40373j = new a();

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ah$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f40374a;

        /* JADX INFO: renamed from: b */
        public long f40375b;

        /* JADX INFO: renamed from: c */
        public long f40376c;

        /* JADX INFO: renamed from: d */
        public long f40377d;

        /* JADX INFO: renamed from: e */
        public float f40378e;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ah$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f40379a;

        /* JADX INFO: renamed from: b */
        public int f40380b;

        /* JADX INFO: renamed from: c */
        public int f40381c;

        /* JADX INFO: renamed from: d */
        public float f40382d;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ah$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public int f40383a;
    }

    /* JADX INFO: renamed from: a */
    public static void m44130a() throws Throwable {
        f40373j = f40372i;
        f40371h = f40370g;
        f40369f = f40368e;
        f40372i = new a();
        f40368e = new c();
        f40370g = new b();
        f40372i.f40374a = Runtime.getRuntime().maxMemory();
        f40372i.f40375b = Runtime.getRuntime().totalMemory();
        f40372i.f40376c = Runtime.getRuntime().freeMemory();
        a aVar = f40372i;
        long j10 = aVar.f40375b - aVar.f40376c;
        aVar.f40377d = j10;
        aVar.f40378e = (j10 * 1.0f) / aVar.f40374a;
        C8436e.m44626a(new File("/proc/meminfo"), new C8436e.a() { // from class: com.efs.sdk.memleaksdk.monitor.internal.ah.1
            @Override // com.efs.sdk.memleaksdk.monitor.internal.C8436e.a
            /* JADX INFO: renamed from: a */
            public boolean mo44112a(String str) {
                if (str.startsWith("MemTotal")) {
                    C8355ah.f40370g.f40379a = C8355ah.m44131b(str, C8355ah.f40365b);
                    return true;
                }
                if (str.startsWith("MemFree")) {
                    C8355ah.f40370g.f40380b = C8355ah.m44131b(str, C8355ah.f40366c);
                    return true;
                }
                if (!str.startsWith("MemAvailable")) {
                    return true;
                }
                C8355ah.f40370g.f40381c = C8355ah.m44131b(str, C8355ah.f40367d);
                return true;
            }
        });
        C8436e.m44626a(new File("/proc/self/status"), new C8436e.a() { // from class: com.efs.sdk.memleaksdk.monitor.internal.ah.2
            @Override // com.efs.sdk.memleaksdk.monitor.internal.C8436e.a
            /* JADX INFO: renamed from: a */
            public boolean mo44112a(String str) {
                if (C8355ah.f40368e.f40383a != 0) {
                    return false;
                }
                if (!str.startsWith("Threads")) {
                    return true;
                }
                C8355ah.f40368e.f40383a = C8355ah.m44131b(str, C8355ah.f40364a);
                return true;
            }
        });
        b bVar = f40370g;
        bVar.f40382d = (bVar.f40381c * 1.0f) / bVar.f40379a;
        C8438g.m44643b("UMonitor.Java", "---- Monitor Memory ----");
        Locale locale = Locale.US;
        C8438g.m44643b("UMonitor.Java", String.format(locale, "java heap max:%d used ratio:%f%%", Long.valueOf(f40372i.f40374a), Float.valueOf(f40372i.f40378e * 100.0f)));
        C8438g.m44643b("UMonitor.Java", String.format(locale, "process threads:%d", Integer.valueOf(f40368e.f40383a)));
        C8438g.m44643b("UMonitor.Java", String.format(locale, "mem info total:%dkB free:%dkB available:%dkB, ratio: %.1f%%", Integer.valueOf(f40370g.f40379a), Integer.valueOf(f40370g.f40380b), Integer.valueOf(f40370g.f40381c), Float.valueOf(f40370g.f40382d * 100.0f)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static int m44131b(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.matches()) {
            return 0;
        }
        MatchResult matchResult = matcher.toMatchResult();
        if (matchResult.groupCount() > 0) {
            try {
                return Integer.parseInt(matchResult.group(1));
            } catch (NumberFormatException e10) {
                C8438g.m44644b("UMonitor.Java", "match value parse failed", e10);
            }
        }
        return 0;
    }
}
