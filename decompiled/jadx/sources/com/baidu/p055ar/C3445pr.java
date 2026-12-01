package com.baidu.p055ar;

import com.baidu.p055ar.constants.HttpConstants;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import orgar.slf4j.impl.StaticLoggerBinder;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.baidu.ar.pr */
/* JADX INFO: loaded from: classes.dex */
public final class C3445pr {

    /* JADX INFO: renamed from: JU */
    static volatile int f15969JU;

    /* JADX INFO: renamed from: JV */
    static final C3457qc f15970JV = new C3457qc();

    /* JADX INFO: renamed from: JW */
    static final C3453pz f15971JW = new C3453pz();

    /* JADX INFO: renamed from: JX */
    static boolean f15972JX = C3458qd.m15073cU("slf4j.detectLoggerNameMismatch");

    /* JADX INFO: renamed from: JY */
    private static final String[] f15973JY = {"1.6", "1.7"};

    /* JADX INFO: renamed from: JZ */
    private static String f15974JZ = "orgar/slf4j/impl/StaticLoggerBinder.class";

    private C3445pr() {
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC3444pq m15028a(Class<?> cls) {
        Class<?> clsM15077km;
        InterfaceC3444pq interfaceC3444pqM15037cO = m15037cO(cls.getName());
        if (f15972JX && (clsM15077km = C3458qd.m15077km()) != null && m15032a(cls, clsM15077km)) {
            C3458qd.m15074cV(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", interfaceC3444pqM15037cO.getName(), clsM15077km.getName()));
            C3458qd.m15074cV("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return interfaceC3444pqM15037cO;
    }

    /* JADX INFO: renamed from: ak */
    private static void m15034ak(int i10) {
        C3458qd.m15074cV("A number (" + i10 + ") of logging calls during the initialization phase have been intercepted and are");
        C3458qd.m15074cV("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        C3458qd.m15074cV("See also http://www.slf4j.org/codes.html#replay");
    }

    /* JADX INFO: renamed from: b */
    private static void m15035b(Set<URL> set) {
        if (m15033a(set)) {
            C3458qd.m15074cV("Class path contains multiple SLF4J bindings.");
            Iterator<URL> it = set.iterator();
            while (it.hasNext()) {
                C3458qd.m15074cV("Found binding in [" + it.next() + "]");
            }
            C3458qd.m15074cV("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m15036c(Set<URL> set) {
        if (set == null || !m15033a(set)) {
            return;
        }
        C3458qd.m15074cV("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + "]");
    }

    /* JADX INFO: renamed from: cO */
    public static InterfaceC3444pq m15037cO(String str) {
        return m15047ka().mo15021cO(str);
    }

    /* JADX INFO: renamed from: cR */
    private static boolean m15038cR(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("orgar/slf4j/impl/StaticLoggerBinder") || str.contains("orgar.slf4j.impl.StaticLoggerBinder");
    }

    /* JADX INFO: renamed from: jS */
    private static final void m15039jS() {
        m15040jT();
        if (f15969JU == 3) {
            m15044jX();
        }
    }

    /* JADX INFO: renamed from: jT */
    private static final void m15040jT() {
        Set<URL> setM15045jY;
        try {
            if (m15046jZ()) {
                setM15045jY = null;
            } else {
                setM15045jY = m15045jY();
                m15035b(setM15045jY);
            }
            StaticLoggerBinder.getSingleton();
            f15969JU = 3;
            m15036c(setM15045jY);
            m15041jU();
            m15042jV();
            f15970JV.clear();
        } catch (Exception e10) {
            m15031a(e10);
            C3119f0.m13693a("Unexpected initialization failure", e10);
        } catch (NoClassDefFoundError e11) {
            if (!m15038cR(e11.getMessage())) {
                m15031a(e11);
                throw e11;
            }
            f15969JU = 4;
            C3458qd.m15074cV("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
            C3458qd.m15074cV("Defaulting to no-operation (NOP) logger implementation");
            C3458qd.m15074cV("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
        } catch (NoSuchMethodError e12) {
            String message = e12.getMessage();
            if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                f15969JU = 2;
                C3458qd.m15074cV("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                C3458qd.m15074cV("Your binding is version 1.5.5 or earlier.");
                C3458qd.m15074cV("Upgrade your binding to version 1.6.x.");
            }
            throw e12;
        }
    }

    /* JADX INFO: renamed from: jU */
    private static void m15041jU() {
        C3457qc c3457qc = f15970JV;
        synchronized (c3457qc) {
            try {
                c3457qc.m15070kj();
                for (C3456qb c3456qb : c3457qc.m15068kh()) {
                    c3456qb.m15062a(m15037cO(c3456qb.getName()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: jV */
    private static void m15042jV() {
        LinkedBlockingQueue<C3450pw> linkedBlockingQueueM15069ki = f15970JV.m15069ki();
        int size = linkedBlockingQueueM15069ki.size();
        ArrayList<C3450pw> arrayList = new ArrayList(128);
        int i10 = 0;
        while (linkedBlockingQueueM15069ki.drainTo(arrayList, 128) != 0) {
            for (C3450pw c3450pw : arrayList) {
                m15029a(c3450pw);
                int i11 = i10 + 1;
                if (i10 == 0) {
                    m15030a(c3450pw, size);
                }
                i10 = i11;
            }
            arrayList.clear();
        }
    }

    /* JADX INFO: renamed from: jW */
    private static void m15043jW() {
        C3458qd.m15074cV("The following set of substitute loggers may have been accessed");
        C3458qd.m15074cV("during the initialization phase. Logging calls during this");
        C3458qd.m15074cV("phase were not honored. However, subsequent logging calls to these");
        C3458qd.m15074cV("loggers will work as normally expected.");
        C3458qd.m15074cV("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    /* JADX INFO: renamed from: jX */
    private static final void m15044jX() {
        try {
            String str = StaticLoggerBinder.REQUESTED_API_VERSION;
            boolean z10 = false;
            for (String str2 : f15973JY) {
                if (str.startsWith(str2)) {
                    z10 = true;
                }
            }
            if (z10) {
                return;
            }
            C3458qd.m15074cV("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f15973JY).toString());
            C3458qd.m15074cV("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th2) {
            C3458qd.m15071c("Unexpected problem occured during version sanity check", th2);
        }
    }

    /* JADX INFO: renamed from: jY */
    public static Set<URL> m15045jY() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = C3445pr.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(f15974JZ) : classLoader.getResources(f15974JZ);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
            return linkedHashSet;
        } catch (IOException e10) {
            C3458qd.m15071c("Error getting resources from path", e10);
            return linkedHashSet;
        }
    }

    /* JADX INFO: renamed from: jZ */
    private static boolean m15046jZ() {
        String strM15072cT = C3458qd.m15072cT("java.vendor.url");
        if (strM15072cT == null) {
            return false;
        }
        return strM15072cT.toLowerCase().contains(HttpConstants.OS_TYPE_VALUE);
    }

    /* JADX INFO: renamed from: ka */
    public static InterfaceC3443pp m15047ka() {
        if (f15969JU == 0) {
            synchronized (C3445pr.class) {
                try {
                    if (f15969JU == 0) {
                        f15969JU = 1;
                        m15039jS();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        int i10 = f15969JU;
        if (i10 == 1) {
            return f15970JV;
        }
        if (i10 == 2) {
            C18248r0.m88772a("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
            return null;
        }
        if (i10 == 3) {
            return StaticLoggerBinder.getSingleton().getLoggerFactory();
        }
        if (i10 == 4) {
            return f15971JW;
        }
        C18248r0.m88772a("Unreachable code");
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static void m15029a(C3450pw c3450pw) {
        if (c3450pw == null) {
            return;
        }
        C3456qb c3456qbM15056kb = c3450pw.m15056kb();
        String name = c3456qbM15056kb.getName();
        if (c3456qbM15056kb.m15066kf()) {
            C18248r0.m88772a("Delegate logger cannot be null at this state.");
        } else {
            if (c3456qbM15056kb.m15067kg()) {
                return;
            }
            if (c3456qbM15056kb.m15065ke()) {
                c3456qbM15056kb.m15063a(c3450pw);
            } else {
                C3458qd.m15074cV(name);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m15030a(C3450pw c3450pw, int i10) {
        if (c3450pw.m15056kb().m15065ke()) {
            m15034ak(i10);
        } else {
            if (c3450pw.m15056kb().m15067kg()) {
                return;
            }
            m15043jW();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m15031a(Throwable th2) {
        f15969JU = 2;
        C3458qd.m15071c("Failed to instantiate SLF4J LoggerFactory", th2);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m15032a(Class<?> cls, Class<?> cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m15033a(Set<URL> set) {
        return set.size() > 1;
    }
}
