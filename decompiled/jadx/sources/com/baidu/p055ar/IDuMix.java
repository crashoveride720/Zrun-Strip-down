package com.baidu.p055ar;

import android.graphics.SurfaceTexture;
import android.view.View;
import com.baidu.p055ar.arrender.FrameRenderListener;
import com.baidu.p055ar.arrender.Texture;

/* JADX INFO: loaded from: classes.dex */
public interface IDuMix extends View.OnTouchListener {
    void addFrameRenderListener(FrameRenderListener frameRenderListener);

    void addOutput(DuMixOutput duMixOutput);

    void changeInputSize(int i10, int i11);

    void changeInputSize(SurfaceTexture surfaceTexture, int i10, int i11);

    void changeInputSize(Texture texture, int i10, int i11);

    void changeOutput(DuMixOutput duMixOutput);

    void changeOutputObject(Object obj, int i10, int i11);

    void changeOutputSize(int i10, int i11);

    void clearCase();

    void loadCase(ARType aRType, String str, String str2);

    void loadCase(String str, String str2);

    void pause();

    void pauseScene();

    void release();

    void removeFrameRenderListener(FrameRenderListener frameRenderListener);

    void removeOutput(DuMixOutput duMixOutput);

    void resume();

    void resumeScene();

    void setStateListener(DuMixStateListener duMixStateListener);

    void setup(DuMixInput duMixInput, DuMixOutput duMixOutput, DuMixCallback duMixCallback);
}
