package com.baidu.navisdk.util.common;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.u */
/* JADX INFO: loaded from: classes3.dex */
public class C7292u {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX INFO: renamed from: a */
    public static boolean m38307a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int[] iArr;
        ?? r17;
        int i18;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr2 = new int[1];
        ?? r10 = 0;
        egl10.eglGetConfigs(eGLDisplayEglGetDisplay, null, 0, iArr2);
        int i19 = iArr2[0];
        if (i19 <= 0) {
            return false;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i19];
        int[] iArr3 = new int[1];
        egl10.eglGetConfigs(eGLDisplayEglGetDisplay, eGLConfigArr, i19, iArr2);
        int i20 = 0;
        while (true) {
            if (i20 >= i19) {
                iArr = iArr2;
                r17 = r10;
                i18 = i12;
                break;
            }
            EGLConfig eGLConfig = eGLConfigArr[i20];
            if (eGLConfig != null) {
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfig, 12324, iArr3);
                if (iArr3[r10] == i10) {
                    egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i20], 12323, iArr3);
                    if (iArr3[r10] == i11) {
                        r17 = r10;
                        egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i20], 12322, iArr3);
                        i18 = i12;
                        if (iArr3[r17 == true ? 1 : 0] == i18) {
                            if (i13 > 0) {
                                iArr = iArr2;
                                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i20], 12321, iArr3);
                                if (iArr3[r17 == true ? 1 : 0] != i13) {
                                    continue;
                                }
                            } else {
                                iArr = iArr2;
                            }
                            if (i14 > 0) {
                                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i20], 12325, iArr3);
                                if (iArr3[r17 == true ? 1 : 0] != i14) {
                                    continue;
                                }
                            }
                            if (i15 > 0) {
                                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i20], 12326, iArr3);
                                if (iArr3[r17 == true ? 1 : 0] != i15) {
                                    continue;
                                }
                            }
                            if (i16 > 0) {
                                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i20], 12338, iArr3);
                                if (iArr3[r17 == true ? 1 : 0] != i16) {
                                    continue;
                                }
                            }
                            if (i17 <= 0) {
                                break;
                            }
                            egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i20], 12337, iArr3);
                            if (iArr3[r17 == true ? 1 : 0] == i17) {
                                break;
                            }
                        } else {
                            iArr = iArr2;
                        }
                    }
                    i20++;
                    r10 = r17;
                    iArr2 = iArr;
                }
                iArr = iArr2;
                r17 = r10;
                i20++;
                r10 = r17;
                iArr2 = iArr;
            }
            iArr = iArr2;
            r17 = r10;
            i20++;
            r10 = r17;
            iArr2 = iArr;
        }
        if (i20 == i19) {
            return r17;
        }
        ?? r11 = r17;
        int[] iArr4 = iArr;
        if (!egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, i10, 12323, i11, 12322, i18, 12321, i13, 12325, i14, 12326, i15, 12338, i16, 12337, i17, 12344}, null, 0, iArr4) || iArr4[r11 == true ? 1 : 0] <= 0) {
            return r11;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r17v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX INFO: renamed from: a */
    public static boolean m38306a(int i10, int i11, int i12, int i13, int i14, int i15) {
        ?? r16;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr = new int[1];
        ?? r10 = 0;
        egl10.eglGetConfigs(eGLDisplayEglGetDisplay, null, 0, iArr);
        int i16 = iArr[0];
        if (i16 <= 0) {
            return false;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i16];
        int[] iArr2 = new int[1];
        egl10.eglGetConfigs(eGLDisplayEglGetDisplay, eGLConfigArr, i16, iArr);
        int i17 = 0;
        while (true) {
            if (i17 >= i16) {
                r16 = r10;
                break;
            }
            EGLConfig eGLConfig = eGLConfigArr[i17];
            if (eGLConfig != null) {
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfig, 12324, iArr2);
                if (iArr2[r10] == i10) {
                    egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i17], 12323, iArr2);
                    if (iArr2[r10] == i11) {
                        egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i17], 12322, iArr2);
                        if (iArr2[r10] == i12) {
                            if (i13 > 0) {
                                r16 = r10;
                                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i17], 12321, iArr2);
                                int i18 = iArr2[r16 == true ? 1 : 0];
                                r16 = r16;
                                if (i18 != i13) {
                                    continue;
                                }
                            } else {
                                r16 = r10;
                            }
                            if (i14 > 0) {
                                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i17], 12325, iArr2);
                                if (iArr2[r16 == true ? 1 : 0] != i14) {
                                    continue;
                                }
                            }
                            if (i15 <= 0) {
                                break;
                            }
                            egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i17], 12326, iArr2);
                            if (iArr2[r16 == true ? 1 : 0] == i15) {
                                break;
                            }
                        }
                        i17++;
                        r10 = r16;
                    }
                    r16 = r10;
                    i17++;
                    r10 = r16;
                }
                r16 = r10;
                i17++;
                r10 = r16;
            }
            r16 = r10;
            i17++;
            r10 = r16;
        }
        if (i17 == i16) {
            return r16;
        }
        ?? r17 = r16;
        if (!egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, i10, 12323, i11, 12322, i12, 12321, i13, 12325, i14, 12326, i15, 12344}, null, 0, iArr) || iArr[r17 == true ? 1 : 0] <= 0) {
            return r17;
        }
        return true;
    }
}
