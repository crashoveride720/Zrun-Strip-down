package com.baidu.platform.comapi;

import android.app.Application;
import android.content.Context;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.p233vi.VIContext;
import com.baidu.platform.comapi.resource.C7685b;
import com.baidu.platform.comapi.resource.ResourceList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class JNIInitializer {

    /* JADX INFO: renamed from: d */
    private static Context f36401d;

    /* JADX INFO: renamed from: e */
    private static C7567a f36402e;

    /* JADX INFO: renamed from: g */
    private static boolean f36404g;

    /* JADX INFO: renamed from: h */
    private static boolean f36405h;

    /* JADX INFO: renamed from: i */
    private static boolean f36406i;

    /* JADX INFO: renamed from: j */
    private static boolean f36407j;

    /* JADX INFO: renamed from: a */
    private static final AtomicBoolean f36398a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    private static final AtomicBoolean f36399b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    private static final AtomicBoolean f36400c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    private static final CountDownLatch f36403f = new CountDownLatch(1);

    public static void attach(Application application, boolean z10, boolean z11, boolean z12, boolean z13) {
        if (application == null) {
            C3552j.m15396a("BDMapSDKException: Application Context is null");
            return;
        }
        f36404g = z10;
        f36405h = z11;
        f36406i = z12;
        f36407j = z13;
        if (f36401d == null) {
            f36401d = application;
        }
        VIContext.init(application);
    }

    public static void destroy() {
        f36402e.m40216a();
        f36398a.set(false);
    }

    public static Context getCachedContext() {
        return f36401d;
    }

    public static CountDownLatch getResourceDoneLatch() {
        return f36403f;
    }

    public static void initEngine() {
        while (true) {
            AtomicBoolean atomicBoolean = f36398a;
            boolean z10 = atomicBoolean.get();
            if (z10) {
                return;
            }
            if (atomicBoolean.compareAndSet(z10, true)) {
                C7567a c7567a = new C7567a();
                f36402e = c7567a;
                if (!c7567a.m40217a(f36401d)) {
                    C3552j.m15396a("BDMapSDKException: engine init failed");
                    return;
                }
            }
        }
    }

    public static void initEngineResource(ResourceList resourceList) {
        while (true) {
            AtomicBoolean atomicBoolean = f36400c;
            boolean z10 = atomicBoolean.get();
            if (z10) {
                return;
            }
            if (atomicBoolean.compareAndSet(z10, true)) {
                if (resourceList != null) {
                    try {
                        C7685b.f37227a.m40955a(resourceList);
                    } catch (Throwable th2) {
                        f36403f.countDown();
                        throw th2;
                    }
                }
                f36403f.countDown();
            }
        }
    }

    public static void initLongLink() {
        while (true) {
            AtomicBoolean atomicBoolean = f36399b;
            boolean z10 = atomicBoolean.get();
            if (z10) {
                return;
            }
            if (atomicBoolean.compareAndSet(z10, true)) {
                C7567a c7567a = f36402e;
                if (c7567a == null) {
                    C3552j.m15396a("engine must init first");
                    return;
                } else if (!c7567a.m40219b(f36401d)) {
                    C3552j.m15396a("longlink init failed");
                    return;
                }
            }
        }
    }

    public static boolean isBaseLineRelease() {
        return f36407j;
    }

    public static boolean isDebug() {
        return f36405h;
    }

    public static boolean isInited() {
        return f36398a.get();
    }

    public static boolean isMainProcess() {
        return f36404g;
    }

    public static boolean isResourceInited() {
        return f36400c.get();
    }

    public static boolean isUserTest() {
        return f36406i;
    }
}
