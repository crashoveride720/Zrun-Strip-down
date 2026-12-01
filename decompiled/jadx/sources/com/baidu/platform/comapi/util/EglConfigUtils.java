package com.baidu.platform.comapi.util;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes3.dex */
public class EglConfigUtils {
    public static boolean isSupport24DepthSize() {
        try {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
            EGLConfig[] eGLConfigArr = new EGLConfig[100];
            egl10.eglGetConfigs(eGLDisplayEglGetDisplay, eGLConfigArr, 100, new int[100]);
            for (int i10 = 0; i10 < 100; i10++) {
                int[] iArr = new int[1];
                EGLConfig eGLConfig = eGLConfigArr[i10];
                if (eGLConfig == null) {
                    break;
                }
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfig, 12324, iArr);
                int i11 = iArr[0];
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i10], 12323, iArr);
                int i12 = iArr[0];
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i10], 12322, iArr);
                int i13 = iArr[0];
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i10], 12325, iArr);
                int[] iArr2 = {i11, i12, i13, iArr[0]};
                int i14 = iArr2[0];
                if ((i14 == 5 && iArr2[1] == 6 && iArr2[2] == 5 && iArr2[3] == 24) || (i14 == 8 && iArr2[1] == 8 && iArr2[2] == 8 && iArr2[3] == 24)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean isSupportConfig(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr = new int[1];
        return egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, i10, 12323, i11, 12322, i12, 12321, i13, 12325, i14, 12326, i15, 12338, i16, 12337, i17, 12344}, new EGLConfig[100], 100, iArr) && iArr[0] > 0;
    }
}
