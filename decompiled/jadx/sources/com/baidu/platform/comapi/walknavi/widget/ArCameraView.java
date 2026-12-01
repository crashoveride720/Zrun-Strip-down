package com.baidu.platform.comapi.walknavi.widget;

import android.app.Activity;
import android.content.Context;
import android.hardware.Camera;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.Toast;
import com.baidu.platform.comapi.wnplatform.p223p.C7857h;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7866a;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ArCameraView extends SurfaceView implements SurfaceHolder.Callback {
    public static final int WALK_AR_PERMISSION = 3001;

    /* JADX INFO: renamed from: a */
    SurfaceHolder f37825a;

    /* JADX INFO: renamed from: b */
    Camera f37826b;

    /* JADX INFO: renamed from: c */
    private Context f37827c;

    public ArCameraView(Context context) {
        super(context);
        m41793a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m41793a(Context context) {
        try {
            this.f37827c = context;
            SurfaceHolder holder = getHolder();
            this.f37825a = holder;
            holder.addCallback(this);
            this.f37825a.setType(3);
        } catch (Exception e10) {
            e10.printStackTrace();
            Toast.makeText(C7866a.m42391a(), "相机出现错误", 0).show();
        }
    }

    public static int getBackCameraId() {
        try {
            int numberOfCameras = Camera.getNumberOfCameras();
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            for (int i10 = 0; i10 < numberOfCameras; i10++) {
                Camera.getCameraInfo(i10, cameraInfo);
                if (cameraInfo.facing == 0) {
                    return i10;
                }
            }
            return -1;
        } catch (Exception e10) {
            e10.printStackTrace();
            Log.d("ARCamera", "GetBackCameraID error!");
            return -1;
        }
    }

    public static boolean setCameraDisplayOrientation(Activity activity, int i10, Camera camera) {
        int i11;
        if (i10 == -1) {
            return false;
        }
        try {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i10, cameraInfo);
            int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            if (rotation == 1) {
                i11 = 90;
            } else if (rotation != 2) {
                i11 = rotation != 3 ? 0 : 270;
            } else {
                i11 = 180;
            }
            int i12 = cameraInfo.facing;
            int i13 = cameraInfo.orientation;
            camera.setDisplayOrientation(i12 == 1 ? (360 - ((i13 + i11) % 360)) % 360 : ((i13 - i11) + 360) % 360);
            return true;
        } catch (Exception e10) {
            Log.d("ARCamera", e10.getMessage());
            return false;
        }
    }

    public Camera.Size getBestPreSize(int i10, int i11, List<Camera.Size> list) {
        for (Camera.Size size : list) {
            if (size.width == i10 && size.height == i11) {
                return size;
            }
        }
        float f10 = i10 / i11;
        float f11 = 0.1f;
        Camera.Size size2 = null;
        for (Camera.Size size3 : list) {
            float fAbs = Math.abs(f10 - (size3.width / size3.height));
            if (fAbs < f11) {
                size2 = size3;
                f11 = fAbs;
            }
        }
        if (size2 == null) {
            double dAbs = Double.MAX_VALUE;
            for (Camera.Size size4 : list) {
                if (Math.abs(size4.height - i11) < dAbs) {
                    dAbs = Math.abs(size4.height - i11);
                    size2 = size4;
                }
            }
        }
        return size2;
    }

    public void pauseCamera() {
        try {
            Camera camera = this.f37826b;
            if (camera != null) {
                camera.stopPreview();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void releaseCamera() {
        try {
            Camera camera = this.f37826b;
            if (camera != null) {
                try {
                    camera.setPreviewCallback(null);
                    this.f37826b.stopPreview();
                } catch (Exception unused) {
                }
                try {
                    this.f37826b.release();
                } catch (Exception unused2) {
                }
                this.f37826b = null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void resumeCamera() {
        try {
            Camera camera = this.f37826b;
            if (camera != null) {
                camera.startPreview();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            Toast.makeText(C7866a.m42391a(), "相机出现错误", 0).show();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        if (!setCameraDisplayOrientation((Activity) this.f37827c, getBackCameraId(), this.f37826b)) {
            m41792a(90);
        }
        resumeCamera();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Log.e("CameraView", "surfaceCreated");
        try {
            if (this.f37826b == null) {
                this.f37826b = Camera.open();
            }
            Camera.Parameters parameters = this.f37826b.getParameters();
            Camera.Size bestPreSize = getBestPreSize(C7857h.m42334b(this.f37827c), C7857h.m42335c(this.f37827c), parameters.getSupportedPreviewSizes());
            parameters.setPreviewSize(bestPreSize.width, bestPreSize.height);
            Camera camera = this.f37826b;
            if (camera != null) {
                camera.setParameters(parameters);
                this.f37826b.setPreviewDisplay(surfaceHolder);
            }
            resumeCamera();
        } catch (Exception e10) {
            e10.printStackTrace();
            Toast.makeText(C7866a.m42391a(), "相机出现错误", 0).show();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Log.e("CameraView", "surfaceDestroyed");
        releaseCamera();
    }

    public ArCameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m41793a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m41792a(int i10) {
        try {
            Camera camera = this.f37826b;
            if (camera != null) {
                camera.setDisplayOrientation(i10);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
