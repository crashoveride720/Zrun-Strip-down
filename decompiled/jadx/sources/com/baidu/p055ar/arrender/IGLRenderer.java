package com.baidu.p055ar.arrender;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public interface IGLRenderer extends IRenderer {
    void bindTargetSurface(Surface surface);

    Texture createTexture(int i10, int i11, int i12);

    void destroyTexture(Texture texture);

    void runSyncOnIOContext(Runnable runnable);

    void setInputTexture(int i10, int i11, int i12, int i13);

    void swapBuffer();
}
