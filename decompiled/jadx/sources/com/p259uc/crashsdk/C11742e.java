package com.p259uc.crashsdk;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Debug;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StatFs;
import android.os.StrictMode;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.p058a.C3531m;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.p259uc.crashsdk.export.LogType;
import com.p259uc.crashsdk.p260a.C11730a;
import com.p259uc.crashsdk.p260a.C11731b;
import com.p259uc.crashsdk.p260a.C11732c;
import com.p259uc.crashsdk.p260a.C11733d;
import com.p259uc.crashsdk.p260a.C11735f;
import com.p259uc.crashsdk.p260a.C11736g;
import com.p259uc.crashsdk.p260a.C11737h;
import com.p259uc.crashsdk.p260a.RunnableC11734e;
import com.umeng.analytics.pro.C11869f;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.p524ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.uc.crashsdk.e */
/* JADX INFO: loaded from: classes3.dex */
public class C11742e implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f66630a = true;

    /* JADX INFO: renamed from: b */
    private static long f66638b;

    /* JADX INFO: renamed from: i */
    private static String f66644i;

    /* JADX INFO: renamed from: e */
    private final List<FileInputStream> f66662e = new ArrayList();

    /* JADX INFO: renamed from: c */
    private static final AtomicBoolean f66639c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    private static boolean f66640d = false;

    /* JADX INFO: renamed from: f */
    private static long f66641f = 0;

    /* JADX INFO: renamed from: g */
    private static long f66642g = -1;

    /* JADX INFO: renamed from: h */
    private static boolean f66643h = true;

    /* JADX INFO: renamed from: j */
    private static String f66645j = "";

    /* JADX INFO: renamed from: k */
    private static String f66646k = null;

    /* JADX INFO: renamed from: l */
    private static String f66647l = null;

    /* JADX INFO: renamed from: m */
    private static String f66648m = null;

    /* JADX INFO: renamed from: n */
    private static final Object f66649n = new Object();

    /* JADX INFO: renamed from: o */
    private static final ConditionVariable f66650o = new ConditionVariable();

    /* JADX INFO: renamed from: p */
    private static final Object f66651p = new Object();

    /* JADX INFO: renamed from: q */
    private static final Object f66652q = new Object();

    /* JADX INFO: renamed from: r */
    private static final Object f66653r = new Object();

    /* JADX INFO: renamed from: s */
    private static final ArrayList<String> f66654s = new ArrayList<>();

    /* JADX INFO: renamed from: t */
    private static int f66655t = 0;

    /* JADX INFO: renamed from: u */
    private static String f66656u = null;

    /* JADX INFO: renamed from: v */
    private static boolean f66657v = false;

    /* JADX INFO: renamed from: w */
    private static String f66658w = null;

    /* JADX INFO: renamed from: x */
    private static String f66659x = null;

    /* JADX INFO: renamed from: y */
    private static final Object f66660y = new Object();

    /* JADX INFO: renamed from: z */
    private static final Object f66661z = new Object();

    /* JADX INFO: renamed from: A */
    private static Map<String, Integer> f66604A = null;

    /* JADX INFO: renamed from: B */
    private static String f66605B = null;

    /* JADX INFO: renamed from: C */
    private static int f66606C = -1;

    /* JADX INFO: renamed from: D */
    private static int f66607D = -1;

    /* JADX INFO: renamed from: E */
    private static int f66608E = -1;

    /* JADX INFO: renamed from: F */
    private static int f66609F = -1;

    /* JADX INFO: renamed from: G */
    private static int f66610G = -1;

    /* JADX INFO: renamed from: H */
    private static int f66611H = -1;

    /* JADX INFO: renamed from: I */
    private static int f66612I = -1;

    /* JADX INFO: renamed from: J */
    private static String f66613J = "?";

    /* JADX INFO: renamed from: K */
    private static boolean f66614K = false;

    /* JADX INFO: renamed from: L */
    private static boolean f66615L = false;

    /* JADX INFO: renamed from: M */
    private static int f66616M = 0;

    /* JADX INFO: renamed from: N */
    private static int f66617N = 0;

    /* JADX INFO: renamed from: O */
    private static boolean f66618O = false;

    /* JADX INFO: renamed from: P */
    private static RunnableC11734e f66619P = new RunnableC11734e(405);

    /* JADX INFO: renamed from: Q */
    private static c f66620Q = new c(0);

    /* JADX INFO: renamed from: R */
    private static boolean f66621R = false;

    /* JADX INFO: renamed from: S */
    private static final RunnableC11734e f66622S = new RunnableC11734e(412);

    /* JADX INFO: renamed from: T */
    private static Thread.UncaughtExceptionHandler f66623T = null;

    /* JADX INFO: renamed from: U */
    private static Throwable f66624U = null;

    /* JADX INFO: renamed from: V */
    private static boolean f66625V = false;

    /* JADX INFO: renamed from: W */
    private static boolean f66626W = false;

    /* JADX INFO: renamed from: X */
    private static Runnable f66627X = null;

    /* JADX INFO: renamed from: Y */
    private static final Object f66628Y = new Object();

    /* JADX INFO: renamed from: Z */
    private static int f66629Z = 101;

    /* JADX INFO: renamed from: aa */
    private static Runnable f66631aa = new RunnableC11734e(407);

    /* JADX INFO: renamed from: ab */
    private static final Object f66632ab = new Object();

    /* JADX INFO: renamed from: ac */
    private static volatile boolean f66633ac = false;

    /* JADX INFO: renamed from: ad */
    private static Object f66634ad = new Object();

    /* JADX INFO: renamed from: ae */
    private static ParcelFileDescriptor f66635ae = null;

    /* JADX INFO: renamed from: af */
    private static boolean f66636af = false;

    /* JADX INFO: renamed from: ag */
    private static boolean f66637ag = false;

    public C11742e() {
        try {
            m64192M();
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
    }

    /* JADX INFO: renamed from: A */
    public static void m64180A() {
        if (C11744g.m64412r()) {
            C11735f.m64005a(0, new RunnableC11734e(403), 10000L);
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m64181B() {
        if (f66633ac || C11739b.m64106L()) {
            return;
        }
        C11735f.m64005a(1, new RunnableC11734e(408), 1000L);
    }

    /* JADX INFO: renamed from: C */
    public static void m64182C() {
        C11735f.m64005a(1, new RunnableC11734e(409), 7000L);
    }

    /* JADX INFO: renamed from: D */
    public static void m64183D() {
        int iM64368O = C11744g.m64368O();
        boolean z10 = false;
        boolean z11 = true;
        if (iM64368O != 0 && iM64368O != 3 && iM64368O != 4 && iM64368O == 1) {
            z11 = false;
        }
        if (!z11) {
            C11730a.m63966a("crashsdk", "SIG 3 is disabled by settings");
        }
        boolean zM64106L = C11739b.m64106L();
        if (Looper.getMainLooper() == Looper.myLooper() || !z11) {
            z10 = z11;
        } else {
            C11735f.m64004a(2, new RunnableC11734e(413));
        }
        JNIBridge.nativeCmd(7, zM64106L ? 1L : 0L, null, null);
        if (z10) {
            JNIBridge.cmd(8);
        }
    }

    /* JADX INFO: renamed from: E */
    public static ParcelFileDescriptor m64184E() {
        if (!C11739b.f66572d) {
            C11730a.m63971d("crashsdk", "Crash so is not loaded!");
            return null;
        }
        synchronized (f66634ad) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = f66635ae;
                if (parcelFileDescriptor != null) {
                    return parcelFileDescriptor;
                }
                int iCmd = (int) JNIBridge.cmd(14);
                if (iCmd == -1) {
                    return null;
                }
                ParcelFileDescriptor parcelFileDescriptorAdoptFd = ParcelFileDescriptor.adoptFd(iCmd);
                f66635ae = parcelFileDescriptorAdoptFd;
                f66636af = true;
                return parcelFileDescriptorAdoptFd;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public static boolean m64185F() {
        return f66637ag;
    }

    /* JADX INFO: renamed from: G */
    public static void m64186G() {
        String strM64378Y = C11744g.m64378Y();
        File file = new File(strM64378Y);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                C11730a.m63968b("Ucebu can not list folder: " + strM64378Y);
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.getName().contains("ucebu")) {
                    m64235a(false, false);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ int m64189J() {
        int i10 = f66616M + 1;
        f66616M = i10;
        return i10;
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ void m64190K() {
        StringBuilder sbM64204Y;
        if (C11739b.f66572d && (sbM64204Y = m64204Y()) != null) {
            JNIBridge.set(125, sbM64204Y.toString());
        }
        f66615L = true;
        m64205Z();
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ int m64191L() {
        f66616M = 0;
        return 0;
    }

    /* JADX INFO: renamed from: M */
    private void m64192M() {
        int iM64363J = C11744g.m64363J();
        for (int i10 = 0; i10 < iM64363J; i10++) {
            try {
                this.f66662e.add(new FileInputStream("/dev/null"));
            } catch (Exception e10) {
                C11736g.m64018a(e10);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private void m64193N() {
        Iterator<FileInputStream> it = this.f66662e.iterator();
        while (it.hasNext()) {
            C11736g.m64016a(it.next());
        }
        this.f66662e.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static boolean m64194O() {
        if (C11744g.m64370Q()) {
            return true;
        }
        return m64228a();
    }

    /* JADX INFO: renamed from: P */
    private static String m64195P() {
        return C11744g.m64399e() + JNISearchConst.LAYER_ID_DIVIDER;
    }

    /* JADX INFO: renamed from: Q */
    private static String m64196Q() {
        return C11739b.m64096B() ? "fg" : "bg";
    }

    /* JADX INFO: renamed from: R */
    private static byte[] m64197R() {
        byte[] bArr = null;
        int i10 = 1024;
        while (bArr == null && i10 > 0) {
            try {
                bArr = new byte[i10];
            } catch (Throwable unused) {
                i10 /= 2;
                if (i10 < 16) {
                    return bArr;
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: S */
    private static String m64198S() {
        return (!C11739b.m64100F() || f66640d) ? "java" : "ucebujava";
    }

    /* JADX INFO: renamed from: T */
    private static void m64199T() {
        String strTrim;
        BufferedReader bufferedReader;
        Throwable th2;
        FileReader fileReader;
        String strTrim2 = "-";
        try {
            strTrim = Build.HARDWARE;
        } catch (Throwable th3) {
            C11736g.m64018a(th3);
            strTrim = "-";
        }
        try {
            fileReader = new FileReader(new File("/proc/cpuinfo"));
            try {
                bufferedReader = new BufferedReader(fileReader, 512);
                int i10 = 0;
                do {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.startsWith("Hardware")) {
                            strTrim = line.substring(line.indexOf(SystemInfoUtil.COLON) + 1).trim();
                        } else if (line.startsWith("Processor")) {
                            strTrim2 = line.substring(line.indexOf(SystemInfoUtil.COLON) + 1).trim();
                        }
                        i10++;
                    } catch (Throwable th4) {
                        th2 = th4;
                        try {
                            C11736g.m64018a(th2);
                            C11736g.m64016a(fileReader);
                        } catch (Throwable th5) {
                            C11736g.m64016a(fileReader);
                            C11736g.m64016a(bufferedReader);
                            throw th5;
                        }
                    }
                } while (i10 < 2);
                C11736g.m64016a(fileReader);
            } catch (Throwable th6) {
                bufferedReader = null;
                th2 = th6;
            }
        } catch (Throwable th7) {
            bufferedReader = null;
            th2 = th7;
            fileReader = null;
        }
        C11736g.m64016a(bufferedReader);
        f66646k = strTrim;
        f66647l = strTrim2;
    }

    /* JADX INFO: renamed from: U */
    private static String m64200U() {
        return C11744g.m64377X() + "bytes";
    }

    /* JADX INFO: renamed from: V */
    private static boolean m64201V() {
        return Build.VERSION.SDK_INT < 29;
    }

    /* JADX INFO: renamed from: W */
    private static void m64202W() {
        if (f66618O || C11739b.m64100F() || C11739b.m64106L()) {
            return;
        }
        JNIBridge.cmd(18);
    }

    /* JADX INFO: renamed from: X */
    private static void m64203X() {
        C11735f.m64005a(3, new RunnableC11734e(414), 1000L);
    }

    /* JADX INFO: renamed from: Y */
    private static StringBuilder m64204Y() {
        String str;
        String str2;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("level: ");
            sb2.append(f66606C);
            sb2.append("\nscale: ");
            sb2.append(f66607D);
            sb2.append("\n");
            String str3 = " (Unknown)";
            switch (f66609F) {
                case 1:
                    str = " (Unknown)";
                    break;
                case 2:
                    str = " (Good)";
                    break;
                case 3:
                    str = " (Overheat)";
                    break;
                case 4:
                    str = " (Dead)";
                    break;
                case 5:
                    str = " (Over voltage)";
                    break;
                case 6:
                    str = " (Unspecified failure)";
                    break;
                case 7:
                    str = " (Cold)";
                    break;
                default:
                    str = " (?)";
                    break;
            }
            sb2.append("health: ");
            sb2.append(f66609F);
            sb2.append(str);
            sb2.append("\n");
            int i10 = f66610G;
            if (i10 == 0) {
                str2 = " (None)";
            } else if (i10 == 1) {
                str2 = " (AC charger)";
            } else if (i10 != 2) {
                str2 = i10 != 4 ? " (?)" : " (Wireless)";
            } else {
                str2 = " (USB port)";
            }
            sb2.append("pluged: ");
            sb2.append(f66610G);
            sb2.append(str2);
            sb2.append("\n");
            int i11 = f66611H;
            if (i11 != 1) {
                if (i11 == 2) {
                    str3 = " (Charging)";
                } else if (i11 == 3) {
                    str3 = " (Discharging)";
                } else if (i11 != 4) {
                    str3 = i11 != 5 ? " (?)" : " (Full)";
                } else {
                    str3 = " (Not charging)";
                }
            }
            sb2.append("status: ");
            sb2.append(f66611H);
            sb2.append(str3);
            sb2.append("\nvoltage: ");
            sb2.append(f66608E);
            sb2.append("\ntemperature: ");
            sb2.append(f66612I);
            sb2.append("\ntechnology: ");
            sb2.append(f66613J);
            sb2.append("\nbattery low: ");
            sb2.append(f66614K);
            sb2.append("\n");
            return sb2;
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: Z */
    private static void m64205Z() {
        if (C11739b.f66571c && f66615L && C11729a.f66454c) {
            f66615L = false;
            if (C11735f.m64007b(f66619P)) {
                return;
            }
            C11735f.m64005a(0, f66619P, 2000L);
        }
    }

    /* JADX INFO: renamed from: aa */
    private static boolean m64236aa() {
        return C11739b.f66572d && JNIBridge.nativeIsCrashing();
    }

    /* JADX INFO: renamed from: ab */
    private static void m64237ab() {
        String strM64379Z = C11744g.m64379Z();
        File file = new File(strM64379Z);
        if (file.isDirectory()) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 150) {
                    Arrays.sort(fileArrListFiles, new b((byte) 0));
                    int length = fileArrListFiles.length - BNExpandConstraintLayout.MIN_DISTANCE;
                    if (length < 0) {
                        length = 0;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (i10 < fileArrListFiles.length) {
                        File file2 = fileArrListFiles[i10];
                        boolean z10 = i10 < length;
                        if (!z10 && jCurrentTimeMillis - file2.lastModified() >= 432000000) {
                            z10 = true;
                        }
                        if (!z10) {
                            break;
                        }
                        try {
                            file2.delete();
                            i11++;
                            i12 = 0;
                        } catch (Throwable th2) {
                            i12++;
                            C11736g.m64018a(th2);
                        }
                        if (i12 >= 3) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    C11730a.m63965a("Removed " + i11 + " logs in " + strM64379Z);
                }
            } catch (Throwable th3) {
                C11736g.m64018a(th3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m64245b(OutputStream outputStream, String str, String str2) {
        String strNativeGet;
        try {
            outputStream.write("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n".getBytes("UTF-8"));
        } catch (Throwable th2) {
            m64225a(th2, outputStream);
        }
        try {
            Locale locale = Locale.US;
            outputStream.write(String.format(locale, "Basic Information: 'pid: %d/tid: %d/time: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), m64292n()).getBytes("UTF-8"));
            String strM64266e = m64266e();
            if (C11736g.m64023a(f66647l)) {
                m64199T();
            }
            outputStream.write(String.format(locale, "Cpu Information: 'abi: %s/processor: %s/hardware: %s'\n", strM64266e, f66647l, m64271f()).getBytes("UTF-8"));
        } catch (Throwable th3) {
            m64225a(th3, outputStream);
        }
        try {
            Locale locale2 = Locale.US;
            outputStream.write(String.format(locale2, "Mobile Information: 'model: %s/version: %s/sdk: %d'\n", Build.MODEL, Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT)).getBytes("UTF-8"));
            outputStream.write(("Build fingerprint: '" + Build.FINGERPRINT + "'\n").getBytes("UTF-8"));
            outputStream.write(String.format(locale2, "Runtime Information: 'start: %s/maxheap: %s/primaryabi: %s/ground: %s'\n", m64214a(new Date(f66638b)), Long.valueOf(Runtime.getRuntime().maxMemory()), C11736g.m64032d(), C11739b.m64096B() ? "fg" : "bg").getBytes("UTF-8"));
        } catch (Throwable th4) {
            m64225a(th4, outputStream);
        }
        try {
            Locale locale3 = Locale.US;
            outputStream.write(String.format(locale3, "Application Information: 'version: %s/subversion: %s/buildseq: %s/versioncode: %d'\n", C11744g.m64374U(), C11744g.m64375V(), C11744g.m64376W(), Integer.valueOf(C11729a.m63950c())).getBytes("UTF-8"));
            String str3 = "0";
            if (C11739b.f66572d) {
                String strNativeGet2 = JNIBridge.nativeGet(1, 0L, null);
                strNativeGet = JNIBridge.nativeGet(2, 0L, null);
                str3 = strNativeGet2;
            } else {
                strNativeGet = "";
            }
            outputStream.write(String.format(locale3, "CrashSDK Information: 'version: %s/nativeseq: %s/javaseq: %s/arch: %s/target: %s'\n", "3.3.2.2", str3, "240515102041", strNativeGet, "umeng").getBytes("UTF-8"));
            if (str == null) {
                str = "";
            }
            outputStream.write(("Report Name: " + str.substring(str.lastIndexOf(47) + 1) + "\n").getBytes("UTF-8"));
        } catch (Throwable th5) {
            m64225a(th5, outputStream);
        }
        try {
            outputStream.write(String.format("UUID: %s\n", f66637ag ? m64302s("UUID") : f66605B).getBytes("UTF-8"));
            outputStream.write(("Log Type: " + str2 + "\n").getBytes("UTF-8"));
        } catch (Throwable th6) {
            m64225a(th6, outputStream);
        }
        try {
            String strM64099E = C11739b.m64099E();
            if (C11736g.m64023a(strM64099E)) {
                strM64099E = "(none)";
            }
            outputStream.write(("Activity: " + strM64099E + "\n").getBytes("UTF-8"));
        } catch (Throwable th7) {
            m64225a(th7, outputStream);
        }
        m64220a(outputStream);
        try {
            C11729a.m63937a(outputStream, "UTF-8");
            if (f66637ag) {
                f66643h = false;
                outputStream.write(m64302s("HEADER").getBytes("UTF-8"));
                f66643h = true;
            }
        } catch (Throwable th8) {
            m64225a(th8, outputStream);
        }
        m64220a(outputStream);
    }

    /* JADX INFO: renamed from: c */
    private static void m64254c(OutputStream outputStream) {
        int iM64364K;
        if (C11739b.f66572d) {
            String strM64156o = C11739b.m64156o();
            f66643h = false;
            if (1 == JNIBridge.cmd(17, strM64156o)) {
                File file = new File(strM64156o);
                try {
                    byte[] bArrM64036e = C11736g.m64036e(file);
                    if (bArrM64036e != null) {
                        outputStream.write(bArrM64036e);
                    }
                } catch (Throwable th2) {
                    m64225a(th2, outputStream);
                }
                try {
                    file.delete();
                } catch (Throwable th3) {
                    m64225a(th3, outputStream);
                }
                f66643h = true;
                m64220a(outputStream);
            }
            f66643h = true;
            return;
        }
        File[] fileArrListFiles = null;
        try {
            iM64364K = C11744g.m64364K();
            try {
                fileArrListFiles = new File("/proc/self/fd").listFiles();
                if (fileArrListFiles != null) {
                    outputStream.write(String.format(Locale.US, "opened file count: %d, write limit: %d.\n", Integer.valueOf(fileArrListFiles.length), Integer.valueOf(iM64364K)).getBytes("UTF-8"));
                } else {
                    outputStream.write("[DEBUG] listFiles failed!\n".getBytes("UTF-8"));
                }
            } catch (Throwable th4) {
                th = th4;
                m64225a(th, outputStream);
            }
        } catch (Throwable th5) {
            th = th5;
            iM64364K = BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE;
        }
        if (fileArrListFiles != null) {
            try {
                if (fileArrListFiles.length >= iM64364K) {
                    outputStream.write("opened files:\n".getBytes("UTF-8"));
                    StringBuilder sb2 = new StringBuilder();
                    try {
                        for (File file2 : fileArrListFiles) {
                            sb2.append(file2.getName());
                            sb2.append(" -> ");
                            sb2.append(file2.getCanonicalPath());
                            sb2.append("\n");
                        }
                    } catch (Throwable th6) {
                        m64225a(th6, outputStream);
                    }
                    outputStream.write(sb2.toString().getBytes("UTF-8"));
                }
            } catch (Throwable th7) {
                m64225a(th7, outputStream);
            }
        }
        m64220a(outputStream);
    }

    /* JADX INFO: renamed from: d */
    private static void m64260d(OutputStream outputStream) {
        int iM64365L;
        int length;
        File[] fileArrListFiles = null;
        try {
            iM64365L = C11744g.m64365L();
            try {
                fileArrListFiles = new File("/proc/self/task").listFiles();
                if (fileArrListFiles == null || (length = fileArrListFiles.length) < iM64365L) {
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
                C11736g.m64018a(th);
                length = 0;
            }
        } catch (Throwable th3) {
            th = th3;
            iM64365L = 300;
        }
        if (fileArrListFiles == null) {
            return;
        }
        try {
            outputStream.write("threads info:\n".getBytes("UTF-8"));
            outputStream.write(String.format(Locale.US, "threads count: %d, dump limit: %d.\n", Integer.valueOf(length), Integer.valueOf(iM64365L)).getBytes("UTF-8"));
            outputStream.write(" tid     name\n".getBytes("UTF-8"));
            for (File file : fileArrListFiles) {
                outputStream.write(String.format(Locale.US, "%5s %s\n", file.getName(), m64288l(C11736g.m64010a(new File(file.getPath(), "comm"), 128, false))).getBytes("UTF-8"));
            }
        } catch (Throwable th4) {
            m64225a(th4, outputStream);
        }
        m64220a(outputStream);
    }

    /* JADX INFO: renamed from: e */
    public static String m64266e() {
        String str;
        String str2;
        String str3;
        String str4;
        if (!C11736g.m64023a(f66645j)) {
            return f66645j;
        }
        String str5 = null;
        try {
            Field declaredField = Build.class.getDeclaredField("SUPPORTED_ABIS");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj != null && (obj instanceof String[])) {
                String[] strArr = (String[]) obj;
                StringBuilder sb2 = new StringBuilder();
                int length = strArr.length;
                boolean z10 = true;
                int i10 = 0;
                while (i10 < length) {
                    String str6 = strArr[i10];
                    if (!z10) {
                        sb2.append(SystemInfoUtil.COMMA);
                    }
                    sb2.append(str6);
                    i10++;
                    z10 = false;
                }
                f66645j = sb2.toString();
            }
        } catch (Throwable unused) {
        }
        if (C11736g.m64023a(f66645j)) {
            try {
                str3 = Build.CPU_ABI;
                try {
                    str4 = Build.CPU_ABI2;
                } catch (Throwable unused2) {
                    str4 = null;
                }
            } catch (Throwable unused3) {
                str3 = null;
            }
            boolean zM64023a = C11736g.m64023a(str3);
            if (!zM64023a) {
                f66645j = str3;
            }
            if (!C11736g.m64023a(str4)) {
                if (zM64023a) {
                    f66645j = str4;
                } else {
                    f66645j += SystemInfoUtil.COMMA;
                    f66645j += str4;
                }
            }
        }
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                str = (String) declaredMethod.invoke(null, "ro.product.cpu.abi", null);
                try {
                    str2 = (String) declaredMethod.invoke(null, "ro.product.cpu.abi2", null);
                } catch (Throwable th2) {
                    th = th2;
                    C11736g.m64018a(th);
                    str2 = null;
                }
                str5 = str;
            } else {
                str2 = null;
            }
        } catch (Throwable th3) {
            th = th3;
            str = null;
        }
        try {
            if (!C11736g.m64023a(str5) && !f66645j.contains(str5)) {
                f66645j += SystemInfoUtil.COMMA;
                f66645j += str5;
            }
            if (!C11736g.m64023a(str2) && !f66645j.contains(str2)) {
                f66645j += SystemInfoUtil.COMMA;
                f66645j += str2;
            }
        } catch (Throwable th4) {
            C11736g.m64018a(th4);
        }
        return f66645j;
    }

    /* JADX INFO: renamed from: f */
    private static void m64273f(OutputStream outputStream) {
        try {
            outputStream.write("recent status:\n".getBytes("UTF-8"));
        } catch (Throwable th2) {
            m64225a(th2, outputStream);
        }
        try {
            outputStream.write(String.format(Locale.US, "last version: '%s'\n", f66637ag ? m64302s("LASTVER") : C11729a.m63961m()).getBytes("UTF-8"));
        } catch (Throwable th3) {
            m64225a(th3, outputStream);
        }
        try {
            ArrayList<String> arrayList = f66654s;
            synchronized (arrayList) {
                try {
                    if (f66656u != null) {
                        outputStream.write(String.format(Locale.US, "generating log: %s\n", f66656u).getBytes("UTF-8"));
                    }
                    if (f66655t > 0 || arrayList.size() > 0) {
                        outputStream.write(String.format(Locale.US, "generated %d logs, recent are:\n", Integer.valueOf(f66655t)).getBytes("UTF-8"));
                        Iterator<String> it = arrayList.iterator();
                        while (it.hasNext()) {
                            outputStream.write(String.format(Locale.US, "* %s\n", it.next()).getBytes("UTF-8"));
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            Locale locale = Locale.US;
            outputStream.write(String.format(locale, "dumping all threads: %s\n", Boolean.valueOf(f66657v)).getBytes("UTF-8"));
            String str = f66658w;
            if (str != null) {
                outputStream.write(String.format(locale, "dumping threads: %s\n", str).getBytes("UTF-8"));
            }
        } catch (Throwable th5) {
            m64225a(th5, outputStream);
        }
        m64220a(outputStream);
    }

    /* JADX INFO: renamed from: g */
    public static String m64275g() {
        try {
            StringBuilder sb2 = new StringBuilder("JavaMax:    ");
            sb2.append(Runtime.getRuntime().maxMemory() / 1024);
            sb2.append(" kB\nJavaTotal:  ");
            sb2.append(Runtime.getRuntime().totalMemory() / 1024);
            sb2.append(" kB\nJavaFree:   ");
            sb2.append(Runtime.getRuntime().freeMemory() / 1024);
            sb2.append(" kB\nNativeHeap: ");
            sb2.append(Debug.getNativeHeapSize() / 1024);
            sb2.append(" kB\nNativeAllocated: ");
            sb2.append(Debug.getNativeHeapAllocatedSize() / 1024);
            sb2.append(" kB\nNativeFree: ");
            sb2.append(Debug.getNativeHeapFreeSize() / 1024);
            sb2.append(" kB\n");
            try {
                ActivityManager activityManager = (ActivityManager) C11736g.m64009a().getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    sb2.append("availMem:   ");
                    sb2.append(memoryInfo.availMem / 1024);
                    sb2.append(" kB\n");
                    sb2.append("threshold:  ");
                    sb2.append(memoryInfo.threshold / 1024);
                    sb2.append(" kB\n");
                    sb2.append("lowMemory:  ");
                    sb2.append(memoryInfo.lowMemory);
                    sb2.append("\n");
                }
            } catch (Throwable th2) {
                C11736g.m64018a(th2);
            }
            return sb2.toString();
        } catch (Throwable th3) {
            C11736g.m64018a(th3);
            return "";
        }
    }

    /* JADX INFO: renamed from: h */
    private static long m64279h(String str) {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("getLong", String.class, Long.TYPE);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return ((Long) declaredMethod.invoke(null, str, 0L)).longValue();
            }
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: i */
    private static String m64282i(String str) {
        try {
            return str.replaceAll("[^0-9a-zA-Z-.]", "-");
        } catch (Throwable unused) {
            return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: j */
    private static String m64284j(String str) {
        if (str == null) {
            str = String.valueOf(System.currentTimeMillis()) + new Random().nextInt(65536);
        }
        return String.format(Locale.US, "%s%s_%s_%s_%s_%s_", m64195P(), C11744g.m64374U(), C11744g.m64376W(), m64282i(Build.MODEL), m64282i(Build.VERSION.RELEASE), str);
    }

    /* JADX INFO: renamed from: k */
    public static String m64286k() {
        String strM64011a;
        String str = f66659x;
        if (!C11736g.m64023a(str)) {
            return str;
        }
        synchronized (f66660y) {
            strM64011a = C11736g.m64011a(C11739b.m64150i(), C11744g.m64420z(), true);
            f66659x = strM64011a;
        }
        return strM64011a;
    }

    /* JADX INFO: renamed from: l */
    private static String m64288l(String str) {
        if (!C11736g.m64028b(str)) {
            return "";
        }
        int iIndexOf = str.indexOf(0);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        return str.trim();
    }

    /* JADX INFO: renamed from: m */
    private static String m64290m(String str) {
        String strM63973a = C11731b.m63973a(str, C11744g.m64418x(), C11744g.m64417w());
        if (!str.equals(strM63973a)) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
        return strM63973a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX INFO: renamed from: n */
    private static boolean[] m64293n(String str) {
        int i10;
        boolean zM64417w = C11744g.m64417w();
        boolean zM64419y = C11744g.m64419y();
        if (zM64417w || zM64419y) {
            if (str.endsWith(".tmp") || str.contains(".ec")) {
                zM64417w = false;
                zM64419y = false;
            } else {
                int iLastIndexOf = str.lastIndexOf(File.separatorChar);
                if (iLastIndexOf < 0) {
                    iLastIndexOf = 0;
                    i10 = 0;
                } else {
                    i10 = 0;
                }
                do {
                    iLastIndexOf = str.indexOf(95, iLastIndexOf);
                    if (iLastIndexOf >= 0) {
                        i10++;
                        iLastIndexOf++;
                    }
                } while (iLastIndexOf >= 0);
                if (i10 != 8) {
                    zM64417w = false;
                    zM64419y = false;
                } else {
                    String strM64418x = C11744g.m64418x();
                    if (str.endsWith(".log")) {
                        if (C11736g.m64023a(strM64418x) || str.indexOf(".log", str.lastIndexOf(95)) != str.lastIndexOf(".log")) {
                        }
                    } else if (C11736g.m64023a(strM64418x) || !str.endsWith(strM64418x)) {
                        zM64417w = false;
                        zM64419y = false;
                    }
                    zM64417w = false;
                }
            }
        }
        return new boolean[]{zM64417w, zM64419y};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.Locale] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.regex.Pattern] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.CharSequence, java.lang.StringBuffer] */
    /* JADX INFO: renamed from: o */
    private static boolean m64295o(String str) {
        boolean z10;
        boolean z11;
        ?? r10;
        Throwable th2;
        FileWriter fileWriter;
        Exception e10;
        int i10;
        synchronized (f66653r) {
            try {
                File file = new File(C11744g.m64377X() + "customlog");
                ?? M64010a = C11736g.m64010a(file, 1024, false);
                long jCurrentTimeMillis = System.currentTimeMillis();
                ?? stringBuffer = new StringBuffer();
                if (M64010a == 0) {
                    z10 = false;
                    z11 = false;
                    r10 = M64010a;
                    break;
                }
                stringBuffer.append(M64010a);
                M64010a = Pattern.compile("([^\\n\\r\\t\\s]+) (\\d+) (\\d+)").matcher(stringBuffer);
                int iEnd = 0;
                while (true) {
                    if (!M64010a.find(iEnd)) {
                        z10 = false;
                        z11 = false;
                        r10 = M64010a;
                        break;
                    }
                    z10 = true;
                    if (str.equals(M64010a.group(1))) {
                        long j10 = Long.parseLong(M64010a.group(2));
                        if (jCurrentTimeMillis - j10 < 86400000) {
                            try {
                                i10 = Integer.parseInt(M64010a.group(3));
                            } catch (Exception e11) {
                                C11736g.m64018a(e11);
                                i10 = 0;
                            }
                        } else {
                            i10 = 0;
                            j10 = jCurrentTimeMillis;
                        }
                        int iM64360G = C11744g.m64360G();
                        z11 = iM64360G >= 0 && i10 >= iM64360G;
                        String str2 = String.format(Locale.US, "%s %d %d", str, Long.valueOf(j10), Integer.valueOf(i10 + 1));
                        int iStart = M64010a.start();
                        int iEnd2 = M64010a.end();
                        stringBuffer.replace(iStart, iEnd2, str2);
                        r10 = iEnd2;
                        break;
                    }
                    iEnd = M64010a.end();
                }
                if (!z10) {
                    r10 = Locale.US;
                    stringBuffer.append(String.format(r10, "%s %d 1\n", str, Long.valueOf(jCurrentTimeMillis)));
                }
                try {
                    try {
                        fileWriter = new FileWriter(file);
                        try {
                            String string = stringBuffer.toString();
                            fileWriter.write(string, 0, string.length());
                            r10 = fileWriter;
                        } catch (Exception e12) {
                            e10 = e12;
                            C11736g.m64018a(e10);
                            r10 = fileWriter;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        C11736g.m64016a((Closeable) r10);
                        throw th2;
                    }
                } catch (Exception e13) {
                    fileWriter = null;
                    e10 = e13;
                } catch (Throwable th4) {
                    r10 = 0;
                    th2 = th4;
                    C11736g.m64016a((Closeable) r10);
                    throw th2;
                }
                C11736g.m64016a((Closeable) r10);
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return z11;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ab A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:4:0x0003, B:6:0x0008, B:9:0x001c, B:11:0x0027, B:16:0x0044, B:12:0x0030, B:41:0x00ab, B:53:0x00d1, B:60:0x00ec, B:56:0x00dc, B:67:0x00f9, B:70:0x0103, B:13:0x0036, B:15:0x003e, B:17:0x0047, B:19:0x004f, B:21:0x0057, B:23:0x005f, B:29:0x006d, B:31:0x0077, B:33:0x0082, B:35:0x008c, B:36:0x0095, B:38:0x009f), top: B:74:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:4:0x0003, B:6:0x0008, B:9:0x001c, B:11:0x0027, B:16:0x0044, B:12:0x0030, B:41:0x00ab, B:53:0x00d1, B:60:0x00ec, B:56:0x00dc, B:67:0x00f9, B:70:0x0103, B:13:0x0036, B:15:0x003e, B:17:0x0047, B:19:0x004f, B:21:0x0057, B:23:0x005f, B:29:0x006d, B:31:0x0077, B:33:0x0082, B:35:0x008c, B:36:0x0095, B:38:0x009f), top: B:74:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ec A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:4:0x0003, B:6:0x0008, B:9:0x001c, B:11:0x0027, B:16:0x0044, B:12:0x0030, B:41:0x00ab, B:53:0x00d1, B:60:0x00ec, B:56:0x00dc, B:67:0x00f9, B:70:0x0103, B:13:0x0036, B:15:0x003e, B:17:0x0047, B:19:0x004f, B:21:0x0057, B:23:0x005f, B:29:0x006d, B:31:0x0077, B:33:0x0082, B:35:0x008c, B:36:0x0095, B:38:0x009f), top: B:74:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX INFO: renamed from: p */
    private static boolean m64297p(String str) {
        boolean z10;
        int iIntValue;
        Integer num;
        long j10;
        long j11;
        long jM63946b;
        long jCurrentTimeMillis;
        synchronized (f66661z) {
            try {
                z10 = false;
                if (f66604A == null) {
                    f66604A = m64299q(C11736g.m64011a(C11739b.m64153l(), "all:1", false));
                }
                if (f66604A.containsKey("all")) {
                    num = f66604A.get("all");
                } else if (f66604A.containsKey(str)) {
                    num = f66604A.get(str);
                } else {
                    boolean z11 = "java".equals(str) || "jni".equals(str) || "anr".equals(str) || LogType.UNEXP_TYPE.equals(str);
                    if (z11 && f66604A.containsKey("crash")) {
                        num = f66604A.get("crash");
                    } else if (z11 || !f66604A.containsKey("nocrash")) {
                        if (f66604A.containsKey("other")) {
                            num = f66604A.get("other");
                        } else {
                            iIntValue = 1;
                        }
                        if (iIntValue != 0) {
                            j10 = iIntValue;
                            if (j10 < 0) {
                                if (j10 == -2) {
                                    j11 = 7;
                                } else if (j10 == -3) {
                                    j11 = 15;
                                } else if (j10 == -4) {
                                    j11 = 60;
                                } else {
                                    j11 = 30;
                                }
                                jM63946b = C11729a.m63946b();
                                if (jM63946b == 0) {
                                    jCurrentTimeMillis = -1;
                                } else {
                                    jCurrentTimeMillis = (System.currentTimeMillis() - jM63946b) / 86400000;
                                }
                                if (jCurrentTimeMillis <= j11) {
                                    j10 = 1;
                                } else {
                                    j10 = jCurrentTimeMillis - j11;
                                }
                            }
                            if (j10 != 1 || j10 <= 0 || System.currentTimeMillis() % j10 == 0) {
                                z10 = true;
                            }
                        }
                    } else {
                        num = f66604A.get("nocrash");
                    }
                }
                iIntValue = num.intValue();
                if (iIntValue != 0) {
                    j10 = iIntValue;
                    if (j10 < 0) {
                        if (j10 == -2) {
                            j11 = 7;
                        } else if (j10 == -3) {
                            j11 = 15;
                        } else if (j10 == -4) {
                            j11 = 60;
                        } else {
                            j11 = 30;
                        }
                        jM63946b = C11729a.m63946b();
                        if (jM63946b == 0) {
                            jCurrentTimeMillis = -1;
                        } else {
                            jCurrentTimeMillis = (System.currentTimeMillis() - jM63946b) / 86400000;
                        }
                        if (jCurrentTimeMillis <= j11) {
                            j10 = 1;
                        } else {
                            j10 = jCurrentTimeMillis - j11;
                        }
                    }
                    if (j10 != 1) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: q */
    private static Map<String, Integer> m64299q(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("\\|", 30)) {
            String[] strArrSplit = str2.split(SystemInfoUtil.COLON, 3);
            if (strArrSplit.length == 2) {
                String strTrim = strArrSplit[0].trim();
                if (!C11736g.m64023a(strTrim)) {
                    int i10 = 1;
                    try {
                        i10 = Integer.parseInt(strArrSplit[1].trim(), 10);
                    } catch (Throwable th2) {
                        C11736g.m64018a(th2);
                    }
                    map.put(strTrim, Integer.valueOf(i10));
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: r */
    private static void m64301r(String str) {
        if (C11744g.m64412r()) {
            try {
                m64237ab();
            } catch (Throwable th2) {
                C11736g.m64018a(th2);
            }
            if (str == null || "".equals(str)) {
                return;
            }
            try {
                File file = new File(C11744g.m64379Z());
                if (!file.exists()) {
                    file.mkdirs();
                }
                C11730a.m63966a("crashsdk", "copy log to: " + file);
                C11736g.m64017a(new File(str), file);
            } catch (Throwable th3) {
                C11736g.m64018a(th3);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m64303s() {
        f66623T = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new C11742e());
    }

    /* JADX INFO: renamed from: t */
    public static void m64304t() {
        Thread.setDefaultUncaughtExceptionHandler(f66623T);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m64305u() {
        return f66639c.get() || m64236aa();
    }

    /* JADX INFO: renamed from: v */
    public static Throwable m64306v() {
        return f66624U;
    }

    /* JADX INFO: renamed from: w */
    public static int m64307w() {
        if (C11739b.m64103I() == 5) {
            return f66629Z;
        }
        return 100;
    }

    /* JADX INFO: renamed from: x */
    public static void m64308x() {
        long jM64410p = C11744g.m64410p();
        if (jM64410p < 0) {
            return;
        }
        boolean z10 = C11739b.m64103I() == 5;
        C11735f.m64004a(0, new RunnableC11734e(ARPMessageType.MSG_SWITCH_APP_TYPE));
        if (z10) {
            RunnableC11734e runnableC11734e = new RunnableC11734e(402);
            f66627X = runnableC11734e;
            C11735f.m64005a(0, runnableC11734e, jM64410p);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m64309y() {
        if (C11739b.f66571c && C11729a.f66454c && !C11735f.m64007b(f66631aa)) {
            C11735f.m64005a(0, f66631aa, 1000L);
        }
    }

    /* JADX INFO: renamed from: z */
    public static boolean m64310z() {
        synchronized (f66628Y) {
            try {
                Runnable runnable = f66627X;
                if (runnable == null || f66626W) {
                    return false;
                }
                C11735f.m64003a(runnable);
                f66627X = null;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x015f A[Catch: all -> 0x0560, TRY_ENTER, TRY_LEAVE, TryCatch #23 {all -> 0x0560, blocks: (B:10:0x0021, B:71:0x00dd, B:116:0x015f, B:119:0x018e, B:122:0x019c, B:126:0x01a6, B:123:0x01a1), top: B:574:0x0021, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0184 A[Catch: all -> 0x0056, TRY_ENTER, TRY_LEAVE, TryCatch #19 {all -> 0x0056, blocks: (B:13:0x002a, B:15:0x0030, B:18:0x0044, B:25:0x0052, B:24:0x004f, B:30:0x005e, B:73:0x00e1, B:75:0x00e7, B:118:0x0184, B:121:0x0192, B:21:0x004a), top: B:567:0x002a, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0192 A[Catch: all -> 0x0056, TRY_ENTER, TRY_LEAVE, TryCatch #19 {all -> 0x0056, blocks: (B:13:0x002a, B:15:0x0030, B:18:0x0044, B:25:0x0052, B:24:0x004f, B:30:0x005e, B:73:0x00e1, B:75:0x00e7, B:118:0x0184, B:121:0x0192, B:21:0x004a), top: B:567:0x002a, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:133:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:152:0x0222 A[Catch: all -> 0x0227, TryCatch #1 {all -> 0x0227, blocks: (B:150:0x021c, B:152:0x0222, B:155:0x0229), top: B:532:0x021c, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0229 A[Catch: all -> 0x0227, TRY_LEAVE, TryCatch #1 {all -> 0x0227, blocks: (B:150:0x021c, B:152:0x0222, B:155:0x0229), top: B:532:0x021c, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0248 A[Catch: all -> 0x02c1, TRY_LEAVE, TryCatch #13 {all -> 0x02c1, blocks: (B:166:0x0248, B:211:0x02c6, B:213:0x02cc, B:164:0x0243, B:258:0x034d, B:259:0x0352, B:261:0x0356, B:160:0x0232, B:149:0x0219, B:157:0x022d, B:150:0x021c, B:152:0x0222, B:155:0x0229, B:161:0x0235), top: B:556:0x0217, inners: #6, #15 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x0264  */
    /* JADX WARN: Code duplicated, block: B:182:0x0268 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x027f  */
    /* JADX WARN: Code duplicated, block: B:193:0x0291 A[Catch: all -> 0x0299, TryCatch #48 {all -> 0x0299, blocks: (B:188:0x0275, B:191:0x0280, B:193:0x0291, B:195:0x0295, B:198:0x029b, B:201:0x02a3), top: B:622:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x02a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:211:0x02c6 A[Catch: all -> 0x02c1, TRY_ENTER, TryCatch #13 {all -> 0x02c1, blocks: (B:166:0x0248, B:211:0x02c6, B:213:0x02cc, B:164:0x0243, B:258:0x034d, B:259:0x0352, B:261:0x0356, B:160:0x0232, B:149:0x0219, B:157:0x022d, B:150:0x021c, B:152:0x0222, B:155:0x0229, B:161:0x0235), top: B:556:0x0217, inners: #6, #15 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x02cc A[Catch: all -> 0x02c1, TRY_LEAVE, TryCatch #13 {all -> 0x02c1, blocks: (B:166:0x0248, B:211:0x02c6, B:213:0x02cc, B:164:0x0243, B:258:0x034d, B:259:0x0352, B:261:0x0356, B:160:0x0232, B:149:0x0219, B:157:0x022d, B:150:0x021c, B:152:0x0222, B:155:0x0229, B:161:0x0235), top: B:556:0x0217, inners: #6, #15 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x02d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:226:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:229:0x02ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:237:0x0305  */
    /* JADX WARN: Code duplicated, block: B:240:0x0317 A[Catch: all -> 0x031f, TryCatch #50 {all -> 0x031f, blocks: (B:235:0x02fb, B:238:0x0306, B:240:0x0317, B:242:0x031b, B:245:0x0321, B:248:0x0329), top: B:626:0x02fb }] */
    /* JADX WARN: Code duplicated, block: B:247:0x0327 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:253:0x033f  */
    /* JADX WARN: Code duplicated, block: B:256:0x0347  */
    /* JADX WARN: Code duplicated, block: B:257:0x034b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x034d A[Catch: all -> 0x02c1, TRY_ENTER, TryCatch #13 {all -> 0x02c1, blocks: (B:166:0x0248, B:211:0x02c6, B:213:0x02cc, B:164:0x0243, B:258:0x034d, B:259:0x0352, B:261:0x0356, B:160:0x0232, B:149:0x0219, B:157:0x022d, B:150:0x021c, B:152:0x0222, B:155:0x0229, B:161:0x0235), top: B:556:0x0217, inners: #6, #15 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x0356 A[Catch: all -> 0x02c1, TRY_LEAVE, TryCatch #13 {all -> 0x02c1, blocks: (B:166:0x0248, B:211:0x02c6, B:213:0x02cc, B:164:0x0243, B:258:0x034d, B:259:0x0352, B:261:0x0356, B:160:0x0232, B:149:0x0219, B:157:0x022d, B:150:0x021c, B:152:0x0222, B:155:0x0229, B:161:0x0235), top: B:556:0x0217, inners: #6, #15 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x035c  */
    /* JADX WARN: Code duplicated, block: B:266:0x0362 A[Catch: all -> 0x03e9, TRY_ENTER, TRY_LEAVE, TryCatch #28 {all -> 0x03e9, blocks: (B:362:0x046d, B:365:0x047f, B:367:0x0485, B:369:0x049d, B:370:0x04a0, B:375:0x04bf, B:374:0x04bc, B:266:0x0362, B:371:0x04b7), top: B:556:0x0217, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x036c  */
    /* JADX WARN: Code duplicated, block: B:274:0x037b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x038c  */
    /* JADX WARN: Code duplicated, block: B:286:0x0390 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:294:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:297:0x03b9 A[Catch: all -> 0x03c1, TryCatch #12 {all -> 0x03c1, blocks: (B:292:0x039d, B:295:0x03a8, B:297:0x03b9, B:299:0x03bd, B:302:0x03c3, B:305:0x03cb), top: B:554:0x039d }] */
    /* JADX WARN: Code duplicated, block: B:304:0x03c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:310:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:315:0x03ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:316:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:317:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:323:0x03ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:332:0x0410  */
    /* JADX WARN: Code duplicated, block: B:335:0x0414 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:343:0x042b  */
    /* JADX WARN: Code duplicated, block: B:346:0x043d A[Catch: all -> 0x0445, TryCatch #17 {all -> 0x0445, blocks: (B:341:0x0421, B:344:0x042c, B:346:0x043d, B:348:0x0441, B:351:0x0447, B:354:0x044f), top: B:563:0x0421 }] */
    /* JADX WARN: Code duplicated, block: B:353:0x044d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:359:0x0465  */
    /* JADX WARN: Code duplicated, block: B:362:0x046d A[Catch: all -> 0x03e9, PHI: r11 r13
      0x046d: PHI (r11v4 java.lang.String) = (r11v3 java.lang.String), (r11v8 java.lang.String) binds: [B:256:0x0347, B:315:0x03ec] A[DONT_GENERATE, DONT_INLINE]
      0x046d: PHI (r13v7 ??) = (r13v6 long), (r13v12 ??) binds: [B:256:0x0347, B:315:0x03ec] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #28 {all -> 0x03e9, blocks: (B:362:0x046d, B:365:0x047f, B:367:0x0485, B:369:0x049d, B:370:0x04a0, B:375:0x04bf, B:374:0x04bc, B:266:0x0362, B:371:0x04b7), top: B:556:0x0217, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:364:0x047d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:369:0x049d A[Catch: all -> 0x03e9, TryCatch #28 {all -> 0x03e9, blocks: (B:362:0x046d, B:365:0x047f, B:367:0x0485, B:369:0x049d, B:370:0x04a0, B:375:0x04bf, B:374:0x04bc, B:266:0x0362, B:371:0x04b7), top: B:556:0x0217, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:378:0x04df  */
    /* JADX WARN: Code duplicated, block: B:384:0x04ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:393:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:396:0x0503 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:404:0x051a  */
    /* JADX WARN: Code duplicated, block: B:407:0x052c A[Catch: all -> 0x0534, TryCatch #8 {all -> 0x0534, blocks: (B:402:0x0510, B:405:0x051b, B:407:0x052c, B:409:0x0530, B:412:0x0536, B:415:0x053e), top: B:546:0x0510 }] */
    /* JADX WARN: Code duplicated, block: B:414:0x053c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:420:0x0554  */
    /* JADX WARN: Code duplicated, block: B:429:0x057a A[Catch: all -> 0x058d, TRY_LEAVE, TryCatch #45 {all -> 0x058d, blocks: (B:427:0x0564, B:429:0x057a), top: B:616:0x0564 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:435:0x0595 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:437:0x0599 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:441:0x05a4 A[ADDED_TO_REGION, DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:450:0x05b5 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:453:0x05b9 A[ADDED_TO_REGION, DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:461:0x05d0 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:464:0x05e2 A[Catch: all -> 0x05ea, DONT_GENERATE, TryCatch #29 {all -> 0x05ea, blocks: (B:459:0x05c6, B:462:0x05d1, B:464:0x05e2, B:466:0x05e6, B:469:0x05ec, B:472:0x05f4), top: B:584:0x05c6 }] */
    /* JADX WARN: Code duplicated, block: B:471:0x05f2 A[ADDED_TO_REGION, DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:477:0x060a A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:498:0x0637 A[FINALLY_INSNS] */
    /* JADX WARN: Code duplicated, block: B:509:0x0652 A[FINALLY_INSNS] */
    /* JADX WARN: Code duplicated, block: B:538:0x059e A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:0x0219 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:572:0x024d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x02d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x04e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x0375 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x03f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd A[Catch: all -> 0x0560, TRY_ENTER, TRY_LEAVE, TryCatch #23 {all -> 0x0560, blocks: (B:10:0x0021, B:71:0x00dd, B:116:0x015f, B:119:0x018e, B:122:0x019c, B:126:0x01a6, B:123:0x01a1), top: B:574:0x0021, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0106  */
    /* JADX WARN: Instruction removed from duplicated block: B:116:0x015f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:429:0x057a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v7, types: [long] */
    /* JADX INFO: renamed from: a */
    public final void m64311a(Thread thread, Throwable th2, boolean z10) {
        long j10;
        boolean z11;
        long j11;
        boolean z12;
        boolean z13;
        boolean zM64403i;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        boolean z14;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2;
        boolean zM64415u;
        String str;
        boolean z15;
        boolean z16;
        boolean zM64403i2;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler3;
        boolean z17;
        boolean z18;
        boolean zM64403i3;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler4;
        boolean z19;
        boolean z20;
        boolean zM64403i4;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler5;
        File file;
        long jNativeClientCreateConnection;
        boolean z21;
        boolean z22;
        boolean zM64403i5;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler6;
        boolean z23;
        boolean z24;
        boolean zM64403i6;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler7;
        String strM64401g;
        boolean z25;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler8;
        boolean z26 = (f66637ag && C11739b.f66572d) || C11739b.m64106L();
        try {
            if (!f66639c.getAndSet(true)) {
                f66624U = th2;
                if (z26) {
                    C11730a.m63971d("DEBUG", "encryptLog: " + C11744g.m64419y() + ", zipCrashLog: " + C11744g.m64419y());
                    if (C11744g.f66684a != null) {
                        C11730a.m63971d("DEBUG", "the set zip log to false stack is:");
                        C11744g.f66684a.printStackTrace();
                    }
                    if (C11744g.f66685b != null) {
                        C11730a.m63971d("DEBUG", "the set encrypt to true stack is:");
                        C11744g.f66685b.printStackTrace();
                    }
                    C11730a.m63971d("DEBUG", "begin to generate java report");
                    m64193N();
                    zM64415u = C11744g.m64415u();
                    strM64401g = C11744g.m64401g();
                    if (strM64401g != null) {
                        j10 = 0;
                        if (strM64401g.equals("")) {
                        }
                        str = C11744g.m64378Y() + strM64401g;
                        z11 = false;
                        j11 = "java";
                        if (!z26) {
                            C11744g.m64383a();
                            if (C11739b.m64096B()) {
                                C11743f.m64329a(3);
                            } else {
                                C11743f.m64329a(4);
                            }
                            new File(C11739b.m64134b()).createNewFile();
                            if (zM64415u) {
                                C11730a.m63971d("DEBUG", "omit java crash");
                                if (!z10) {
                                    z18 = false;
                                } else if (C11744g.m64413s()) {
                                    z18 = false;
                                } else {
                                    z18 = false;
                                }
                                z17 = z18;
                                if (!z17) {
                                    m64249b(false);
                                }
                                C11743f.m64346c(false);
                                zM64403i3 = C11744g.m64403i();
                                if (!C11733d.m63996e()) {
                                    zM64403i3 = true;
                                }
                                C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i3);
                                if (zM64403i3) {
                                    uncaughtExceptionHandler4.uncaughtException(thread, th2);
                                }
                                if (C11739b.m64096B()) {
                                    C11739b.m64137b(C11736g.m64009a());
                                }
                                f66625V = true;
                                if (Process.myPid() > 0) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            if (!m64263d("java")) {
                                C11730a.m63971d("DEBUG", "java log sample miss");
                                if (!z10) {
                                    z16 = false;
                                } else if (C11744g.m64413s()) {
                                    z16 = false;
                                } else {
                                    z16 = false;
                                }
                                z15 = z16;
                                if (!z15) {
                                    m64249b(false);
                                }
                                C11743f.m64346c(false);
                                zM64403i2 = C11744g.m64403i();
                                if (!C11733d.m63996e()) {
                                    zM64403i2 = true;
                                }
                                C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i2);
                                if (zM64403i2) {
                                    uncaughtExceptionHandler3.uncaughtException(thread, th2);
                                }
                                if (C11739b.m64096B()) {
                                    C11739b.m64137b(C11736g.m64009a());
                                }
                                f66625V = true;
                                if (Process.myPid() > 0) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            j11 = j10;
                            boolean z27 = th2 instanceof OutOfMemoryError;
                            m64213a(th2, str, j11, z27);
                            C11730a.m63971d("DEBUG", "generate java report finished");
                            if (!C11739b.m64106L()) {
                                String name = new File(str).getName();
                                String strM64379Z = C11744g.m64379Z();
                                file = new File(strM64379Z);
                                if (!file.exists()) {
                                    file.mkdirs();
                                }
                                String str2 = String.format(Locale.US, "%s%s.hprof", strM64379Z, name);
                                C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str2));
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                Debug.dumpHprofData(str2);
                                C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                            }
                            if (j11 != j10) {
                                JNIBridge.nativeClientCloseConnection(j11);
                            }
                            if (!z10) {
                                z20 = false;
                            } else if (C11744g.m64413s()) {
                                z20 = false;
                            } else {
                                z20 = false;
                            }
                            z19 = z20;
                            if (!z19) {
                                m64249b(false);
                            }
                            C11743f.m64346c(false);
                            zM64403i4 = C11744g.m64403i();
                            if (!C11733d.m63996e()) {
                                zM64403i4 = true;
                            }
                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                            if (zM64403i4) {
                                uncaughtExceptionHandler5.uncaughtException(thread, th2);
                            }
                            if (C11739b.m64096B()) {
                                C11739b.m64137b(C11736g.m64009a());
                            }
                            f66625V = true;
                            if (Process.myPid() > 0) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (zM64415u) {
                            str = "omit";
                            C11730a.m63971d("DEBUG", "omit java crash");
                        }
                        if (C11739b.f66572d) {
                            jNativeClientCreateConnection = JNIBridge.nativeClientCreateConnection(str, "java", null, 0);
                        } else {
                            jNativeClientCreateConnection = j10;
                        }
                        j11 = jNativeClientCreateConnection;
                        if (jNativeClientCreateConnection == j10) {
                            C11730a.m63971d("DEBUG", "skip java crash:");
                            m64224a(th2);
                            if (jNativeClientCreateConnection != j10) {
                                JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                            }
                            if (!z10) {
                                z24 = false;
                            } else if (C11744g.m64413s()) {
                                z24 = false;
                            } else {
                                z24 = false;
                            }
                            z23 = z24;
                            if (!z23) {
                                m64249b(false);
                            }
                            C11743f.m64346c(false);
                            zM64403i6 = C11744g.m64403i();
                            if (!C11733d.m63996e()) {
                                zM64403i6 = true;
                            }
                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i6);
                            if (zM64403i6) {
                                uncaughtExceptionHandler7.uncaughtException(thread, th2);
                            }
                            if (C11739b.m64096B()) {
                                C11739b.m64137b(C11736g.m64009a());
                            }
                            f66625V = true;
                            if (Process.myPid() > 0) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (!zM64415u) {
                            if (jNativeClientCreateConnection != j10) {
                                JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                            }
                            if (!z10) {
                                z22 = false;
                            } else if (C11744g.m64413s()) {
                                z22 = false;
                            } else {
                                z22 = false;
                            }
                            z21 = z22;
                            if (!z21) {
                                m64249b(false);
                            }
                            C11743f.m64346c(false);
                            zM64403i5 = C11744g.m64403i();
                            if (!C11733d.m63996e()) {
                                zM64403i5 = true;
                            }
                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i5);
                            if (zM64403i5) {
                                uncaughtExceptionHandler6.uncaughtException(thread, th2);
                            }
                            if (C11739b.m64096B()) {
                                C11739b.m64137b(C11736g.m64009a());
                            }
                            f66625V = true;
                            if (Process.myPid() > 0) {
                                return;
                            } else {
                                return;
                            }
                        }
                        boolean z28 = th2 instanceof OutOfMemoryError;
                        m64213a(th2, str, j11, z28);
                        C11730a.m63971d("DEBUG", "generate java report finished");
                        if (!C11739b.m64106L()) {
                            String name2 = new File(str).getName();
                            String strM64379Z2 = C11744g.m64379Z();
                            file = new File(strM64379Z2);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            String str3 = String.format(Locale.US, "%s%s.hprof", strM64379Z2, name2);
                            C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str3));
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            Debug.dumpHprofData(str3);
                            C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis2) + " ms");
                        }
                        if (j11 != j10) {
                            JNIBridge.nativeClientCloseConnection(j11);
                        }
                        if (!z10) {
                            z20 = false;
                        } else if (C11744g.m64413s()) {
                            z20 = false;
                        } else {
                            z20 = false;
                        }
                        z19 = z20;
                        if (!z19) {
                            m64249b(false);
                        }
                        C11743f.m64346c(false);
                        zM64403i4 = C11744g.m64403i();
                        if (!C11733d.m63996e()) {
                            zM64403i4 = true;
                        }
                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                        if (zM64403i4) {
                            uncaughtExceptionHandler5.uncaughtException(thread, th2);
                        }
                        if (C11739b.m64096B()) {
                            C11739b.m64137b(C11736g.m64009a());
                        }
                        f66625V = true;
                        if (Process.myPid() > 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    j10 = 0;
                    strM64401g = m64287k(m64198S());
                    str = C11744g.m64378Y() + strM64401g;
                    z11 = false;
                    j11 = "java";
                    if (!z26) {
                        C11744g.m64383a();
                        if (C11739b.m64096B()) {
                            C11743f.m64329a(3);
                        } else {
                            C11743f.m64329a(4);
                        }
                        new File(C11739b.m64134b()).createNewFile();
                        if (zM64415u) {
                            C11730a.m63971d("DEBUG", "omit java crash");
                            if (!z10) {
                                z18 = false;
                            } else if (C11744g.m64413s()) {
                                z18 = false;
                            } else {
                                z18 = false;
                            }
                            z17 = z18;
                            if (!z17) {
                                m64249b(false);
                            }
                            C11743f.m64346c(false);
                            zM64403i3 = C11744g.m64403i();
                            if (!C11733d.m63996e()) {
                                zM64403i3 = true;
                            }
                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i3);
                            if (zM64403i3) {
                                uncaughtExceptionHandler4.uncaughtException(thread, th2);
                            }
                            if (C11739b.m64096B()) {
                                C11739b.m64137b(C11736g.m64009a());
                            }
                            f66625V = true;
                            if (Process.myPid() > 0) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (!m64263d("java")) {
                            C11730a.m63971d("DEBUG", "java log sample miss");
                            if (!z10) {
                                z16 = false;
                            } else if (C11744g.m64413s()) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            z15 = z16;
                            if (!z15) {
                                m64249b(false);
                            }
                            C11743f.m64346c(false);
                            zM64403i2 = C11744g.m64403i();
                            if (!C11733d.m63996e()) {
                                zM64403i2 = true;
                            }
                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i2);
                            if (zM64403i2) {
                                uncaughtExceptionHandler3.uncaughtException(thread, th2);
                            }
                            if (C11739b.m64096B()) {
                                C11739b.m64137b(C11736g.m64009a());
                            }
                            f66625V = true;
                            if (Process.myPid() > 0) {
                                return;
                            } else {
                                return;
                            }
                        }
                        j11 = j10;
                        boolean z29 = th2 instanceof OutOfMemoryError;
                        m64213a(th2, str, j11, z29);
                        C11730a.m63971d("DEBUG", "generate java report finished");
                        if (!C11739b.m64106L()) {
                            String name3 = new File(str).getName();
                            String strM64379Z3 = C11744g.m64379Z();
                            file = new File(strM64379Z3);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            String str4 = String.format(Locale.US, "%s%s.hprof", strM64379Z3, name3);
                            C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str4));
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            Debug.dumpHprofData(str4);
                            C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis3) + " ms");
                        }
                        if (j11 != j10) {
                            JNIBridge.nativeClientCloseConnection(j11);
                        }
                        if (!z10) {
                            z20 = false;
                        } else if (C11744g.m64413s()) {
                            z20 = false;
                        } else {
                            z20 = false;
                        }
                        z19 = z20;
                        if (!z19) {
                            m64249b(false);
                        }
                        C11743f.m64346c(false);
                        zM64403i4 = C11744g.m64403i();
                        if (!C11733d.m63996e()) {
                            zM64403i4 = true;
                        }
                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                        if (zM64403i4) {
                            uncaughtExceptionHandler5.uncaughtException(thread, th2);
                        }
                        if (C11739b.m64096B()) {
                            C11739b.m64137b(C11736g.m64009a());
                        }
                        f66625V = true;
                        if (Process.myPid() > 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    if (zM64415u) {
                        str = "omit";
                        C11730a.m63971d("DEBUG", "omit java crash");
                    }
                    if (C11739b.f66572d) {
                        jNativeClientCreateConnection = JNIBridge.nativeClientCreateConnection(str, "java", null, 0);
                    } else {
                        jNativeClientCreateConnection = j10;
                    }
                    j11 = jNativeClientCreateConnection;
                    if (jNativeClientCreateConnection == j10) {
                        C11730a.m63971d("DEBUG", "skip java crash:");
                        m64224a(th2);
                        if (jNativeClientCreateConnection != j10) {
                            JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                        }
                        if (!z10) {
                            z24 = false;
                        } else if (C11744g.m64413s()) {
                            z24 = false;
                        } else {
                            z24 = false;
                        }
                        z23 = z24;
                        if (!z23) {
                            m64249b(false);
                        }
                        C11743f.m64346c(false);
                        zM64403i6 = C11744g.m64403i();
                        if (!C11733d.m63996e()) {
                            zM64403i6 = true;
                        }
                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i6);
                        if (zM64403i6) {
                            uncaughtExceptionHandler7.uncaughtException(thread, th2);
                        }
                        if (C11739b.m64096B()) {
                            C11739b.m64137b(C11736g.m64009a());
                        }
                        f66625V = true;
                        if (Process.myPid() > 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    if (!zM64415u) {
                        if (jNativeClientCreateConnection != j10) {
                            JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                        }
                        if (!z10) {
                            z22 = false;
                        } else if (C11744g.m64413s()) {
                            z22 = false;
                        } else {
                            z22 = false;
                        }
                        z21 = z22;
                        if (!z21) {
                            m64249b(false);
                        }
                        C11743f.m64346c(false);
                        zM64403i5 = C11744g.m64403i();
                        if (!C11733d.m63996e()) {
                            zM64403i5 = true;
                        }
                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i5);
                        if (zM64403i5) {
                            uncaughtExceptionHandler6.uncaughtException(thread, th2);
                        }
                        if (C11739b.m64096B()) {
                            C11739b.m64137b(C11736g.m64009a());
                        }
                        f66625V = true;
                        if (Process.myPid() > 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    boolean z210 = th2 instanceof OutOfMemoryError;
                    m64213a(th2, str, j11, z210);
                    C11730a.m63971d("DEBUG", "generate java report finished");
                    if (!C11739b.m64106L()) {
                        String name4 = new File(str).getName();
                        String strM64379Z4 = C11744g.m64379Z();
                        file = new File(strM64379Z4);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        String str5 = String.format(Locale.US, "%s%s.hprof", strM64379Z4, name4);
                        C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str5));
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        Debug.dumpHprofData(str5);
                        C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis4) + " ms");
                    }
                    if (j11 != j10) {
                        JNIBridge.nativeClientCloseConnection(j11);
                    }
                    if (!z10) {
                        z20 = false;
                    } else if (C11744g.m64413s()) {
                        z20 = false;
                    } else {
                        z20 = false;
                    }
                    z19 = z20;
                    if (!z19) {
                        m64249b(false);
                    }
                    C11743f.m64346c(false);
                    zM64403i4 = C11744g.m64403i();
                    if (!C11733d.m63996e()) {
                        zM64403i4 = true;
                    }
                    C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                    if (zM64403i4) {
                        uncaughtExceptionHandler5.uncaughtException(thread, th2);
                    }
                    if (C11739b.m64096B()) {
                        C11739b.m64137b(C11736g.m64009a());
                    }
                    f66625V = true;
                    if (Process.myPid() > 0) {
                        return;
                    } else {
                        return;
                    }
                }
                C11730a.m63971d("DEBUG", "encryptLog: " + C11744g.m64419y() + ", zipCrashLog: " + C11744g.m64419y());
                if (C11744g.f66684a != null) {
                    C11730a.m63971d("DEBUG", "the set zip log to false stack is:");
                    C11744g.f66684a.printStackTrace();
                }
                if (C11744g.f66685b != null) {
                    C11730a.m63971d("DEBUG", "the set encrypt to true stack is:");
                    C11744g.f66685b.printStackTrace();
                }
                C11730a.m63971d("DEBUG", "begin to generate java report");
                m64193N();
                zM64415u = C11744g.m64415u();
                strM64401g = C11744g.m64401g();
                if (strM64401g != null) {
                    j10 = 0;
                    if (strM64401g.equals("")) {
                    }
                    str = C11744g.m64378Y() + strM64401g;
                    z11 = false;
                    j11 = "java";
                    if (!z26) {
                        C11744g.m64383a();
                        if (C11739b.m64096B()) {
                            C11743f.m64329a(3);
                        } else {
                            C11743f.m64329a(4);
                        }
                        new File(C11739b.m64134b()).createNewFile();
                        if (zM64415u) {
                            C11730a.m63971d("DEBUG", "omit java crash");
                            if (!z10) {
                                z18 = false;
                            } else if (C11744g.m64413s()) {
                                z18 = false;
                            } else {
                                z18 = false;
                            }
                            z17 = z18;
                            if (!z17) {
                                m64249b(false);
                            }
                            C11743f.m64346c(false);
                            zM64403i3 = C11744g.m64403i();
                            if (!C11733d.m63996e()) {
                                zM64403i3 = true;
                            }
                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i3);
                            if (zM64403i3) {
                                uncaughtExceptionHandler4.uncaughtException(thread, th2);
                            }
                            if (C11739b.m64096B()) {
                                C11739b.m64137b(C11736g.m64009a());
                            }
                            f66625V = true;
                            if (Process.myPid() > 0) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (!m64263d("java")) {
                            C11730a.m63971d("DEBUG", "java log sample miss");
                            if (!z10) {
                                z16 = false;
                            } else if (C11744g.m64413s()) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            z15 = z16;
                            if (!z15) {
                                m64249b(false);
                            }
                            C11743f.m64346c(false);
                            zM64403i2 = C11744g.m64403i();
                            if (!C11733d.m63996e()) {
                                zM64403i2 = true;
                            }
                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i2);
                            if (zM64403i2) {
                                uncaughtExceptionHandler3.uncaughtException(thread, th2);
                            }
                            if (C11739b.m64096B()) {
                                C11739b.m64137b(C11736g.m64009a());
                            }
                            f66625V = true;
                            if (Process.myPid() > 0) {
                                return;
                            } else {
                                return;
                            }
                        }
                        j11 = j10;
                        boolean z211 = th2 instanceof OutOfMemoryError;
                        m64213a(th2, str, j11, z211);
                        C11730a.m63971d("DEBUG", "generate java report finished");
                        if (!C11739b.m64106L()) {
                            String name5 = new File(str).getName();
                            String strM64379Z5 = C11744g.m64379Z();
                            file = new File(strM64379Z5);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            String str6 = String.format(Locale.US, "%s%s.hprof", strM64379Z5, name5);
                            C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str6));
                            long jCurrentTimeMillis5 = System.currentTimeMillis();
                            Debug.dumpHprofData(str6);
                            C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis5) + " ms");
                        }
                        if (j11 != j10) {
                            JNIBridge.nativeClientCloseConnection(j11);
                        }
                        if (!z10) {
                            z20 = false;
                        } else if (C11744g.m64413s()) {
                            z20 = false;
                        } else {
                            z20 = false;
                        }
                        z19 = z20;
                        if (!z19) {
                            m64249b(false);
                        }
                        C11743f.m64346c(false);
                        zM64403i4 = C11744g.m64403i();
                        if (!C11733d.m63996e()) {
                            zM64403i4 = true;
                        }
                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                        if (zM64403i4) {
                            uncaughtExceptionHandler5.uncaughtException(thread, th2);
                        }
                        if (C11739b.m64096B()) {
                            C11739b.m64137b(C11736g.m64009a());
                        }
                        f66625V = true;
                        if (Process.myPid() > 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    if (zM64415u) {
                        str = "omit";
                        C11730a.m63971d("DEBUG", "omit java crash");
                    }
                    if (C11739b.f66572d) {
                        jNativeClientCreateConnection = JNIBridge.nativeClientCreateConnection(str, "java", null, 0);
                    } else {
                        jNativeClientCreateConnection = j10;
                    }
                    j11 = jNativeClientCreateConnection;
                    if (jNativeClientCreateConnection == j10) {
                        C11730a.m63971d("DEBUG", "skip java crash:");
                        m64224a(th2);
                        if (jNativeClientCreateConnection != j10) {
                            JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                        }
                        if (!z10) {
                            z24 = false;
                        } else if (C11744g.m64413s()) {
                            z24 = false;
                        } else {
                            z24 = false;
                        }
                        z23 = z24;
                        if (!z23) {
                            m64249b(false);
                        }
                        C11743f.m64346c(false);
                        zM64403i6 = C11744g.m64403i();
                        if (!C11733d.m63996e()) {
                            zM64403i6 = true;
                        }
                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i6);
                        if (zM64403i6) {
                            uncaughtExceptionHandler7.uncaughtException(thread, th2);
                        }
                        if (C11739b.m64096B()) {
                            C11739b.m64137b(C11736g.m64009a());
                        }
                        f66625V = true;
                        if (Process.myPid() > 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    if (!zM64415u) {
                        if (jNativeClientCreateConnection != j10) {
                            JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                        }
                        if (!z10) {
                            z22 = false;
                        } else if (C11744g.m64413s()) {
                            z22 = false;
                        } else {
                            z22 = false;
                        }
                        z21 = z22;
                        if (!z21) {
                            m64249b(false);
                        }
                        C11743f.m64346c(false);
                        zM64403i5 = C11744g.m64403i();
                        if (!C11733d.m63996e()) {
                            zM64403i5 = true;
                        }
                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i5);
                        if (zM64403i5) {
                            uncaughtExceptionHandler6.uncaughtException(thread, th2);
                        }
                        if (C11739b.m64096B()) {
                            C11739b.m64137b(C11736g.m64009a());
                        }
                        f66625V = true;
                        if (Process.myPid() > 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    boolean z212 = th2 instanceof OutOfMemoryError;
                    m64213a(th2, str, j11, z212);
                    C11730a.m63971d("DEBUG", "generate java report finished");
                    if (!C11739b.m64106L()) {
                        String name6 = new File(str).getName();
                        String strM64379Z6 = C11744g.m64379Z();
                        file = new File(strM64379Z6);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        String str7 = String.format(Locale.US, "%s%s.hprof", strM64379Z6, name6);
                        C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str7));
                        long jCurrentTimeMillis6 = System.currentTimeMillis();
                        Debug.dumpHprofData(str7);
                        C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis6) + " ms");
                    }
                    if (j11 != j10) {
                        JNIBridge.nativeClientCloseConnection(j11);
                    }
                    if (!z10) {
                        z20 = false;
                    } else if (C11744g.m64413s()) {
                        z20 = false;
                    } else {
                        z20 = false;
                    }
                    z19 = z20;
                    if (!z19) {
                        m64249b(false);
                    }
                    C11743f.m64346c(false);
                    zM64403i4 = C11744g.m64403i();
                    if (!C11733d.m63996e()) {
                        zM64403i4 = true;
                    }
                    C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                    if (zM64403i4) {
                        uncaughtExceptionHandler5.uncaughtException(thread, th2);
                    }
                    if (C11739b.m64096B()) {
                        C11739b.m64137b(C11736g.m64009a());
                    }
                    f66625V = true;
                    if (Process.myPid() > 0) {
                        return;
                    } else {
                        return;
                    }
                }
                j10 = 0;
                strM64401g = m64287k(m64198S());
                str = C11744g.m64378Y() + strM64401g;
                z11 = false;
                j11 = "java";
                if (!z26) {
                    C11744g.m64383a();
                    if (C11739b.m64096B()) {
                        C11743f.m64329a(3);
                    } else {
                        C11743f.m64329a(4);
                    }
                    new File(C11739b.m64134b()).createNewFile();
                    if (zM64415u) {
                        C11730a.m63971d("DEBUG", "omit java crash");
                        if (!z10) {
                            z18 = false;
                        } else if (C11744g.m64413s()) {
                            z18 = false;
                        } else {
                            z18 = false;
                        }
                        z17 = z18;
                        if (!z17) {
                            m64249b(false);
                        }
                        C11743f.m64346c(false);
                        zM64403i3 = C11744g.m64403i();
                        if (!C11733d.m63996e()) {
                            zM64403i3 = true;
                        }
                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i3);
                        if (zM64403i3) {
                            uncaughtExceptionHandler4.uncaughtException(thread, th2);
                        }
                        if (C11739b.m64096B()) {
                            C11739b.m64137b(C11736g.m64009a());
                        }
                        f66625V = true;
                        if (Process.myPid() > 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    if (!m64263d("java")) {
                        C11730a.m63971d("DEBUG", "java log sample miss");
                        if (!z10) {
                            z16 = false;
                        } else if (C11744g.m64413s()) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        z15 = z16;
                        if (!z15) {
                            m64249b(false);
                        }
                        C11743f.m64346c(false);
                        zM64403i2 = C11744g.m64403i();
                        if (!C11733d.m63996e()) {
                            zM64403i2 = true;
                        }
                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i2);
                        if (zM64403i2) {
                            uncaughtExceptionHandler3.uncaughtException(thread, th2);
                        }
                        if (C11739b.m64096B()) {
                            C11739b.m64137b(C11736g.m64009a());
                        }
                        f66625V = true;
                        if (Process.myPid() > 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    j11 = j10;
                    boolean z213 = th2 instanceof OutOfMemoryError;
                    m64213a(th2, str, j11, z213);
                    C11730a.m63971d("DEBUG", "generate java report finished");
                    if (!C11739b.m64106L()) {
                        String name7 = new File(str).getName();
                        String strM64379Z7 = C11744g.m64379Z();
                        file = new File(strM64379Z7);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        String str8 = String.format(Locale.US, "%s%s.hprof", strM64379Z7, name7);
                        C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str8));
                        long jCurrentTimeMillis7 = System.currentTimeMillis();
                        Debug.dumpHprofData(str8);
                        C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis7) + " ms");
                    }
                    if (j11 != j10) {
                        JNIBridge.nativeClientCloseConnection(j11);
                    }
                    if (!z10) {
                        z20 = false;
                    } else if (C11744g.m64413s()) {
                        z20 = false;
                    } else {
                        z20 = false;
                    }
                    z19 = z20;
                    if (!z19) {
                        m64249b(false);
                    }
                    C11743f.m64346c(false);
                    zM64403i4 = C11744g.m64403i();
                    if (!C11733d.m63996e()) {
                        zM64403i4 = true;
                    }
                    C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                    if (zM64403i4) {
                        uncaughtExceptionHandler5.uncaughtException(thread, th2);
                    }
                    if (C11739b.m64096B()) {
                        C11739b.m64137b(C11736g.m64009a());
                    }
                    f66625V = true;
                    if (Process.myPid() > 0) {
                        return;
                    } else {
                        return;
                    }
                }
                if (zM64415u) {
                    str = "omit";
                    C11730a.m63971d("DEBUG", "omit java crash");
                }
                if (C11739b.f66572d) {
                    jNativeClientCreateConnection = JNIBridge.nativeClientCreateConnection(str, "java", null, 0);
                } else {
                    jNativeClientCreateConnection = j10;
                }
                j11 = jNativeClientCreateConnection;
                if (jNativeClientCreateConnection == j10) {
                    C11730a.m63971d("DEBUG", "skip java crash:");
                    m64224a(th2);
                    if (jNativeClientCreateConnection != j10) {
                        JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                    }
                    if (!z10) {
                        z24 = false;
                    } else if (C11744g.m64413s()) {
                        z24 = false;
                    } else {
                        z24 = false;
                    }
                    z23 = z24;
                    if (!z23) {
                        m64249b(false);
                    }
                    C11743f.m64346c(false);
                    zM64403i6 = C11744g.m64403i();
                    if (!C11733d.m63996e()) {
                        zM64403i6 = true;
                    }
                    C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i6);
                    if (zM64403i6) {
                        uncaughtExceptionHandler7.uncaughtException(thread, th2);
                    }
                    if (C11739b.m64096B()) {
                        C11739b.m64137b(C11736g.m64009a());
                    }
                    f66625V = true;
                    if (Process.myPid() > 0) {
                        return;
                    } else {
                        return;
                    }
                }
                if (!zM64415u) {
                    if (jNativeClientCreateConnection != j10) {
                        JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                    }
                    if (!z10) {
                        z22 = false;
                    } else if (C11744g.m64413s()) {
                        z22 = false;
                    } else {
                        z22 = false;
                    }
                    z21 = z22;
                    if (!z21) {
                        m64249b(false);
                    }
                    C11743f.m64346c(false);
                    zM64403i5 = C11744g.m64403i();
                    if (!C11733d.m63996e()) {
                        zM64403i5 = true;
                    }
                    C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i5);
                    if (zM64403i5) {
                        uncaughtExceptionHandler6.uncaughtException(thread, th2);
                    }
                    if (C11739b.m64096B()) {
                        C11739b.m64137b(C11736g.m64009a());
                    }
                    f66625V = true;
                    if (Process.myPid() > 0) {
                        return;
                    } else {
                        return;
                    }
                }
                boolean z214 = th2 instanceof OutOfMemoryError;
                m64213a(th2, str, j11, z214);
                C11730a.m63971d("DEBUG", "generate java report finished");
                if (!C11739b.m64106L()) {
                    String name8 = new File(str).getName();
                    String strM64379Z8 = C11744g.m64379Z();
                    file = new File(strM64379Z8);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    String str9 = String.format(Locale.US, "%s%s.hprof", strM64379Z8, name8);
                    C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str9));
                    long jCurrentTimeMillis8 = System.currentTimeMillis();
                    Debug.dumpHprofData(str9);
                    C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis8) + " ms");
                }
                if (j11 != j10) {
                    JNIBridge.nativeClientCloseConnection(j11);
                }
                if (!z10) {
                    z20 = false;
                } else if (C11744g.m64413s()) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                z19 = z20;
                if (!z19) {
                    m64249b(false);
                }
                C11743f.m64346c(false);
                zM64403i4 = C11744g.m64403i();
                if (!C11733d.m63996e()) {
                    zM64403i4 = true;
                }
                C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                if (zM64403i4) {
                    uncaughtExceptionHandler5.uncaughtException(thread, th2);
                }
                if (C11739b.m64096B()) {
                    C11739b.m64137b(C11736g.m64009a());
                }
                f66625V = true;
                if (Process.myPid() > 0) {
                    return;
                } else {
                    return;
                }
            }
            try {
                if (Process.myPid() > 0) {
                    C11730a.m63971d("DEBUG", "another thread is generating java report!");
                    C11730a.m63971d("DEBUG", "current thread exception is:");
                    m64224a(th2);
                    if (C11744g.m64404j()) {
                        int i10 = 0;
                        while (!f66625V) {
                            try {
                                Thread.sleep(1000L);
                            } catch (Throwable th3) {
                                C11736g.m64018a(th3);
                            }
                            i10++;
                            if (i10 >= 4) {
                                break;
                            }
                        }
                        Process.killProcess(Process.myPid());
                    }
                    if (z10) {
                        try {
                            if (!C11744g.m64413s() || z26) {
                                z14 = false;
                            } else {
                                try {
                                    m64235a(true, false);
                                    z14 = true;
                                } catch (Throwable th4) {
                                    th = th4;
                                    z14 = true;
                                    C11736g.m64018a(th);
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            z14 = false;
                        }
                    } else {
                        z14 = false;
                    }
                    if (!z14 && !z26) {
                        m64249b(false);
                    }
                    try {
                        C11743f.m64346c(false);
                    } catch (Throwable th6) {
                        C11736g.m64018a(th6);
                    }
                    try {
                        boolean zM64403i7 = C11744g.m64403i();
                        if (!C11733d.m63996e()) {
                            zM64403i7 = true;
                        }
                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i7);
                        if (zM64403i7 && (uncaughtExceptionHandler2 = f66623T) != null) {
                            uncaughtExceptionHandler2.uncaughtException(thread, th2);
                        }
                        if (C11739b.m64096B() && !z26) {
                            C11739b.m64137b(C11736g.m64009a());
                        }
                    } catch (Throwable th7) {
                        C11736g.m64018a(th7);
                    }
                    f66625V = true;
                    if (Process.myPid() <= 0 || !C11744g.m64404j()) {
                    }
                } else {
                    f66624U = th2;
                    if (z26 || C11733d.m63996e()) {
                        C11730a.m63971d("DEBUG", "encryptLog: " + C11744g.m64419y() + ", zipCrashLog: " + C11744g.m64419y());
                        if (C11744g.f66684a != null) {
                            C11730a.m63971d("DEBUG", "the set zip log to false stack is:");
                            C11744g.f66684a.printStackTrace();
                        }
                        if (C11744g.f66685b != null) {
                            C11730a.m63971d("DEBUG", "the set encrypt to true stack is:");
                            C11744g.f66685b.printStackTrace();
                        }
                        C11730a.m63971d("DEBUG", "begin to generate java report");
                        try {
                            m64193N();
                        } catch (Throwable th8) {
                            C11736g.m64018a(th8);
                        }
                        try {
                            zM64415u = C11744g.m64415u();
                            try {
                                strM64401g = C11744g.m64401g();
                                try {
                                    try {
                                        if (strM64401g != null) {
                                            j10 = 0;
                                            try {
                                                if (strM64401g.equals("")) {
                                                }
                                                str = C11744g.m64378Y() + strM64401g;
                                                z11 = false;
                                            } catch (Throwable th9) {
                                                th = th9;
                                                try {
                                                    C11730a.m63971d("DEBUG", "get java log name failed: " + th);
                                                    m64224a(th);
                                                    C11730a.m63971d("DEBUG", "original exception is: " + th2);
                                                    m64224a(th2);
                                                    z11 = true;
                                                    str = null;
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    z11 = false;
                                                    j11 = j10;
                                                    try {
                                                        C11730a.m63971d("DEBUG", "exception occurs while java log: " + th);
                                                        m64224a(th);
                                                        if (!z11) {
                                                            C11730a.m63971d("DEBUG", "original exception is: " + th2);
                                                            m64224a(th2);
                                                        }
                                                    } finally {
                                                        if (j11 != j10 && C11739b.f66572d) {
                                                            JNIBridge.nativeClientCloseConnection(j11);
                                                        }
                                                        if (z10) {
                                                            try {
                                                                if (!C11744g.m64413s() || z26) {
                                                                    z13 = false;
                                                                } else {
                                                                    try {
                                                                        m64235a(true, false);
                                                                        z13 = true;
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        z12 = true;
                                                                        C11736g.m64018a(th);
                                                                        if (!z12 && !z26) {
                                                                            m64249b(false);
                                                                        }
                                                                        C11743f.m64346c(false);
                                                                        zM64403i = C11744g.m64403i();
                                                                        if (!C11733d.m63996e()) {
                                                                            zM64403i = true;
                                                                        }
                                                                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i);
                                                                        if (zM64403i && (uncaughtExceptionHandler = f66623T) != null) {
                                                                            uncaughtExceptionHandler.uncaughtException(thread, th2);
                                                                        }
                                                                        if (C11739b.m64096B() && !z26) {
                                                                            C11739b.m64137b(C11736g.m64009a());
                                                                        }
                                                                        f66625V = true;
                                                                        if (Process.myPid() <= 0 && C11744g.m64404j()) {
                                                                            Process.killProcess(Process.myPid());
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                                z12 = false;
                                                            }
                                                        } else {
                                                            z13 = false;
                                                        }
                                                        z12 = z13;
                                                        if (!z12) {
                                                            m64249b(false);
                                                        }
                                                        try {
                                                            C11743f.m64346c(false);
                                                        } catch (Throwable th13) {
                                                            C11736g.m64018a(th13);
                                                        }
                                                        try {
                                                            zM64403i = C11744g.m64403i();
                                                            if (!C11733d.m63996e()) {
                                                                zM64403i = true;
                                                            }
                                                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i);
                                                            if (zM64403i) {
                                                                uncaughtExceptionHandler.uncaughtException(thread, th2);
                                                            }
                                                            if (C11739b.m64096B()) {
                                                                C11739b.m64137b(C11736g.m64009a());
                                                            }
                                                        } catch (Throwable th14) {
                                                            C11736g.m64018a(th14);
                                                        }
                                                        f66625V = true;
                                                        if (Process.myPid() <= 0) {
                                                        }
                                                    }
                                                }
                                            }
                                            j11 = "java";
                                            if (!z26) {
                                                try {
                                                    C11744g.m64383a();
                                                    try {
                                                        if (C11739b.m64096B()) {
                                                            C11743f.m64329a(3);
                                                        } else {
                                                            C11743f.m64329a(4);
                                                        }
                                                    } catch (Throwable th15) {
                                                        C11736g.m64018a(th15);
                                                    }
                                                } catch (Throwable th16) {
                                                    C11736g.m64018a(th16);
                                                }
                                                try {
                                                    new File(C11739b.m64134b()).createNewFile();
                                                } catch (Throwable th17) {
                                                    C11736g.m64018a(th17);
                                                }
                                                if (zM64415u) {
                                                    C11730a.m63971d("DEBUG", "omit java crash");
                                                    if (!z10) {
                                                        try {
                                                            if (C11744g.m64413s() || z26) {
                                                                z18 = false;
                                                            } else {
                                                                try {
                                                                    m64235a(true, false);
                                                                    z18 = true;
                                                                } catch (Throwable th18) {
                                                                    th = th18;
                                                                    z17 = true;
                                                                    C11736g.m64018a(th);
                                                                }
                                                            }
                                                        } catch (Throwable th19) {
                                                            th = th19;
                                                            z17 = false;
                                                        }
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    z17 = z18;
                                                    if (!z17 && !z26) {
                                                        m64249b(false);
                                                    }
                                                    try {
                                                        C11743f.m64346c(false);
                                                    } catch (Throwable th20) {
                                                        C11736g.m64018a(th20);
                                                    }
                                                    try {
                                                        zM64403i3 = C11744g.m64403i();
                                                        if (!C11733d.m63996e()) {
                                                            zM64403i3 = true;
                                                        }
                                                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i3);
                                                        if (zM64403i3 && (uncaughtExceptionHandler4 = f66623T) != null) {
                                                            uncaughtExceptionHandler4.uncaughtException(thread, th2);
                                                        }
                                                        if (C11739b.m64096B() && !z26) {
                                                            C11739b.m64137b(C11736g.m64009a());
                                                        }
                                                    } catch (Throwable th21) {
                                                        C11736g.m64018a(th21);
                                                    }
                                                    f66625V = true;
                                                    if (Process.myPid() > 0 || !C11744g.m64404j()) {
                                                        return;
                                                    }
                                                } else if (!m64263d("java")) {
                                                    C11730a.m63971d("DEBUG", "java log sample miss");
                                                    if (!z10) {
                                                        try {
                                                            if (C11744g.m64413s() || z26) {
                                                                z16 = false;
                                                            } else {
                                                                try {
                                                                    m64235a(true, false);
                                                                    z16 = true;
                                                                } catch (Throwable th22) {
                                                                    th = th22;
                                                                    z15 = true;
                                                                    C11736g.m64018a(th);
                                                                }
                                                            }
                                                        } catch (Throwable th23) {
                                                            th = th23;
                                                            z15 = false;
                                                        }
                                                    } else {
                                                        z16 = false;
                                                    }
                                                    z15 = z16;
                                                    if (!z15 && !z26) {
                                                        m64249b(false);
                                                    }
                                                    try {
                                                        C11743f.m64346c(false);
                                                    } catch (Throwable th24) {
                                                        C11736g.m64018a(th24);
                                                    }
                                                    try {
                                                        zM64403i2 = C11744g.m64403i();
                                                        if (!C11733d.m63996e()) {
                                                            zM64403i2 = true;
                                                        }
                                                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i2);
                                                        if (zM64403i2 && (uncaughtExceptionHandler3 = f66623T) != null) {
                                                            uncaughtExceptionHandler3.uncaughtException(thread, th2);
                                                        }
                                                        if (C11739b.m64096B() && !z26) {
                                                            C11739b.m64137b(C11736g.m64009a());
                                                        }
                                                    } catch (Throwable th25) {
                                                        C11736g.m64018a(th25);
                                                    }
                                                    f66625V = true;
                                                    if (Process.myPid() > 0 || !C11744g.m64404j()) {
                                                        return;
                                                    }
                                                } else {
                                                    j11 = j10;
                                                    boolean z215 = th2 instanceof OutOfMemoryError;
                                                    m64213a(th2, str, j11, z215);
                                                    C11730a.m63971d("DEBUG", "generate java report finished");
                                                    if (!C11739b.m64106L() && z215 && C11744g.m64405k()) {
                                                        String name9 = new File(str).getName();
                                                        String strM64379Z9 = C11744g.m64379Z();
                                                        file = new File(strM64379Z9);
                                                        if (!file.exists()) {
                                                            file.mkdirs();
                                                        }
                                                        String str10 = String.format(Locale.US, "%s%s.hprof", strM64379Z9, name9);
                                                        C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str10));
                                                        long jCurrentTimeMillis9 = System.currentTimeMillis();
                                                        try {
                                                            Debug.dumpHprofData(str10);
                                                        } catch (Throwable th26) {
                                                            C11736g.m64018a(th26);
                                                        }
                                                        C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis9) + " ms");
                                                    }
                                                    if (j11 != j10 && C11739b.f66572d) {
                                                        JNIBridge.nativeClientCloseConnection(j11);
                                                    }
                                                    if (!z10) {
                                                        try {
                                                            if (C11744g.m64413s() || z26) {
                                                                z20 = false;
                                                            } else {
                                                                try {
                                                                    m64235a(true, false);
                                                                    z20 = true;
                                                                } catch (Throwable th27) {
                                                                    th = th27;
                                                                    z19 = true;
                                                                    C11736g.m64018a(th);
                                                                }
                                                            }
                                                        } catch (Throwable th28) {
                                                            th = th28;
                                                            z19 = false;
                                                        }
                                                    } else {
                                                        z20 = false;
                                                    }
                                                    z19 = z20;
                                                    if (!z19 && !z26) {
                                                        m64249b(false);
                                                    }
                                                    try {
                                                        C11743f.m64346c(false);
                                                    } catch (Throwable th29) {
                                                        C11736g.m64018a(th29);
                                                    }
                                                    try {
                                                        zM64403i4 = C11744g.m64403i();
                                                        if (!C11733d.m63996e()) {
                                                            zM64403i4 = true;
                                                        }
                                                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                                                        if (zM64403i4 && (uncaughtExceptionHandler5 = f66623T) != null) {
                                                            uncaughtExceptionHandler5.uncaughtException(thread, th2);
                                                        }
                                                        if (C11739b.m64096B() && !z26) {
                                                            C11739b.m64137b(C11736g.m64009a());
                                                        }
                                                    } catch (Throwable th30) {
                                                        C11736g.m64018a(th30);
                                                    }
                                                    f66625V = true;
                                                    if (Process.myPid() > 0 || !C11744g.m64404j()) {
                                                        return;
                                                    }
                                                }
                                            } else {
                                                if (zM64415u) {
                                                    str = "omit";
                                                    C11730a.m63971d("DEBUG", "omit java crash");
                                                }
                                                if (C11739b.f66572d) {
                                                    jNativeClientCreateConnection = JNIBridge.nativeClientCreateConnection(str, "java", null, 0);
                                                } else {
                                                    jNativeClientCreateConnection = j10;
                                                }
                                                j11 = jNativeClientCreateConnection;
                                                if (jNativeClientCreateConnection == j10) {
                                                    C11730a.m63971d("DEBUG", "skip java crash:");
                                                    m64224a(th2);
                                                    if (jNativeClientCreateConnection != j10 && C11739b.f66572d) {
                                                        JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                                    }
                                                    if (!z10) {
                                                        try {
                                                            if (C11744g.m64413s() || z26) {
                                                                z24 = false;
                                                            } else {
                                                                try {
                                                                    m64235a(true, false);
                                                                    z24 = true;
                                                                } catch (Throwable th31) {
                                                                    th = th31;
                                                                    z23 = true;
                                                                    C11736g.m64018a(th);
                                                                }
                                                            }
                                                        } catch (Throwable th32) {
                                                            th = th32;
                                                            z23 = false;
                                                        }
                                                    } else {
                                                        z24 = false;
                                                    }
                                                    z23 = z24;
                                                    if (!z23 && !z26) {
                                                        m64249b(false);
                                                    }
                                                    try {
                                                        C11743f.m64346c(false);
                                                    } catch (Throwable th33) {
                                                        C11736g.m64018a(th33);
                                                    }
                                                    try {
                                                        zM64403i6 = C11744g.m64403i();
                                                        if (!C11733d.m63996e()) {
                                                            zM64403i6 = true;
                                                        }
                                                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i6);
                                                        if (zM64403i6 && (uncaughtExceptionHandler7 = f66623T) != null) {
                                                            uncaughtExceptionHandler7.uncaughtException(thread, th2);
                                                        }
                                                        if (C11739b.m64096B() && !z26) {
                                                            C11739b.m64137b(C11736g.m64009a());
                                                        }
                                                    } catch (Throwable th34) {
                                                        C11736g.m64018a(th34);
                                                    }
                                                    f66625V = true;
                                                    if (Process.myPid() > 0 || !C11744g.m64404j()) {
                                                        return;
                                                    }
                                                } else {
                                                    if (!zM64415u) {
                                                        boolean z216 = th2 instanceof OutOfMemoryError;
                                                        m64213a(th2, str, j11, z216);
                                                        C11730a.m63971d("DEBUG", "generate java report finished");
                                                        if (!C11739b.m64106L()) {
                                                            String name10 = new File(str).getName();
                                                            String strM64379Z10 = C11744g.m64379Z();
                                                            file = new File(strM64379Z10);
                                                            if (!file.exists()) {
                                                                file.mkdirs();
                                                            }
                                                            String str11 = String.format(Locale.US, "%s%s.hprof", strM64379Z10, name10);
                                                            C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str11));
                                                            long jCurrentTimeMillis10 = System.currentTimeMillis();
                                                            Debug.dumpHprofData(str11);
                                                            C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis10) + " ms");
                                                        }
                                                        if (j11 != j10) {
                                                            JNIBridge.nativeClientCloseConnection(j11);
                                                        }
                                                        if (!z10) {
                                                            z20 = false;
                                                        } else if (C11744g.m64413s()) {
                                                            z20 = false;
                                                        } else {
                                                            z20 = false;
                                                        }
                                                        z19 = z20;
                                                        if (!z19) {
                                                            m64249b(false);
                                                        }
                                                        C11743f.m64346c(false);
                                                        zM64403i4 = C11744g.m64403i();
                                                        if (!C11733d.m63996e()) {
                                                            zM64403i4 = true;
                                                        }
                                                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                                                        if (zM64403i4) {
                                                            uncaughtExceptionHandler5.uncaughtException(thread, th2);
                                                        }
                                                        if (C11739b.m64096B()) {
                                                            C11739b.m64137b(C11736g.m64009a());
                                                        }
                                                        f66625V = true;
                                                        if (Process.myPid() > 0) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    if (jNativeClientCreateConnection != j10 && C11739b.f66572d) {
                                                        JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                                    }
                                                    if (!z10) {
                                                        try {
                                                            if (C11744g.m64413s() || z26) {
                                                                z22 = false;
                                                            } else {
                                                                try {
                                                                    m64235a(true, false);
                                                                    z22 = true;
                                                                } catch (Throwable th35) {
                                                                    th = th35;
                                                                    z21 = true;
                                                                    C11736g.m64018a(th);
                                                                }
                                                            }
                                                        } catch (Throwable th36) {
                                                            th = th36;
                                                            z21 = false;
                                                        }
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    z21 = z22;
                                                    if (!z21 && !z26) {
                                                        m64249b(false);
                                                    }
                                                    try {
                                                        C11743f.m64346c(false);
                                                    } catch (Throwable th37) {
                                                        C11736g.m64018a(th37);
                                                    }
                                                    try {
                                                        zM64403i5 = C11744g.m64403i();
                                                        if (!C11733d.m63996e()) {
                                                            zM64403i5 = true;
                                                        }
                                                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i5);
                                                        if (zM64403i5 && (uncaughtExceptionHandler6 = f66623T) != null) {
                                                            uncaughtExceptionHandler6.uncaughtException(thread, th2);
                                                        }
                                                        if (C11739b.m64096B() && !z26) {
                                                            C11739b.m64137b(C11736g.m64009a());
                                                        }
                                                    } catch (Throwable th38) {
                                                        C11736g.m64018a(th38);
                                                    }
                                                    f66625V = true;
                                                    if (Process.myPid() > 0 || !C11744g.m64404j()) {
                                                        return;
                                                    }
                                                }
                                            }
                                        } else {
                                            j10 = 0;
                                        }
                                        if (!z26) {
                                            C11744g.m64383a();
                                            if (C11739b.m64096B()) {
                                                C11743f.m64329a(3);
                                            } else {
                                                C11743f.m64329a(4);
                                            }
                                            new File(C11739b.m64134b()).createNewFile();
                                            if (zM64415u) {
                                                C11730a.m63971d("DEBUG", "omit java crash");
                                                if (!z10) {
                                                    z18 = false;
                                                } else if (C11744g.m64413s()) {
                                                    z18 = false;
                                                } else {
                                                    z18 = false;
                                                }
                                                z17 = z18;
                                                if (!z17) {
                                                    m64249b(false);
                                                }
                                                C11743f.m64346c(false);
                                                zM64403i3 = C11744g.m64403i();
                                                if (!C11733d.m63996e()) {
                                                    zM64403i3 = true;
                                                }
                                                C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i3);
                                                if (zM64403i3) {
                                                    uncaughtExceptionHandler4.uncaughtException(thread, th2);
                                                }
                                                if (C11739b.m64096B()) {
                                                    C11739b.m64137b(C11736g.m64009a());
                                                }
                                                f66625V = true;
                                                if (Process.myPid() > 0) {
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            }
                                            if (!m64263d("java")) {
                                                C11730a.m63971d("DEBUG", "java log sample miss");
                                                if (!z10) {
                                                    z16 = false;
                                                } else if (C11744g.m64413s()) {
                                                    z16 = false;
                                                } else {
                                                    z16 = false;
                                                }
                                                z15 = z16;
                                                if (!z15) {
                                                    m64249b(false);
                                                }
                                                C11743f.m64346c(false);
                                                zM64403i2 = C11744g.m64403i();
                                                if (!C11733d.m63996e()) {
                                                    zM64403i2 = true;
                                                }
                                                C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i2);
                                                if (zM64403i2) {
                                                    uncaughtExceptionHandler3.uncaughtException(thread, th2);
                                                }
                                                if (C11739b.m64096B()) {
                                                    C11739b.m64137b(C11736g.m64009a());
                                                }
                                                f66625V = true;
                                                if (Process.myPid() > 0) {
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            }
                                            j11 = j10;
                                            boolean z217 = th2 instanceof OutOfMemoryError;
                                            m64213a(th2, str, j11, z217);
                                            C11730a.m63971d("DEBUG", "generate java report finished");
                                            if (!C11739b.m64106L()) {
                                                String name11 = new File(str).getName();
                                                String strM64379Z11 = C11744g.m64379Z();
                                                file = new File(strM64379Z11);
                                                if (!file.exists()) {
                                                    file.mkdirs();
                                                }
                                                String str12 = String.format(Locale.US, "%s%s.hprof", strM64379Z11, name11);
                                                C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str12));
                                                long jCurrentTimeMillis11 = System.currentTimeMillis();
                                                Debug.dumpHprofData(str12);
                                                C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis11) + " ms");
                                            }
                                            if (j11 != j10) {
                                                JNIBridge.nativeClientCloseConnection(j11);
                                            }
                                            if (!z10) {
                                                z20 = false;
                                            } else if (C11744g.m64413s()) {
                                                z20 = false;
                                            } else {
                                                z20 = false;
                                            }
                                            z19 = z20;
                                            if (!z19) {
                                                m64249b(false);
                                            }
                                            C11743f.m64346c(false);
                                            zM64403i4 = C11744g.m64403i();
                                            if (!C11733d.m63996e()) {
                                                zM64403i4 = true;
                                            }
                                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                                            if (zM64403i4) {
                                                uncaughtExceptionHandler5.uncaughtException(thread, th2);
                                            }
                                            if (C11739b.m64096B()) {
                                                C11739b.m64137b(C11736g.m64009a());
                                            }
                                            f66625V = true;
                                            if (Process.myPid() > 0) {
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        if (zM64415u) {
                                            str = "omit";
                                            C11730a.m63971d("DEBUG", "omit java crash");
                                        }
                                        if (C11739b.f66572d) {
                                            jNativeClientCreateConnection = JNIBridge.nativeClientCreateConnection(str, "java", null, 0);
                                        } else {
                                            jNativeClientCreateConnection = j10;
                                        }
                                        j11 = jNativeClientCreateConnection;
                                        if (jNativeClientCreateConnection == j10) {
                                            C11730a.m63971d("DEBUG", "skip java crash:");
                                            m64224a(th2);
                                            if (jNativeClientCreateConnection != j10) {
                                                JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                            }
                                            if (!z10) {
                                                z24 = false;
                                            } else if (C11744g.m64413s()) {
                                                z24 = false;
                                            } else {
                                                z24 = false;
                                            }
                                            z23 = z24;
                                            if (!z23) {
                                                m64249b(false);
                                            }
                                            C11743f.m64346c(false);
                                            zM64403i6 = C11744g.m64403i();
                                            if (!C11733d.m63996e()) {
                                                zM64403i6 = true;
                                            }
                                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i6);
                                            if (zM64403i6) {
                                                uncaughtExceptionHandler7.uncaughtException(thread, th2);
                                            }
                                            if (C11739b.m64096B()) {
                                                C11739b.m64137b(C11736g.m64009a());
                                            }
                                            f66625V = true;
                                            if (Process.myPid() > 0) {
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        if (!zM64415u) {
                                            if (jNativeClientCreateConnection != j10) {
                                                JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                            }
                                            if (!z10) {
                                                z22 = false;
                                            } else if (C11744g.m64413s()) {
                                                z22 = false;
                                            } else {
                                                z22 = false;
                                            }
                                            z21 = z22;
                                            if (!z21) {
                                                m64249b(false);
                                            }
                                            C11743f.m64346c(false);
                                            zM64403i5 = C11744g.m64403i();
                                            if (!C11733d.m63996e()) {
                                                zM64403i5 = true;
                                            }
                                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i5);
                                            if (zM64403i5) {
                                                uncaughtExceptionHandler6.uncaughtException(thread, th2);
                                            }
                                            if (C11739b.m64096B()) {
                                                C11739b.m64137b(C11736g.m64009a());
                                            }
                                            f66625V = true;
                                            if (Process.myPid() > 0) {
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        boolean z218 = th2 instanceof OutOfMemoryError;
                                        m64213a(th2, str, j11, z218);
                                        C11730a.m63971d("DEBUG", "generate java report finished");
                                        if (!C11739b.m64106L()) {
                                            String name12 = new File(str).getName();
                                            String strM64379Z12 = C11744g.m64379Z();
                                            file = new File(strM64379Z12);
                                            if (!file.exists()) {
                                                file.mkdirs();
                                            }
                                            String str13 = String.format(Locale.US, "%s%s.hprof", strM64379Z12, name12);
                                            C11730a.m63971d("DEBUG", "begin dump hprof: ".concat(str13));
                                            long jCurrentTimeMillis12 = System.currentTimeMillis();
                                            Debug.dumpHprofData(str13);
                                            C11730a.m63971d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis12) + " ms");
                                        }
                                        if (j11 != j10) {
                                            JNIBridge.nativeClientCloseConnection(j11);
                                        }
                                        if (!z10) {
                                            z20 = false;
                                        } else if (C11744g.m64413s()) {
                                            z20 = false;
                                        } else {
                                            z20 = false;
                                        }
                                        z19 = z20;
                                        if (!z19) {
                                            m64249b(false);
                                        }
                                        C11743f.m64346c(false);
                                        zM64403i4 = C11744g.m64403i();
                                        if (!C11733d.m63996e()) {
                                            zM64403i4 = true;
                                        }
                                        C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i4);
                                        if (zM64403i4) {
                                            uncaughtExceptionHandler5.uncaughtException(thread, th2);
                                        }
                                        if (C11739b.m64096B()) {
                                            C11739b.m64137b(C11736g.m64009a());
                                        }
                                        f66625V = true;
                                        if (Process.myPid() > 0) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable th39) {
                                        th = th39;
                                        j11 = j10;
                                        C11730a.m63971d("DEBUG", "exception occurs while java log: " + th);
                                        m64224a(th);
                                        if (!z11) {
                                            C11730a.m63971d("DEBUG", "original exception is: " + th2);
                                            m64224a(th2);
                                        }
                                    }
                                } catch (Throwable th40) {
                                    th = th40;
                                    C11730a.m63971d("DEBUG", "exception occurs while java log: " + th);
                                    m64224a(th);
                                    if (!z11) {
                                        C11730a.m63971d("DEBUG", "original exception is: " + th2);
                                        m64224a(th2);
                                    }
                                }
                                strM64401g = m64287k(m64198S());
                                str = C11744g.m64378Y() + strM64401g;
                                z11 = false;
                            } catch (Throwable th41) {
                                th = th41;
                                j10 = 0;
                            }
                        } catch (Throwable th42) {
                            th = th42;
                            j10 = 0;
                            zM64415u = false;
                        }
                        j11 = "java";
                    } else {
                        C11730a.m63970c("DEBUG", C11733d.m63993b());
                        if (z10) {
                            try {
                                if (!C11744g.m64413s() || z26) {
                                    z25 = false;
                                } else {
                                    try {
                                        m64235a(true, false);
                                        z25 = true;
                                    } catch (Throwable th43) {
                                        th = th43;
                                        z25 = true;
                                        C11736g.m64018a(th);
                                    }
                                }
                            } catch (Throwable th44) {
                                th = th44;
                                z25 = false;
                            }
                        } else {
                            z25 = false;
                        }
                        if (!z25 && !z26) {
                            m64249b(false);
                        }
                        try {
                            C11743f.m64346c(false);
                        } catch (Throwable th45) {
                            C11736g.m64018a(th45);
                        }
                        try {
                            boolean zM64403i8 = C11744g.m64403i();
                            if (!C11733d.m63996e()) {
                                zM64403i8 = true;
                            }
                            C11730a.m63966a("crashsdk", "Call java default handler: " + zM64403i8);
                            if (zM64403i8 && (uncaughtExceptionHandler8 = f66623T) != null) {
                                uncaughtExceptionHandler8.uncaughtException(thread, th2);
                            }
                            if (C11739b.m64096B() && !z26) {
                                C11739b.m64137b(C11736g.m64009a());
                            }
                        } catch (Throwable th46) {
                            C11736g.m64018a(th46);
                        }
                        f66625V = true;
                        if (Process.myPid() <= 0 || !C11744g.m64404j()) {
                        }
                    }
                }
            } catch (Throwable th47) {
                th = th47;
                z11 = false;
                j11 = 0;
                j10 = 0;
                C11730a.m63971d("DEBUG", "exception occurs while java log: " + th);
                m64224a(th);
                if (!z11) {
                    C11730a.m63971d("DEBUG", "original exception is: " + th2);
                    m64224a(th2);
                }
            }
        } catch (Throwable th48) {
            th = th48;
            j10 = 0;
            z11 = false;
            j11 = j10;
            C11730a.m63971d("DEBUG", "exception occurs while java log: " + th);
            m64224a(th);
            if (!z11) {
                C11730a.m63971d("DEBUG", "original exception is: " + th2);
                m64224a(th2);
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        m64311a(thread, th2, false);
    }

    /* JADX INFO: renamed from: com.uc.crashsdk.e$b */
    public static class b implements Comparator<File> {
        private b() {
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(File file, File file2) {
            File file3 = file;
            File file4 = file2;
            if (file3.lastModified() > file4.lastModified()) {
                return 1;
            }
            return file3.lastModified() < file4.lastModified() ? -1 : 0;
        }

        public /* synthetic */ b(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.uc.crashsdk.e$c */
    public static class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!"android.intent.action.BATTERY_CHANGED".equals(action)) {
                if ("android.intent.action.BATTERY_LOW".equals(action) || "android.intent.action.BATTERY_OKAY".equals(action)) {
                    boolean unused = C11742e.f66614K = "android.intent.action.BATTERY_LOW".equals(action);
                    C11742e.m64190K();
                    return;
                } else {
                    if ("android.intent.action.ANR".equals(action)) {
                        try {
                            C11742e.m64262d(context);
                            return;
                        } catch (Throwable th2) {
                            C11736g.m64018a(th2);
                            return;
                        }
                    }
                    return;
                }
            }
            int unused2 = C11742e.f66606C = intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, -1);
            int unused3 = C11742e.f66607D = intent.getIntExtra("scale", -1);
            int unused4 = C11742e.f66608E = intent.getIntExtra("voltage", -1);
            int unused5 = C11742e.f66609F = intent.getIntExtra("health", -1);
            int unused6 = C11742e.f66610G = intent.getIntExtra("plugged", -1);
            int unused7 = C11742e.f66611H = intent.getIntExtra("status", -1);
            int unused8 = C11742e.f66612I = intent.getIntExtra("temperature", -1);
            String unused9 = C11742e.f66613J = intent.getStringExtra("technology");
            if (C11742e.m64189J() >= 2) {
                C11742e.m64190K();
                C11742e.m64191L();
            }
        }

        public /* synthetic */ c(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m64283i() {
        return f66640d;
    }

    /* JADX INFO: renamed from: s */
    private static String m64302s(String str) {
        return String.format("$^%s^$", str);
    }

    /* JADX INFO: renamed from: com.uc.crashsdk.e$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        long f66668a;

        /* JADX INFO: renamed from: b */
        long f66669b;

        /* JADX INFO: renamed from: c */
        int f66670c;

        /* JADX INFO: renamed from: d */
        int f66671d;

        /* JADX INFO: renamed from: e */
        boolean f66672e;

        /* JADX INFO: renamed from: f */
        boolean f66673f;

        /* JADX INFO: renamed from: g */
        boolean f66674g;

        private d() {
            this.f66668a = 0L;
            this.f66669b = 0L;
            this.f66670c = 0;
            this.f66671d = 0;
            this.f66672e = false;
            this.f66673f = false;
            this.f66674g = false;
        }

        public /* synthetic */ d(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m64289l() {
        synchronized (f66660y) {
            f66659x = null;
        }
    }

    /* JADX INFO: renamed from: k */
    private static String m64287k(String str) {
        return String.format(Locale.US, "%s%s_%s_%s.log", m64259d(), m64292n(), m64196Q(), str);
    }

    /* JADX INFO: renamed from: m */
    public static void m64291m() {
        if (f66637ag) {
            return;
        }
        C11735f.m64005a(1, new RunnableC11734e(411), 1000L);
    }

    /* JADX INFO: renamed from: h */
    public static String m64280h() {
        String str = f66648m;
        if (str != null) {
            return str;
        }
        String strM64209a = m64209a(Process.myPid());
        f66648m = strM64209a;
        return strM64209a;
    }

    /* JADX INFO: renamed from: com.uc.crashsdk.e$a */
    public static class a extends OutputStream {

        /* JADX INFO: renamed from: a */
        private final long f66663a;

        /* JADX INFO: renamed from: b */
        private final OutputStream f66664b;

        /* JADX INFO: renamed from: c */
        private int f66665c = 0;

        /* JADX INFO: renamed from: d */
        private int f66666d = 0;

        /* JADX INFO: renamed from: e */
        private boolean f66667e = false;

        public a(long j10, OutputStream outputStream) {
            this.f66663a = j10;
            this.f66664b = outputStream;
        }

        /* JADX INFO: renamed from: b */
        private void m64313b(String str) {
            if (C11739b.f66572d) {
                JNIBridge.nativeClientWriteData(this.f66663a, str);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m64314a() {
            try {
                if (this.f66666d - this.f66665c > 0) {
                    m64315a("\n");
                    m64315a("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                }
                m64315a(String.format(Locale.US, "Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\n", Integer.valueOf(this.f66666d), Integer.valueOf(this.f66665c), Integer.valueOf(C11744g.m64355B()), Integer.valueOf(this.f66666d - this.f66665c)));
            } catch (Throwable th2) {
                C11736g.m64018a(th2);
            }
        }

        @Override // java.io.OutputStream
        public final void write(int i10) throws IOException {
            if (C11742e.f66643h && C11742e.m64194O()) {
                C11730a.m63971d("DEBUG", String.format(Locale.US, "%c", Integer.valueOf(i10)));
            }
            if (this.f66663a != 0) {
                m64313b(String.format(Locale.US, "%c", Integer.valueOf(i10)));
            } else {
                this.f66664b.write(i10);
            }
            this.f66665c++;
            this.f66666d++;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0019  */
        /* JADX INFO: renamed from: a */
        private int m64312a(byte[] bArr, int i10, int i11) throws IOException {
            int i12;
            this.f66666d += i11;
            if (this.f66667e) {
                return 0;
            }
            int iM64355B = C11744g.m64355B();
            if (iM64355B > 0) {
                int i13 = this.f66665c;
                if (i13 + i11 > iM64355B) {
                    i12 = iM64355B - i13;
                } else {
                    i12 = i11;
                }
            } else {
                i12 = i11;
            }
            this.f66665c += i12;
            if (this.f66663a != 0) {
                m64313b(new String(bArr, i10, i12));
            } else {
                this.f66664b.write(bArr, i10, i12);
            }
            if (i12 < i11) {
                this.f66667e = true;
            }
            return i12;
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i10, int i11) throws IOException {
            if (C11742e.f66643h && C11742e.m64194O()) {
                byte[] bArr2 = new byte[i11];
                System.arraycopy(bArr, i10, bArr2, 0, i11);
                if (i11 != 1 || bArr2[0] != 10) {
                    try {
                        C11730a.m63971d("DEBUG", new String(bArr2));
                    } catch (Throwable unused) {
                    }
                }
            }
            m64312a(bArr, i10, i11);
        }

        /* JADX INFO: renamed from: a */
        public final void m64315a(String str) throws IOException {
            if (C11742e.f66643h && C11742e.m64194O()) {
                C11730a.m63971d("DEBUG", str);
            }
            if (this.f66663a != 0) {
                m64313b(str);
            } else {
                this.f66664b.write(str.getBytes("UTF-8"));
            }
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            if (C11742e.f66643h && C11742e.m64194O() && (bArr.length != 1 || bArr[0] != 10)) {
                try {
                    C11730a.m63971d("DEBUG", new String(bArr));
                } catch (Throwable unused) {
                }
            }
            m64312a(bArr, 0, bArr.length);
        }
    }

    /* JADX INFO: renamed from: q */
    public static String m64298q() {
        return f66605B;
    }

    /* JADX INFO: renamed from: j */
    public static void m64285j() {
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitNetwork().build());
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m64300r() {
        f66618O = false;
        if (!C11739b.m64096B()) {
            C11735f.m64005a(3, new RunnableC11734e(416), 11000L);
        }
        if (m64201V()) {
            return;
        }
        f66617N = 0;
        m64203X();
    }

    /* JADX INFO: renamed from: n */
    public static String m64292n() {
        return m64214a(new Date());
    }

    /* JADX INFO: renamed from: d */
    public static String m64259d() {
        String str = f66644i;
        if (str != null) {
            return str;
        }
        String strM64284j = m64284j(null);
        f66644i = strM64284j;
        return strM64284j;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m64263d(String str) {
        if (f66637ag) {
            return true;
        }
        try {
            return m64297p(str);
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static boolean m64262d(Context context) {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (processesInErrorState = activityManager.getProcessesInErrorState()) == null) {
            return false;
        }
        int iMyPid = Process.myPid();
        for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
            if (processErrorStateInfo.pid == iMyPid) {
                f66618O = true;
                if (m64194O()) {
                    C11730a.m63971d("crashsdk", "ANR occurred in process: " + processErrorStateInfo.processName);
                }
                if (C11739b.f66572d) {
                    JNIBridge.set(130, processErrorStateInfo.longMsg);
                }
                return true;
            }
        }
        if (C11739b.f66572d) {
            m64202W();
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static void m64261d(boolean z10) {
        C11743f.m64348d(false);
        if (z10) {
            C11743f.m64337a(C11739b.m64139c(), false);
            C11737h.m64079i();
        } else {
            C11743f.m64324a();
            C11737h.m64079i();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m64253c() {
        f66644i = null;
    }

    /* JADX INFO: renamed from: c */
    public static void m64255c(String str) {
        synchronized (f66661z) {
            C11731b.m63974a(C11739b.m64153l(), str + "\n");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m64256c(boolean z10) {
        if (f66621R) {
            if (z10 && C11744g.m64367N()) {
                return;
            }
        } else if (!z10 || !C11744g.m64367N()) {
            return;
        }
        RunnableC11734e runnableC11734e = f66622S;
        if (C11735f.m64007b(runnableC11734e)) {
            C11735f.m64003a(runnableC11734e);
        }
        C11735f.m64005a(0, runnableC11734e, 3000L);
    }

    /* JADX INFO: renamed from: f */
    public static String m64271f() {
        if (C11736g.m64023a(f66646k)) {
            m64199T();
        }
        return f66646k;
    }

    /* JADX INFO: renamed from: f */
    public static int m64270f(boolean z10) {
        int iM64338b;
        if (z10) {
            iM64338b = C11743f.m64335a(C11739b.m64139c()) ? 1 : 0;
        } else {
            iM64338b = C11743f.m64338b();
        }
        int iM64339b = C11743f.m64339b(z10);
        return iM64339b > iM64338b ? iM64339b : iM64338b;
    }

    /* JADX INFO: renamed from: o */
    public static void m64294o() {
        f66638b = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: f */
    public static StringBuilder m64272f(String str) {
        return m64215a(Thread.currentThread().getStackTrace(), str);
    }

    /* JADX INFO: renamed from: p */
    public static void m64296p() {
        String strM64010a;
        Throwable th2;
        if (C11736g.m64023a(f66605B)) {
            String string = null;
            try {
                File file = new File(C11744g.m64377X() + "unique");
                if (file.exists()) {
                    strM64010a = C11736g.m64010a(file, 48, false);
                    try {
                        if (strM64010a != null) {
                            try {
                                if (strM64010a.length() == 36) {
                                    string = strM64010a.replaceAll("[^0-9a-zA-Z-]", "-");
                                }
                            } catch (Exception e10) {
                                C11736g.m64018a(e10);
                                string = strM64010a;
                            }
                        } else {
                            string = strM64010a;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        C11736g.m64018a(th2);
                        string = strM64010a;
                    }
                }
                if (C11736g.m64023a(string)) {
                    C11739b.m64101G();
                    string = UUID.randomUUID().toString();
                    if (!C11736g.m64023a(string)) {
                        C11736g.m64022a(file, string.getBytes());
                    }
                }
            } catch (Throwable th4) {
                strM64010a = string;
                th2 = th4;
            }
            f66605B = string;
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m64267e(OutputStream outputStream) {
        BufferedReader bufferedReader;
        int iIndexOf;
        if (C11739b.f66572d) {
            try {
                outputStream.write("solib build id:\n".getBytes("UTF-8"));
            } catch (Throwable th2) {
                m64225a(th2, outputStream);
            }
            FileReader fileReader = null;
            try {
                ArrayList arrayList = new ArrayList();
                FileReader fileReader2 = new FileReader(new File("/proc/self/maps"));
                try {
                    bufferedReader = new BufferedReader(fileReader2, 512);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.endsWith(".so") && (iIndexOf = line.indexOf(47)) != -1) {
                                String strSubstring = line.substring(iIndexOf);
                                if (strSubstring.contains("/data/") || strSubstring.contains(C11729a.f66452a)) {
                                    if (!arrayList.contains(strSubstring)) {
                                        arrayList.add(strSubstring);
                                        if (f66637ag) {
                                            try {
                                                outputStream.write((String.format("$^%s`%s^$", "SOBUILDID", strSubstring) + "\n").getBytes("UTF-8"));
                                            } catch (Throwable th3) {
                                                m64225a(th3, outputStream);
                                            }
                                        } else {
                                            outputStream.write(String.format(Locale.US, "%s: %s\n", strSubstring, JNIBridge.nativeGet(3, 0L, strSubstring)).getBytes("UTF-8"));
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fileReader = fileReader2;
                            try {
                                m64225a(th, outputStream);
                                C11736g.m64016a(fileReader);
                            } catch (Throwable th5) {
                                C11736g.m64016a(fileReader);
                                C11736g.m64016a(bufferedReader);
                                throw th5;
                            }
                        }
                    }
                    C11736g.m64016a(fileReader2);
                } catch (Throwable th6) {
                    th = th6;
                    bufferedReader = null;
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedReader = null;
            }
            C11736g.m64016a(bufferedReader);
            m64220a(outputStream);
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m64268e(String str) {
        try {
            if (!C11736g.m64028b(str) || !str.startsWith("lib") || !str.endsWith(".so")) {
                return false;
            }
            System.loadLibrary(str.substring(3, str.length() - 3));
            return true;
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m64265e(boolean z10) {
        return C11743f.m64326a(z10);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m64250b(int i10, Object[] objArr) {
        if (i10 == 451) {
            if (f66630a || objArr != null) {
                return m64232a((String) objArr[0], (d) objArr[1]);
            }
            C3531m.m15300a();
            return false;
        }
        if (i10 != 452) {
            if (f66630a) {
                return false;
            }
            C3531m.m15300a();
            return false;
        }
        if (!f66630a && objArr == null) {
            C3531m.m15300a();
            return false;
        }
        String str = (String) objArr[0];
        d dVar = (d) objArr[1];
        return C11736g.m64022a(new File(str), String.format(Locale.US, "%d %d %d %d", Long.valueOf(dVar.f66668a), Long.valueOf(dVar.f66669b), Integer.valueOf(dVar.f66670c), Integer.valueOf(dVar.f66671d)).getBytes());
    }

    /* JADX INFO: renamed from: b */
    public static long m64239b() {
        if (f66642g == -1) {
            f66642g = m64279h(C11739b.m64135b("local"));
        }
        return f66642g;
    }

    /* JADX INFO: renamed from: b */
    private static void m64244b(OutputStream outputStream) {
        BufferedReader bufferedReaderM64208a = null;
        try {
            try {
                outputStream.write("logcat:\n".getBytes("UTF-8"));
                if (C11744g.m64409o() <= 0) {
                    try {
                        outputStream.write("[DEBUG] custom java logcat lines count is 0!\n".getBytes("UTF-8"));
                    } catch (Throwable th2) {
                        m64225a(th2, outputStream);
                    }
                    m64220a(outputStream);
                    C11736g.m64016a((Closeable) null);
                    return;
                }
                int iM64409o = C11744g.m64409o();
                bufferedReaderM64208a = m64208a(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"logcat", "-d", "-b", C11869f.f67438ax, "-b", "main", "-v", "threadtime", "-t", String.valueOf(iM64409o)}).getInputStream()));
                if (bufferedReaderM64208a == null) {
                    try {
                        outputStream.write("[DEBUG] alloc buffer failed!\n".getBytes("UTF-8"));
                    } catch (Throwable th3) {
                        m64225a(th3, outputStream);
                    }
                    m64220a(outputStream);
                    C11736g.m64016a(bufferedReaderM64208a);
                    return;
                }
                int i10 = 0;
                f66643h = false;
                int i11 = 0;
                while (true) {
                    String line = bufferedReaderM64208a.readLine();
                    if (line != null) {
                        i10++;
                        if (i11 < iM64409o && !line.contains(" I auditd ") && !line.contains(" I liblog ")) {
                            outputStream.write(line.getBytes("UTF-8"));
                            outputStream.write("\n".getBytes("UTF-8"));
                            i11++;
                        }
                    } else {
                        try {
                            break;
                        } catch (Throwable th4) {
                            m64225a(th4, outputStream);
                        }
                    }
                }
                outputStream.write(String.format(Locale.US, "[DEBUG] Read %d lines, wrote %d lines.\n", Integer.valueOf(i10), Integer.valueOf(i11)).getBytes("UTF-8"));
                f66643h = true;
                C11736g.m64016a(bufferedReaderM64208a);
                m64220a(outputStream);
                return;
            } catch (Throwable th5) {
                f66643h = true;
                m64225a(th5, outputStream);
            }
            f66643h = true;
            m64225a(th5, outputStream);
            C11736g.m64016a(bufferedReaderM64208a);
            m64220a(outputStream);
            return;
        } catch (Throwable th6) {
            C11736g.m64016a((Closeable) null);
            throw th6;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m64243b(a aVar) {
        f66643h = false;
        try {
            aVar.write((m64302s("LOG_END") + "\n").getBytes("UTF-8"));
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
        f66643h = true;
    }

    /* JADX INFO: renamed from: b */
    public static int m64238b(OutputStream outputStream, String str, int i10) {
        int i11;
        DataInputStream dataInputStream = null;
        int i12 = 0;
        try {
            File file = new File(str);
            if (file.exists()) {
                byte[] bArrM64197R = m64197R();
                if (bArrM64197R == null) {
                    outputStream.write("(alloc buffer failed!)\n".getBytes("UTF-8"));
                    C11736g.m64016a((Closeable) null);
                    return 0;
                }
                DataInputStream dataInputStream2 = new DataInputStream(new FileInputStream(file));
                int i13 = 0;
                int i14 = 0;
                boolean z10 = false;
                while (true) {
                    try {
                        int i15 = dataInputStream2.read(bArrM64197R);
                        if (i15 == -1) {
                            break;
                        }
                        i13 += i15;
                        int i16 = i10 - i14;
                        if (i15 <= i16 + 32) {
                            i16 = i15;
                        }
                        if (i16 > 0 && !z10) {
                            outputStream.write(bArrM64197R, 0, i16);
                            i14 += i16;
                        }
                        if (!z10) {
                            z10 = i16 < i15 || i14 >= i10;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i12 = i14;
                        dataInputStream = dataInputStream2;
                        try {
                            m64225a(th, outputStream);
                        } catch (Throwable th3) {
                            C11736g.m64016a(dataInputStream);
                            throw th3;
                        }
                    }
                }
                i11 = i13;
                i12 = i14;
                dataInputStream = dataInputStream2;
            } else {
                outputStream.write(("file: '" + str + "' not exists!\n").getBytes("UTF-8"));
                i11 = 0;
            }
            if (i12 > 0) {
                outputStream.write("\n".getBytes("UTF-8"));
            }
            if (i12 < i11) {
                outputStream.write(String.format(Locale.US, "(truncated %d bytes)\n", Integer.valueOf(i11 - i12)).getBytes("UTF-8"));
            }
        } catch (Throwable th4) {
            th = th4;
        }
        C11736g.m64016a(dataInputStream);
        m64220a(outputStream);
        return i12;
    }

    /* JADX INFO: renamed from: b */
    public static void m64249b(boolean z10) {
        try {
            boolean zM64414t = C11744g.m64413s() && C11739b.m64100F() && !f66640d;
            if (!zM64414t) {
                zM64414t = C11744g.m64414t();
            }
            if (zM64414t) {
                if (z10) {
                    String strM64286k = m64286k();
                    if (C11736g.m64023a(strM64286k)) {
                        return;
                    }
                    m64285j();
                    m64223a(strM64286k, false, false);
                    return;
                }
                m64235a(true, false);
            }
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m64251b(File file) {
        int iIndexOf;
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(95);
        if (iLastIndexOf <= 0 || (iIndexOf = name.indexOf(46, iLastIndexOf)) <= 0) {
            return false;
        }
        String strSubstring = name.substring(iLastIndexOf + 1, iIndexOf);
        return "java".equals(strSubstring) || "ucebujava".equals(strSubstring) || "jni".equals(strSubstring) || "ucebujni".equals(strSubstring) || LogType.UNEXP_TYPE.equals(strSubstring) || "anr".equals(strSubstring);
    }

    /* JADX INFO: renamed from: b */
    private static String m64240b(String str, boolean z10, boolean z11) {
        if (z10) {
            try {
                str = m64290m(str);
            } catch (Throwable th2) {
                C11736g.m64018a(th2);
            }
        }
        if (!z11) {
            return str;
        }
        try {
            return m64211a(str);
        } catch (Throwable th3) {
            C11736g.m64018a(th3);
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64248b(String str, String str2, boolean z10) {
        C11737h.m64060a(str, str2, false, z10);
    }

    /* JADX INFO: renamed from: b */
    public static void m64246b(String str) {
        synchronized (f66660y) {
            f66659x = str;
            C11731b.m63974a(C11739b.m64150i(), str + "\n");
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m64247b(String str, String str2) {
        try {
            C11741d.m64174a(str, m64280h(), str2);
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64242b(Context context) {
        if (C11744g.m64367N()) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                intentFilter.addAction("android.intent.action.BATTERY_LOW");
                intentFilter.addAction("android.intent.action.BATTERY_OKAY");
                context.registerReceiver(f66620Q, intentFilter, null, C11735f.m64000a(1));
                f66621R = true;
            } catch (Throwable th2) {
                C11736g.m64018a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64241b(int i10) {
        C11735f.m64005a(0, new RunnableC11734e(410), i10 * 1000);
    }

    /* JADX INFO: renamed from: a */
    public static void m64216a(int i10, Object[] objArr) {
        int i11;
        switch (i10) {
            case ARPMessageType.MSG_SWITCH_APP_TYPE /* 401 */:
                JNIBridge.nativeCmd(10, C11739b.m64103I() == 5 ? 1L : 0L, null, null);
                C11729a.f66454c = true;
                C11729a.m63944a(false);
                f66615L = true;
                m64205Z();
                m64309y();
                return;
            case 402:
                Object obj = f66628Y;
                synchronized (obj) {
                    try {
                        if (f66627X == null) {
                            return;
                        }
                        f66626W = true;
                        if (C11739b.m64158q()) {
                            return;
                        }
                        if (!C11733d.m63996e()) {
                            C11730a.m63970c("DEBUG", C11733d.m63993b());
                            return;
                        }
                        if (!m64263d(LogType.UNEXP_TYPE)) {
                            C11730a.m63971d("DEBUG", "unexp sample miss");
                            return;
                        }
                        int iNativeGenerateUnexpLog = JNIBridge.nativeGenerateUnexpLog(C11744g.m64410p(), C11744g.m64411q());
                        if (iNativeGenerateUnexpLog != 0) {
                            C11743f.m64329a(11);
                            if ((iNativeGenerateUnexpLog & 4352) != 0) {
                                f66629Z = 105;
                                i11 = 30;
                            } else if ((iNativeGenerateUnexpLog & LogType.UNEXP_EXIT) != 0) {
                                f66629Z = 104;
                                i11 = 31;
                            } else {
                                if ((iNativeGenerateUnexpLog & LogType.UNEXP_RESTART) != 0) {
                                    f66629Z = 106;
                                    i11 = 32;
                                } else if ((iNativeGenerateUnexpLog & 1280) != 0) {
                                    f66629Z = 103;
                                    C11743f.m64329a(10);
                                } else if ((iNativeGenerateUnexpLog & 2304) != 0) {
                                    f66629Z = 107;
                                    C11743f.m64329a(29);
                                } else {
                                    f66629Z = 102;
                                }
                                m64227a(true);
                            }
                            C11743f.m64329a(i11);
                            m64227a(true);
                        }
                        synchronized (obj) {
                            f66627X = null;
                            break;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 403:
                m64237ab();
                return;
            case 404:
            default:
                if (f66630a) {
                    return;
                }
                C3531m.m15300a();
                return;
            case 405:
                f66615L = false;
                StringBuilder sbM64204Y = m64204Y();
                String strM64148g = C11739b.m64148g();
                if (sbM64204Y != null) {
                    C11736g.m64021a(new File(strM64148g), sbM64204Y.toString());
                    return;
                }
                return;
            case 406:
                if (f66630a || objArr != null) {
                    m64223a((String) objArr[0], ((Boolean) objArr[1]).booleanValue(), ((Boolean) objArr[2]).booleanValue());
                    return;
                } else {
                    C3531m.m15300a();
                    return;
                }
            case 407:
                try {
                    C11729a.m63952d();
                    return;
                } catch (Throwable th3) {
                    C11736g.m64018a(th3);
                    return;
                }
            case 408:
                synchronized (f66632ab) {
                    try {
                        if (!f66633ac && C11744g.m64371R() && C11739b.m64167z()) {
                            C11739b.m64160s();
                            C11737h.m64076f();
                            C11743f.m64345c();
                            if (C11739b.m64100F()) {
                                m64182C();
                            }
                            if (C11744g.m64371R()) {
                                m64226a(Calendar.getInstance());
                            }
                            f66633ac = true;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
            case 409:
                m64261d(false);
                return;
            case 410:
                m64235a(false, true);
                return;
            case 411:
                if (C11739b.f66572d) {
                    JNIBridge.set(28, m64263d("jni"));
                    JNIBridge.set(29, m64263d("anr"));
                    return;
                }
                return;
            case 412:
                if (!f66621R && C11739b.m64096B() && C11744g.m64367N()) {
                    m64242b(C11736g.m64009a());
                    return;
                }
                if (f66621R) {
                    if (C11739b.m64096B() && C11744g.m64367N()) {
                        return;
                    }
                    try {
                        C11736g.m64009a().unregisterReceiver(f66620Q);
                        f66621R = false;
                        return;
                    } catch (Throwable th5) {
                        C11736g.m64018a(th5);
                        return;
                    }
                }
                return;
            case 413:
                JNIBridge.cmd(8);
                return;
            case 414:
                try {
                    if (m64262d(C11736g.m64009a())) {
                        return;
                    }
                    int i12 = f66617N + 1;
                    f66617N = i12;
                    if (i12 < 10) {
                        m64203X();
                        return;
                    } else {
                        if (C11739b.f66572d) {
                            JNIBridge.set(130, "(get failed)");
                            return;
                        }
                        return;
                    }
                } catch (Throwable th6) {
                    C11736g.m64018a(th6);
                    return;
                }
            case 415:
                if (!f66630a && objArr == null) {
                    C3531m.m15300a();
                    return;
                }
                long jLongValue = ((Long) objArr[0]).longValue();
                Calendar calendar = Calendar.getInstance();
                if (calendar.getTimeInMillis() >= jLongValue) {
                    C11737h.m64077g();
                    C11743f.m64329a(100);
                    m64261d(true);
                    C11743f.m64326a(true);
                    C11737h.m64062b();
                } else {
                    C11737h.m64078h();
                    C11737h.m64079i();
                    C11737h.m64071c();
                }
                m64226a(calendar);
                break;
                break;
            case 416:
                break;
        }
        m64202W();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m64227a(boolean z10) {
        File[] fileArrListFiles;
        try {
            if (C11739b.m64166y() && (fileArrListFiles = new File(C11744g.m64378Y()).listFiles()) != null) {
                int iM64407m = C11744g.m64407m();
                int iM64408n = C11744g.m64408n();
                if (fileArrListFiles.length < Math.min(iM64407m, iM64408n)) {
                    return;
                }
                Object[] objArr = 0;
                int i10 = 0;
                int i11 = 0;
                for (File file : fileArrListFiles) {
                    if (m64251b(file)) {
                        i10++;
                    } else {
                        i11++;
                    }
                }
                int i12 = (!z10 || i10 < iM64407m) ? 0 : (i10 - iM64407m) + 1;
                int i13 = (z10 || i11 < iM64408n) ? 0 : (i11 - iM64408n) + 1;
                if (i12 == 0 && i13 == 0) {
                    return;
                }
                Arrays.sort(fileArrListFiles, new b(objArr == true ? 1 : 0));
                int i14 = i12;
                int i15 = i13;
                for (File file2 : fileArrListFiles) {
                    boolean zM64251b = m64251b(file2);
                    if (zM64251b && i14 > 0) {
                        C11730a.m63966a("crashsdk", "Delete oldest crash log: " + file2.getPath());
                        file2.delete();
                        i14 += -1;
                    } else if (!zM64251b && i15 > 0) {
                        C11730a.m63966a("crashsdk", "Delete oldest custom log: " + file2.getPath());
                        file2.delete();
                        i15 += -1;
                    }
                    if (i14 == 0 && i15 == 0) {
                        break;
                    }
                }
                C11743f.m64330a(16, i12 + i13);
                if (i12 > 0) {
                    C11743f.m64330a(22, i12);
                }
                if (i13 > 0) {
                    C11743f.m64330a(23, i13);
                }
            }
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m64212a(String str, String str2) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"ps", "-ef"}).getInputStream()));
            boolean zM64028b = C11736g.m64028b(str);
            boolean zM64028b2 = C11736g.m64028b(str2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if ((zM64028b && line.contains(str)) || ((zM64028b2 && line.contains(str2)) || (line.indexOf(47) < 0 && line.indexOf(46) > 0))) {
                        byteArrayOutputStream.write(line.getBytes("UTF-8"));
                        byteArrayOutputStream.write("\n".getBytes("UTF-8"));
                    }
                } else {
                    return byteArrayOutputStream.toString("UTF-8");
                }
            }
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            return "exception exists.";
        }
    }

    /* JADX INFO: renamed from: a */
    private static BufferedReader m64208a(InputStreamReader inputStreamReader) {
        BufferedReader bufferedReader = null;
        int i10 = 8192;
        while (bufferedReader == null && i10 > 0) {
            try {
                bufferedReader = new BufferedReader(inputStreamReader, i10);
            } catch (Throwable unused) {
                i10 /= 2;
                if (i10 < 512) {
                    return bufferedReader;
                }
            }
        }
        return bufferedReader;
    }

    /* JADX INFO: renamed from: a */
    private static void m64220a(OutputStream outputStream) {
        try {
            outputStream.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
        } catch (Throwable th2) {
            m64225a(th2, outputStream);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m64210a(File file) {
        String canonicalPath;
        try {
            canonicalPath = file.getCanonicalPath();
        } catch (Throwable unused) {
            canonicalPath = null;
        }
        return C11736g.m64023a(canonicalPath) ? file.getPath() : canonicalPath;
    }

    /* JADX INFO: renamed from: a */
    private static long m64207a(StatFs statFs, String str, String str2) {
        Method declaredMethod = StatFs.class.getDeclaredMethod(str, null);
        declaredMethod.setAccessible(true);
        Object objInvoke = declaredMethod.invoke(statFs, null);
        if (objInvoke != null && (objInvoke instanceof Long)) {
            return ((Long) objInvoke).longValue();
        }
        try {
            Method declaredMethod2 = StatFs.class.getDeclaredMethod(str2, null);
            declaredMethod2.setAccessible(true);
            Object objInvoke2 = declaredMethod2.invoke(statFs, null);
            if (objInvoke2 == null || !(objInvoke2 instanceof Integer)) {
                return 0L;
            }
            return ((Integer) objInvoke2).intValue();
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m64218a(a aVar) {
        try {
            aVar.m64315a(String.format(Locale.US, "log end: %s\n", m64292n()));
        } catch (Throwable th2) {
            m64225a(th2, aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004b A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #1 {all -> 0x0042, blocks: (B:18:0x0031, B:21:0x0045, B:23:0x004b), top: B:30:0x0031 }] */
    /* JADX INFO: renamed from: a */
    public static int m64206a(OutputStream outputStream, String str, int i10) {
        int i11 = 0;
        if (str == null) {
            m64220a(outputStream);
            return 0;
        }
        try {
            String strM63972a = C11731b.m63972a(str);
            if (strM63972a == null) {
                strM63972a = "file: '" + str + "' not found or decode failed!";
            }
            int length = strM63972a.length();
            if (length <= i10 + 32) {
                i10 = length;
            }
            if (i10 > 0) {
                try {
                    outputStream.write(strM63972a.getBytes("UTF-8"), 0, i10);
                    outputStream.write("\n".getBytes("UTF-8"));
                    if (i10 < strM63972a.length()) {
                        outputStream.write(String.format(Locale.US, "(truncated %d bytes)\n", Integer.valueOf(strM63972a.length() - i10)).getBytes("UTF-8"));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i11 = i10;
                    m64225a(th, outputStream);
                    i10 = i11;
                }
            } else if (i10 < strM63972a.length()) {
                outputStream.write(String.format(Locale.US, "(truncated %d bytes)\n", Integer.valueOf(strM63972a.length() - i10)).getBytes("UTF-8"));
            }
        } catch (Throwable th3) {
            th = th3;
        }
        m64220a(outputStream);
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public static String m64209a(int i10) {
        try {
            String strM64010a = C11736g.m64010a(new File(String.format(Locale.US, "/proc/%d/cmdline", Integer.valueOf(i10))), 128, false);
            if (C11736g.m64028b(strM64010a)) {
                return m64288l(strM64010a);
            }
            return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
    }

    /* JADX WARN: Code duplicated, block: B:188:0x0363 A[Catch: all -> 0x0376, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x0376, blocks: (B:188:0x0363, B:195:0x037f, B:198:0x03a1, B:200:0x03af, B:201:0x03b4, B:203:0x03cc, B:207:0x03ed), top: B:303:0x0361, outer: #20 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x037f A[Catch: all -> 0x0376, TRY_ENTER, TryCatch #13 {all -> 0x0376, blocks: (B:188:0x0363, B:195:0x037f, B:198:0x03a1, B:200:0x03af, B:201:0x03b4, B:203:0x03cc, B:207:0x03ed), top: B:303:0x0361, outer: #20 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:200:0x03af A[Catch: all -> 0x0376, TryCatch #13 {all -> 0x0376, blocks: (B:188:0x0363, B:195:0x037f, B:198:0x03a1, B:200:0x03af, B:201:0x03b4, B:203:0x03cc, B:207:0x03ed), top: B:303:0x0361, outer: #20 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x03cc A[Catch: all -> 0x0376, TryCatch #13 {all -> 0x0376, blocks: (B:188:0x0363, B:195:0x037f, B:198:0x03a1, B:200:0x03af, B:201:0x03b4, B:203:0x03cc, B:207:0x03ed), top: B:303:0x0361, outer: #20 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:206:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:216:0x041f A[Catch: all -> 0x037c, TRY_LEAVE, TryCatch #20 {all -> 0x037c, blocks: (B:181:0x034e, B:186:0x035f, B:208:0x0407, B:214:0x041b, B:216:0x041f, B:221:0x0433, B:220:0x0430, B:231:0x0447, B:233:0x044b, B:238:0x045f, B:237:0x045c, B:239:0x0461, B:243:0x046c, B:230:0x0444, B:225:0x043b, B:213:0x0418, B:191:0x0377, B:185:0x035c, B:180:0x034b, B:240:0x0467, B:217:0x0421, B:188:0x0363, B:195:0x037f, B:198:0x03a1, B:200:0x03af, B:201:0x03b4, B:203:0x03cc, B:207:0x03ed, B:222:0x0435, B:227:0x043f, B:210:0x0413, B:234:0x044d, B:182:0x0351), top: B:316:0x034b, inners: #8, #9, #13, #16, #28, #38, #42, #43 }] */
    /* JADX WARN: Code duplicated, block: B:233:0x044b A[Catch: all -> 0x037c, TRY_LEAVE, TryCatch #20 {all -> 0x037c, blocks: (B:181:0x034e, B:186:0x035f, B:208:0x0407, B:214:0x041b, B:216:0x041f, B:221:0x0433, B:220:0x0430, B:231:0x0447, B:233:0x044b, B:238:0x045f, B:237:0x045c, B:239:0x0461, B:243:0x046c, B:230:0x0444, B:225:0x043b, B:213:0x0418, B:191:0x0377, B:185:0x035c, B:180:0x034b, B:240:0x0467, B:217:0x0421, B:188:0x0363, B:195:0x037f, B:198:0x03a1, B:200:0x03af, B:201:0x03b4, B:203:0x03cc, B:207:0x03ed, B:222:0x0435, B:227:0x043f, B:210:0x0413, B:234:0x044d, B:182:0x0351), top: B:316:0x034b, inners: #8, #9, #13, #16, #28, #38, #42, #43 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0471  */
    /* JADX WARN: Code duplicated, block: B:255:0x048f  */
    /* JADX WARN: Code duplicated, block: B:259:0x049a  */
    /* JADX WARN: Code duplicated, block: B:262:0x04a1 A[Catch: all -> 0x04aa, TryCatch #7 {all -> 0x04aa, blocks: (B:260:0x049d, B:262:0x04a1, B:266:0x04ae), top: B:291:0x049d }] */
    /* JADX WARN: Code duplicated, block: B:265:0x04ac  */
    /* JADX WARN: Instruction removed from duplicated block: B:195:0x037f, please report this as an issue */
    /* JADX INFO: renamed from: a */
    private static String m64213a(Throwable th2, String str, long j10, boolean z10) {
        a aVar;
        FileOutputStream fileOutputStream;
        String strM64211a;
        boolean z11;
        boolean z12;
        String str2;
        Locale locale;
        StringBuilder sb2;
        String strM64039h;
        String str3;
        long j11 = 0;
        try {
            if (!C11739b.m64106L()) {
                try {
                    C11744g.m64383a();
                    m64227a(true);
                } catch (Throwable th3) {
                    th = th3;
                    j11 = 0;
                    aVar = null;
                    fileOutputStream = null;
                    try {
                        m64225a(th, aVar);
                        if (j10 != j11) {
                            m64243b(aVar);
                        }
                        C11736g.m64016a(aVar);
                        C11736g.m64016a(fileOutputStream);
                        if (!f66637ag) {
                            m64301r(str);
                        }
                        if (f66637ag) {
                            strM64211a = str;
                        } else {
                            strM64211a = m64211a(m64290m(str));
                        }
                        m64247b(strM64211a, "java");
                        return str;
                    } catch (Throwable th4) {
                        if (j10 != j11) {
                            m64243b(aVar);
                        }
                        C11736g.m64016a(aVar);
                        C11736g.m64016a(fileOutputStream);
                        throw th4;
                    }
                }
            }
            FileOutputStream fileOutputStream2 = j10 == 0 ? new FileOutputStream(str) : null;
            try {
                try {
                    a aVar2 = new a(j10, fileOutputStream2);
                    try {
                        try {
                            if (C11739b.f66572d) {
                                JNIBridge.set(WebSocketProtocol.PAYLOAD_SHORT, str);
                            }
                        } catch (Throwable th5) {
                            C11736g.m64018a(th5);
                        }
                        m64245b(aVar2, str, m64198S());
                        if (z10) {
                            try {
                                aVar2.flush();
                            } catch (Throwable th6) {
                                C11736g.m64018a(th6);
                            }
                        }
                        try {
                            aVar2.write(("Process Name: '" + m64280h() + "'\n").getBytes("UTF-8"));
                            aVar2.write(("Thread Name: '" + Thread.currentThread().getName() + "'\n").getBytes("UTF-8"));
                        } catch (Throwable th7) {
                            C11736g.m64018a(th7);
                        }
                        try {
                            aVar2.write("Back traces starts.\n".getBytes("UTF-8"));
                            try {
                                Field declaredField = Throwable.class.getDeclaredField("detailMessage");
                                declaredField.setAccessible(true);
                                Object obj = declaredField.get(th2);
                                if (obj != null) {
                                    z11 = true;
                                    try {
                                        declaredField.set(th2, ((String) obj).replaceAll("\n\t", "\n->  "));
                                    } catch (Throwable th8) {
                                        th = th8;
                                        try {
                                            C11736g.m64018a(th);
                                        } catch (Throwable th9) {
                                            th = th9;
                                            C11736g.m64018a(th);
                                        }
                                    }
                                } else {
                                    z11 = true;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                z11 = true;
                            }
                            String message = th2.getMessage();
                            if (message != null && !message.equals(th2.getLocalizedMessage())) {
                                aVar2.write(("Message: " + message + "\n").getBytes("UTF-8"));
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            z11 = true;
                        }
                        try {
                            th2.printStackTrace(new PrintStream(aVar2));
                        } catch (Throwable th12) {
                            C11736g.m64018a(th12);
                        }
                        try {
                            aVar2.write("Back traces ends.\n".getBytes("UTF-8"));
                        } catch (Throwable th13) {
                            C11736g.m64018a(th13);
                        }
                        m64220a((OutputStream) aVar2);
                        try {
                            aVar2.flush();
                        } catch (Throwable th14) {
                            C11736g.m64018a(th14);
                        }
                        try {
                            C11729a.m63938a(aVar2, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                        } catch (Throwable th15) {
                            C11736g.m64018a(th15);
                        }
                        if (z10) {
                            try {
                                aVar2.flush();
                            } catch (Throwable th16) {
                                C11736g.m64018a(th16);
                            }
                        }
                        try {
                            aVar2.write("meminfo:\n".getBytes("UTF-8"));
                            m64238b(aVar2, "/proc/meminfo", BmLocated.HALF_RIGHT_BOTTOM);
                        } catch (Throwable th17) {
                            m64225a(th17, aVar2);
                        }
                        try {
                            String str4 = String.format(Locale.US, "/proc/%d/status", Integer.valueOf(Process.myPid()));
                            aVar2.write("status:\n".getBytes("UTF-8"));
                            m64238b(aVar2, str4, BmLocated.HALF_RIGHT_BOTTOM);
                        } catch (Throwable th18) {
                            m64225a(th18, aVar2);
                        }
                        try {
                            aVar2.write(("memory info:\n" + m64275g()).getBytes("UTF-8"));
                        } catch (Throwable th19) {
                            m64225a(th19, aVar2);
                        }
                        m64220a((OutputStream) aVar2);
                        m64273f(aVar2);
                        try {
                            C11729a.m63940a(aVar2, "UTF-8", (ArrayList<String>) null);
                        } catch (Throwable th20) {
                            m64225a(th20, aVar2);
                        }
                        if (f66637ag) {
                            f66643h = false;
                            try {
                                aVar2.write(m64302s("JAVADUMPFILES").getBytes("UTF-8"));
                            } catch (Throwable th21) {
                                m64225a(th21, aVar2);
                            }
                            f66643h = z11;
                        }
                        try {
                            aVar2.flush();
                        } catch (Throwable th22) {
                            C11736g.m64018a(th22);
                        }
                        m64244b((OutputStream) aVar2);
                        try {
                            aVar2.flush();
                        } catch (Throwable th23) {
                            C11736g.m64018a(th23);
                        }
                        try {
                            aVar2.write("battery info:\n".getBytes("UTF-8"));
                        } catch (Throwable th24) {
                            m64225a(th24, aVar2);
                        }
                        try {
                            if (f66637ag) {
                                f66643h = false;
                                aVar2.write(m64302s("BATTERYINFO").getBytes("UTF-8"));
                                f66643h = z11;
                            } else {
                                StringBuilder sbM64204Y = m64204Y();
                                if (sbM64204Y != null) {
                                    aVar2.write(sbM64204Y.toString().getBytes("UTF-8"));
                                }
                            }
                        } catch (Throwable th25) {
                            m64225a(th25, aVar2);
                        }
                        m64220a((OutputStream) aVar2);
                        try {
                            aVar2.write("disk info:\n".getBytes("UTF-8"));
                        } catch (Throwable th26) {
                            m64225a(th26, aVar2);
                        }
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (!f66637ag) {
                                                    try {
                                                        HashSet hashSet = new HashSet();
                                                        String strM64210a = m64210a(new File(C11736g.m64025b()));
                                                        if (!C11736g.m64023a(strM64210a) && !hashSet.contains(strM64210a) && !strM64210a.equals("/storage/emulated")) {
                                                            hashSet.add(strM64210a);
                                                            try {
                                                                StatFs statFs = new StatFs(strM64210a);
                                                                long jM64207a = m64207a(statFs, "getBlockCountLong", "getBlockCount");
                                                                z12 = false;
                                                                try {
                                                                    long jM64207a2 = m64207a(statFs, "getBlockSizeLong", "getBlockSize");
                                                                    if ((jM64207a / 1024) * jM64207a2 >= 10240) {
                                                                        long jM64207a3 = m64207a(statFs, "getAvailableBlocksLong", "getAvailableBlocks");
                                                                        fileOutputStream = fileOutputStream2;
                                                                        try {
                                                                            long jM64207a4 = m64207a(statFs, "getFreeBlocksLong", "getFreeBlocks");
                                                                            try {
                                                                                Locale locale2 = Locale.US;
                                                                                str2 = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n";
                                                                                try {
                                                                                    aVar2.write(String.format(locale2, "%s:\n", strM64210a).getBytes("UTF-8"));
                                                                                    double d10 = jM64207a * 1.0d;
                                                                                    double d11 = jM64207a2;
                                                                                    aVar2.write(String.format(locale2, "  total:      %d kB\n", Long.valueOf((long) ((d10 * d11) / 1024.0d))).getBytes("UTF-8"));
                                                                                    aVar2.write(String.format(locale2, "  available:  %d kB\n", Long.valueOf((long) (((jM64207a3 * 1.0d) * d11) / 1024.0d))).getBytes("UTF-8"));
                                                                                    aVar2.write(String.format(locale2, "  free:       %d kB\n", Long.valueOf((long) (((jM64207a4 * 1.0d) * d11) / 1024.0d))).getBytes("UTF-8"));
                                                                                    aVar2.write(String.format(locale2, "  block size: %d B\n\n", Long.valueOf(jM64207a2)).getBytes("UTF-8"));
                                                                                } catch (Throwable th27) {
                                                                                    th = th27;
                                                                                    try {
                                                                                        m64225a(th, aVar2);
                                                                                    } catch (Throwable th28) {
                                                                                        th = th28;
                                                                                        try {
                                                                                            m64225a(th, aVar2);
                                                                                        } catch (Throwable th29) {
                                                                                            th = th29;
                                                                                            aVar = aVar2;
                                                                                            m64225a(th, aVar);
                                                                                            if (j10 != j11) {
                                                                                                m64243b(aVar);
                                                                                            }
                                                                                            C11736g.m64016a(aVar);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th30) {
                                                                                th = th30;
                                                                                str2 = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n";
                                                                            }
                                                                        } catch (Throwable th31) {
                                                                            th = th31;
                                                                            str2 = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n";
                                                                        }
                                                                    } else {
                                                                        str2 = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n";
                                                                        fileOutputStream = fileOutputStream2;
                                                                    }
                                                                } catch (Throwable th32) {
                                                                    th = th32;
                                                                    str2 = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n";
                                                                    fileOutputStream = fileOutputStream2;
                                                                    m64225a(th, aVar2);
                                                                    m64220a((OutputStream) aVar2);
                                                                    aVar2.write("device status:\n".getBytes("UTF-8"));
                                                                    if (f66637ag) {
                                                                        f66643h = z12;
                                                                        aVar2.write(m64302s("DEVICESTATUS").getBytes("UTF-8"));
                                                                        f66643h = z11;
                                                                    } else {
                                                                        locale = Locale.US;
                                                                        aVar2.write(String.format(locale, "has root: %s\n", Boolean.valueOf(C11736g.m64035e())).getBytes("UTF-8"));
                                                                        String str5 = Build.TAGS;
                                                                        String str6 = str5 != null ? str5 : "";
                                                                        sb2 = new StringBuilder("build tags: ");
                                                                        sb2.append(str6);
                                                                        if (C11736g.m64037f()) {
                                                                            sb2.append(" (default root)");
                                                                        }
                                                                        sb2.append("\n");
                                                                        aVar2.write(sb2.toString().getBytes("UTF-8"));
                                                                        strM64039h = C11736g.m64039h();
                                                                        if (C11736g.m64028b(strM64039h)) {
                                                                            aVar2.write(String.format(locale, "su binary: %s\n", strM64039h).getBytes("UTF-8"));
                                                                            StringBuilder sb3 = new StringBuilder("su permission: ");
                                                                            if (C11736g.m64038g()) {
                                                                                str3 = "valid (";
                                                                            } else {
                                                                                str3 = "invalid (";
                                                                            }
                                                                            sb3.append(str3);
                                                                            sb3.append(C11736g.m64040i());
                                                                            sb3.append(")\n");
                                                                            aVar2.write(sb3.toString().getBytes("UTF-8"));
                                                                        }
                                                                    }
                                                                    m64220a((OutputStream) aVar2);
                                                                    m64254c(aVar2);
                                                                    m64260d(aVar2);
                                                                    String str7 = str2;
                                                                    C11729a.m63949b(aVar2, "UTF-8", str7, null);
                                                                    if (f66637ag) {
                                                                        f66643h = z12;
                                                                        try {
                                                                            aVar2.write(m64302s("JAVACACHEDINFOS").getBytes("UTF-8"));
                                                                        } catch (Throwable th33) {
                                                                            m64225a(th33, aVar2);
                                                                        }
                                                                        f66643h = z11;
                                                                    }
                                                                    aVar2.flush();
                                                                    C11729a.m63939a(aVar2, "UTF-8", str7, null);
                                                                    if (f66637ag) {
                                                                        f66643h = z12;
                                                                        try {
                                                                            aVar2.write(m64302s("JAVACALLBACKINFOS").getBytes("UTF-8"));
                                                                        } catch (Throwable th34) {
                                                                            m64225a(th34, aVar2);
                                                                        }
                                                                        f66643h = z11;
                                                                    }
                                                                    aVar2.m64314a();
                                                                    m64218a(aVar2);
                                                                    aVar2.flush();
                                                                    if (j10 != 0) {
                                                                        m64243b(aVar2);
                                                                    }
                                                                    C11736g.m64016a(aVar2);
                                                                    C11736g.m64016a(fileOutputStream);
                                                                    if (!f66637ag) {
                                                                        m64301r(str);
                                                                    }
                                                                    if (f66637ag) {
                                                                        strM64211a = m64211a(m64290m(str));
                                                                    } else {
                                                                        strM64211a = str;
                                                                    }
                                                                    m64247b(strM64211a, "java");
                                                                    return str;
                                                                }
                                                            } catch (Throwable unused) {
                                                                z12 = false;
                                                            }
                                                        }
                                                    } catch (Throwable th35) {
                                                        th = th35;
                                                        z12 = false;
                                                    }
                                                    m64220a((OutputStream) aVar2);
                                                    aVar2.write("device status:\n".getBytes("UTF-8"));
                                                    if (f66637ag) {
                                                        f66643h = z12;
                                                        aVar2.write(m64302s("DEVICESTATUS").getBytes("UTF-8"));
                                                        f66643h = z11;
                                                    } else {
                                                        locale = Locale.US;
                                                        aVar2.write(String.format(locale, "has root: %s\n", Boolean.valueOf(C11736g.m64035e())).getBytes("UTF-8"));
                                                        String str8 = Build.TAGS;
                                                        if (str8 != null) {
                                                        }
                                                        sb2 = new StringBuilder("build tags: ");
                                                        sb2.append(str6);
                                                        if (C11736g.m64037f()) {
                                                            sb2.append(" (default root)");
                                                        }
                                                        sb2.append("\n");
                                                        aVar2.write(sb2.toString().getBytes("UTF-8"));
                                                        strM64039h = C11736g.m64039h();
                                                        if (C11736g.m64028b(strM64039h)) {
                                                            aVar2.write(String.format(locale, "su binary: %s\n", strM64039h).getBytes("UTF-8"));
                                                            StringBuilder sb4 = new StringBuilder("su permission: ");
                                                            if (C11736g.m64038g()) {
                                                                str3 = "valid (";
                                                            } else {
                                                                str3 = "invalid (";
                                                            }
                                                            sb4.append(str3);
                                                            sb4.append(C11736g.m64040i());
                                                            sb4.append(")\n");
                                                            aVar2.write(sb4.toString().getBytes("UTF-8"));
                                                        }
                                                    }
                                                    m64220a((OutputStream) aVar2);
                                                    m64254c(aVar2);
                                                    m64260d(aVar2);
                                                    String str9 = str2;
                                                    C11729a.m63949b(aVar2, "UTF-8", str9, null);
                                                    if (f66637ag) {
                                                        f66643h = z12;
                                                        aVar2.write(m64302s("JAVACACHEDINFOS").getBytes("UTF-8"));
                                                        f66643h = z11;
                                                    }
                                                    aVar2.flush();
                                                    C11729a.m63939a(aVar2, "UTF-8", str9, null);
                                                    if (f66637ag) {
                                                        f66643h = z12;
                                                        aVar2.write(m64302s("JAVACALLBACKINFOS").getBytes("UTF-8"));
                                                        f66643h = z11;
                                                    }
                                                    aVar2.m64314a();
                                                    m64218a(aVar2);
                                                    aVar2.flush();
                                                    if (j10 != 0) {
                                                        m64243b(aVar2);
                                                    }
                                                    C11736g.m64016a(aVar2);
                                                    C11736g.m64016a(fileOutputStream);
                                                    if (!f66637ag) {
                                                        m64301r(str);
                                                    }
                                                    if (f66637ag) {
                                                        strM64211a = m64211a(m64290m(str));
                                                    } else {
                                                        strM64211a = str;
                                                    }
                                                    m64247b(strM64211a, "java");
                                                    return str;
                                                }
                                                f66643h = false;
                                                try {
                                                    aVar2.write(m64302s("FSSTAT").getBytes("UTF-8"));
                                                } catch (Throwable th36) {
                                                    m64225a(th36, aVar2);
                                                }
                                                f66643h = z11;
                                                aVar2.flush();
                                            } catch (Throwable th37) {
                                                C11736g.m64018a(th37);
                                            }
                                            if (f66637ag) {
                                                f66643h = z12;
                                                aVar2.write(m64302s("DEVICESTATUS").getBytes("UTF-8"));
                                                f66643h = z11;
                                            } else {
                                                locale = Locale.US;
                                                aVar2.write(String.format(locale, "has root: %s\n", Boolean.valueOf(C11736g.m64035e())).getBytes("UTF-8"));
                                                String str10 = Build.TAGS;
                                                if (str10 != null) {
                                                }
                                                sb2 = new StringBuilder("build tags: ");
                                                sb2.append(str6);
                                                if (C11736g.m64037f()) {
                                                    sb2.append(" (default root)");
                                                }
                                                sb2.append("\n");
                                                aVar2.write(sb2.toString().getBytes("UTF-8"));
                                                strM64039h = C11736g.m64039h();
                                                if (C11736g.m64028b(strM64039h)) {
                                                    aVar2.write(String.format(locale, "su binary: %s\n", strM64039h).getBytes("UTF-8"));
                                                    StringBuilder sb5 = new StringBuilder("su permission: ");
                                                    if (C11736g.m64038g()) {
                                                        str3 = "valid (";
                                                    } else {
                                                        str3 = "invalid (";
                                                    }
                                                    sb5.append(str3);
                                                    sb5.append(C11736g.m64040i());
                                                    sb5.append(")\n");
                                                    aVar2.write(sb5.toString().getBytes("UTF-8"));
                                                }
                                            }
                                        } catch (Throwable th38) {
                                            m64225a(th38, aVar2);
                                        }
                                        aVar2.flush();
                                    } catch (Throwable th39) {
                                        C11736g.m64018a(th39);
                                    }
                                    aVar2.write("device status:\n".getBytes("UTF-8"));
                                } catch (Throwable th40) {
                                    m64225a(th40, aVar2);
                                }
                                C11729a.m63949b(aVar2, "UTF-8", str9, null);
                            } catch (Throwable th41) {
                                m64225a(th41, aVar2);
                            }
                            C11729a.m63939a(aVar2, "UTF-8", str9, null);
                        } catch (Throwable th42) {
                            m64225a(th42, aVar2);
                        }
                        z12 = false;
                        str2 = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n";
                        fileOutputStream = fileOutputStream2;
                        m64220a((OutputStream) aVar2);
                        m64220a((OutputStream) aVar2);
                        m64254c(aVar2);
                        m64260d(aVar2);
                        String str11 = str2;
                        if (f66637ag) {
                            f66643h = z12;
                            aVar2.write(m64302s("JAVACACHEDINFOS").getBytes("UTF-8"));
                            f66643h = z11;
                        }
                        if (f66637ag) {
                            f66643h = z12;
                            aVar2.write(m64302s("JAVACALLBACKINFOS").getBytes("UTF-8"));
                            f66643h = z11;
                        }
                        aVar2.m64314a();
                        m64218a(aVar2);
                        if (j10 != 0) {
                            m64243b(aVar2);
                        }
                        C11736g.m64016a(aVar2);
                    } catch (Throwable th43) {
                        th = th43;
                        fileOutputStream = fileOutputStream2;
                        aVar = aVar2;
                        m64225a(th, aVar);
                        if (j10 != j11) {
                            m64243b(aVar);
                        }
                        C11736g.m64016a(aVar);
                        C11736g.m64016a(fileOutputStream);
                        if (!f66637ag) {
                            m64301r(str);
                        }
                        if (f66637ag) {
                            strM64211a = m64211a(m64290m(str));
                        } else {
                            strM64211a = str;
                        }
                        m64247b(strM64211a, "java");
                        return str;
                    }
                } catch (Throwable th44) {
                    th = th44;
                    fileOutputStream = fileOutputStream2;
                    aVar = null;
                }
                if (f66637ag) {
                    strM64211a = m64211a(m64290m(str));
                } else {
                    strM64211a = str;
                }
                m64247b(strM64211a, "java");
            } catch (Throwable th45) {
                C11736g.m64018a(th45);
            }
        } catch (Throwable th46) {
            th = th46;
            j11 = 0;
            aVar = null;
            fileOutputStream = null;
        }
        C11736g.m64016a(fileOutputStream);
        if (!f66637ag) {
            m64301r(str);
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static String m64211a(String str) {
        int iLastIndexOf;
        int iIndexOf;
        int i10;
        int iIndexOf2;
        File file;
        byte[] bArrM64036e;
        byte[] bArrM63988b;
        if (C11744g.m64419y() && (iLastIndexOf = str.lastIndexOf(47)) > 0 && (iIndexOf = str.indexOf(95, iLastIndexOf)) > iLastIndexOf && (iIndexOf2 = str.indexOf(95, (i10 = iIndexOf + 1))) > iIndexOf) {
            String strM64034d = C11736g.m64034d("CrashSDK" + str.substring(iLastIndexOf + 1, iIndexOf) + str.substring(i10, iIndexOf2));
            if (strM64034d != null && (bArrM64036e = C11736g.m64036e((file = new File(str)))) != null && bArrM64036e.length > 0) {
                try {
                    bArrM63988b = C11732c.m63988b(bArrM64036e, strM64034d.substring(0, 16).getBytes());
                } catch (Throwable th2) {
                    C11736g.m64018a(th2);
                    bArrM63988b = null;
                }
                if (bArrM63988b != null) {
                    String strConcat = str.concat(".ec");
                    File file2 = new File(strConcat.concat(".tmp"));
                    if (C11736g.m64022a(file2, bArrM63988b)) {
                        if (!file2.renameTo(new File(strConcat))) {
                            file2.delete();
                            return str;
                        }
                        file.delete();
                        return strConcat;
                    }
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static void m64225a(Throwable th2, OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.write("[DEBUG] CrashHandler occurred new exception:\n".getBytes("UTF-8"));
                th2.printStackTrace(new PrintStream(outputStream));
                outputStream.write("\n\n".getBytes("UTF-8"));
            } catch (Throwable th3) {
                C11736g.m64018a(th3);
            }
        }
        C11736g.m64018a(th2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x026a A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x027b  */
    /* JADX WARN: Code duplicated, block: B:105:0x028f A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x029f A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:112:0x02be A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:126:0x02ff A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0303  */
    /* JADX WARN: Code duplicated, block: B:129:0x030e A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0312  */
    /* JADX WARN: Code duplicated, block: B:132:0x031e A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x032c A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0339 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x033e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0341 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x034d  */
    /* JADX WARN: Code duplicated, block: B:145:0x035a A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0374 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0388 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0391 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x03b1 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x03b5 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:163:0x03e3 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x03ea A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x03f1 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x03f8 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03ff A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0406 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x040d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x0411 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0418 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x041f A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0426 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x042d A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x043c A[Catch: all -> 0x0442, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:188:0x043c, B:195:0x044a, B:199:0x044f, B:200:0x0454, B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433, B:192:0x0444), top: B:205:0x000a, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01db A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01df A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01eb A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x0200  */
    /* JADX WARN: Code duplicated, block: B:86:0x0202  */
    /* JADX WARN: Code duplicated, block: B:93:0x021d A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0234 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x001f, B:11:0x0037, B:13:0x003d, B:14:0x0050, B:16:0x0060, B:18:0x006a, B:160:0x03d2, B:20:0x0072, B:22:0x0082, B:24:0x0094, B:27:0x00b2, B:29:0x00c0, B:32:0x00ca, B:43:0x00f7, B:70:0x01c7, B:72:0x01db, B:74:0x01df, B:77:0x01e7, B:79:0x01eb, B:81:0x01f0, B:83:0x01fa, B:93:0x021d, B:94:0x0234, B:96:0x023a, B:98:0x0243, B:99:0x024a, B:101:0x026a, B:103:0x027d, B:105:0x028f, B:107:0x029f, B:108:0x02b0, B:123:0x02f0, B:126:0x02ff, B:129:0x030e, B:132:0x031e, B:134:0x032c, B:136:0x0339, B:139:0x0341, B:143:0x034e, B:145:0x035a, B:147:0x0374, B:148:0x0379, B:150:0x0388, B:152:0x0399, B:158:0x03bd, B:163:0x03e3, B:165:0x03ea, B:167:0x03f1, B:169:0x03f8, B:171:0x03ff, B:173:0x0406, B:179:0x0418, B:181:0x041f, B:183:0x0426, B:185:0x042d, B:177:0x0411, B:151:0x0391, B:154:0x03b1, B:156:0x03b5, B:110:0x02b8, B:112:0x02be, B:115:0x02c6, B:117:0x02ca, B:118:0x02d7, B:120:0x02de, B:122:0x02e2, B:87:0x0204, B:89:0x0212, B:91:0x0218, B:69:0x01c2, B:39:0x00e9, B:186:0x0433), top: B:205:0x000a, outer: #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:107:0x029f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:145:0x035a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x021d, please report this as an issue */
    /* JADX INFO: renamed from: a */
    private static void m64223a(String str, boolean z10, boolean z11) {
        File[] fileArr;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String path;
        boolean[] zArrM64293n;
        String strM64240b;
        File fileM64170a;
        int iM64356C;
        d dVar;
        String strM64200U;
        long jM64357D;
        int iM64358E;
        int iM64359F;
        int i15;
        int i16;
        StringBuilder sb2;
        String string;
        String name;
        String str2;
        boolean z12;
        String[] strArrSplit;
        File file;
        C11730a.m63966a("crashsdk", "crashsdk uploading logs");
        synchronized (f66649n) {
            try {
                if (C11736g.m64028b(str)) {
                    String strM64378Y = C11744g.m64378Y();
                    File file2 = new File(strM64378Y);
                    if (file2.exists()) {
                        File[] fileArrListFiles = file2.listFiles();
                        if (fileArrListFiles == null) {
                            C11730a.m63968b("List folder failed: " + strM64378Y);
                        } else {
                            int i17 = 0;
                            int i18 = 0;
                            int i19 = 0;
                            int i20 = 0;
                            int i21 = 0;
                            int i22 = 0;
                            int i23 = 0;
                            int i24 = 0;
                            int i25 = 0;
                            boolean z13 = false;
                            boolean z14 = false;
                            boolean z15 = false;
                            for (int length = fileArrListFiles.length; i17 < length; length = i10) {
                                byte b10 = 0;
                                File file3 = fileArrListFiles[i17];
                                if (file3.isFile()) {
                                    String name2 = file3.getName();
                                    fileArr = fileArrListFiles;
                                    if (!name2.endsWith(".tmp")) {
                                        i10 = length;
                                        if (file3.length() == 0) {
                                            i18++;
                                            C11736g.m64020a(file3);
                                        } else {
                                            if (z10) {
                                                long jCurrentTimeMillis = (System.currentTimeMillis() - file3.lastModified()) / 1000;
                                                boolean z16 = jCurrentTimeMillis < 0 || (jCurrentTimeMillis >= 2 && (jCurrentTimeMillis >= 5 || !file3.getName().endsWith(".log")));
                                                Locale locale = Locale.US;
                                                boolean z17 = z16;
                                                String name3 = file3.getName();
                                                i11 = i17;
                                                Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                                                i12 = i21;
                                                C11730a.m63965a(String.format(locale, "file: %s, modify interval: %d s, safe upload: %s", name3, lValueOf, Boolean.valueOf(z17)));
                                                if (!z17) {
                                                    i20++;
                                                    i21 = i12;
                                                }
                                            } else {
                                                i11 = i17;
                                                i12 = i21;
                                            }
                                            try {
                                                if (C11744g.m64406l()) {
                                                    Matcher matcher = Pattern.compile("([^_]+)_([^_]+)_([^_]+)\\.crashsdk").matcher(file3.getName());
                                                    if (matcher.matches()) {
                                                        i13 = i23;
                                                        try {
                                                            i14 = i24;
                                                            try {
                                                                file = new File(C11744g.m64378Y() + String.format(Locale.US, "%s%s_%s_%s.%s", m64284j(matcher.group(2)), m64292n(), m64196Q(), matcher.group(1), matcher.group(3)));
                                                                C11730a.m63966a("crashsdk", "File " + file3.getPath() + " matches, rename to " + file.getPath());
                                                                file3.renameTo(file);
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                C11736g.m64018a(th);
                                                                i24 = i14;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            i14 = i24;
                                                            C11736g.m64018a(th);
                                                            i24 = i14;
                                                            path = file3.getPath();
                                                            zArrM64293n = m64293n(path);
                                                            strM64240b = m64240b(path, zArrM64293n[0], zArrM64293n[1]);
                                                            if (path != strM64240b) {
                                                                if (zArrM64293n[0]) {
                                                                    i23 = i13 + 1;
                                                                } else {
                                                                    i23 = i13;
                                                                }
                                                                if (zArrM64293n[1]) {
                                                                    i21 = i12 + 1;
                                                                } else {
                                                                    i21 = i12;
                                                                }
                                                                file3 = new File(strM64240b);
                                                            } else {
                                                                i21 = i12;
                                                                i23 = i13;
                                                            }
                                                            fileM64170a = C11741d.m64170a(file3);
                                                            if (fileM64170a == null) {
                                                                fileM64170a = null;
                                                            } else if (file3 != fileM64170a) {
                                                                file3.delete();
                                                            }
                                                            if (fileM64170a == null) {
                                                                C11730a.m63968b("onBeforeUploadLog return null, skip upload: " + file3.getAbsolutePath());
                                                            } else {
                                                                iM64356C = C11744g.m64356C();
                                                                if (iM64356C > 0) {
                                                                }
                                                                dVar = new d(b10);
                                                                dVar.f66669b = 0L;
                                                                dVar.f66668a = System.currentTimeMillis();
                                                                strM64200U = m64200U();
                                                                if (new File(strM64200U).exists()) {
                                                                    m64231a(strM64200U, new RunnableC11734e(451, new Object[]{strM64200U, dVar}));
                                                                }
                                                                jM64357D = C11744g.m64357D();
                                                                iM64358E = C11744g.m64358E();
                                                                iM64359F = C11744g.m64359F();
                                                                if (jM64357D >= 0) {
                                                                    i15 = i23;
                                                                    i16 = i24;
                                                                    if (dVar.f66669b + fileM64170a.length() > jM64357D) {
                                                                        dVar.f66672e = true;
                                                                        string = "Reach max upload bytes: " + jM64357D;
                                                                    }
                                                                    C11730a.m63968b(string);
                                                                    if (dVar.f66672e) {
                                                                        i24 = i16;
                                                                        i23 = i15;
                                                                        i21 = i21;
                                                                        z13 = true;
                                                                    } else if (dVar.f66674g) {
                                                                        i24 = i16;
                                                                        i23 = i15;
                                                                        i21 = i21;
                                                                        z14 = true;
                                                                    } else if (dVar.f66673f) {
                                                                        i24 = i16;
                                                                        i23 = i15;
                                                                        i21 = i21;
                                                                        z15 = true;
                                                                    } else {
                                                                        name = fileM64170a.getName();
                                                                        if (name.startsWith(m64195P())) {
                                                                            strArrSplit = name.split(JNISearchConst.LAYER_ID_DIVIDER, 10);
                                                                            if (strArrSplit.length == 9) {
                                                                                str2 = strArrSplit[1];
                                                                            } else {
                                                                                str2 = null;
                                                                            }
                                                                        } else {
                                                                            str2 = null;
                                                                        }
                                                                        if (str2 == null) {
                                                                            z12 = false;
                                                                        } else {
                                                                            z12 = false;
                                                                        }
                                                                        if (C11732c.m63978a(fileM64170a, fileM64170a.getName(), str)) {
                                                                            C11730a.m63967a("crashsdk", "Uploaded log: " + fileM64170a.getName(), null);
                                                                            if (z12) {
                                                                                C11743f.m64329a(13);
                                                                            }
                                                                            dVar.f66669b += fileM64170a.length();
                                                                            if (m64251b(fileM64170a)) {
                                                                                dVar.f66670c++;
                                                                            } else {
                                                                                dVar.f66671d++;
                                                                            }
                                                                            String strM64200U2 = m64200U();
                                                                            m64231a(strM64200U2, new RunnableC11734e(452, new Object[]{strM64200U2, dVar}));
                                                                            fileM64170a.delete();
                                                                            i25 = 0;
                                                                        } else {
                                                                            i25++;
                                                                            if (z12) {
                                                                                C11743f.m64329a(14);
                                                                            }
                                                                        }
                                                                        if (i25 >= 3) {
                                                                            C11730a.m63967a("crashsdk", "Upload failed 3 times continuously, abort upload!", null);
                                                                            i24 = i16;
                                                                            i23 = i15;
                                                                            i21 = i21;
                                                                            if (i19 > 0) {
                                                                                C11743f.m64330a(200, i19);
                                                                            }
                                                                            if (i18 > 0) {
                                                                                C11743f.m64330a(15, i18);
                                                                            }
                                                                            if (i22 > 0) {
                                                                                C11743f.m64330a(17, i22);
                                                                            }
                                                                            if (z13) {
                                                                                C11743f.m64329a(19);
                                                                            }
                                                                            if (z14) {
                                                                                C11743f.m64329a(20);
                                                                            }
                                                                            if (z15) {
                                                                                C11743f.m64329a(21);
                                                                            }
                                                                            if (z13) {
                                                                                C11743f.m64329a(18);
                                                                            } else {
                                                                                C11743f.m64329a(18);
                                                                            }
                                                                            if (i23 > 0) {
                                                                                C11743f.m64330a(24, i23);
                                                                            }
                                                                            if (i21 > 0) {
                                                                                C11743f.m64330a(201, i21);
                                                                            }
                                                                            if (i24 > 0) {
                                                                                C11743f.m64330a(25, i24);
                                                                            }
                                                                            if (i20 > 0) {
                                                                                C11743f.m64330a(26, i20);
                                                                            }
                                                                            if (z11) {
                                                                                f66650o.open();
                                                                            }
                                                                        }
                                                                        i24 = i16;
                                                                        i23 = i15;
                                                                        i21 = i21;
                                                                    }
                                                                    i17 = i11 + 1;
                                                                    fileArrListFiles = fileArr;
                                                                } else {
                                                                    i15 = i23;
                                                                    i16 = i24;
                                                                }
                                                                if (!C11744g.m64400f()) {
                                                                    if (m64251b(fileM64170a)) {
                                                                        if (iM64358E < 0) {
                                                                        }
                                                                    } else if (iM64359F < 0) {
                                                                    }
                                                                }
                                                                if (dVar.f66672e) {
                                                                    i24 = i16;
                                                                    i23 = i15;
                                                                    i21 = i21;
                                                                    z13 = true;
                                                                } else if (dVar.f66674g) {
                                                                    i24 = i16;
                                                                    i23 = i15;
                                                                    i21 = i21;
                                                                    z14 = true;
                                                                } else if (dVar.f66673f) {
                                                                    i24 = i16;
                                                                    i23 = i15;
                                                                    i21 = i21;
                                                                    z15 = true;
                                                                } else {
                                                                    name = fileM64170a.getName();
                                                                    if (name.startsWith(m64195P())) {
                                                                        strArrSplit = name.split(JNISearchConst.LAYER_ID_DIVIDER, 10);
                                                                        if (strArrSplit.length == 9) {
                                                                            str2 = strArrSplit[1];
                                                                        } else {
                                                                            str2 = null;
                                                                        }
                                                                    } else {
                                                                        str2 = null;
                                                                    }
                                                                    if (str2 == null) {
                                                                        z12 = false;
                                                                    } else {
                                                                        z12 = false;
                                                                    }
                                                                    if (C11732c.m63978a(fileM64170a, fileM64170a.getName(), str)) {
                                                                        C11730a.m63967a("crashsdk", "Uploaded log: " + fileM64170a.getName(), null);
                                                                        if (z12) {
                                                                            C11743f.m64329a(13);
                                                                        }
                                                                        dVar.f66669b += fileM64170a.length();
                                                                        if (m64251b(fileM64170a)) {
                                                                            dVar.f66670c++;
                                                                        } else {
                                                                            dVar.f66671d++;
                                                                        }
                                                                        String strM64200U3 = m64200U();
                                                                        m64231a(strM64200U3, new RunnableC11734e(452, new Object[]{strM64200U3, dVar}));
                                                                        fileM64170a.delete();
                                                                        i25 = 0;
                                                                    } else {
                                                                        i25++;
                                                                        if (z12) {
                                                                            C11743f.m64329a(14);
                                                                        }
                                                                    }
                                                                    if (i25 >= 3) {
                                                                        C11730a.m63967a("crashsdk", "Upload failed 3 times continuously, abort upload!", null);
                                                                        i24 = i16;
                                                                        i23 = i15;
                                                                        i21 = i21;
                                                                        if (i19 > 0) {
                                                                            C11743f.m64330a(200, i19);
                                                                        }
                                                                        if (i18 > 0) {
                                                                            C11743f.m64330a(15, i18);
                                                                        }
                                                                        if (i22 > 0) {
                                                                            C11743f.m64330a(17, i22);
                                                                        }
                                                                        if (z13) {
                                                                            C11743f.m64329a(19);
                                                                        }
                                                                        if (z14) {
                                                                            C11743f.m64329a(20);
                                                                        }
                                                                        if (z15) {
                                                                            C11743f.m64329a(21);
                                                                        }
                                                                        if (z13) {
                                                                            C11743f.m64329a(18);
                                                                        } else {
                                                                            C11743f.m64329a(18);
                                                                        }
                                                                        if (i23 > 0) {
                                                                            C11743f.m64330a(24, i23);
                                                                        }
                                                                        if (i21 > 0) {
                                                                            C11743f.m64330a(201, i21);
                                                                        }
                                                                        if (i24 > 0) {
                                                                            C11743f.m64330a(25, i24);
                                                                        }
                                                                        if (i20 > 0) {
                                                                            C11743f.m64330a(26, i20);
                                                                        }
                                                                        if (z11) {
                                                                            f66650o.open();
                                                                        }
                                                                    }
                                                                    i24 = i16;
                                                                    i23 = i15;
                                                                    i21 = i21;
                                                                }
                                                                i17 = i11 + 1;
                                                                fileArrListFiles = fileArr;
                                                            }
                                                            i17 = i11 + 1;
                                                            fileArrListFiles = fileArr;
                                                        }
                                                    } else {
                                                        i13 = i23;
                                                        i14 = i24;
                                                        file = file3;
                                                    }
                                                } else {
                                                    i13 = i23;
                                                    i14 = i24;
                                                    file = file3;
                                                }
                                                i24 = file != file3 ? i14 + 1 : i14;
                                                file3 = file;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                i13 = i23;
                                            }
                                            path = file3.getPath();
                                            zArrM64293n = m64293n(path);
                                            strM64240b = m64240b(path, zArrM64293n[0], zArrM64293n[1]);
                                            if (path != strM64240b) {
                                                if (zArrM64293n[0]) {
                                                    i23 = i13 + 1;
                                                } else {
                                                    i23 = i13;
                                                }
                                                if (zArrM64293n[1]) {
                                                    i21 = i12 + 1;
                                                } else {
                                                    i21 = i12;
                                                }
                                                file3 = new File(strM64240b);
                                            } else {
                                                i21 = i12;
                                                i23 = i13;
                                            }
                                            fileM64170a = C11741d.m64170a(file3);
                                            if (fileM64170a == null) {
                                                fileM64170a = null;
                                            } else if (file3 != fileM64170a && !file3.getName().equals(fileM64170a.getName()) && file3.exists()) {
                                                file3.delete();
                                            }
                                            if (fileM64170a == null) {
                                                C11730a.m63968b("onBeforeUploadLog return null, skip upload: " + file3.getAbsolutePath());
                                            } else {
                                                iM64356C = C11744g.m64356C();
                                                if (iM64356C > 0 || fileM64170a.length() < iM64356C) {
                                                    dVar = new d(b10);
                                                    dVar.f66669b = 0L;
                                                    dVar.f66668a = System.currentTimeMillis();
                                                    strM64200U = m64200U();
                                                    if (new File(strM64200U).exists()) {
                                                        m64231a(strM64200U, new RunnableC11734e(451, new Object[]{strM64200U, dVar}));
                                                    }
                                                    jM64357D = C11744g.m64357D();
                                                    iM64358E = C11744g.m64358E();
                                                    iM64359F = C11744g.m64359F();
                                                    if (jM64357D >= 0) {
                                                        i15 = i23;
                                                        i16 = i24;
                                                        if (dVar.f66669b + fileM64170a.length() > jM64357D) {
                                                            dVar.f66672e = true;
                                                            string = "Reach max upload bytes: " + jM64357D;
                                                        }
                                                        C11730a.m63968b(string);
                                                        if (dVar.f66672e) {
                                                            i24 = i16;
                                                            i23 = i15;
                                                            i21 = i21;
                                                            z13 = true;
                                                        } else if (dVar.f66674g) {
                                                            i24 = i16;
                                                            i23 = i15;
                                                            i21 = i21;
                                                            z14 = true;
                                                        } else if (dVar.f66673f) {
                                                            i24 = i16;
                                                            i23 = i15;
                                                            i21 = i21;
                                                            z15 = true;
                                                        } else {
                                                            name = fileM64170a.getName();
                                                            if (name.startsWith(m64195P())) {
                                                                strArrSplit = name.split(JNISearchConst.LAYER_ID_DIVIDER, 10);
                                                                if (strArrSplit.length == 9) {
                                                                    str2 = strArrSplit[1];
                                                                } else {
                                                                    str2 = null;
                                                                }
                                                            } else {
                                                                str2 = null;
                                                            }
                                                            if (str2 == null && str2.equals(C11744g.m64374U())) {
                                                                z12 = true;
                                                            } else {
                                                                z12 = false;
                                                            }
                                                            if (C11732c.m63978a(fileM64170a, fileM64170a.getName(), str)) {
                                                                C11730a.m63967a("crashsdk", "Uploaded log: " + fileM64170a.getName(), null);
                                                                if (z12) {
                                                                    C11743f.m64329a(13);
                                                                }
                                                                dVar.f66669b += fileM64170a.length();
                                                                if (m64251b(fileM64170a)) {
                                                                    dVar.f66670c++;
                                                                } else {
                                                                    dVar.f66671d++;
                                                                }
                                                                String strM64200U4 = m64200U();
                                                                m64231a(strM64200U4, new RunnableC11734e(452, new Object[]{strM64200U4, dVar}));
                                                                fileM64170a.delete();
                                                                i25 = 0;
                                                            } else {
                                                                i25++;
                                                                if (z12) {
                                                                    C11743f.m64329a(14);
                                                                }
                                                            }
                                                            if (i25 >= 3) {
                                                                C11730a.m63967a("crashsdk", "Upload failed 3 times continuously, abort upload!", null);
                                                                i24 = i16;
                                                                i23 = i15;
                                                                i21 = i21;
                                                                break;
                                                            }
                                                            i24 = i16;
                                                            i23 = i15;
                                                            i21 = i21;
                                                        }
                                                    } else {
                                                        i15 = i23;
                                                        i16 = i24;
                                                    }
                                                    if (!C11744g.m64400f()) {
                                                        if (m64251b(fileM64170a)) {
                                                            if (iM64358E < 0 && dVar.f66670c >= iM64358E) {
                                                                dVar.f66674g = true;
                                                                sb2 = new StringBuilder("Reach max upload builtin log count: ");
                                                                sb2.append(iM64358E);
                                                                string = sb2.toString();
                                                                C11730a.m63968b(string);
                                                            }
                                                        } else if (iM64359F < 0 && dVar.f66671d >= iM64359F) {
                                                            dVar.f66673f = true;
                                                            sb2 = new StringBuilder("Reach max upload custom log count: ");
                                                            sb2.append(iM64359F);
                                                            string = sb2.toString();
                                                            C11730a.m63968b(string);
                                                        }
                                                    }
                                                    if (dVar.f66672e) {
                                                        i24 = i16;
                                                        i23 = i15;
                                                        i21 = i21;
                                                        z13 = true;
                                                    } else if (dVar.f66674g) {
                                                        i24 = i16;
                                                        i23 = i15;
                                                        i21 = i21;
                                                        z14 = true;
                                                    } else if (dVar.f66673f) {
                                                        i24 = i16;
                                                        i23 = i15;
                                                        i21 = i21;
                                                        z15 = true;
                                                    } else {
                                                        name = fileM64170a.getName();
                                                        if (name.startsWith(m64195P())) {
                                                            strArrSplit = name.split(JNISearchConst.LAYER_ID_DIVIDER, 10);
                                                            if (strArrSplit.length == 9) {
                                                                str2 = strArrSplit[1];
                                                            } else {
                                                                str2 = null;
                                                            }
                                                        } else {
                                                            str2 = null;
                                                        }
                                                        if (str2 == null) {
                                                            z12 = false;
                                                        } else {
                                                            z12 = false;
                                                        }
                                                        if (C11732c.m63978a(fileM64170a, fileM64170a.getName(), str)) {
                                                            C11730a.m63967a("crashsdk", "Uploaded log: " + fileM64170a.getName(), null);
                                                            if (z12) {
                                                                C11743f.m64329a(13);
                                                            }
                                                            dVar.f66669b += fileM64170a.length();
                                                            if (m64251b(fileM64170a)) {
                                                                dVar.f66670c++;
                                                            } else {
                                                                dVar.f66671d++;
                                                            }
                                                            String strM64200U5 = m64200U();
                                                            m64231a(strM64200U5, new RunnableC11734e(452, new Object[]{strM64200U5, dVar}));
                                                            fileM64170a.delete();
                                                            i25 = 0;
                                                        } else {
                                                            i25++;
                                                            if (z12) {
                                                                C11743f.m64329a(14);
                                                            }
                                                        }
                                                        if (i25 >= 3) {
                                                            C11730a.m63967a("crashsdk", "Upload failed 3 times continuously, abort upload!", null);
                                                            i24 = i16;
                                                            i23 = i15;
                                                            i21 = i21;
                                                            break;
                                                        }
                                                        i24 = i16;
                                                        i23 = i15;
                                                        i21 = i21;
                                                    }
                                                } else {
                                                    i22++;
                                                    C11736g.m64020a(fileM64170a);
                                                }
                                            }
                                        }
                                        i17 = i11 + 1;
                                        fileArrListFiles = fileArr;
                                    } else if ((System.currentTimeMillis() - file3.lastModified()) / 1000 > 30) {
                                        i10 = length;
                                        C11730a.m63968b("delete legacy tmp file: " + name2);
                                        i19++;
                                        C11736g.m64020a(file3);
                                    }
                                    i11 = i17;
                                    i17 = i11 + 1;
                                    fileArrListFiles = fileArr;
                                } else {
                                    C11736g.m64020a(file3);
                                    fileArr = fileArrListFiles;
                                }
                                i10 = length;
                                i11 = i17;
                                i17 = i11 + 1;
                                fileArrListFiles = fileArr;
                            }
                            if (i19 > 0) {
                                C11743f.m64330a(200, i19);
                            }
                            if (i18 > 0) {
                                C11743f.m64330a(15, i18);
                            }
                            if (i22 > 0) {
                                C11743f.m64330a(17, i22);
                            }
                            if (z13) {
                                C11743f.m64329a(19);
                            }
                            if (z14) {
                                C11743f.m64329a(20);
                            }
                            if (z15) {
                                C11743f.m64329a(21);
                            }
                            if (z13 || z14 || z15) {
                                C11743f.m64329a(18);
                            }
                            if (i23 > 0) {
                                C11743f.m64330a(24, i23);
                            }
                            if (i21 > 0) {
                                C11743f.m64330a(201, i21);
                            }
                            if (i24 > 0) {
                                C11743f.m64330a(25, i24);
                            }
                            if (i20 > 0) {
                                C11743f.m64330a(26, i20);
                            }
                        }
                    } else {
                        C11730a.m63966a("crashsdk", "Folder not exist: " + strM64378Y);
                    }
                } else {
                    C11730a.m63966a("crashsdk", "upload url is empty!");
                }
                if (z11) {
                    f66650o.open();
                }
            } catch (Throwable th5) {
                try {
                    C11736g.m64018a(th5);
                    if (z11) {
                    }
                } catch (Throwable th6) {
                    if (z11) {
                        f66650o.open();
                    }
                    throw th6;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64235a(boolean z10, boolean z11) {
        if (!f66640d) {
            if (C11739b.f66572d) {
                JNIBridge.set(1, true);
            }
            f66640d = true;
        }
        try {
            String strM64286k = m64286k();
            if (C11736g.m64023a(strM64286k)) {
                C11730a.m63966a("crashsdk", "CrashHandler url is empty!");
                return false;
            }
            if (C11735f.m64004a(z10 ? 1 : 0, new RunnableC11734e(406, new Object[]{strM64286k, Boolean.valueOf(z11), Boolean.valueOf(z10)})) && z10) {
                ConditionVariable conditionVariable = f66650o;
                conditionVariable.close();
                if (!conditionVariable.block(3000L)) {
                    C11730a.m63966a("crashsdk", "timeout to wait for uploading");
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX INFO: renamed from: a */
    private static boolean m64231a(String str, RunnableC11734e runnableC11734e) {
        boolean zM63999a;
        FileChannel channel;
        Exception e10;
        synchronized (f66651p) {
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e11) {
                    C11736g.m64018a(e11);
                }
            }
            ?? r10 = 0;
            fileLockLock = null;
            FileLock fileLockLock = null;
            zM63999a = false;
            try {
                try {
                    try {
                        channel = new RandomAccessFile(file, "rw").getChannel();
                    } catch (Throwable th2) {
                        th = th2;
                        r10 = file;
                        C11736g.m64016a((Closeable) r10);
                        throw th;
                    }
                } catch (Exception e12) {
                    try {
                        C11736g.m64018a(e12);
                        channel = null;
                    } catch (Exception e13) {
                        channel = null;
                        e10 = e13;
                        C11736g.m64018a(e10);
                        C11736g.m64016a(channel);
                        return zM63999a;
                    }
                }
                if (channel != null) {
                    try {
                        fileLockLock = channel.lock();
                    } catch (Exception e14) {
                        try {
                            C11736g.m64018a(e14);
                        } catch (Exception e15) {
                            e10 = e15;
                            C11736g.m64018a(e10);
                        }
                    }
                }
                try {
                    zM63999a = runnableC11734e.m63999a();
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (Exception e16) {
                            C11736g.m64018a(e16);
                        }
                    }
                    C11736g.m64016a(channel);
                } catch (Throwable th3) {
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (Exception e17) {
                            C11736g.m64018a(e17);
                        }
                    }
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return zM63999a;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m64232a(String str, d dVar) {
        String strM64010a = C11736g.m64010a(new File(str), 64, false);
        if (strM64010a == null) {
            return false;
        }
        try {
            Matcher matcher = Pattern.compile("(\\d+)\\s+(\\d+)\\s+(\\d+)\\s+(\\d+)").matcher(strM64010a);
            if (matcher.find()) {
                long j10 = Long.parseLong(matcher.group(1));
                if (System.currentTimeMillis() - j10 < 86400000) {
                    dVar.f66669b = Long.parseLong(matcher.group(2));
                    dVar.f66670c = Integer.parseInt(matcher.group(3));
                    dVar.f66671d = Integer.parseInt(matcher.group(4));
                    dVar.f66668a = j10;
                }
            }
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    /* JADX INFO: renamed from: a */
    public static boolean m64234a(StringBuffer stringBuffer, String str, long j10, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, String str2) {
        long jNativeClientCreateConnection;
        boolean z10;
        long j11;
        boolean zM64230a;
        if (f66639c.get()) {
            C11730a.m63968b("Processing java crash, skip generate custom log: " + str);
            return false;
        }
        boolean z11 = f66637ag || C11739b.m64106L();
        if (!z11 && !C11733d.m63996e()) {
            C11730a.m63970c("DEBUG", C11733d.m63993b());
            return false;
        }
        if (!m64263d(str)) {
            C11730a.m63971d("DEBUG", "custom log sample miss: " + str);
            return false;
        }
        if (m64236aa()) {
            C11730a.m63968b("Processing native crash, skip generate custom log: " + str);
            return false;
        }
        if (stringBuffer == null || str == null) {
            return false;
        }
        String strM64211a = C11744g.m64378Y() + m64287k(str);
        ?? r10 = (j10 & 32) != 0 ? 1 : 0;
        if (z11) {
            jNativeClientCreateConnection = C11739b.f66572d ? JNIBridge.nativeClientCreateConnection(strM64211a, "custom", str, r10) : 0L;
            if (jNativeClientCreateConnection == 0) {
                C11730a.m63971d("DEBUG", "skip custom log: ".concat(str));
                return false;
            }
        } else {
            if (m64233a(m64280h(), str, (boolean) r10)) {
                return false;
            }
            C11744g.m64383a();
            m64227a(false);
            jNativeClientCreateConnection = 0;
        }
        synchronized (f66652q) {
            z10 = r10;
            j11 = jNativeClientCreateConnection;
            zM64230a = m64230a(strM64211a, j11, stringBuffer, str, j10, arrayList, arrayList2, arrayList3, str2);
        }
        if (zM64230a && !z11) {
            m64248b(m64280h(), str, z10);
        }
        if (j11 != 0) {
            JNIBridge.nativeClientCloseConnection(j11);
        }
        if (!zM64230a) {
            return false;
        }
        if (!z11) {
            m64301r(strM64211a);
        }
        if (!z11) {
            strM64211a = m64211a(m64290m(strM64211a));
        }
        m64247b(strM64211a, str);
        if (z10 != 0 && !z11) {
            try {
                m64235a(true, false);
            } catch (Throwable th2) {
                C11736g.m64018a(th2);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64233a(String str, String str2, boolean z10) {
        if (!m64295o(str2)) {
            return false;
        }
        C11737h.m64060a(str, str2, true, z10);
        C11730a.m63968b(String.format(Locale.US, "Custom log '%s' has reach max count!", str2));
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static void m64219a(a aVar, String str, long j10) {
        String strNativeDumpThreads;
        String str2 = null;
        if (C11739b.f66572d) {
            try {
                aVar.flush();
            } catch (Throwable th2) {
                C11736g.m64018a(th2);
            }
            strNativeDumpThreads = JNIBridge.nativeDumpThreads(str, j10);
            if (f66637ag || strNativeDumpThreads == null || strNativeDumpThreads.length() >= 512 || !strNativeDumpThreads.startsWith(WatchConstant.FAT_FS_ROOT) || strNativeDumpThreads.indexOf(10) >= 0) {
                str2 = strNativeDumpThreads;
            } else {
                str2 = strNativeDumpThreads;
                strNativeDumpThreads = new File(strNativeDumpThreads).exists() ? null : "Can not found ".concat(strNativeDumpThreads);
            }
        } else {
            strNativeDumpThreads = "Native not initialized, skip dump!";
        }
        if (strNativeDumpThreads != null) {
            try {
                aVar.write(strNativeDumpThreads.getBytes("UTF-8"));
                aVar.write("\n".getBytes("UTF-8"));
            } catch (Throwable th3) {
                C11736g.m64018a(th3);
            }
            m64220a((OutputStream) aVar);
        } else if (str2 != null && !f66637ag) {
            m64238b(aVar, str2, 1048576);
            File file = new File(str2);
            if (file.exists()) {
                file.delete();
            }
        }
        try {
            aVar.flush();
        } catch (Throwable th4) {
            C11736g.m64018a(th4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0135 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #13 {all -> 0x005c, blocks: (B:34:0x0058, B:43:0x007f, B:45:0x008a, B:49:0x0092, B:51:0x0097, B:53:0x009d, B:55:0x00a4, B:57:0x00aa, B:59:0x00b3, B:61:0x00b9, B:71:0x00da, B:76:0x00e6, B:75:0x00e3, B:70:0x00d7, B:88:0x010c, B:93:0x0118, B:92:0x0115, B:87:0x0109, B:83:0x00f9, B:94:0x011a, B:96:0x0122, B:97:0x0125, B:99:0x012d, B:101:0x0135, B:66:0x00c7, B:42:0x007c, B:72:0x00de, B:63:0x00c2, B:84:0x00fc, B:46:0x008d, B:89:0x010e, B:67:0x00ca, B:80:0x00f4, B:39:0x0061), top: B:156:0x0058, inners: #1, #2, #3, #4, #5, #7, #8, #11 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x014f A[Catch: all -> 0x015d, TryCatch #15 {all -> 0x015d, blocks: (B:107:0x0146, B:109:0x014f, B:111:0x0159, B:114:0x015f, B:116:0x0163, B:117:0x016a, B:118:0x016c, B:120:0x0170, B:121:0x0178), top: B:160:0x0146, outer: #12 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0159 A[Catch: all -> 0x015d, TryCatch #15 {all -> 0x015d, blocks: (B:107:0x0146, B:109:0x014f, B:111:0x0159, B:114:0x015f, B:116:0x0163, B:117:0x016a, B:118:0x016c, B:120:0x0170, B:121:0x0178), top: B:160:0x0146, outer: #12 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0163 A[Catch: all -> 0x015d, TryCatch #15 {all -> 0x015d, blocks: (B:107:0x0146, B:109:0x014f, B:111:0x0159, B:114:0x015f, B:116:0x0163, B:117:0x016a, B:118:0x016c, B:120:0x0170, B:121:0x0178), top: B:160:0x0146, outer: #12 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0170 A[Catch: all -> 0x015d, TryCatch #15 {all -> 0x015d, blocks: (B:107:0x0146, B:109:0x014f, B:111:0x0159, B:114:0x015f, B:116:0x0163, B:117:0x016a, B:118:0x016c, B:120:0x0170, B:121:0x0178), top: B:160:0x0146, outer: #12 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0044  */
    /* JADX WARN: Code duplicated, block: B:31:0x004b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0054  */
    /* JADX WARN: Code duplicated, block: B:38:0x005f  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #13 {all -> 0x005c, blocks: (B:34:0x0058, B:43:0x007f, B:45:0x008a, B:49:0x0092, B:51:0x0097, B:53:0x009d, B:55:0x00a4, B:57:0x00aa, B:59:0x00b3, B:61:0x00b9, B:71:0x00da, B:76:0x00e6, B:75:0x00e3, B:70:0x00d7, B:88:0x010c, B:93:0x0118, B:92:0x0115, B:87:0x0109, B:83:0x00f9, B:94:0x011a, B:96:0x0122, B:97:0x0125, B:99:0x012d, B:101:0x0135, B:66:0x00c7, B:42:0x007c, B:72:0x00de, B:63:0x00c2, B:84:0x00fc, B:46:0x008d, B:89:0x010e, B:67:0x00ca, B:80:0x00f4, B:39:0x0061), top: B:156:0x0058, inners: #1, #2, #3, #4, #5, #7, #8, #11 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0097 A[Catch: all -> 0x005c, TryCatch #13 {all -> 0x005c, blocks: (B:34:0x0058, B:43:0x007f, B:45:0x008a, B:49:0x0092, B:51:0x0097, B:53:0x009d, B:55:0x00a4, B:57:0x00aa, B:59:0x00b3, B:61:0x00b9, B:71:0x00da, B:76:0x00e6, B:75:0x00e3, B:70:0x00d7, B:88:0x010c, B:93:0x0118, B:92:0x0115, B:87:0x0109, B:83:0x00f9, B:94:0x011a, B:96:0x0122, B:97:0x0125, B:99:0x012d, B:101:0x0135, B:66:0x00c7, B:42:0x007c, B:72:0x00de, B:63:0x00c2, B:84:0x00fc, B:46:0x008d, B:89:0x010e, B:67:0x00ca, B:80:0x00f4, B:39:0x0061), top: B:156:0x0058, inners: #1, #2, #3, #4, #5, #7, #8, #11 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a4 A[Catch: all -> 0x005c, TryCatch #13 {all -> 0x005c, blocks: (B:34:0x0058, B:43:0x007f, B:45:0x008a, B:49:0x0092, B:51:0x0097, B:53:0x009d, B:55:0x00a4, B:57:0x00aa, B:59:0x00b3, B:61:0x00b9, B:71:0x00da, B:76:0x00e6, B:75:0x00e3, B:70:0x00d7, B:88:0x010c, B:93:0x0118, B:92:0x0115, B:87:0x0109, B:83:0x00f9, B:94:0x011a, B:96:0x0122, B:97:0x0125, B:99:0x012d, B:101:0x0135, B:66:0x00c7, B:42:0x007c, B:72:0x00de, B:63:0x00c2, B:84:0x00fc, B:46:0x008d, B:89:0x010e, B:67:0x00ca, B:80:0x00f4, B:39:0x0061), top: B:156:0x0058, inners: #1, #2, #3, #4, #5, #7, #8, #11 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3 A[Catch: all -> 0x005c, TryCatch #13 {all -> 0x005c, blocks: (B:34:0x0058, B:43:0x007f, B:45:0x008a, B:49:0x0092, B:51:0x0097, B:53:0x009d, B:55:0x00a4, B:57:0x00aa, B:59:0x00b3, B:61:0x00b9, B:71:0x00da, B:76:0x00e6, B:75:0x00e3, B:70:0x00d7, B:88:0x010c, B:93:0x0118, B:92:0x0115, B:87:0x0109, B:83:0x00f9, B:94:0x011a, B:96:0x0122, B:97:0x0125, B:99:0x012d, B:101:0x0135, B:66:0x00c7, B:42:0x007c, B:72:0x00de, B:63:0x00c2, B:84:0x00fc, B:46:0x008d, B:89:0x010e, B:67:0x00ca, B:80:0x00f4, B:39:0x0061), top: B:156:0x0058, inners: #1, #2, #3, #4, #5, #7, #8, #11 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x011a A[Catch: all -> 0x005c, TryCatch #13 {all -> 0x005c, blocks: (B:34:0x0058, B:43:0x007f, B:45:0x008a, B:49:0x0092, B:51:0x0097, B:53:0x009d, B:55:0x00a4, B:57:0x00aa, B:59:0x00b3, B:61:0x00b9, B:71:0x00da, B:76:0x00e6, B:75:0x00e3, B:70:0x00d7, B:88:0x010c, B:93:0x0118, B:92:0x0115, B:87:0x0109, B:83:0x00f9, B:94:0x011a, B:96:0x0122, B:97:0x0125, B:99:0x012d, B:101:0x0135, B:66:0x00c7, B:42:0x007c, B:72:0x00de, B:63:0x00c2, B:84:0x00fc, B:46:0x008d, B:89:0x010e, B:67:0x00ca, B:80:0x00f4, B:39:0x0061), top: B:156:0x0058, inners: #1, #2, #3, #4, #5, #7, #8, #11 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0122 A[Catch: all -> 0x005c, TryCatch #13 {all -> 0x005c, blocks: (B:34:0x0058, B:43:0x007f, B:45:0x008a, B:49:0x0092, B:51:0x0097, B:53:0x009d, B:55:0x00a4, B:57:0x00aa, B:59:0x00b3, B:61:0x00b9, B:71:0x00da, B:76:0x00e6, B:75:0x00e3, B:70:0x00d7, B:88:0x010c, B:93:0x0118, B:92:0x0115, B:87:0x0109, B:83:0x00f9, B:94:0x011a, B:96:0x0122, B:97:0x0125, B:99:0x012d, B:101:0x0135, B:66:0x00c7, B:42:0x007c, B:72:0x00de, B:63:0x00c2, B:84:0x00fc, B:46:0x008d, B:89:0x010e, B:67:0x00ca, B:80:0x00f4, B:39:0x0061), top: B:156:0x0058, inners: #1, #2, #3, #4, #5, #7, #8, #11 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x012d A[Catch: all -> 0x005c, TryCatch #13 {all -> 0x005c, blocks: (B:34:0x0058, B:43:0x007f, B:45:0x008a, B:49:0x0092, B:51:0x0097, B:53:0x009d, B:55:0x00a4, B:57:0x00aa, B:59:0x00b3, B:61:0x00b9, B:71:0x00da, B:76:0x00e6, B:75:0x00e3, B:70:0x00d7, B:88:0x010c, B:93:0x0118, B:92:0x0115, B:87:0x0109, B:83:0x00f9, B:94:0x011a, B:96:0x0122, B:97:0x0125, B:99:0x012d, B:101:0x0135, B:66:0x00c7, B:42:0x007c, B:72:0x00de, B:63:0x00c2, B:84:0x00fc, B:46:0x008d, B:89:0x010e, B:67:0x00ca, B:80:0x00f4, B:39:0x0061), top: B:156:0x0058, inners: #1, #2, #3, #4, #5, #7, #8, #11 }] */
    /* JADX INFO: renamed from: a */
    private static boolean m64230a(String str, long j10, StringBuffer stringBuffer, String str2, long j11, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, String str3) {
        FileOutputStream fileOutputStream;
        a aVar;
        String str4;
        ArrayList<String> arrayList4;
        String str5;
        if (j10 == 0) {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
                aVar = null;
                C11736g.m64018a(th);
                if (aVar == null) {
                    C11736g.m64016a(aVar);
                    C11736g.m64016a(fileOutputStream);
                    return false;
                }
                if ((j11 & 1) != 0) {
                    str4 = null;
                    try {
                        m64245b(aVar, str, str2);
                    } catch (Throwable th3) {
                        try {
                            m64225a(th3, aVar);
                        } catch (Throwable th4) {
                            C11736g.m64016a(aVar);
                            C11736g.m64016a(fileOutputStream);
                            throw th4;
                        }
                    }
                } else {
                    str4 = null;
                }
                try {
                    aVar.write(stringBuffer.toString().getBytes());
                    aVar.write("\n".getBytes("UTF-8"));
                    aVar.flush();
                } catch (Throwable th5) {
                    m64225a(th5, aVar);
                }
                m64220a((OutputStream) aVar);
                if ((j11 & 4) != 0) {
                    m64244b((OutputStream) aVar);
                    try {
                        aVar.flush();
                    } catch (Throwable th6) {
                        C11736g.m64018a(th6);
                    }
                    if (arrayList != null) {
                        C11729a.m63940a(aVar, "UTF-8", arrayList);
                    }
                    if (arrayList2 != null) {
                        C11729a.m63939a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList2);
                    }
                    if (arrayList3 != null) {
                        C11729a.m63949b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList3);
                    }
                    if (str3 != null) {
                        try {
                            aVar.flush();
                        } catch (Throwable th7) {
                            m64225a(th7, aVar);
                        }
                        try {
                            aVar.write("threads dump:\n".getBytes("UTF-8"));
                        } catch (Throwable th8) {
                            m64225a(th8, aVar);
                        }
                        f66643h = false;
                        f66658w = str3;
                        try {
                            m64219a(aVar, str3, j10);
                        } catch (Throwable th9) {
                            m64225a(th9, aVar);
                        }
                        f66658w = str4;
                        f66643h = true;
                        if ((j11 & 8) == 0) {
                            if ((j11 & 16) != 0) {
                                m64267e(aVar);
                            }
                            if ((j11 & 2) != 0) {
                                aVar.m64314a();
                                m64218a(aVar);
                            }
                            if (j10 != 0) {
                                m64243b(aVar);
                            }
                        } else {
                            if ((j11 & 16) != 0) {
                                m64267e(aVar);
                            }
                            if ((j11 & 2) != 0) {
                                aVar.m64314a();
                                m64218a(aVar);
                            }
                            if (j10 != 0) {
                                m64243b(aVar);
                            }
                        }
                    } else if ((j11 & 8) == 0) {
                        if ((j11 & 16) != 0) {
                            m64267e(aVar);
                        }
                        if ((j11 & 2) != 0) {
                            aVar.m64314a();
                            m64218a(aVar);
                        }
                        if (j10 != 0) {
                            m64243b(aVar);
                        }
                    } else {
                        if ((j11 & 16) != 0) {
                            m64267e(aVar);
                        }
                        if ((j11 & 2) != 0) {
                            aVar.m64314a();
                            m64218a(aVar);
                        }
                        if (j10 != 0) {
                            m64243b(aVar);
                        }
                    }
                } else {
                    if (arrayList != null) {
                        C11729a.m63940a(aVar, "UTF-8", arrayList);
                    }
                    if (arrayList2 != null) {
                        C11729a.m63939a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList2);
                    }
                    if (arrayList3 != null) {
                        C11729a.m63949b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList3);
                    }
                    if (str3 != null) {
                        aVar.flush();
                        aVar.write("threads dump:\n".getBytes("UTF-8"));
                        f66643h = false;
                        f66658w = str3;
                        m64219a(aVar, str3, j10);
                        f66658w = str4;
                        f66643h = true;
                        if ((j11 & 8) == 0) {
                            if ((j11 & 16) != 0) {
                                m64267e(aVar);
                            }
                            if ((j11 & 2) != 0) {
                                aVar.m64314a();
                                m64218a(aVar);
                            }
                            if (j10 != 0) {
                                m64243b(aVar);
                            }
                        } else {
                            if ((j11 & 16) != 0) {
                                m64267e(aVar);
                            }
                            if ((j11 & 2) != 0) {
                                aVar.m64314a();
                                m64218a(aVar);
                            }
                            if (j10 != 0) {
                                m64243b(aVar);
                            }
                        }
                    } else if ((j11 & 8) == 0) {
                        if ((j11 & 16) != 0) {
                            m64267e(aVar);
                        }
                        if ((j11 & 2) != 0) {
                            aVar.m64314a();
                            m64218a(aVar);
                        }
                        if (j10 != 0) {
                            m64243b(aVar);
                        }
                    } else {
                        if ((j11 & 16) != 0) {
                            m64267e(aVar);
                        }
                        if ((j11 & 2) != 0) {
                            aVar.m64314a();
                            m64218a(aVar);
                        }
                        if (j10 != 0) {
                            m64243b(aVar);
                        }
                    }
                }
                C11736g.m64016a(aVar);
                C11736g.m64016a(fileOutputStream);
                try {
                    arrayList4 = f66654s;
                    synchronized (arrayList4) {
                        try {
                            f66655t++;
                            str5 = f66656u;
                            if (str5 != null) {
                                arrayList4.add(str5);
                                if (arrayList4.size() > 3) {
                                    arrayList4.remove(0);
                                }
                                if (C11739b.f66572d) {
                                    JNIBridge.set(127, f66656u);
                                }
                                f66656u = str4;
                            }
                            if (C11739b.f66572d) {
                                JNIBridge.set(25, f66655t);
                            }
                            return true;
                        } catch (Throwable th10) {
                            throw th10;
                        }
                    }
                } catch (Throwable th11) {
                    C11736g.m64018a(th11);
                }
            }
        } else {
            fileOutputStream = null;
        }
        try {
            aVar = new a(j10, fileOutputStream);
            try {
                synchronized (f66654s) {
                    try {
                        f66656u = str;
                        if (C11739b.f66572d) {
                            JNIBridge.set(WebSocketProtocol.PAYLOAD_SHORT, f66656u);
                        }
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            } catch (Throwable th13) {
                th = th13;
                C11736g.m64018a(th);
            }
        } catch (Throwable th14) {
            th = th14;
            aVar = null;
            C11736g.m64018a(th);
            if (aVar == null) {
                C11736g.m64016a(aVar);
                C11736g.m64016a(fileOutputStream);
                return false;
            }
            if ((j11 & 1) != 0) {
                str4 = null;
                m64245b(aVar, str, str2);
            } else {
                str4 = null;
            }
            aVar.write(stringBuffer.toString().getBytes());
            aVar.write("\n".getBytes("UTF-8"));
            aVar.flush();
            m64220a((OutputStream) aVar);
            if ((j11 & 4) != 0) {
                m64244b((OutputStream) aVar);
                aVar.flush();
                if (arrayList != null) {
                    C11729a.m63940a(aVar, "UTF-8", arrayList);
                }
                if (arrayList2 != null) {
                    C11729a.m63939a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList2);
                }
                if (arrayList3 != null) {
                    C11729a.m63949b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList3);
                }
                if (str3 != null) {
                    aVar.flush();
                    aVar.write("threads dump:\n".getBytes("UTF-8"));
                    f66643h = false;
                    f66658w = str3;
                    m64219a(aVar, str3, j10);
                    f66658w = str4;
                    f66643h = true;
                    if ((j11 & 8) == 0) {
                        if ((j11 & 16) != 0) {
                            m64267e(aVar);
                        }
                        if ((j11 & 2) != 0) {
                            aVar.m64314a();
                            m64218a(aVar);
                        }
                        if (j10 != 0) {
                            m64243b(aVar);
                        }
                    } else {
                        if ((j11 & 16) != 0) {
                            m64267e(aVar);
                        }
                        if ((j11 & 2) != 0) {
                            aVar.m64314a();
                            m64218a(aVar);
                        }
                        if (j10 != 0) {
                            m64243b(aVar);
                        }
                    }
                } else if ((j11 & 8) == 0) {
                    if ((j11 & 16) != 0) {
                        m64267e(aVar);
                    }
                    if ((j11 & 2) != 0) {
                        aVar.m64314a();
                        m64218a(aVar);
                    }
                    if (j10 != 0) {
                        m64243b(aVar);
                    }
                } else {
                    if ((j11 & 16) != 0) {
                        m64267e(aVar);
                    }
                    if ((j11 & 2) != 0) {
                        aVar.m64314a();
                        m64218a(aVar);
                    }
                    if (j10 != 0) {
                        m64243b(aVar);
                    }
                }
            } else {
                if (arrayList != null) {
                    C11729a.m63940a(aVar, "UTF-8", arrayList);
                }
                if (arrayList2 != null) {
                    C11729a.m63939a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList2);
                }
                if (arrayList3 != null) {
                    C11729a.m63949b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList3);
                }
                if (str3 != null) {
                    aVar.flush();
                    aVar.write("threads dump:\n".getBytes("UTF-8"));
                    f66643h = false;
                    f66658w = str3;
                    m64219a(aVar, str3, j10);
                    f66658w = str4;
                    f66643h = true;
                    if ((j11 & 8) == 0) {
                        if ((j11 & 16) != 0) {
                            m64267e(aVar);
                        }
                        if ((j11 & 2) != 0) {
                            aVar.m64314a();
                            m64218a(aVar);
                        }
                        if (j10 != 0) {
                            m64243b(aVar);
                        }
                    } else {
                        if ((j11 & 16) != 0) {
                            m64267e(aVar);
                        }
                        if ((j11 & 2) != 0) {
                            aVar.m64314a();
                            m64218a(aVar);
                        }
                        if (j10 != 0) {
                            m64243b(aVar);
                        }
                    }
                } else if ((j11 & 8) == 0) {
                    if ((j11 & 16) != 0) {
                        m64267e(aVar);
                    }
                    if ((j11 & 2) != 0) {
                        aVar.m64314a();
                        m64218a(aVar);
                    }
                    if (j10 != 0) {
                        m64243b(aVar);
                    }
                } else {
                    if ((j11 & 16) != 0) {
                        m64267e(aVar);
                    }
                    if ((j11 & 2) != 0) {
                        aVar.m64314a();
                        m64218a(aVar);
                    }
                    if (j10 != 0) {
                        m64243b(aVar);
                    }
                }
            }
            C11736g.m64016a(aVar);
            C11736g.m64016a(fileOutputStream);
            arrayList4 = f66654s;
            synchronized (arrayList4) {
                f66655t++;
                str5 = f66656u;
                if (str5 != null) {
                    arrayList4.add(str5);
                    if (arrayList4.size() > 3) {
                        arrayList4.remove(0);
                    }
                    if (C11739b.f66572d) {
                        JNIBridge.set(127, f66656u);
                    }
                    f66656u = str4;
                }
                if (C11739b.f66572d) {
                    JNIBridge.set(25, f66655t);
                }
                return true;
            }
        }
        if (aVar == null) {
            C11736g.m64016a(aVar);
            C11736g.m64016a(fileOutputStream);
            return false;
        }
        if ((j11 & 1) != 0) {
            str4 = null;
            m64245b(aVar, str, str2);
        } else {
            str4 = null;
        }
        aVar.write(stringBuffer.toString().getBytes());
        aVar.write("\n".getBytes("UTF-8"));
        aVar.flush();
        m64220a((OutputStream) aVar);
        if ((j11 & 4) != 0) {
            m64244b((OutputStream) aVar);
            aVar.flush();
            if (arrayList != null && arrayList.size() > 0) {
                C11729a.m63940a(aVar, "UTF-8", arrayList);
            }
            if (arrayList2 != null && arrayList2.size() > 0) {
                C11729a.m63939a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList2);
            }
            if (arrayList3 != null && arrayList3.size() > 0) {
                C11729a.m63949b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList3);
            }
            if (str3 != null) {
                aVar.flush();
                aVar.write("threads dump:\n".getBytes("UTF-8"));
                f66643h = false;
                f66658w = str3;
                m64219a(aVar, str3, j10);
                f66658w = str4;
                f66643h = true;
                if ((j11 & 8) == 0 && j10 == 0) {
                    try {
                        aVar.flush();
                    } catch (Throwable th15) {
                        m64225a(th15, aVar);
                    }
                    try {
                        aVar.write("all threads dump:\n".getBytes("UTF-8"));
                    } catch (Throwable th16) {
                        m64225a(th16, aVar);
                    }
                    f66657v = true;
                    try {
                        m64219a(aVar, "all", 0L);
                    } catch (Throwable th17) {
                        m64225a(th17, aVar);
                    }
                    f66657v = false;
                    if ((j11 & 16) != 0) {
                        m64267e(aVar);
                    }
                    if ((j11 & 2) != 0) {
                        aVar.m64314a();
                        m64218a(aVar);
                    }
                    if (j10 != 0) {
                        m64243b(aVar);
                    }
                } else {
                    if ((j11 & 16) != 0) {
                        m64267e(aVar);
                    }
                    if ((j11 & 2) != 0) {
                        aVar.m64314a();
                        m64218a(aVar);
                    }
                    if (j10 != 0) {
                        m64243b(aVar);
                    }
                }
            } else if ((j11 & 8) == 0) {
                if ((j11 & 16) != 0) {
                    m64267e(aVar);
                }
                if ((j11 & 2) != 0) {
                    aVar.m64314a();
                    m64218a(aVar);
                }
                if (j10 != 0) {
                    m64243b(aVar);
                }
            } else {
                if ((j11 & 16) != 0) {
                    m64267e(aVar);
                }
                if ((j11 & 2) != 0) {
                    aVar.m64314a();
                    m64218a(aVar);
                }
                if (j10 != 0) {
                    m64243b(aVar);
                }
            }
        } else {
            if (arrayList != null) {
                C11729a.m63940a(aVar, "UTF-8", arrayList);
            }
            if (arrayList2 != null) {
                C11729a.m63939a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList2);
            }
            if (arrayList3 != null) {
                C11729a.m63949b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList3);
            }
            if (str3 != null) {
                aVar.flush();
                aVar.write("threads dump:\n".getBytes("UTF-8"));
                f66643h = false;
                f66658w = str3;
                m64219a(aVar, str3, j10);
                f66658w = str4;
                f66643h = true;
                if ((j11 & 8) == 0) {
                    if ((j11 & 16) != 0) {
                        m64267e(aVar);
                    }
                    if ((j11 & 2) != 0) {
                        aVar.m64314a();
                        m64218a(aVar);
                    }
                    if (j10 != 0) {
                        m64243b(aVar);
                    }
                } else {
                    if ((j11 & 16) != 0) {
                        m64267e(aVar);
                    }
                    if ((j11 & 2) != 0) {
                        aVar.m64314a();
                        m64218a(aVar);
                    }
                    if (j10 != 0) {
                        m64243b(aVar);
                    }
                }
            } else if ((j11 & 8) == 0) {
                if ((j11 & 16) != 0) {
                    m64267e(aVar);
                }
                if ((j11 & 2) != 0) {
                    aVar.m64314a();
                    m64218a(aVar);
                }
                if (j10 != 0) {
                    m64243b(aVar);
                }
            } else {
                if ((j11 & 16) != 0) {
                    m64267e(aVar);
                }
                if ((j11 & 2) != 0) {
                    aVar.m64314a();
                    m64218a(aVar);
                }
                if (j10 != 0) {
                    m64243b(aVar);
                }
            }
        }
        C11736g.m64016a(aVar);
        C11736g.m64016a(fileOutputStream);
        arrayList4 = f66654s;
        synchronized (arrayList4) {
            f66655t++;
            str5 = f66656u;
            if (str5 != null) {
                arrayList4.add(str5);
                if (arrayList4.size() > 3) {
                    arrayList4.remove(0);
                }
                if (C11739b.f66572d) {
                    JNIBridge.set(127, f66656u);
                }
                f66656u = str4;
            }
            if (C11739b.f66572d) {
                JNIBridge.set(25, f66655t);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static String m64214a(Date date) {
        return String.format(Locale.US, "%d%02d%02d%02d%02d%02d", Integer.valueOf(date.getYear() + FeatureCodes.SKY_SEG), Integer.valueOf(date.getMonth() + 1), Integer.valueOf(date.getDate()), Integer.valueOf(date.getHours()), Integer.valueOf(date.getMinutes()), Integer.valueOf(date.getSeconds()));
    }

    /* JADX INFO: renamed from: a */
    public static void m64222a(OutputStream outputStream, String str, String str2, int i10, boolean z10, boolean z11) {
        f66643h = false;
        try {
            outputStream.write(String.format(Locale.US, "$^%s`%s`%d`%d,%d^$", str, str2, Integer.valueOf(i10), Integer.valueOf(z10 ? 1 : 0), Integer.valueOf(z11 ? 1 : 0)).getBytes("UTF-8"));
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
        f66643h = true;
        m64220a(outputStream);
    }

    /* JADX INFO: renamed from: a */
    public static void m64221a(OutputStream outputStream, String str, String str2) {
        f66643h = false;
        try {
            outputStream.write(String.format(Locale.US, "$^%s`%s^$", str, str2).getBytes("UTF-8"));
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
        f66643h = true;
    }

    /* JADX INFO: renamed from: a */
    public static void m64217a(Context context) {
        try {
            if (m64201V()) {
                context.registerReceiver(new c((byte) 0), new IntentFilter("android.intent.action.ANR"), null, C11735f.m64000a(3));
            }
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64228a() {
        if (f66641f == 0) {
            f66641f = 2L;
            if (m64279h(C11739b.m64135b("logs")) == 1) {
                f66641f = 1L;
            }
        }
        return f66641f == 1;
    }

    /* JADX INFO: renamed from: a */
    private static void m64224a(Throwable th2) {
        try {
            C11730a.m63971d("DEBUG", m64215a(th2.getStackTrace(), (String) null).toString());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m64226a(Calendar calendar) {
        if (C11744g.m64373T()) {
            long timeInMillis = calendar.getTimeInMillis();
            calendar.add(5, 1);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            long timeInMillis2 = calendar.getTimeInMillis();
            long j10 = timeInMillis2 - timeInMillis;
            C11735f.m64005a(0, new RunnableC11734e(415, new Object[]{Long.valueOf(timeInMillis2)}), j10 <= 3600000 ? 1000 + j10 : 3600000L);
        }
    }

    /* JADX INFO: renamed from: a */
    public static StringBuilder m64215a(StackTraceElement[] stackTraceElementArr, String str) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            boolean z10 = str == null;
            int i11 = 0;
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                i11++;
                sb2.append("  at ");
                sb2.append(stackTraceElement.toString());
                sb2.append("\n");
                if (!z10 && stackTraceElement.getMethodName().contains(str)) {
                    sb2.delete(0, sb2.length());
                    i11 = 0;
                    z10 = true;
                }
            }
            i10 = i11;
        }
        if (i10 == 0) {
            sb2.append("  (no java stack)\n");
        }
        return sb2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64229a(ParcelFileDescriptor parcelFileDescriptor) {
        if (f66636af) {
            C11730a.m63971d("crashsdk", "Can not call setHostFd and getHostFd in the same process!");
            return false;
        }
        if (!C11739b.f66572d) {
            C11730a.m63971d("crashsdk", "Crash so is not loaded!");
            return false;
        }
        if (f66635ae != null) {
            C11730a.m63970c("crashsdk", "Has already set host fd!");
        }
        f66635ae = parcelFileDescriptor;
        int fd2 = parcelFileDescriptor.getFd();
        int iNativeCmd = (int) JNIBridge.nativeCmd(13, fd2, null, null);
        f66637ag = iNativeCmd != -1;
        return fd2 == -1 || iNativeCmd != -1;
    }
}
