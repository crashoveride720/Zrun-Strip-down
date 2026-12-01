package com.baidu.nplatform.comapi.map.p170v2.enlarge;

import android.opengl.GLES20;
import android.os.Bundle;
import android.view.SurfaceHolder;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.debug.C4658d;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.drivertool.C7317d;
import com.baidu.navisdk.util.drivertool.C7318e;
import com.baidu.platform.comapi.map.SurfaceRenderer;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes3.dex */
public final class EnlargeMapRenderer implements SurfaceRenderer {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "EnlargeMap-Render";
    private int mFpsCount;
    private boolean mInit;
    private long mLastFpsTime;
    private int surfaceHeight;
    private int surfaceWidth;
    private boolean isDrawEnable = true;
    private final Object mRendererClock = new Object();
    private int mFps = -1;

    public final void awakeDrawWaitEvent() {
        synchronized (this.mRendererClock) {
            this.isDrawEnable = false;
            BNMapController.getInstance().awakeDrawWaitEvent();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    public final void dynamicWindowShutDown() {
        BNMapController.getInstance().dynamicWindowShutDown(4617);
        this.mInit = true;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onDrawFrame(Object obj) {
        if (this.isDrawEnable) {
            synchronized (this.mRendererClock) {
                if (!this.isDrawEnable) {
                    LogUtil.m37974e(TAG, "dynamicWindowDraw:多线程导致 isDrawEnable == false! ");
                    return;
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
                BNMapController.getInstance().dynamicWindowDraw(4617);
                try {
                    if (C7317d.f34949d && C7317d.f34947b) {
                        C7318e.m38488l().m38498a(this.surfaceWidth, this.surfaceHeight, 2);
                    }
                    if (C4658d.m20915b()) {
                        C4658d.m20926g().m20928a(this.surfaceWidth, this.surfaceHeight, 1);
                    }
                } catch (Exception e10) {
                    C7317d.m38470a(false);
                    if (LogUtil.LOGGABLE) {
                        e10.printStackTrace();
                    }
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceChanged(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onSurfaceChanged: " + this.mInit + ',' + i10 + ':' + i11);
        }
        if (this.mInit) {
            this.mInit = false;
            Bundle bundle = new Bundle();
            bundle.putInt("x", 0);
            bundle.putInt("y", 0);
            bundle.putInt("iWidth", i10);
            bundle.putInt("iHeight", i11);
            BNMapController.getInstance().dynamicWindowInit(4617, bundle);
        } else {
            BNMapController.getInstance().dynamicWindowChange(4617, i10, i11);
        }
        if (!this.mInit) {
            synchronized (this.mRendererClock) {
                this.isDrawEnable = true;
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
        }
        this.surfaceWidth = i10;
        this.surfaceHeight = i11;
        if (C7317d.f34947b || C4658d.m20915b()) {
            GLES20.glViewport(0, 0, i10, i11);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceCreated(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onSurfaceCreated: " + i10 + ':' + i11 + ", " + i12);
        }
        this.mInit = true;
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.setName("EnlargeGL" + threadCurrentThread.getId());
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
