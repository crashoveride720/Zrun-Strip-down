package com.baidu.p055ar.camera;

import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import android.view.SurfaceHolder;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CameraManager {
    public static final int DEFAULTHEIGHT = 720;
    public static final int DEFAULTWIDTH = 1280;
    public static final int DESIREDPREVIEWFPS = 30;
    public static final float Ratio11 = 1.0f;
    public static final float Ratio169 = 0.5625f;
    public static final float Ratio43 = 0.75f;

    /* JADX INFO: renamed from: mK */
    private static CameraManager f14446mK;

    /* JADX INFO: renamed from: mM */
    private Camera f14448mM;

    /* JADX INFO: renamed from: mL */
    private int f14447mL = 1;

    /* JADX INFO: renamed from: mN */
    private int f14449mN = 0;

    /* JADX INFO: renamed from: mO */
    private float f14450mO = 0.5625f;

    /* JADX INFO: renamed from: com.baidu.ar.camera.CameraManager$a */
    public class C3021a implements Comparator<Camera.Size> {
        private C3021a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Camera.Size size, Camera.Size size2) {
            return Long.signum((((long) size.width) * ((long) size.height)) - (((long) size2.width) * ((long) size2.height)));
        }
    }

    private CameraManager() {
    }

    /* JADX INFO: renamed from: a */
    private Camera.Size m13309a(List<Camera.Size> list, int i10, int i11) {
        int i12;
        Object objMax;
        m13311e(list);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Camera.Size size : list) {
            int i13 = size.height;
            int i14 = (i13 * i10) / i11;
            int i15 = size.width;
            if (i14 == i15) {
                if (i15 < i10 || i13 < i11) {
                    arrayList2.add(size);
                } else {
                    arrayList.add(size);
                }
            }
        }
        if (arrayList.size() > 0) {
            objMax = Collections.min(arrayList, new C3021a());
        } else {
            if (arrayList2.size() <= 0) {
                boolean z10 = false;
                Camera.Size size2 = list.get(0);
                for (Camera.Size size3 : list) {
                    int i16 = size3.width;
                    if (i16 != i10 || (i12 = size3.height) != i11 || i12 / i16 != this.f14450mO) {
                        if (i16 == i10) {
                            if (Math.abs(size2.height - i11) > Math.abs(size3.height - i11) && size3.height / size3.width == this.f14450mO) {
                            }
                            z10 = true;
                        } else if (size3.height == i11) {
                            if (Math.abs(size2.width - i10) > Math.abs(size3.width - i10) && size3.height / size3.width == this.f14450mO) {
                            }
                            z10 = true;
                        } else if (!z10 && Math.abs(size2.width - i10) > Math.abs(size3.width - i10) && Math.abs(size2.height - i11) > Math.abs(size3.height - i11) && size3.height / size3.width == this.f14450mO) {
                            size2 = size3;
                        }
                    }
                    return size3;
                }
                return size2;
            }
            objMax = Collections.max(arrayList2, new C3021a());
        }
        return (Camera.Size) objMax;
    }

    /* JADX INFO: renamed from: e */
    private void m13311e(List<Camera.Size> list) {
        Collections.sort(list, new C3021a());
    }

    public static CameraManager getInstance() {
        if (f14446mK == null) {
            f14446mK = new CameraManager();
        }
        return f14446mK;
    }

    /* JADX INFO: renamed from: p */
    private boolean m13312p(int i10) {
        for (int i11 = 0; i11 < 3; i11++) {
            try {
                this.f14448mM = Camera.open(i10);
                return true;
            } catch (Exception unused) {
                Log.e("CameraManager", "camera open error!");
                try {
                    Camera camera = this.f14448mM;
                    if (camera != null) {
                        camera.release();
                        this.f14448mM = null;
                    }
                    Thread.sleep(150L);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    private int m13313q(int i10) {
        int i11;
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(this.f14447mL, cameraInfo);
        if (i10 == 1) {
            i11 = 90;
        } else if (i10 != 2) {
            i11 = i10 != 3 ? 0 : 270;
        } else {
            i11 = 180;
        }
        int i12 = cameraInfo.facing;
        int i13 = cameraInfo.orientation;
        return i12 == 1 ? (360 - ((i13 + i11) % 360)) % 360 : ((i13 - i11) + 360) % 360;
    }

    public void addCameraCallbackBuffer(byte[] bArr) {
        Camera camera = this.f14448mM;
        if (camera != null) {
            camera.addCallbackBuffer(bArr);
        }
    }

    public boolean chooseFixedPreviewFps(int i10) {
        try {
            Camera camera = this.f14448mM;
            if (camera != null) {
                Camera.Parameters parameters = camera.getParameters();
                int[] iArr = new int[2];
                for (int[] iArr2 : parameters.getSupportedPreviewFpsRange()) {
                    Log.d("CameraManager", "entry: " + iArr2[0] + " - " + iArr2[1]);
                    int i11 = iArr2[0];
                    int i12 = iArr2[1];
                    if (i11 == i12 && i11 == i10) {
                        parameters.setPreviewFpsRange(i11, i12);
                        return true;
                    }
                    if (i11 >= iArr[0] && i12 >= iArr[1]) {
                        iArr[0] = i11;
                        iArr[1] = i12;
                    }
                }
                Log.d("CameraManager", "setting fps: " + iArr[0] + " - " + iArr[1]);
                parameters.setPreviewFpsRange(iArr[0], iArr[1]);
                this.f14448mM.setParameters(parameters);
            }
            return false;
        } catch (Exception e10) {
            Log.e("chooseFixedPreviewFps ", e10.getLocalizedMessage());
            return false;
        }
    }

    public int getCameraID() {
        return this.f14447mL;
    }

    public Camera.CameraInfo getCameraInfo() {
        if (this.f14448mM == null) {
            return null;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(this.f14447mL, cameraInfo);
        return cameraInfo;
    }

    public float getCurrentRatio() {
        return this.f14450mO;
    }

    public int getPreviewOrientation() {
        return this.f14449mN;
    }

    public void openCamera(int i10, int i11, int i12, int i13) {
        String str;
        Camera camera;
        List<String> supportedAntibanding;
        this.f14447mL = i10;
        if (this.f14448mM != null) {
            str = "camera already initialized!";
        } else {
            if (m13312p(i10) && (camera = this.f14448mM) != null) {
                try {
                    this.f14449mN = i13;
                    Camera.Parameters parameters = camera.getParameters();
                    if (parameters.getSupportedFocusModes().contains("continuous-video")) {
                        parameters.setFocusMode("continuous-video");
                    }
                    if (i10 == 0 || !Build.BRAND.contains("Xiaomi")) {
                        parameters.setRecordingHint(true);
                    }
                    if (Build.MODEL.contains("Lenovo K520") && (supportedAntibanding = parameters.getSupportedAntibanding()) != null && supportedAntibanding.contains("50hz")) {
                        parameters.setAntibanding("50hz");
                    }
                    this.f14448mM.setParameters(parameters);
                    try {
                        m13310a(this.f14448mM, i11, i12);
                    } catch (Exception unused) {
                        Log.e("CameraManager", "setPreviewSize Error");
                    }
                    chooseFixedPreviewFps(30000);
                    this.f14448mM.setDisplayOrientation(m13313q(i13));
                    return;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
            }
            str = "Unable to open camera!";
        }
        Log.e("CameraManager", str);
    }

    public void releaseCamera() {
        Camera camera = this.f14448mM;
        if (camera != null) {
            camera.stopPreview();
            this.f14448mM.setPreviewCallback(null);
            this.f14448mM.release();
            this.f14448mM = null;
        }
    }

    public void reopenCamera(int i10, int i11) {
        releaseCamera();
        openCamera(this.f14447mL, i10, i11, this.f14449mN);
    }

    public boolean setCameraFlashMode(String str) {
        try {
            Camera camera = this.f14448mM;
            if (camera == null) {
                return false;
            }
            Camera.Parameters parameters = camera.getParameters();
            parameters.setFlashMode(str);
            this.f14448mM.setParameters(parameters);
            return true;
        } catch (Exception e10) {
            Log.e("setCameraFlashMode ", e10.getLocalizedMessage());
            return false;
        }
    }

    public void setOnCameraError(Camera.ErrorCallback errorCallback) {
        Camera camera = this.f14448mM;
        if (camera != null) {
            camera.setErrorCallback(errorCallback);
        }
    }

    public void setPreviewCallback(Camera.PreviewCallback previewCallback) {
        Camera camera = this.f14448mM;
        if (camera != null) {
            camera.setPreviewCallback(previewCallback);
        }
    }

    public void setPreviewSurface(SurfaceTexture surfaceTexture) {
        Camera camera = this.f14448mM;
        if (camera != null) {
            try {
                camera.setPreviewTexture(surfaceTexture);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    public void startPreview() {
        Camera.Size previewSize;
        Camera camera = this.f14448mM;
        if (camera != null) {
            try {
                previewSize = camera.getParameters().getPreviewSize();
            } catch (Exception e10) {
                e10.printStackTrace();
                previewSize = null;
            }
            if (previewSize != null) {
                int bitsPerPixel = ((previewSize.width * previewSize.height) * ImageFormat.getBitsPerPixel(17)) / 8;
                for (int i10 = 0; i10 < 3; i10++) {
                    this.f14448mM.addCallbackBuffer(new byte[bitsPerPixel]);
                }
            }
            try {
                this.f14448mM.startPreview();
            } catch (Exception unused) {
                Log.e("startPreview camera", "Exception");
            }
        }
    }

    public void stopPreview() {
        Camera camera = this.f14448mM;
        if (camera != null) {
            camera.stopPreview();
        }
    }

    public void switchCamera(int i10, int i11, int i12) {
        if (this.f14447mL == i10) {
            return;
        }
        this.f14447mL = i10;
        releaseCamera();
        openCamera(i10, i11, i12, this.f14449mN);
    }

    public void takePicture(Camera.ShutterCallback shutterCallback, Camera.PictureCallback pictureCallback, Camera.PictureCallback pictureCallback2) {
        Camera camera = this.f14448mM;
        if (camera != null) {
            camera.takePicture(shutterCallback, pictureCallback, pictureCallback2);
        }
    }

    public void reopenCamera() {
        releaseCamera();
        openCamera(this.f14447mL);
    }

    public void setPreviewSurface(SurfaceHolder surfaceHolder) {
        Camera camera = this.f14448mM;
        if (camera != null) {
            try {
                camera.setPreviewDisplay(surfaceHolder);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    public void openCamera(int i10) {
        openCamera(i10, 1280, DEFAULTHEIGHT, this.f14449mN);
    }

    /* JADX INFO: renamed from: a */
    private void m13310a(Camera camera, int i10, int i11) {
        Camera.Parameters parameters = camera.getParameters();
        Camera.Size sizeM13309a = m13309a(parameters.getSupportedPreviewSizes(), i10, i11);
        parameters.setPreviewSize(sizeM13309a.width, sizeM13309a.height);
        camera.setParameters(parameters);
        Log.d("setPreviewSize", "width = " + sizeM13309a.width + ", height = " + sizeM13309a.height);
    }
}
