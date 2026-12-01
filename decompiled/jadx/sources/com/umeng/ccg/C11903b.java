package com.umeng.ccg;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.ccg.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11903b {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f67842a = true;

    /* JADX INFO: renamed from: b */
    private static volatile boolean f67843b = true;

    /* JADX INFO: renamed from: c */
    private static volatile boolean f67844c = true;

    /* JADX INFO: renamed from: d */
    private static volatile boolean f67845d = true;

    /* JADX INFO: renamed from: e */
    private static volatile boolean f67846e = true;

    /* JADX INFO: renamed from: g */
    private static Map<String, Boolean> f67848g = new HashMap();

    /* JADX INFO: renamed from: f */
    private static Object f67847f = new Object();

    /* JADX INFO: renamed from: a */
    public static boolean m65274a(String str) {
        boolean zBooleanValue;
        synchronized (f67847f) {
            try {
                zBooleanValue = f67848g.containsKey(str) ? f67848g.get(str).booleanValue() : true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: b */
    public static void m65275b(boolean z10) {
        synchronized (f67847f) {
            f67846e = z10;
            f67848g.put(C11902a.f67824i, Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m65277c() {
        boolean z10;
        synchronized (f67847f) {
            z10 = f67844c;
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m65278d() {
        boolean z10;
        synchronized (f67847f) {
            z10 = f67845d;
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m65276b() {
        boolean z10;
        synchronized (f67847f) {
            z10 = f67843b;
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static void m65272a(boolean z10) {
        synchronized (f67847f) {
            f67845d = z10;
            f67848g.put(C11902a.f67820e, Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65273a() {
        boolean z10;
        synchronized (f67847f) {
            z10 = f67842a;
        }
        return z10;
    }
}
