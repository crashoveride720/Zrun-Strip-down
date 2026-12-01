package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.libloader.ILibLoader;
import com.baidu.p055ar.libloader.ILibLoaderPlugin;

/* JADX INFO: renamed from: com.baidu.ar.fn */
/* JADX INFO: loaded from: classes.dex */
public final class C3135fn {
    private static Object sLock = new Object();

    /* JADX INFO: renamed from: tx */
    private static volatile ILibLoader f14913tx = null;

    /* JADX INFO: renamed from: ty */
    private static boolean f14914ty = false;

    /* JADX INFO: renamed from: tz */
    private static volatile boolean f14915tz = false;

    /* JADX INFO: renamed from: a */
    public static void m13729a(ILibLoader iLibLoader) {
        synchronized (sLock) {
            f14913tx = iLibLoader;
            f14914ty = true;
        }
        f14915tz = false;
    }

    /* JADX INFO: renamed from: ef */
    private static ILibLoader m13730ef() {
        if (f14913tx == null) {
            synchronized (sLock) {
                try {
                    if (f14913tx == null) {
                        f14913tx = new C3136fo();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14913tx;
    }

    /* JADX INFO: renamed from: eg */
    public static void m13731eg() {
        f14915tz = false;
    }

    public static boolean isRegistered() {
        boolean z10;
        synchronized (sLock) {
            z10 = f14914ty;
        }
        return z10;
    }

    public static void load(Context context, ILibLoader.InterfaceC3296b interfaceC3296b) {
        if (f14915tz) {
            return;
        }
        m13730ef().load(context, interfaceC3296b);
    }

    public static void prepareCaseRes(ARType aRType, String str, String str2, ILibLoader.InterfaceC3295a interfaceC3295a) {
        if (f14915tz) {
            return;
        }
        m13730ef().prepareCaseRes(aRType, str, str2, interfaceC3295a);
    }

    public static void release() {
        f14915tz = true;
        f14914ty = false;
        if (f14913tx != null) {
            f14913tx.release();
            f14913tx = null;
        }
    }

    public static void require(String str) {
        if (f14915tz) {
            return;
        }
        m13730ef().require(str);
    }

    public static void setLibLoadPlugin(ILibLoaderPlugin iLibLoaderPlugin) {
        m13730ef().setLibLoadPlugin(iLibLoaderPlugin);
    }

    public static void setLibReadyListener(String str, ILibLoader.InterfaceC3297c interfaceC3297c) {
        m13730ef().setLibReadyListener(str, interfaceC3297c);
    }
}
