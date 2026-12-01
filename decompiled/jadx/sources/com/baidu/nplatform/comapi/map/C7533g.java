package com.baidu.nplatform.comapi.map;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.debug.C4658d;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.drivertool.C7317d;
import com.baidu.navisdk.util.drivertool.C7318e;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7533g implements GLSurfaceView.Renderer {

    /* JADX INFO: renamed from: a */
    private int f36235a;

    /* JADX INFO: renamed from: b */
    private int f36236b;

    /* JADX INFO: renamed from: c */
    private boolean f36237c = false;

    /* JADX INFO: renamed from: d */
    private boolean f36238d = true;

    /* JADX INFO: renamed from: e */
    private final Object f36239e = new Object();

    /* JADX INFO: renamed from: f */
    private boolean f36240f = false;

    /* JADX INFO: renamed from: a */
    public void m39953a() {
        synchronized (this.f36239e) {
            this.f36238d = false;
            BNMapController.getInstance().awakeDrawWaitEvent();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m39955b() {
        BNMapController.getInstance().dynamicWindowShutDown(4617);
        this.f36237c = true;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        if (this.f36238d) {
            synchronized (this.f36239e) {
                try {
                    if (!this.f36238d) {
                        LogUtil.m37974e("CommonWindowLife-Render", "dynamicWindowDraw:多线程导致 isDrawEnable == false! ");
                        return;
                    }
                    BNMapController.getInstance().dynamicWindowDraw(4617);
                    try {
                        if (C7317d.f34949d && C7317d.f34947b) {
                            C7318e.m38488l().m38498a(this.f36235a, this.f36236b, 2);
                        }
                        if (C4658d.m20915b() || this.f36240f) {
                            LogUtil.out("CommonWindowLife-Render", "onDrawFrame: needScreentShot");
                            C4658d.m20926g().m20928a(this.f36235a, this.f36236b, 1);
                        }
                    } catch (Exception e10) {
                        C7317d.m38470a(false);
                        if (LogUtil.LOGGABLE) {
                            e10.printStackTrace();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        LogUtil.m37974e("CommonWindowLife-Render", "surfaceChanged: --> mInit: " + this.f36237c + ", width: " + i10 + ",  height: " + i11);
        if (this.f36237c) {
            this.f36237c = false;
            Bundle bundle = new Bundle();
            bundle.putInt("x", 0);
            bundle.putInt("y", 0);
            bundle.putInt("iWidth", i10);
            bundle.putInt("iHeight", i11);
            BNMapController.getInstance().dynamicWindowInit(4617, bundle);
        } else {
            BNMapController.getInstance().dynamicWindowChange(4617, i10, i11);
        }
        if (!this.f36237c) {
            synchronized (this.f36239e) {
                this.f36238d = true;
            }
        }
        this.f36235a = i10;
        this.f36236b = i11;
        if (C7317d.f34947b || C4658d.m20915b()) {
            GLES20.glViewport(0, 0, i10, i11);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        LogUtil.m37974e("CommonWindowLife-Render", "CommonWindowRenderer --> onSurfaceCreated");
        this.f36237c = true;
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.setName("EnlargeGL" + threadCurrentThread.getId());
    }

    /* JADX INFO: renamed from: a */
    public void m39954a(boolean z10) {
        this.f36240f = z10;
    }
}
