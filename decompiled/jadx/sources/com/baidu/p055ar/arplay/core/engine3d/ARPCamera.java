package com.baidu.p055ar.arplay.core.engine3d;

import android.util.Log;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes.dex */
public class ARPCamera extends ARPNode implements IARPCamera {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f14099a = 0;
    private static ARPCamera mARPCamera;

    public static class ARPCameraType {
        public static final int ORTHOGRAPHIC = 2;
        public static final int PERSPECTIVE = 1;
    }

    private ARPCamera() {
    }

    private void checkSceneCameraValid() {
        bindInternal(nativeCheckSceneCameraValid());
    }

    public static void destory() {
        ARPCamera aRPCamera = mARPCamera;
        if (aRPCamera != null) {
            aRPCamera.lock.lock();
            mARPCamera.mNativeNodeAddr = -1L;
            nativeDestory();
            mARPCamera.lock.unlock();
            mARPCamera = null;
        }
    }

    public static ARPCamera getDefaultCamera() {
        ARPCamera aRPCamera;
        ARPCamera aRPCamera2 = mARPCamera;
        if (aRPCamera2 != null) {
            aRPCamera2.checkSceneCameraValid();
            return mARPCamera;
        }
        synchronized (ARPCamera.class) {
            try {
                if (mARPCamera == null) {
                    mARPCamera = new ARPCamera();
                }
                mARPCamera.checkSceneCameraValid();
                aRPCamera = mARPCamera;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aRPCamera;
    }

    public static native void nativeDestory();

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera
    public float getFieldOfView() {
        if (this.mNativeNodeAddr != -1) {
            return nativeGetFieldOfView(this.mNativeNodeAddr);
        }
        Log.e(ARPCamera.class.getSimpleName(), "node addr is error");
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera
    public float[] getViewMatrix() {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPCamera.class.getSimpleName(), "node addr is error");
            return null;
        }
        this.lock.lock();
        float[] fArrNativeGetViewMatrix = nativeGetViewMatrix(this.mNativeNodeAddr);
        this.lock.unlock();
        return fArrNativeGetViewMatrix;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera
    public float getZFar() {
        if (this.mNativeNodeAddr != -1) {
            return nativeGetZFar(this.mNativeNodeAddr);
        }
        Log.e(ARPCamera.class.getSimpleName(), "node addr is error");
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera
    public float getZNear() {
        if (this.mNativeNodeAddr != -1) {
            return nativeGetZNear(this.mNativeNodeAddr);
        }
        Log.e(ARPCamera.class.getSimpleName(), "node addr is error");
        return LlmConfig.TEMPERATURE_MIN;
    }

    public native long nativeCheckSceneCameraValid();

    public native float nativeGetFieldOfView(long j10);

    public native float[] nativeGetViewMatrix(long j10);

    public native float nativeGetZFar(long j10);

    public native float nativeGetZNear(long j10);

    public native void nativeSetFieldOfView(long j10, float f10);

    public native void nativeSetViewMatrix(long j10, float[] fArr);

    public native void nativeSetZFar(long j10, float f10);

    public native void nativeSetZNear(long j10, float f10);

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera
    public void setFieldOfView(float f10) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPCamera.class.getSimpleName(), "node addr is error");
        } else {
            nativeSetFieldOfView(this.mNativeNodeAddr, f10);
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera
    public void setViewMatrix(float[] fArr) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPCamera.class.getSimpleName(), "node addr is error");
            return;
        }
        this.lock.lock();
        nativeSetViewMatrix(this.mNativeNodeAddr, fArr);
        this.lock.unlock();
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera
    public void setZFar(float f10) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPCamera.class.getSimpleName(), "node addr is error");
        } else {
            nativeSetZFar(this.mNativeNodeAddr, f10);
        }
    }

    @Override // com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera
    public void setZNear(float f10) {
        if (this.mNativeNodeAddr == -1) {
            Log.e(ARPCamera.class.getSimpleName(), "node addr is error");
        } else {
            nativeSetZNear(this.mNativeNodeAddr, f10);
        }
    }
}
