package com.baidu.p055ar.arrender;

import com.baidu.p055ar.DuMixOutput;
import com.baidu.p055ar.DuMixStateListener;
import com.baidu.p055ar.InterfaceC2985bf;

/* JADX INFO: loaded from: classes.dex */
public interface IRenderer {
    void addFrameRenderListener(FrameRenderListener frameRenderListener);

    void addOutputSurface(DuMixOutput duMixOutput);

    void cancelAysncRenderTask(Runnable runnable);

    void removeFrameRenderListener(FrameRenderListener frameRenderListener);

    void removeOutputSurface(DuMixOutput duMixOutput);

    void render();

    void runAsyncOnRenderContext(Runnable runnable);

    void runSyncOnRenderContext(Runnable runnable);

    void setCameraSwitchListener(InterfaceC2985bf interfaceC2985bf);

    void setDefaultPipeLine(String str);

    void setInputMatrix(float[] fArr);

    void setStateListener(DuMixStateListener duMixStateListener);
}
