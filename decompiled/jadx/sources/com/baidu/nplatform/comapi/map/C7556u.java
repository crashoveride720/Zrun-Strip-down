package com.baidu.nplatform.comapi.map;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.debug.C4658d;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.drivertool.C7317d;
import com.baidu.navisdk.util.drivertool.C7318e;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.u */
/* JADX INFO: loaded from: classes3.dex */
public class C7556u implements GLSurfaceView.Renderer {

    /* JADX INFO: renamed from: d */
    private static final String f36349d = "u";

    /* JADX INFO: renamed from: a */
    private boolean f36350a;

    /* JADX INFO: renamed from: b */
    private int f36351b = 0;

    /* JADX INFO: renamed from: c */
    private int f36352c = 0;

    /* JADX INFO: renamed from: a */
    public void m40184a() {
        if (this.f36350a) {
            BNMapController.getInstance().destroyMiniMapControl();
            this.f36350a = false;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36349d, "onDrawFrame--->");
        }
        if (this.f36350a) {
            BNMapController.getInstance().glDrawMinimap();
        }
        try {
            if (C7317d.f34950e && C7317d.f34947b) {
                C7318e.m38488l().m38498a(this.f36351b, this.f36352c, 3);
            }
            if (C4658d.m20918c()) {
                C4658d.m20926g().m20928a(this.f36351b, this.f36352c, 2);
            }
        } catch (Exception e10) {
            C7317d.m38470a(false);
            e10.printStackTrace();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36349d, "MapSwitchRenderer(BaiduGLSurfaceView) --> onSurfaceChanged width = " + i10 + ", height = " + i11);
        }
        this.f36351b = i10;
        this.f36352c = i11;
        if (this.f36350a) {
            BNMapController.getInstance().SetMinimapWinSize(i10, i11);
        }
        if (C7317d.f34947b || C4658d.m20918c()) {
            GLES20.glViewport(0, 0, i10, i11);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f36349d, "MapSwitchRenderer(BaiduGLSurfaceView) --> onSurfaceCreated");
        }
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.setName("MiniWinGL" + threadCurrentThread.getId());
        if (this.f36350a) {
            BNMapController.getInstance().initMiniRenderEngine(0, this.f36351b, this.f36352c);
            return;
        }
        BNMapController.getInstance().createMiniMapControl();
        BNMapController.getInstance().initMiniRenderEngine(0, this.f36351b, this.f36352c);
        this.f36350a = true;
    }

    /* JADX INFO: renamed from: a */
    public void m40185a(int i10, int i11, int i12) {
    }
}
