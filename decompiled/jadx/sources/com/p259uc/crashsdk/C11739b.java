package com.p259uc.crashsdk;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.util.Log;
import com.baidu.p057b.p058a.C3531m;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.p259uc.crashsdk.p260a.C11730a;
import com.p259uc.crashsdk.p260a.C11735f;
import com.p259uc.crashsdk.p260a.C11736g;
import com.p259uc.crashsdk.p260a.C11737h;
import com.p259uc.crashsdk.p260a.RunnableC11734e;
import com.qix.library.command.CommandCode;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.uc.crashsdk.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11739b {

    /* JADX INFO: renamed from: A */
    private static boolean f66532A = false;

    /* JADX INFO: renamed from: B */
    private static boolean f66533B = false;

    /* JADX INFO: renamed from: C */
    private static boolean f66534C = false;

    /* JADX INFO: renamed from: D */
    private static boolean f66535D = false;

    /* JADX INFO: renamed from: E */
    private static boolean f66536E = false;

    /* JADX INFO: renamed from: F */
    private static boolean f66537F = false;

    /* JADX INFO: renamed from: H */
    private static String f66539H = null;

    /* JADX INFO: renamed from: I */
    private static int f66540I = 0;

    /* JADX INFO: renamed from: J */
    private static boolean f66541J = false;

    /* JADX INFO: renamed from: K */
    private static boolean f66542K = false;

    /* JADX INFO: renamed from: L */
    private static boolean f66543L = true;

    /* JADX INFO: renamed from: M */
    private static RandomAccessFile f66544M = null;

    /* JADX INFO: renamed from: N */
    private static boolean f66545N = false;

    /* JADX INFO: renamed from: P */
    private static String f66547P = null;

    /* JADX INFO: renamed from: Q */
    private static boolean f66548Q = false;

    /* JADX INFO: renamed from: R */
    private static volatile Object[] f66549R = null;

    /* JADX INFO: renamed from: a */
    public static boolean f66558a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f66570b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f66571c = false;

    /* JADX INFO: renamed from: d */
    public static boolean f66572d = false;

    /* JADX INFO: renamed from: f */
    public static boolean f66574f = false;

    /* JADX INFO: renamed from: g */
    public static boolean f66575g = true;

    /* JADX INFO: renamed from: h */
    public static boolean f66576h = false;

    /* JADX INFO: renamed from: i */
    static final /* synthetic */ boolean f66577i = true;

    /* JADX INFO: renamed from: j */
    private static String f66578j = null;

    /* JADX INFO: renamed from: k */
    private static String f66579k = null;

    /* JADX INFO: renamed from: l */
    private static String f66580l = null;

    /* JADX INFO: renamed from: m */
    private static String f66581m = null;

    /* JADX INFO: renamed from: n */
    private static String f66582n = null;

    /* JADX INFO: renamed from: o */
    private static String f66583o = null;

    /* JADX INFO: renamed from: p */
    private static String f66584p = null;

    /* JADX INFO: renamed from: q */
    private static String f66585q = null;

    /* JADX INFO: renamed from: r */
    private static String f66586r = null;

    /* JADX INFO: renamed from: s */
    private static String f66587s = null;

    /* JADX INFO: renamed from: t */
    private static String f66588t = null;

    /* JADX INFO: renamed from: u */
    private static String f66589u = null;

    /* JADX INFO: renamed from: v */
    private static String f66590v = null;

    /* JADX INFO: renamed from: w */
    private static String f66591w = null;

    /* JADX INFO: renamed from: x */
    private static boolean f66592x = false;

    /* JADX INFO: renamed from: y */
    private static boolean f66593y = false;

    /* JADX INFO: renamed from: z */
    private static volatile boolean f66594z = false;

    /* JADX INFO: renamed from: e */
    public static final Object f66573e = new Object();

    /* JADX INFO: renamed from: G */
    private static final Object f66538G = new Object();

    /* JADX INFO: renamed from: O */
    private static final Object f66546O = new Object();

    /* JADX INFO: renamed from: S */
    private static Runnable f66550S = new RunnableC11734e(101);

    /* JADX INFO: renamed from: T */
    private static boolean f66551T = false;

    /* JADX INFO: renamed from: U */
    private static long f66552U = 0;

    /* JADX INFO: renamed from: V */
    private static final Object f66553V = new Object();

    /* JADX INFO: renamed from: W */
    private static long f66554W = 0;

    /* JADX INFO: renamed from: X */
    private static boolean f66555X = false;

    /* JADX INFO: renamed from: Y */
    private static boolean f66556Y = false;

    /* JADX INFO: renamed from: Z */
    private static boolean f66557Z = false;

    /* JADX INFO: renamed from: aa */
    private static long f66559aa = 0;

    /* JADX INFO: renamed from: ab */
    private static final WeakHashMap<Activity, Integer> f66560ab = new WeakHashMap<>();

    /* JADX INFO: renamed from: ac */
    private static boolean f66561ac = false;

    /* JADX INFO: renamed from: ad */
    private static String f66562ad = null;

    /* JADX INFO: renamed from: ae */
    private static boolean f66563ae = false;

    /* JADX INFO: renamed from: af */
    private static boolean f66564af = false;

    /* JADX INFO: renamed from: ag */
    private static boolean f66565ag = false;

    /* JADX INFO: renamed from: ah */
    private static boolean f66566ah = false;

    /* JADX INFO: renamed from: ai */
    private static boolean f66567ai = false;

    /* JADX INFO: renamed from: aj */
    private static final Object f66568aj = new Object();

    /* JADX INFO: renamed from: ak */
    private static PendingIntent f66569ak = null;

    /* JADX INFO: renamed from: A */
    public static boolean m64095A() {
        return f66556Y || !m64132ad();
    }

    /* JADX INFO: renamed from: B */
    public static boolean m64096B() {
        return f66556Y && !f66592x;
    }

    /* JADX INFO: renamed from: C */
    public static void m64097C() {
        C11735f.m64004a(2, new RunnableC11734e(100));
    }

    /* JADX INFO: renamed from: D */
    public static void m64098D() {
        String str;
        if (!f66572d || (str = f66562ad) == null) {
            return;
        }
        JNIBridge.set(129, str);
    }

    /* JADX INFO: renamed from: E */
    public static String m64099E() {
        String str = f66562ad;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m64100F() {
        if (!f66563ae) {
            if (!C11736g.m64023a(C11729a.f66452a) && C11729a.f66452a.equals(C11742e.m64280h())) {
                f66564af = true;
                if (f66572d) {
                    JNIBridge.set(2, true);
                }
            }
            f66563ae = true;
        }
        return f66564af;
    }

    /* JADX INFO: renamed from: G */
    public static void m64101G() {
        f66565ag = true;
        if (f66572d) {
            JNIBridge.set(34, true);
        }
    }

    /* JADX INFO: renamed from: H */
    public static boolean m64102H() {
        return f66565ag;
    }

    /* JADX INFO: renamed from: I */
    public static int m64103I() {
        boolean zM64115U = m64115U();
        if (m64161t()) {
            return zM64115U ? 3 : 6;
        }
        if (m64160s()) {
            return zM64115U ? 2 : 5;
        }
        return zM64115U ? 4 : 1;
    }

    /* JADX INFO: renamed from: J */
    public static int m64104J() {
        boolean zM64116V = m64116V();
        boolean zM64117W = m64117W();
        boolean zM64118X = m64118X();
        if (m64161t()) {
            if (zM64116V) {
                return 12;
            }
            if (zM64117W) {
                return 14;
            }
            return zM64118X ? 16 : 98;
        }
        if (!m64160s()) {
            return 1;
        }
        if (zM64116V) {
            return 11;
        }
        if (zM64117W) {
            return 13;
        }
        return zM64118X ? 15 : 97;
    }

    /* JADX INFO: renamed from: K */
    public static void m64105K() {
        if (f66572d) {
            JNIBridge.nativeSet(27, f66540I, "12", null);
            JNIBridge.set(30, f66543L);
        }
    }

    /* JADX INFO: renamed from: L */
    public static boolean m64106L() {
        if (!f66567ai) {
            synchronized (f66568aj) {
                try {
                    if (!f66567ai) {
                        f66566ah = m64133ae();
                        f66567ai = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f66566ah;
    }

    /* JADX INFO: renamed from: M */
    public static void m64107M() {
        if (C11742e.m64185F() || m64106L() || f66569ak != null || C11744g.m64402h() < 0) {
            return;
        }
        try {
            Context contextM64009a = C11736g.m64009a();
            Intent launchIntentForPackage = contextM64009a.getPackageManager().getLaunchIntentForPackage(contextM64009a.getPackageName());
            launchIntentForPackage.addFlags(335544320);
            f66569ak = PendingIntent.getActivity(contextM64009a, 0, launchIntentForPackage, 0);
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
    }

    /* JADX INFO: renamed from: N */
    public static boolean m64108N() {
        if (f66569ak == null) {
            C11730a.m63968b("Restart intent is null!");
            return false;
        }
        try {
            C11730a.m63966a("crashsdk", "restarting ...");
            ((AlarmManager) C11736g.m64009a().getSystemService("alarm")).set(1, System.currentTimeMillis() + 200, f66569ak);
            return true;
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ boolean m64109O() {
        f66561ac = true;
        return true;
    }

    /* JADX INFO: renamed from: Q */
    private static String m64111Q() {
        if (f66578j == null) {
            f66578j = m64142d("ss");
        }
        return f66578j;
    }

    /* JADX INFO: renamed from: R */
    private static String m64112R() {
        if (f66580l == null) {
            f66580l = m64142d("ctn");
        }
        return f66580l;
    }

    /* JADX INFO: renamed from: S */
    private static String m64113S() {
        if (f66581m == null) {
            f66581m = m64142d("cta");
        }
        return f66581m;
    }

    /* JADX INFO: renamed from: T */
    private static void m64114T() {
        if (f66594z || f66593y) {
            return;
        }
        synchronized (f66538G) {
            try {
                if (f66594z) {
                    return;
                }
                m64146f(C11744g.m64377X());
                String strM64157p = m64157p();
                File file = new File(m64134b());
                File file2 = new File(m64112R());
                f66532A = "f".equals(strM64157p);
                f66533B = "b".equals(strM64157p);
                f66535D = file.exists();
                boolean zExists = file2.exists();
                f66536E = zExists;
                boolean z10 = f66535D || zExists;
                f66534C = z10;
                if (!z10 && (f66532A || f66533B)) {
                    boolean zM64159r = m64159r();
                    f66537F = zM64159r;
                    f66534C = zM64159r;
                }
                try {
                    if (m64167z()) {
                        m64120Z();
                    }
                } catch (Throwable th2) {
                    C11736g.m64018a(th2);
                }
                f66594z = true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: U */
    private static boolean m64115U() {
        m64114T();
        return f66534C;
    }

    /* JADX INFO: renamed from: V */
    private static boolean m64116V() {
        m64114T();
        return f66535D;
    }

    /* JADX INFO: renamed from: W */
    private static boolean m64117W() {
        m64114T();
        return f66536E;
    }

    /* JADX INFO: renamed from: X */
    private static boolean m64118X() {
        m64114T();
        return f66537F;
    }

    /* JADX INFO: renamed from: Y */
    private static void m64119Y() {
        if (f66572d) {
            JNIBridge.set(26, f66592x);
        }
    }

    /* JADX INFO: renamed from: Z */
    private static void m64120Z() {
        if (!f66551T) {
            f66551T = true;
            try {
                new File(m64134b()).delete();
            } catch (Throwable th2) {
                C11736g.m64018a(th2);
            }
            try {
                new File(m64112R()).delete();
            } catch (Throwable th3) {
                C11736g.m64018a(th3);
            }
            try {
                if (f66572d) {
                    JNIBridge.cmd(16);
                } else {
                    new File(m64113S()).delete();
                }
            } catch (Throwable th4) {
                C11736g.m64018a(th4);
            }
        }
        Object[] objArrM64130ab = m64130ab();
        if (!objArrM64130ab[0].equals(f66547P) && f66549R == null) {
            m64126a(objArrM64130ab);
        } else {
            f66548Q = true;
            m64129aa();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64124a(int i10) {
        Object objM64121a;
        Activity activity;
        int i11;
        boolean z10 = false;
        switch (i10) {
            case 100:
                Object objM64131ac = m64131ac();
                if (objM64131ac == null || (objM64121a = m64121a(objM64131ac, (Class<?>) null, "mActivities")) == null) {
                    return;
                }
                try {
                    Iterator it = ((Map) objM64121a).entrySet().iterator();
                    boolean z11 = false;
                    while (it.hasNext()) {
                        Object value = ((Map.Entry) it.next()).getValue();
                        if (value != null && (activity = (Activity) m64121a(value, (Class<?>) null, "activity")) != null) {
                            boolean zBooleanValue = ((Boolean) m64121a(value, (Class<?>) null, "paused")).booleanValue();
                            boolean zBooleanValue2 = ((Boolean) m64121a(value, (Class<?>) null, "stopped")).booleanValue();
                            WeakHashMap<Activity, Integer> weakHashMap = f66560ab;
                            synchronized (weakHashMap) {
                                if (zBooleanValue || zBooleanValue2) {
                                    i11 = 2;
                                } else {
                                    i11 = 1;
                                    z11 = true;
                                }
                                weakHashMap.put(activity, Integer.valueOf(i11));
                                break;
                            }
                        }
                        z10 = true;
                    }
                    if (z10) {
                        m64138b(z11);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    C11736g.m64018a(th2);
                    return;
                }
            case 101:
                try {
                    boolean zExists = new File(m64111Q()).exists();
                    f66545N = !zExists;
                    if (!zExists || f66548Q) {
                        m64126a(m64130ab());
                        f66548Q = false;
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    C11736g.m64018a(th3);
                    return;
                }
            case 102:
                C11735f.m64004a(1, new RunnableC11734e(103));
                return;
            case 103:
                try {
                    C11736g.m64020a(new File(m64113S()));
                    return;
                } catch (Throwable th4) {
                    C11736g.m64018a(th4);
                    return;
                }
            case 104:
                C11737h.m64073d();
                C11743f.m64329a(102);
                if (m64100F()) {
                    C11742e.m64182C();
                    return;
                }
                return;
            default:
                if (f66577i) {
                    return;
                }
                C3531m.m15300a();
                return;
        }
    }

    /* JADX INFO: renamed from: aa */
    private static void m64129aa() {
        if (!C11735f.m64007b(f66550S)) {
            C11735f.m64004a(1, f66550S);
            return;
        }
        Object[] objArr = f66549R;
        if (objArr == null || !m64130ab()[0].equals(objArr[0])) {
            C11735f.m64003a(f66550S);
            C11735f.m64004a(1, f66550S);
        }
    }

    /* JADX INFO: renamed from: ab */
    private static Object[] m64130ab() {
        synchronized (f66553V) {
            try {
                long j10 = f66554W + 1;
                f66554W = j10;
                if (f66592x) {
                    return new Object[]{"e", Long.valueOf(j10)};
                }
                if (m64096B()) {
                    return new Object[]{"f", Long.valueOf(f66554W)};
                }
                return new Object[]{"b", Long.valueOf(f66554W)};
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: ac */
    private static Object m64131ac() {
        Object objM64121a;
        Object objM64121a2 = m64121a((Application) C11736g.m64009a(), (Class<?>) Application.class, "mLoadedApk");
        if (objM64121a2 != null && (objM64121a = m64121a(objM64121a2, (Class<?>) null, "mActivityThread")) != null) {
            return objM64121a;
        }
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", null);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return declaredMethod.invoke(null, null);
            }
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ad */
    private static boolean m64132ad() {
        String strM64010a = C11736g.m64010a(new File("/proc/self/cgroup"), 512, false);
        if (C11736g.m64023a(strM64010a)) {
            return false;
        }
        return strM64010a.contains("/bg_non_interactive") || strM64010a.contains("/background");
    }

    /* JADX INFO: renamed from: ae */
    private static boolean m64133ae() {
        try {
            Method declaredMethod = Process.class.getDeclaredMethod("isIsolated", null);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, null);
                if (objInvoke != null && (objInvoke instanceof Boolean)) {
                    return ((Boolean) objInvoke).booleanValue();
                }
            }
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
        }
        int iMyUid = Process.myUid() % ComplexPt.TEN_THOUSAND;
        return iMyUid >= 99000 && iMyUid <= 99999;
    }

    /* JADX INFO: renamed from: b */
    public static void m64138b(boolean z10) {
        if (C11742e.m64305u()) {
            return;
        }
        if (z10 && f66592x) {
            if (C11744g.m64369P()) {
                Log.v("crashsdk", "setForeground, reset sExited to false!!!");
            }
            f66592x = false;
            m64119Y();
        }
        boolean z11 = C11742e.m64185F() || m64106L();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f66555X && !f66556Y && z10) {
            long j10 = f66559aa;
            if (j10 != 0 && !z11 && jCurrentTimeMillis - j10 > 1800000) {
                C11735f.m64005a(1, new RunnableC11734e(104), 1000L);
            }
        }
        f66559aa = jCurrentTimeMillis;
        f66556Y = z10;
        if (z10) {
            f66555X = true;
        }
        if (f66572d) {
            JNIBridge.nativeSetForeground(z10);
        }
        if (f66592x || z11) {
            return;
        }
        m64114T();
        m64120Z();
        if (z10) {
            C11729a.m63944a(false);
            if (!f66557Z) {
                C11742e.m64181B();
                f66557Z = true;
            }
        }
        if (!f66545N) {
            m64129aa();
        }
        C11742e.m64256c(z10);
    }

    /* JADX INFO: renamed from: c */
    public static String m64139c() {
        if (f66582n == null) {
            f66582n = m64142d("st");
        }
        return f66582n;
    }

    /* JADX INFO: renamed from: d */
    private static String m64142d(String str) {
        return C11744g.m64377X() + m64122a() + "." + str;
    }

    /* JADX INFO: renamed from: e */
    private static File[] m64145e(String str) {
        if (!f66577i && str.length() <= 0) {
            C3531m.m15300a();
            return null;
        }
        File[] fileArrListFiles = new File(C11744g.m64377X()).listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.getPath().endsWith(str)) {
                arrayList.add(file);
            }
        }
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }

    /* JADX INFO: renamed from: f */
    private static boolean m64146f(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.isDirectory()) {
            return true;
        }
        C11730a.m63967a("crashsdk", "Crash log directory was placed by a file!", null);
        if (!file.delete()) {
            return false;
        }
        file.mkdirs();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static String m64148g() {
        if (f66590v == null) {
            f66590v = m64142d("bati");
        }
        return f66590v;
    }

    /* JADX INFO: renamed from: h */
    public static String m64149h() {
        if (f66591w == null) {
            f66591w = m64142d("hdr");
        }
        return f66591w;
    }

    /* JADX INFO: renamed from: i */
    public static String m64150i() {
        if (f66585q == null) {
            f66585q = C11744g.m64377X() + "up";
        }
        return f66585q;
    }

    /* JADX INFO: renamed from: j */
    public static String m64151j() {
        if (f66586r == null) {
            f66586r = C11744g.m64377X() + "authu";
        }
        return f66586r;
    }

    /* JADX INFO: renamed from: k */
    public static String m64152k() {
        if (f66587s == null) {
            f66587s = C11744g.m64377X() + "statu";
        }
        return f66587s;
    }

    /* JADX INFO: renamed from: l */
    public static String m64153l() {
        if (f66588t == null) {
            f66588t = C11744g.m64377X() + "poli";
        }
        return f66588t;
    }

    /* JADX INFO: renamed from: m */
    public static String m64154m() {
        if (f66589u == null) {
            f66589u = C11744g.m64377X() + "ver";
        }
        return f66589u;
    }

    /* JADX INFO: renamed from: n */
    public static String m64155n() {
        return C11744g.m64377X() + "bvu";
    }

    /* JADX INFO: renamed from: o */
    public static String m64156o() {
        return C11744g.m64377X() + "fds";
    }

    /* JADX INFO: renamed from: p */
    public static String m64157p() {
        return C11736g.m64010a(new File(m64111Q()), 8, false);
    }

    /* JADX INFO: renamed from: q */
    public static boolean m64158q() {
        return f66593y;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m64159r() {
        if (!f66541J) {
            if (f66572d) {
                f66542K = JNIBridge.cmd(15) == 1;
            } else {
                f66542K = new File(m64113S()).exists();
            }
            f66541J = true;
        }
        return f66542K;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m64160s() {
        m64114T();
        return f66532A;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m64161t() {
        m64114T();
        return f66533B;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m64162u() {
        return f66592x;
    }

    /* JADX INFO: renamed from: v */
    public static void m64163v() {
        boolean z10;
        m64146f(C11744g.m64377X());
        f66593y = true;
        f66532A = false;
        f66533B = false;
        f66534C = false;
        f66535D = false;
        f66536E = false;
        f66537F = false;
        String[] strArr = {".st", ".wa", ".callback", ".ctn", ".ctj", ".cta", ".signal"};
        String[] strArr2 = {"up", "authu", "statu", "poli"};
        File[] fileArrListFiles = new File(C11744g.m64377X()).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                int i10 = 0;
                while (true) {
                    if (i10 >= 7) {
                        z10 = false;
                        break;
                    } else {
                        if (name.endsWith(strArr[i10])) {
                            z10 = true;
                            break;
                        }
                        i10++;
                    }
                }
                if (!z10) {
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (name.equals(strArr2[i11])) {
                            z10 = true;
                            break;
                        }
                    }
                }
                if (z10) {
                    C11730a.m63966a("crashsdk", "delete file: " + file.getPath());
                    C11736g.m64020a(file);
                }
            }
        }
        m64120Z();
    }

    /* JADX INFO: renamed from: w */
    public static void m64164w() {
        if (f66592x) {
            return;
        }
        f66592x = true;
        if (m64106L() || C11742e.m64305u()) {
            return;
        }
        m64146f(C11744g.m64377X());
        m64119Y();
        m64120Z();
    }

    /* JADX INFO: renamed from: x */
    public static boolean m64165x() {
        return m64146f(C11744g.m64377X());
    }

    /* JADX INFO: renamed from: y */
    public static boolean m64166y() {
        return m64146f(C11744g.m64378Y());
    }

    /* JADX INFO: renamed from: z */
    public static boolean m64167z() {
        return f66555X || !m64132ad();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m64141c(int i10) {
        return (i10 & f66540I) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static File[] m64143d() {
        return m64145e(".st");
    }

    /* JADX INFO: renamed from: f */
    public static File[] m64147f() {
        return m64145e(".stcb");
    }

    /* JADX INFO: renamed from: e */
    public static String m64144e() {
        if (f66583o == null) {
            f66583o = m64142d("stcb");
        }
        return f66583o;
    }

    /* JADX INFO: renamed from: b */
    public static String m64135b(String str) {
        return "debug.crs." + str;
    }

    /* JADX INFO: renamed from: b */
    public static String m64134b() {
        if (f66579k == null) {
            f66579k = m64142d("ctj");
        }
        return f66579k;
    }

    /* JADX INFO: renamed from: b */
    public static void m64136b(int i10) {
        f66540I = i10;
        m64105K();
    }

    /* JADX INFO: renamed from: b */
    public static void m64137b(Context context) {
        long j10;
        boolean z10;
        C11730a.m63965a("Restart APP");
        if (context == null) {
            return;
        }
        if (f66584p == null) {
            f66584p = m64142d("rt");
        }
        File file = new File(f66584p);
        try {
            j10 = Long.parseLong(C11736g.m64033d(file));
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            j10 = -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (C11744g.m64402h() < 0 || (j10 > 0 && jCurrentTimeMillis - j10 <= C11744g.m64402h())) {
            z10 = false;
        } else {
            m64146f(C11744g.m64377X());
            C11736g.m64021a(file, String.valueOf(jCurrentTimeMillis));
            z10 = true;
        }
        C11730a.m63965a("lastTime: " + j10 + ", currentTime: " + jCurrentTimeMillis + ", needRestart: " + z10);
        if (z10) {
            try {
                C11741d.m64175a(true);
            } catch (Throwable th3) {
                C11736g.m64018a(th3);
            }
            m64108N();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m64123a(String str) {
        if (str == null || str.length() <= 0 || !str.endsWith(".st")) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(".st");
        if (!f66577i && iLastIndexOf < 0) {
            C3531m.m15300a();
            return null;
        }
        String strSubstring = str.substring(0, iLastIndexOf);
        if (strSubstring.length() <= 0) {
            return null;
        }
        return strSubstring.concat(".stcb");
    }

    /* JADX INFO: renamed from: a */
    public static void m64125a(boolean z10) {
        f66543L = z10;
        if (f66572d) {
            JNIBridge.set(30, z10);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m64126a(Object[] objArr) {
        f66549R = objArr;
        synchronized (f66546O) {
            try {
                String str = (String) objArr[0];
                Long l10 = (Long) objArr[1];
                long jLongValue = l10.longValue();
                if (jLongValue < f66552U) {
                    C11730a.m63970c("crashsdk", String.format(Locale.US, "Update state generation %d, last is: %d", l10, Long.valueOf(f66552U)));
                    return;
                }
                f66552U = jLongValue;
                String strM64111Q = m64111Q();
                if (f66572d) {
                    RandomAccessFile randomAccessFile = f66544M;
                    if (randomAccessFile != null) {
                        C11736g.m64016a(randomAccessFile);
                        f66544M = null;
                    }
                    boolean zNativeChangeState = JNIBridge.nativeChangeState(strM64111Q, str, f66545N);
                    f66545N = false;
                    if (!zNativeChangeState) {
                        C11730a.m63968b("write state failed: " + str);
                    }
                } else {
                    RandomAccessFile randomAccessFile2 = f66544M;
                    if (randomAccessFile2 == null || f66545N) {
                        if (randomAccessFile2 != null) {
                            C11736g.m64016a(randomAccessFile2);
                            f66544M = null;
                        }
                        try {
                            RandomAccessFile randomAccessFile3 = new RandomAccessFile(strM64111Q, "rw");
                            f66544M = randomAccessFile3;
                            randomAccessFile3.seek(0L);
                            f66545N = false;
                        } catch (Exception e10) {
                            C11736g.m64018a(e10);
                        }
                    }
                    try {
                        f66544M.write(str.getBytes());
                        f66544M.seek(0L);
                    } catch (Exception e11) {
                        C11736g.m64018a(e11);
                    }
                }
                f66547P = str;
                f66549R = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64127a(Context context) {
        try {
            ((Application) context).registerActivityLifecycleCallbacks(new C11740c());
            if (!C11744g.m64366M()) {
                return true;
            }
            m64097C();
            return true;
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m64122a() {
        String str = f66539H;
        if (str != null) {
            return str;
        }
        String strM64280h = C11742e.m64280h();
        if (C11736g.m64023a(strM64280h)) {
            f66539H = "LLUN";
        } else {
            int i10 = 0;
            if (strM64280h.length() > 48) {
                int length = strM64280h.length() - 48;
                strM64280h = strM64280h.substring(0, 48);
                i10 = length;
            }
            StringBuilder sb2 = new StringBuilder();
            byte[] bytes = strM64280h.getBytes();
            for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                byte b10 = bytes[length2];
                if (b10 == 46) {
                    sb2.append('0');
                } else if (b10 == 58) {
                    sb2.append('1');
                } else if (b10 >= 97 && b10 <= 122) {
                    sb2.append((char) (b10 + CommandCode.COMMAND_RET_CHATAI));
                } else if (b10 >= 65 && b10 <= 90) {
                    sb2.append((char) b10);
                } else if (b10 >= 48 && b10 <= 57) {
                    sb2.append((char) b10);
                } else {
                    sb2.append('2');
                }
            }
            if (i10 > 0) {
                sb2.append(String.valueOf(i10));
            }
            f66539H = sb2.toString();
        }
        return f66539H;
    }

    /* JADX INFO: renamed from: a */
    private static Object m64121a(Object obj, Class<?> cls, String str) {
        if (obj == null) {
            return null;
        }
        if (cls == null) {
            cls = obj.getClass();
        }
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Throwable th2) {
            C11736g.m64018a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64128a(Object obj, String str, RunnableC11734e runnableC11734e) {
        FileChannel channel;
        boolean zM63999a;
        synchronized (obj) {
            FileChannel fileChannel = null;
            fileLockLock = null;
            FileLock fileLockLock = null;
            FileChannel fileChannel2 = null;
            boolean zM63999a2 = false;
            if (f66572d) {
                int iNativeOpenFile = JNIBridge.nativeOpenFile(str);
                if (iNativeOpenFile < 0) {
                    C11730a.m63967a("crashsdk", "Can not open file: " + str, null);
                    return false;
                }
                try {
                    boolean zNativeLockFile = JNIBridge.nativeLockFile(iNativeOpenFile, true);
                    try {
                        zM63999a = runnableC11734e.m63999a();
                        if (zNativeLockFile) {
                            JNIBridge.nativeLockFile(iNativeOpenFile, false);
                        }
                        JNIBridge.nativeCloseFile(iNativeOpenFile);
                        return zM63999a;
                    } catch (Throwable th2) {
                        if (zNativeLockFile) {
                            JNIBridge.nativeLockFile(iNativeOpenFile, false);
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    JNIBridge.nativeCloseFile(iNativeOpenFile);
                    throw th3;
                }
            }
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e10) {
                    C11736g.m64018a(e10);
                }
            }
            try {
                try {
                    channel = new RandomAccessFile(file, "rw").getChannel();
                } catch (Throwable th4) {
                    th = th4;
                    C11736g.m64016a(fileChannel2);
                    throw th;
                }
            } catch (Exception e11) {
                try {
                    C11736g.m64018a(e11);
                    channel = null;
                } catch (Exception e12) {
                    e = e12;
                    C11736g.m64018a(e);
                    C11736g.m64016a(fileChannel);
                    zM63999a = zM63999a2;
                    return zM63999a;
                }
            }
            if (channel != null) {
                try {
                    try {
                        fileLockLock = channel.lock();
                    } catch (Exception e13) {
                        try {
                            C11736g.m64018a(e13);
                        } catch (Exception e14) {
                            e = e14;
                            fileChannel = channel;
                            C11736g.m64018a(e);
                            C11736g.m64016a(fileChannel);
                        }
                    }
                } catch (Throwable th5) {
                    fileChannel2 = channel;
                    th = th5;
                    C11736g.m64016a(fileChannel2);
                    throw th;
                }
            }
            try {
                zM63999a2 = runnableC11734e.m63999a();
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception e15) {
                        C11736g.m64018a(e15);
                    }
                }
                C11736g.m64016a(channel);
                zM63999a = zM63999a2;
                return zM63999a;
            } catch (Throwable th6) {
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception e16) {
                        C11736g.m64018a(e16);
                    }
                }
                throw th6;
            }
        }
    }
}
