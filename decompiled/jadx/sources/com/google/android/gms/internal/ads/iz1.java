package com.google.android.gms.internal.ads;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class iz1 {
    /* JADX INFO: renamed from: a */
    public static boolean m50985a(Context context) throws hy1 {
        return m50990f("EGL_EXT_protected_content");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m50986b() throws hy1 {
        return m50990f("EGL_KHR_surfaceless_context");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m50987c(int i10) throws hy1 {
        if (i10 == 6) {
            return m50988d();
        }
        if (i10 == 7) {
            return m50990f("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m50988d() throws hy1 {
        return Build.VERSION.SDK_INT >= 33 && m50990f("EGL_EXT_gl_colorspace_bt2020_pq");
    }

    /* JADX INFO: renamed from: e */
    public static void m50989e(boolean z10, String str) throws hy1 {
        if (!z10) {
            throw new hy1(str, m94.m52735r());
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m50990f(String str) throws hy1 {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        m50989e(!eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY), "No EGL display.");
        m50989e(EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0), "Error in eglInitialize.");
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            String strEglQueryString = EGL14.eglQueryString(eGLDisplayEglGetDisplay, 12373);
            return strEglQueryString != null && strEglQueryString.contains(str);
        }
        throw new hy1("Error in getDefaultEglDisplay, error code: 0x".concat(String.valueOf(Integer.toHexString(iEglGetError))), m94.m52736s(Integer.valueOf(iEglGetError)));
    }
}
