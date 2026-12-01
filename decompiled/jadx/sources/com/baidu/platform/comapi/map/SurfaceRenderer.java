package com.baidu.platform.comapi.map;

import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes3.dex */
public interface SurfaceRenderer {
    void onDrawFrame(Object obj);

    void onSurfaceChanged(int i10, int i11);

    void onSurfaceCreated(SurfaceHolder surfaceHolder, int i10, int i11, int i12);

    void onSurfaceDestroyed(SurfaceHolder surfaceHolder);
}
