package com.baidu.p055ar.camera;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.SurfaceHolder;
import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes.dex */
public class CameraHandlerThread extends HandlerThread {
    private final Handler mHandler;

    public CameraHandlerThread() {
        super("CameraHandlerThread");
        start();
        this.mHandler = new Handler(getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13287a(SurfaceTexture surfaceTexture) {
        CameraManager.getInstance().setPreviewSurface(surfaceTexture);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m13297c(int i10, int i11, int i12) {
        CameraManager.getInstance().switchCamera(i10, i11, i12);
    }

    /* JADX INFO: renamed from: cs */
    private void m13300cs() {
        if (this.mHandler != null) {
            return;
        }
        C3582i.m15514a("Handler is not available!");
    }

    /* JADX INFO: renamed from: ct */
    private void m13301ct() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Log.w("CameraHandlerThread", "wait was interrupted");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cu */
    public synchronized void m13302cu() {
        notify();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cv */
    public synchronized void m13303cv() {
        notify();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cw */
    public void m13304cw() {
        CameraManager.getInstance().startPreview();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cx */
    public void m13305cx() {
        CameraManager.getInstance().stopPreview();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cy */
    public void m13306cy() {
        CameraManager.getInstance().releaseCamera();
    }

    public void addCameraCallbackBuffer(final byte[] bArr) {
        m13300cs();
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.camera.CameraHandlerThread.3
            @Override // java.lang.Runnable
            public void run() {
                CameraManager.getInstance().addCameraCallbackBuffer(bArr);
            }
        });
    }

    public void destoryThread() {
        this.mHandler.removeCallbacksAndMessages(null);
        quitSafely();
    }

    public int getCameraId() {
        return CameraManager.getInstance().getCameraID();
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    public void internalReopenCamera(int i10, int i11) {
        CameraManager.getInstance().reopenCamera(i10, i11);
    }

    public synchronized void openCamera(final int i10, final int i11, final int i12, final int i13) throws Throwable {
        try {
            try {
                m13300cs();
                this.mHandler.post(new Runnable() { // from class: com.baidu.ar.camera.CameraHandlerThread.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CameraHandlerThread.this.m13298c(i10, i11, i12, i13);
                        CameraHandlerThread.this.m13302cu();
                    }
                });
                m13301ct();
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public synchronized void releaseCamera() {
        m13300cs();
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.camera.CameraHandlerThread.11
            @Override // java.lang.Runnable
            public void run() {
                CameraHandlerThread.this.m13306cy();
                CameraHandlerThread.this.m13303cv();
            }
        });
        m13301ct();
    }

    public synchronized void reopenCamera(final int i10, final int i11) {
        m13300cs();
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.camera.CameraHandlerThread.4
            @Override // java.lang.Runnable
            public void run() {
                CameraHandlerThread.this.internalReopenCamera(i10, i11);
                CameraHandlerThread.this.m13302cu();
            }
        });
        m13301ct();
    }

    public boolean setCameraFlashMode(String str) {
        return CameraManager.getInstance().setCameraFlashMode(str);
    }

    public void setOnCameraError(final Camera.ErrorCallback errorCallback) {
        m13300cs();
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.camera.CameraHandlerThread.2
            @Override // java.lang.Runnable
            public void run() {
                CameraManager.getInstance().setOnCameraError(errorCallback);
            }
        });
    }

    public void setPreviewCallback(final Camera.PreviewCallback previewCallback) {
        m13300cs();
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.camera.CameraHandlerThread.7
            @Override // java.lang.Runnable
            public void run() {
                CameraHandlerThread.this.m13288a(previewCallback);
            }
        });
    }

    public void setPreviewSurface(final SurfaceTexture surfaceTexture) {
        m13300cs();
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.camera.CameraHandlerThread.6
            @Override // java.lang.Runnable
            public void run() {
                CameraHandlerThread.this.m13287a(surfaceTexture);
            }
        });
    }

    public void startPreview() {
        m13300cs();
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.camera.CameraHandlerThread.8
            @Override // java.lang.Runnable
            public void run() {
                CameraHandlerThread.this.m13304cw();
            }
        });
    }

    public void stopPreview() {
        m13300cs();
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.camera.CameraHandlerThread.9
            @Override // java.lang.Runnable
            public void run() {
                CameraHandlerThread.this.m13305cx();
            }
        });
    }

    public void switchCamera(final int i10, final int i11, final int i12) {
        m13300cs();
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.camera.CameraHandlerThread.10
            @Override // java.lang.Runnable
            public void run() {
                CameraHandlerThread.this.m13297c(i10, i11, i12);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13288a(Camera.PreviewCallback previewCallback) {
        CameraManager.getInstance().setPreviewCallback(previewCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m13298c(int i10, int i11, int i12, int i13) {
        CameraManager.getInstance().openCamera(i10, i11, i12, i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13289a(SurfaceHolder surfaceHolder) {
        CameraManager.getInstance().setPreviewSurface(surfaceHolder);
    }

    public void setPreviewSurface(final SurfaceHolder surfaceHolder) {
        m13300cs();
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.camera.CameraHandlerThread.5
            @Override // java.lang.Runnable
            public void run() {
                CameraHandlerThread.this.m13289a(surfaceHolder);
            }
        });
    }

    public CameraHandlerThread(String str) {
        super(str);
        start();
        this.mHandler = new Handler(getLooper());
    }
}
