package com.baidu.nplatform.comapi.map;

import android.opengl.GLSurfaceView;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.util.common.LogUtil;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.r */
/* JADX INFO: loaded from: classes3.dex */
public class C7553r implements GLSurfaceView.EGLContextFactory {
    /* JADX INFO: renamed from: a */
    private String m40175a(int i10) {
        switch (i10) {
            case 12288:
                return "EGL_SUCCESS";
            case 12289:
                return "EGL_NOT_INITIALIZED";
            case 12290:
                return "EGL_BAD_ACCESS";
            case 12291:
                return "EGL_BAD_ALLOC";
            case 12292:
                return "EGL_BAD_ATTRIBUTE";
            case 12293:
                return "EGL_BAD_CONFIG";
            case 12294:
                return "EGL_BAD_CONTEXT";
            case ErrorCode.SUB_ERR_SEND_TIMEOUT /* 12295 */:
                return "EGL_BAD_CURRENT_SURFACE";
            case ErrorCode.SUB_ERR_RESPONSE_BAD_STATUS /* 12296 */:
                return "EGL_BAD_DISPLAY";
            case 12297:
                return "EGL_BAD_MATCH";
            case ErrorCode.SUB_ERR_RESPONSE_BAD_RESULT /* 12298 */:
                return "EGL_BAD_NATIVE_PIXMAP";
            case ErrorCode.SUB_ERR_WAITING_COMMAND_TIMEOUT /* 12299 */:
                return "EGL_BAD_NATIVE_WINDOW";
            case 12300:
                return "EGL_BAD_PARAMETER";
            case 12301:
                return "EGL_BAD_SURFACE";
            case 12302:
                return "EGL_CONTEXT_LOST";
            default:
                return m40177b(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    private String m40177b(int i10) {
        return "0x" + Integer.toHexString(i10);
    }

    @Override // android.opengl.GLSurfaceView.EGLContextFactory
    public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
    }

    @Override // android.opengl.GLSurfaceView.EGLContextFactory
    public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
        if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
            m40176a();
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MapContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
        }
        m40179b("eglDestroyContex", egl10.eglGetError());
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public void m40179b(String str, int i10) {
        throw new RuntimeException(m40178a(str, i10));
    }

    /* JADX INFO: renamed from: a */
    public String m40178a(String str, int i10) {
        return str + " failed: " + m40175a(i10);
    }

    /* JADX INFO: renamed from: a */
    private void m40176a() {
        BNMapController.getInstance().ResetGLHandleWhenCreateOrDestroyContext(true);
    }
}
