package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.view.SurfaceHolder;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.r */
/* JADX INFO: loaded from: classes3.dex */
interface InterfaceSurfaceHolderCallback2C7673r extends SurfaceHolder.Callback2 {
    Bitmap captureImageFromSurface(int i10, int i11, int i12, int i13, Object obj, Bitmap.Config config);

    int getDebugFlags();

    int getFPS();

    int getRenderMode();

    C7674s.a getViewType();

    void onAttachedToWindow();

    void onDetachedFromWindow();

    void onPause();

    void onResume();

    void queueEvent(Runnable runnable);

    void requestRender();

    void setDebugFlags(int i10);

    void setFPS(int i10);

    void setRenderMode(int i10);

    void setRenderer(SurfaceRenderer surfaceRenderer);
}
