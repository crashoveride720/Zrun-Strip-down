package com.baidu.nplatform.comapi.map.p170v2.mapswitch;

import android.opengl.GLES20;
import android.view.SurfaceHolder;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.debug.C4658d;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.drivertool.C7317d;
import com.baidu.navisdk.util.drivertool.C7318e;
import com.baidu.platform.comapi.map.SurfaceRenderer;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class MapSwitchRendererV2 implements SurfaceRenderer {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "MapSwitchRendererV2";
    private int h_old;
    private boolean mMiniMapCreated;
    private int resize_tries;
    private int surfaceHeight;
    private int surfaceWidth;
    private int w_old;

    public final void onDestroyed() {
        if (this.mMiniMapCreated) {
            BNMapController.getInstance().destroyMiniMapControl();
            this.mMiniMapCreated = false;
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onDrawFrame(Object obj) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onDrawFrame--->");
        }
        if (this.mMiniMapCreated) {
            BNMapController.getInstance().glDrawMinimap();
        }
        try {
            if (C7317d.f34950e && C7317d.f34947b) {
                C7318e.m38488l().m38498a(this.surfaceWidth, this.surfaceHeight, 3);
            }
            if (C4658d.m20918c()) {
                C4658d.m20926g().m20928a(this.surfaceWidth, this.surfaceHeight, 2);
            }
        } catch (Exception e10) {
            C7317d.m38470a(false);
            e10.printStackTrace();
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceChanged(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onSurfaceChanged: " + i10 + ':' + i11);
        }
        this.surfaceWidth = i10;
        this.surfaceHeight = i11;
        if (this.mMiniMapCreated) {
            BNMapController.getInstance().SetMinimapWinSize(i10, i11);
        }
        if (C7317d.f34947b || C4658d.m20918c()) {
            GLES20.glViewport(0, 0, i10, i11);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceCreated(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onSurfaceCreated: " + i10 + ':' + i11 + ", " + i12);
        }
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.setName("MiniWinGL" + threadCurrentThread.getId());
        if (this.mMiniMapCreated) {
            BNMapController.getInstance().initMiniRenderEngine(0, this.surfaceWidth, this.surfaceHeight);
            return;
        }
        BNMapController.getInstance().createMiniMapControl();
        BNMapController.getInstance().initMiniRenderEngine(0, this.surfaceWidth, this.surfaceHeight);
        this.mMiniMapCreated = true;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public final void setGLResizeParams(int i10, int i11, int i12) {
        this.w_old = i10;
        this.h_old = i11;
        this.resize_tries = i12;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
