package com.baidu.p055ar.arplay.core.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.EGLContext;
import android.view.Surface;
import com.baidu.p055ar.EnumC2938ao;
import com.baidu.p055ar.arplay.core.pixel.PixelReadListener;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelRotation;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface IARPRenderer {
    String addOutputSurface(Surface surface, int i10, int i11);

    String addOutputSurface(Surface surface, int i10, int i11, PixelRotation pixelRotation);

    String addOutputSurface(Surface surface, int i10, int i11, PixelRotation pixelRotation, OutputFillMode outputFillMode);

    String addOutputTarget(int i10, int i11, int i12, int i13);

    String addOutputTarget(int i10, int i11, int i12, int i13, PixelRotation pixelRotation);

    String addOutputTarget(int i10, int i11, int i12, int i13, PixelRotation pixelRotation, OutputFillMode outputFillMode);

    void bindTargetSurface(Surface surface);

    void cancelAysncRenderTask(Runnable runnable);

    void clearAllAsyncRenderTask();

    void clearCaptureData();

    void connectCameraWithTarget();

    void createInputSource(PixelRotation pixelRotation, EnumC2938ao enumC2938ao);

    void createInputSourceNoCache(PixelRotation pixelRotation, EnumC2938ao enumC2938ao);

    void createNoInputSource();

    void createPixelReaderByPreFilterID(PixelReadParams pixelReadParams, PixelReadListener pixelReadListener);

    void createSyncInputSource(PixelRotation pixelRotation, EnumC2938ao enumC2938ao);

    long createTexture(int i10, int i11, int i12);

    void destroyAllPixelReader();

    void destroyPixelReaderByPreFilterID(PixelReadParams pixelReadParams, PixelReadListener pixelReadListener);

    void destroyTexture(long j10);

    void getSnapShot(TakePictureCallback takePictureCallback, int i10, int i11, int i12);

    void getSnapShot(TakePictureCallback takePictureCallback, int i10, int i11, int i12, Rect rect);

    int getTextureId(long j10);

    boolean isFrontCamera();

    void onFrameRenderFinished(long j10);

    void onFrameRenderStarted(long j10);

    void onSnapShotFinished(Bitmap bitmap, long j10);

    boolean pixelReadCallback(ByteBuffer byteBuffer, long j10, int i10, int i11, int i12, int i13, int i14, String str, int i15, int i16);

    void purgeMemory();

    void removeAllOutputTarget();

    void removeOutputTargetByAddr(String str);

    void render(long j10);

    void runAsyncOnRenderContext(Runnable runnable);

    void runLuaScriptStr(String str);

    void runSyncOnIOContext(Runnable runnable);

    void runSyncOnRenderContext(Runnable runnable);

    void setAlgoPts(long j10);

    void setCameraFace(boolean z10);

    void setCaptureData(int i10);

    void setContext(SoftReference<Context> softReference);

    void setInputMatrix(float[] fArr);

    void setInputTexture(int i10, int i11, int i12, int i13);

    void setIsDumpAlgoPixel(boolean z10);

    void setIsRender(boolean z10);

    void setOnNeedCacheFrameListener(OnNeedCacheFrameListener onNeedCacheFrameListener);

    void setOnRenderFinishedListener(OnRenderFinishedListener onRenderFinishedListener);

    void setOnRenderStartedListener(OnRenderStartedListener onRenderStartedListener);

    void setPixelReaderRotation(PixelReadParams pixelReadParams, PixelRotation pixelRotation);

    void setPixelReaderRotation(PixelRotation pixelRotation);

    void setSourceSyncProperty(boolean z10);

    boolean setUpEGLEnv(EGLContext eGLContext);

    void swapBuffer();

    void updateOutputSurfaceRotation(String str, PixelRotation pixelRotation);

    void uploadPixelToTextureFromPath(long j10, String str);
}
