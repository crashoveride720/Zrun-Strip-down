package p705wg;

import android.hardware.Camera;
import android.util.Log;

/* JADX INFO: renamed from: wg.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C19714a {

    /* JADX INFO: renamed from: a */
    public static final String f98417a = "wg.a";

    /* JADX INFO: renamed from: a */
    public static int m94222a(int i10) {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            Log.w(f98417a, "No cameras!");
            return -1;
        }
        boolean z10 = i10 >= 0;
        if (!z10) {
            i10 = 0;
            while (i10 < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i10, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i10++;
            }
        }
        if (i10 < numberOfCameras) {
            return i10;
        }
        return z10 ? -1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public static Camera m94223b(int i10) {
        int iM94222a = m94222a(i10);
        if (iM94222a == -1) {
            return null;
        }
        return Camera.open(iM94222a);
    }
}
